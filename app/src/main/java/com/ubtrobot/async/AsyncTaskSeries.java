package com.ubtrobot.async;

import android.os.Handler;
import android.os.Looper;
import java.lang.Throwable;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class AsyncTaskSeries<F extends Throwable> {
    private volatile boolean mCanceled;
    private final DeferredObject<Void, F> mDeferred;
    private final LinkedList<Object> mDoneList;
    private final AsyncTaskSeries<F>.TheFailCallback mFailCallback;
    private boolean mPending;
    private volatile boolean mStarted;
    private int mTaskIndex;
    private final LinkedList<AsyncTask<?, ? extends F>> mTasks;
    private List<Object> mUnmodifiableDoneList;

    static /* synthetic */ int access$408(AsyncTaskSeries x0) {
        int i = x0.mTaskIndex;
        x0.mTaskIndex = i + 1;
        return i;
    }

    public AsyncTaskSeries(Executor executor) {
        this.mPending = true;
        this.mTasks = new LinkedList<>();
        this.mDoneList = new LinkedList<>();
        this.mFailCallback = new TheFailCallback();
        this.mDeferred = new DeferredObject<>(executor);
        observeCancel();
    }

    private void observeCancel() {
        this.mDeferred.cancelled(new CancelledCallback() { // from class: com.ubtrobot.async.AsyncTaskSeries.1
            @Override // com.ubtrobot.async.CancelledCallback
            public void onCancelled() {
                AsyncTaskSeries.this.cancel();
            }
        });
    }

    public AsyncTaskSeries(Handler handler) {
        this.mPending = true;
        this.mTasks = new LinkedList<>();
        this.mDoneList = new LinkedList<>();
        this.mFailCallback = new TheFailCallback();
        this.mDeferred = new DeferredObject<>(handler);
        observeCancel();
    }

    public AsyncTaskSeries() {
        this(new Handler(Looper.getMainLooper()));
    }

    public void append(AsyncTask<?, ? extends F> task) {
        if (this.mStarted) {
            throw new IllegalStateException("Async task series already started.");
        }
        synchronized (this) {
            this.mTasks.add(task);
        }
    }

    public int getTaskCount() {
        int size;
        synchronized (this) {
            size = this.mTasks.size();
        }
        return size;
    }

    public <D> boolean resolveRunningTask(D done) {
        int running;
        synchronized (this) {
            if (!this.mStarted || (running = this.mTaskIndex - 1) >= this.mTasks.size()) {
                return false;
            }
            this.mTasks.get(running).resolve(done);
            return true;
        }
    }

    /* JADX WARN: Incorrect types in method signature: <TF:TF;>(TTF;)Z */
    public boolean rejectRunningTask(Throwable th) {
        int running;
        synchronized (this) {
            if (!this.mStarted || (running = this.mTaskIndex - 1) >= this.mTasks.size()) {
                return false;
            }
            this.mTasks.get(running).reject(th);
            return true;
        }
    }

    public boolean start() {
        synchronized (this) {
            if (this.mStarted) {
                return false;
            }
            if (this.mTasks.isEmpty()) {
                throw new IllegalStateException("No task appended.");
            }
            this.mStarted = true;
            LinkedList<AsyncTask<?, ? extends F>> linkedList = this.mTasks;
            int i = this.mTaskIndex;
            this.mTaskIndex = i + 1;
            AsyncTask<?, ? extends F> task = linkedList.get(i);
            task.promise().done(new DoneCallback<Object>() { // from class: com.ubtrobot.async.AsyncTaskSeries.2
                @Override // com.ubtrobot.async.DoneCallback
                public void onDone(Object done) {
                    synchronized (AsyncTaskSeries.this) {
                        if (AsyncTaskSeries.this.mCanceled) {
                            return;
                        }
                        AsyncTaskSeries.this.mDoneList.add(done);
                        AsyncTaskSeries.this.mUnmodifiableDoneList = null;
                        if (AsyncTaskSeries.this.mTaskIndex >= AsyncTaskSeries.this.mTasks.size()) {
                            AsyncTaskSeries.this.mPending = false;
                            AsyncTaskSeries.this.mDeferred.resolve(null);
                        } else {
                            AsyncTask<?, ? extends F> task2 = (AsyncTask) AsyncTaskSeries.this.mTasks.get(AsyncTaskSeries.access$408(AsyncTaskSeries.this));
                            task2.promise().done(this).fail(AsyncTaskSeries.this.mFailCallback);
                            task2.start();
                        }
                    }
                }
            }).fail(this.mFailCallback);
            task.start();
            return true;
        }
    }

    public boolean isStarted() {
        return this.mStarted;
    }

    public List<Object> getDoneList() {
        synchronized (this) {
            List<Object> list = this.mUnmodifiableDoneList;
            if (list != null) {
                return list;
            }
            List<Object> listUnmodifiableList = Collections.unmodifiableList(this.mDoneList);
            this.mUnmodifiableDoneList = listUnmodifiableList;
            return listUnmodifiableList;
        }
    }

    public boolean cancel() {
        synchronized (this) {
            if (this.mPending && this.mStarted) {
                this.mPending = false;
                this.mCanceled = true;
                this.mTasks.get(this.mTaskIndex - 1).cancel();
                return true;
            }
            return false;
        }
    }

    public boolean isCanceled() {
        return this.mCanceled;
    }

    public Promise<Void, F> promise() {
        return this.mDeferred.promise();
    }

    private class TheFailCallback implements FailCallback<F> {
        private TheFailCallback() {
        }

        @Override // com.ubtrobot.async.FailCallback
        public void onFail(F fail) {
            synchronized (AsyncTaskSeries.this) {
                AsyncTaskSeries.this.mPending = false;
                AsyncTaskSeries.this.mDeferred.reject(fail);
            }
        }
    }
}
