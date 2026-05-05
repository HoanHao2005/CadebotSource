package com.ubtechinc.umap.data;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ProviderGroup extends Element {
    private String name;
    private List<Point> pointList;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Point> getPointList() {
        return this.pointList;
    }

    public void setPointList(List<Point> pointList) {
        this.pointList = pointList;
    }

    @Override // com.ubtechinc.umap.data.Element
    public void fixIds() {
        super.fixIds();
        List<Point> list = this.pointList;
        if (list != null) {
            for (Element item : list) {
                if (item != null) {
                    item.fixIds();
                }
            }
        }
    }

    public Group toGroup() {
        Group group = new Group();
        group.setName(this.name);
        group.setId(this.id);
        group.setExternalId(this.externalId);
        group.setTempId(this.tempId);
        if (this.pointList != null) {
            List<Element> points = new ArrayList<>(this.pointList.size());
            for (Point item : this.pointList) {
                if (item != null) {
                    points.add(item);
                }
            }
            group.setPointList(points);
        }
        return group;
    }

    public static List<Group> toGroups(List<ProviderGroup> providerGroups) {
        if (providerGroups == null || providerGroups.isEmpty()) {
            return null;
        }
        List<Group> groups = new ArrayList<>(providerGroups.size());
        for (ProviderGroup item : providerGroups) {
            if (item != null) {
                groups.add(item.toGroup());
            }
        }
        return groups;
    }
}
