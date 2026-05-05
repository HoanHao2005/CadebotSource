package com.ubtechinc.umap.task;

import android.text.TextUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.data.UMapConst;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class TaskDispathcer {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private ExecutorService executor;
    private Runnable idleCallback;
    final String TAG = "UMapTaskDispathcer";
    private int maxTaskCount = UMapConst.MAX_TASK_COUNT;
    private int maxRunningCount = 4;
    private int runningCount = 0;
    Deque<AsyncRunTask> waitingTasks = new ArrayDeque();
    Deque<AsyncRunTask> runningTasks = new ArrayDeque();

    public synchronized ExecutorService executorService() {
        if (this.executor == null) {
            this.executor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory("UMap Dispatcher", false));
        }
        return this.executor;
    }

    public synchronized int getRunningCount() {
        return this.runningTasks.size();
    }

    public synchronized int queuedCallsCount() {
        return this.waitingTasks.size();
    }

    public void enqueue(AsyncRunTask task) {
        if (task == null) {
            return;
        }
        task.getRealTask().setEnqueueTime(System.currentTimeMillis());
        synchronized (this) {
            this.waitingTasks.add(task);
        }
        promoteAndExecute();
    }

    private boolean promoteAndExecute() {
        boolean isRunning;
        if (Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        List<AsyncRunTask> execuableTasks = new ArrayList<>();
        synchronized (this) {
            Iterator<AsyncRunTask> i = this.waitingTasks.iterator();
            while (i.hasNext()) {
                AsyncRunTask iuMapTask = i.next();
                if (this.runningTasks.size() >= this.maxRunningCount) {
                    break;
                }
                if (!hasConflictTaskRuning(iuMapTask)) {
                    i.remove();
                    execuableTasks.add(iuMapTask);
                    this.runningTasks.add(iuMapTask);
                }
            }
            isRunning = getRunningCount() > 0;
        }
        int size = execuableTasks.size();
        for (int i2 = 0; i2 < size; i2++) {
            AsyncRunTask task = execuableTasks.get(i2);
            task.executeOn(executorService());
        }
        return isRunning;
    }

    public boolean hasConflictTaskRuning(AsyncRunTask task) {
        IRealRunTask iuMapTask;
        IRealRunTask runningIUmapTask;
        int taskType;
        if (task == null || (iuMapTask = task.getRealTask()) == null) {
            return false;
        }
        synchronized (this) {
            for (AsyncRunTask runningTask : this.runningTasks) {
                if (runningTask != null && (runningIUmapTask = runningTask.getRealTask()) != null && runningIUmapTask != iuMapTask && !runningIUmapTask.equals(iuMapTask)) {
                    if (TextUtils.equals(runningIUmapTask.getTaskId(), iuMapTask.getTaskId()) && (6 == (taskType = runningIUmapTask.getTaskType()) || 8 == taskType)) {
                        LogUtils.d("UMapTaskDispathcer hasConflictTaskRuning: upgrade task running");
                        return true;
                    }
                    if (TaskUtils.isMapTaskConflict(runningIUmapTask, iuMapTask)) {
                        LogUtils.d("UMapTaskDispathcer hasConflictTaskRuning: running-task-id: " + runningIUmapTask.getTaskId() + " conflict with request-running-task-id: " + iuMapTask.getTaskId());
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public void dequeue(AsyncRunTask task) {
        if (task == null) {
            return;
        }
        finished(task);
    }

    void finished(AsyncRunTask call) {
        finished(this.runningTasks, call);
    }

    private <T> void finished(Deque<T> tasks, T task) {
        Runnable idleCallback;
        synchronized (this) {
            tasks.remove(task);
            idleCallback = this.idleCallback;
        }
        boolean isRunning = promoteAndExecute();
        if (!isRunning && idleCallback != null) {
            idleCallback.run();
        }
    }

    public synchronized List<IRealRunTask> queuedCalls() {
        List<IRealRunTask> result;
        result = new ArrayList<>();
        for (AsyncRunTask task : this.waitingTasks) {
            result.add(task.getRealTask());
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized List<IRealRunTask> runningCalls() {
        List<IRealRunTask> result;
        result = new ArrayList<>();
        for (AsyncRunTask asyncCall : this.runningTasks) {
            result.add(asyncCall.getRealTask());
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized void cancelAll() {
        for (AsyncRunTask task : this.waitingTasks) {
            task.getRealTask().cancel();
        }
        for (AsyncRunTask call : this.runningTasks) {
            call.getRealTask().cancel();
        }
    }

    synchronized void executed(AsyncRunTask call) {
        this.runningTasks.add(call);
    }

    public static ThreadFactory threadFactory(final String name, final boolean daemon) {
        return new ThreadFactory() { // from class: com.ubtechinc.umap.task.TaskDispathcer.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread result = new Thread(runnable, name);
                result.setDaemon(daemon);
                return result;
            }
        };
    }
}
