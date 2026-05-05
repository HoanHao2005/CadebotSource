package com.ubtechinc.umap.data;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RoadNetowrk extends Element {
    private List<Line> lines;
    private List<Point> points;

    public List<Point> getPoints() {
        return this.points;
    }

    public void setPoints(List<Point> points) {
        this.points = points;
    }

    public List<Line> getLines() {
        return this.lines;
    }

    public void setLines(List<Line> lines) {
        this.lines = lines;
    }
}
