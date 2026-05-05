package com.ubtrobot.async;

import android.os.Handler;
import android.os.Looper;
import java.lang.Throwable;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class AsyncTaskParallel<F extends Throwable> {
    private final boolean mAbortWhenTaskFail;
    private volatile boolean mCanceled;
    private final ProgressiveDeferredObject<Void, F, Map.Entry<String, DoneOrFail<Object, F>>> mDeferred;
    private final HashMap<String, DoneOrFail<Object, F>> mDoneOrFails;
    private boolean mPending;
    private volatile boolean mStarted;
    private final HashMap<String, AsyncTask<?, ? extends F>> mTasks;
    private Map<String, DoneOrFail<Object, F>> mUnmodifiableDoneOrFails;

    public AsyncTaskParallel(Executor executor, boolean abortWhenTaskFail) {
        this.mPending = true;
        this.mTasks = new HashMap<>();
        this.mDoneOrFails = new HashMap<>();
        this.mDeferred = new ProgressiveDeferredObject<>(executor);
        this.mAbortWhenTaskFail = abortWhenTaskFail;
        observeCancel();
    }

    private void observeCancel() {
        this.mDeferred.cancelled(new CancelledCallback() { // from class: com.ubtrobot.async.AsyncTaskParallel.1
            @Override // com.ubtrobot.async.CancelledCallback
            public void onCancelled() {
                AsyncTaskParallel.this.cancel();
            }
        });
    }

    public AsyncTaskParallel(Executor executor) {
        this(executor, false);
    }

    public AsyncTaskParallel(Handler handler, boolean abortWhenTaskFail) {
        this.mPending = true;
        this.mTasks = new HashMap<>();
        this.mDoneOrFails = new HashMap<>();
        this.mDeferred = new ProgressiveDeferredObject<>(handler);
        this.mAbortWhenTaskFail = abortWhenTaskFail;
        observeCancel();
    }

    public AsyncTaskParallel(Handler handler) {
        this(handler, false);
    }

    public AsyncTaskParallel() {
        this(new Handler(Looper.getMainLooper()));
    }

    public void put(String key, AsyncTask<?, ? extends F> task) {
        if (this.mStarted) {
            throw new IllegalStateException("Async task parallel already started.");
        }
        synchronized (this) {
            if (this.mTasks.put(key, task) != null) {
                throw new IllegalStateException("Task with the key already putted.");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean start() {
        synchronized (this) {
            if (this.mStarted) {
                return false;
            }
            if (this.mTasks.isEmpty()) {
                throw new IllegalStateException("No task putted.");
            }
            this.mStarted = true;
            for (final Map.Entry<String, AsyncTask<?, ? extends F>> entry : this.mTasks.entrySet()) {
                entry.getValue().promise().done(new DoneCallback<Object>() { // from class: com.ubtrobot.async.AsyncTaskParallel.3
                    @Override // com.ubtrobot.async.DoneCallback
                    public void onDone(Object done) {
                        AsyncTaskParallel.this.processTaskResult((String) entry.getKey(), done, null, true);
                    }
                }).fail(new FailCallback<F>() { // from class: com.ubtrobot.async.AsyncTaskParallel.2
                    @Override // com.ubtrobot.async.FailCallback
                    public void onFail(F fail) {
                        AsyncTaskParallel.this.processTaskResult((String) entry.getKey(), null, fail, false);
                    }
                });
                entry.getValue().start();
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processTaskResult(String key, Object done, F fail, boolean doneAvailable) {
        synchronized (this) {
            if (this.mPending) {
                DoneOrFail<Object, F> doneOrFail = new DoneOrFail<>();
                if (doneAvailable) {
                    ((DoneOrFail) doneOrFail).done = done;
                } else {
                    ((DoneOrFail) doneOrFail).fail = fail;
                }
                this.mUnmodifiableDoneOrFails = null;
                this.mDoneOrFails.put(key, doneOrFail);
                this.mDeferred.report(new AbstractMap.SimpleEntry(key, doneOrFail));
                if (this.mAbortWhenTaskFail && !doneAvailable) {
                    this.mPending = false;
                    for (AsyncTask<?, ? extends F> task : this.mTasks.values()) {
                        task.cancel();
                    }
                    this.mDeferred.reject(fail);
                    return;
                }
                if (this.mDoneOrFails.size() >= this.mTasks.size()) {
                    this.mPending = false;
                    this.mDeferred.resolve(null);
                }
            }
        }
    }

    public boolean isStarted() {
        return this.mStarted;
    }

    public int getTaskCount() {
        int size;
        synchronized (this) {
            size = this.mTasks.size();
        }
        return size;
    }

    public Map<String, DoneOrFail<Object, F>> getDoneOrFailMap() {
        synchronized (this) {
            Map<String, DoneOrFail<Object, F>> map = this.mUnmodifiableDoneOrFails;
            if (map != null) {
                return map;
            }
            Map<String, DoneOrFail<Object, F>> mapUnmodifiableMap = Collections.unmodifiableMap(this.mDoneOrFails);
            this.mUnmodifiableDoneOrFails = mapUnmodifiableMap;
            return mapUnmodifiableMap;
        }
    }

    public boolean cancel() {
        synchronized (this) {
            if (this.mPending && this.mStarted) {
                this.mPending = false;
                this.mCanceled = true;
                for (AsyncTask<?, ? extends F> task : this.mTasks.values()) {
                    task.cancel();
                }
                return true;
            }
            return false;
        }
    }

    public boolean isCanceled() {
        return this.mCanceled;
    }

    public ProgressivePromise<Void, F, Map.Entry<String, DoneOrFail<Object, F>>> promise() {
        return this.mDeferred.promise();
    }

    public static class DoneOrFail<D, F> {
        private D done;
        private F fail;

        private DoneOrFail() {
        }

        public boolean isDone() {
            return this.done != null;
        }

        public D getDone() {
            return this.done;
        }

        public boolean isFail() {
            return this.fail != null;
        }

        public F getFail() {
            return this.fail;
        }

        public String toString() {
            return "DoneOrFail{done=" + this.done + ", fail=" + this.fail + '}';
        }
    }
}
