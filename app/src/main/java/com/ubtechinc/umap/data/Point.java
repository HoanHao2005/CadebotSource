package com.ubtechinc.umap.data;

import android.text.TextUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Point extends Element {
    private Attitude attitude;
    private List<ElementContent> contentList;
    private String externalGroupId;
    private String groupId;
    private String name;
    private Position position;
    private String tempGroupId;

    public String getGroupId() {
        return this.groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public String getExternalGroupId() {
        return this.externalGroupId;
    }

    public void setExternalGroupId(String externalGroupId) {
        this.externalGroupId = externalGroupId;
    }

    public String getTempGroupId() {
        return this.tempGroupId;
    }

    public void setTempGroupId(String tempGroupId) {
        this.tempGroupId = tempGroupId;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Position getPosition() {
        return this.position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public List<ElementContent> getContentList() {
        return this.contentList;
    }

    public void setContentList(List<ElementContent> contentList) {
        this.contentList = contentList;
    }

    public Attitude getAttitude() {
        return this.attitude;
    }

    public void setAttitude(Attitude attitude) {
        this.attitude = attitude;
    }

    public String getDefaulType() {
        String type = null;
        List<ElementContent> list = this.contentList;
        if (list == null || list.isEmpty()) {
            return null;
        }
        int l = this.contentList.size();
        for (int i = 0; i < l; i++) {
            ElementContent elementContent = this.contentList.get(i);
            if (elementContent != null) {
                type = elementContent.getCode();
                if (!TextUtils.isEmpty(type)) {
                    break;
                }
            }
        }
        return type;
    }

    public ElementContent getElementByCode(String code) {
        List<ElementContent> list;
        if (TextUtils.isEmpty(code) || (list = this.contentList) == null || list.isEmpty()) {
            return null;
        }
        for (ElementContent elementContent : this.contentList) {
            if (elementContent != null && code.equals(elementContent.getCode())) {
                return elementContent;
            }
        }
        return null;
    }

    @Override // com.ubtechinc.umap.data.Element
    public void fixIds() {
        super.fixIds();
        if ("qrcode".equals(getDefaulType()) && !TextUtils.isEmpty(this.name) && (TextUtils.equals(this.externalId, this.id) || !TextUtils.equals(this.externalId, this.name))) {
            this.externalId = this.name;
        }
        if (TextUtils.isEmpty(this.externalGroupId)) {
            this.externalGroupId = this.groupId;
        }
    }

    @Override // com.ubtechinc.umap.data.Element
    public boolean externalIdNullExists() {
        if (super.externalIdNullExists()) {
            return true;
        }
        if (TextUtils.isEmpty(this.externalGroupId) && !TextUtils.isEmpty(this.groupId)) {
            LogUtils.d("externalIdNullExists Point{name: " + this.name + ", externalId: " + this.externalGroupId + ", groupId: " + this.groupId + "].externalGroupId is null");
            return true;
        }
        return false;
    }

    public static class Position {
        private double x;
        private double y;
        private double z;

        public double getX() {
            return this.x;
        }

        public void setX(double x) {
            this.x = x;
        }

        public double getY() {
            return this.y;
        }

        public void setY(double y) {
            this.y = y;
        }

        public double getZ() {
            return this.z;
        }

        public void setZ(double z) {
            this.z = z;
        }
    }

    public static class Attitude {
        private double pitch;
        private double roll;
        private double yaw;

        public double getPitch() {
            return this.pitch;
        }

        public void setPitch(double pitch) {
            this.pitch = pitch;
        }

        public double getRoll() {
            return this.roll;
        }

        public void setRoll(double roll) {
            this.roll = roll;
        }

        public double getYaw() {
            return this.yaw;
        }

        public void setYaw(double yaw) {
            this.yaw = yaw;
        }
    }
}
