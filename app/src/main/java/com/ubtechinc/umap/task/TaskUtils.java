package com.ubtechinc.umap.task;

import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.task.upgrade.UpgradeMapFilesTask;

/* JADX INFO: loaded from: classes.dex */
public class TaskUtils {
    public static boolean isMapTaskConflict(IRealRunTask iuMapTaskRunning, IRealRunTask iuMapTask2) {
        if (iuMapTaskRunning == iuMapTask2 || iuMapTaskRunning == null || iuMapTask2 == null) {
            return false;
        }
        if ((iuMapTaskRunning instanceof UpgradeMapFilesTask) || (iuMapTask2 instanceof UpgradeMapFilesTask)) {
            return true;
        }
        String runningTaskId = iuMapTaskRunning.getTaskId();
        String taskId2 = iuMapTask2.getTaskId();
        if (runningTaskId == null || !runningTaskId.equals(taskId2)) {
            return false;
        }
        int runningTaskType = iuMapTaskRunning.getTaskType();
        if (isConflictTask(runningTaskType)) {
            LogUtils.d(UMapConst.TAG, "running task isConflictTask: taskType: " + runningTaskType + "; runningTaskId: " + runningTaskId);
            return true;
        }
        if (iuMapTaskRunning.isRunningConflictTask()) {
            LogUtils.d(UMapConst.TAG, "running task isConflictTask(isRunningConflictTask): taskType: " + runningTaskType + "; runningTaskId: " + runningTaskId);
            return true;
        }
        int taskType2 = iuMapTask2.getTaskType();
        if (runningTaskType == taskType2 && (1 != runningTaskType || taskType2 == 1)) {
            return false;
        }
        LogUtils.d(UMapConst.TAG, "running task isConflictTask): task_type not equal, taskType: " + runningTaskType + "; runningTaskId: " + runningTaskId + ";taskType2 : " + taskType2);
        return true;
    }

    public static boolean isConflictTask(int taskType) {
        switch (taskType) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }
}
