package com.ubtechinc.cadebot_demo.map.model;

import android.content.Context;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.map.data.MapDemoItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MapDemoListModel {
    private List<MapDemoItem> demoItemList;

    public void initItemList(Context context) {
        List<MapDemoItem> list = this.demoItemList;
        if (list == null) {
            this.demoItemList = new ArrayList();
        } else if (!list.isEmpty()) {
            return;
        }
        MapDemoItem item = new MapDemoItem(1, context.getString(R.string.get_map_list), null);
        this.demoItemList.add(item);
        MapDemoItem item2 = new MapDemoItem(2, context.getString(R.string.get_curr_use_map), null);
        this.demoItemList.add(item2);
        MapDemoItem item3 = new MapDemoItem(3, context.getString(R.string.set_curr_use_map), null);
        this.demoItemList.add(item3);
        MapDemoItem item4 = new MapDemoItem(4, context.getString(R.string.location), null);
        this.demoItemList.add(item4);
        MapDemoItem item5 = new MapDemoItem(5, context.getString(R.string.get_map_points), null);
        this.demoItemList.add(item5);
        MapDemoItem item6 = new MapDemoItem(6, context.getString(R.string.get_map_roads), null);
        this.demoItemList.add(item6);
        MapDemoItem item7 = new MapDemoItem(7, context.getString(R.string.get_map_info), null);
        this.demoItemList.add(item7);
        MapDemoItem item8 = new MapDemoItem(8, context.getString(R.string.get_group), null);
        this.demoItemList.add(item8);
    }

    public List<MapDemoItem> getDemoItemList() {
        return this.demoItemList;
    }

    public void setDemoItemList(List<MapDemoItem> demoItemList) {
        this.demoItemList = demoItemList;
    }
}
