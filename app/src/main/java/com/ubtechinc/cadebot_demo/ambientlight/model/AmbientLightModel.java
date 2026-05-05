package com.ubtechinc.cadebot_demo.ambientlight.model;

import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.ambientlight.data.AmbientLightData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class AmbientLightModel {
    private List<AmbientLightData> listData;

    public AmbientLightModel() {
        initData();
    }

    private void initData() {
        if (this.listData != null) {
            return;
        }
        this.listData = new ArrayList();
        AmbientLightData item = new AmbientLightData();
        item.text_res = R.string.steady_blue;
        item.type = 0;
        this.listData.add(item);
        AmbientLightData item2 = new AmbientLightData();
        item2.text_res = R.string.blue_breath;
        item2.type = 1;
        this.listData.add(item2);
        AmbientLightData item3 = new AmbientLightData();
        item3.text_res = R.string.blue_flash;
        item3.type = 2;
        this.listData.add(item3);
        AmbientLightData item4 = new AmbientLightData();
        item4.text_res = R.string.blue_horse_racing;
        item4.type = 3;
        this.listData.add(item4);
        AmbientLightData item5 = new AmbientLightData();
        item5.text_res = R.string.green_breath;
        item5.type = 4;
        this.listData.add(item5);
        AmbientLightData item6 = new AmbientLightData();
        item6.text_res = R.string.steady_green;
        item6.type = 5;
        this.listData.add(item6);
        AmbientLightData item7 = new AmbientLightData();
        item7.text_res = R.string.red_flash;
        item7.type = 6;
        this.listData.add(item7);
        AmbientLightData item8 = new AmbientLightData();
        item8.text_res = R.string.red_always_on;
        item8.type = 7;
        this.listData.add(item8);
        AmbientLightData item9 = new AmbientLightData();
        item9.text_res = R.string.red_breath;
        item9.type = 8;
        this.listData.add(item9);
        AmbientLightData item10 = new AmbientLightData();
        item10.text_res = R.string.yellow_breath;
        item10.type = 9;
        this.listData.add(item10);
        AmbientLightData item11 = new AmbientLightData();
        item11.text_res = R.string.Weak_blue_breath;
        item11.type = 10;
        this.listData.add(item11);
        AmbientLightData item12 = new AmbientLightData();
        item12.text_res = R.string.blue_horse_racing_lap;
        item12.type = 12;
        this.listData.add(item12);
        AmbientLightData item13 = new AmbientLightData();
        item13.text_res = R.string.turn_off_lighting_effects;
        item13.type = 11;
        this.listData.add(item13);
    }

    public List<AmbientLightData> getListData() {
        return this.listData;
    }
}
