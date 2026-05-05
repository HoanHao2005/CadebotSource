package com.ubtechinc.cadebot_demo.map.data;

/* JADX INFO: loaded from: classes10.dex */
public class MapDemoItem {
    private int id;
    private String itemName;
    private Class pageClass;

    public MapDemoItem() {
    }

    public MapDemoItem(int id, String itemName, Class pageClass) {
        this.id = id;
        this.itemName = itemName;
        this.pageClass = pageClass;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getItemName() {
        return this.itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Class getPageClass() {
        return this.pageClass;
    }

    public void setPageClass(Class pageClass) {
        this.pageClass = pageClass;
    }
}
