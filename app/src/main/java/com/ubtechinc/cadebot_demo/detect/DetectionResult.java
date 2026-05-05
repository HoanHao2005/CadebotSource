package com.ubtechinc.cadebot_demo.detect;

/* JADX INFO: loaded from: classes14.dex */
public class DetectionResult {
    public int boxId;
    public boolean exist;

    public DetectionResult(int boxId, boolean exist) {
        this.boxId = boxId;
        this.exist = exist;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(" DetectionResult { ");
        sb.append(" boxId = ").append(this.boxId);
        sb.append(" exist = ").append(this.exist);
        sb.append(" } ");
        return sb.toString();
    }
}
