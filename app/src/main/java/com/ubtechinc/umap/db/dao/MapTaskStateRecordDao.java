package com.ubtechinc.umap.db.dao;

import com.ubtechinc.umap.db.entry.MapTaskStateRecord;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface MapTaskStateRecordDao {
    void clearRecords();

    void deleteByIdAndTask(String mapId, int task);

    void deleteRecord(MapTaskStateRecord record);

    void deleteRecords(List<MapTaskStateRecord> record);

    List<MapTaskStateRecord> getRecordById(String mapId);

    List<MapTaskStateRecord> getRecordByIdAndTask(String mapId, int task);

    List<MapTaskStateRecord> getRecords();

    long insertRecord(MapTaskStateRecord record);

    List<Long> insertRecords(List<MapTaskStateRecord> record);

    void updateByIdAndTask(String mapId, int task, int taskState, int step, int stepState, int failCode);

    void updateRecord(MapTaskStateRecord record);

    void updateRecords(List<MapTaskStateRecord> record);
}
