package com.ubtechinc.cadebot_demo.map.utils;

import com.ubtechinc.umap.data.Element;
import com.ubtechinc.umap.data.Group;
import com.ubtechinc.umap.data.Path;
import com.ubtechinc.umap.data.Point;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MapDataUtils {
    public static void pointToString(Point point, int index, StringBuilder sb) {
        if (point == null || sb == null) {
            return;
        }
        if (index > 0) {
            sb.append(",");
        }
        sb.append("{").append("\"pointId\": \"").append(point.getExternalId()).append("\",").append("\"groupId\": \"").append(point.getExternalGroupId()).append("\",").append("\"pointName\": \"").append(point.getName()).append("\",").append("\"pointType\": \"").append(pointTypeName(point.getDefaulType())).append("\"");
        Point.Position position = point.getPosition();
        if (position != null) {
            sb.append(",");
            sb.append("\"x\": ").append(position.getX()).append(",").append("\"y\": ").append(position.getY()).append(",").append("\"z\": ").append(position.getZ());
        }
        Point.Attitude attitude = point.getAttitude();
        if (attitude != null) {
            sb.append(",");
            sb.append("\"theta\": ").append(attitude.getYaw());
        }
        sb.append("}");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String pointTypeName(java.lang.String r3) {
        /*
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            r1 = 0
            int r2 = r3.hashCode()
            switch(r2) {
                case -1429847026: goto L49;
                case -1361632588: goto L3f;
                case -1331701063: goto L35;
                case -951532658: goto L2b;
                case -630464634: goto L21;
                case 1082880659: goto L17;
                case 1233099618: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L53
        Ld:
            java.lang.String r2 = "welcome"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto Lc
            r2 = 5
            goto L54
        L17:
            java.lang.String r2 = "recycle"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto Lc
            r2 = 4
            goto L54
        L21:
            java.lang.String r2 = "anchor_point"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto Lc
            r2 = 2
            goto L54
        L2b:
            java.lang.String r2 = "qrcode"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto Lc
            r2 = 6
            goto L54
        L35:
            java.lang.String r2 = "dining"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto Lc
            r2 = 3
            goto L54
        L3f:
            java.lang.String r2 = "charge"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto Lc
            r2 = 1
            goto L54
        L49:
            java.lang.String r2 = "destination"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto Lc
            r2 = 0
            goto L54
        L53:
            r2 = -1
        L54:
            switch(r2) {
                case 0: goto L70;
                case 1: goto L6c;
                case 2: goto L68;
                case 3: goto L64;
                case 4: goto L60;
                case 5: goto L5c;
                case 6: goto L58;
                default: goto L57;
            }
        L57:
            goto L74
        L58:
            r1 = 2131689678(0x7f0f00ce, float:1.9008378E38)
            goto L74
        L5c:
            r1 = 2131689739(0x7f0f010b, float:1.9008502E38)
            goto L74
        L60:
            r1 = 2131689679(0x7f0f00cf, float:1.900838E38)
            goto L74
        L64:
            r1 = 2131689541(0x7f0f0045, float:1.90081E38)
            goto L74
        L68:
            r1 = 2131689506(0x7f0f0022, float:1.900803E38)
            goto L74
        L6c:
            r1 = 2131689521(0x7f0f0031, float:1.900806E38)
            goto L74
        L70:
            r1 = 2131689539(0x7f0f0043, float:1.9008096E38)
        L74:
            if (r1 != 0) goto L77
            goto L7f
        L77:
            android.content.Context r0 = com.ubtechinc.cadebot_demo.util.AppUtils.getContext()
            java.lang.String r0 = r0.getString(r1)
        L7f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.cadebot_demo.map.utils.MapDataUtils.pointTypeName(java.lang.String):java.lang.String");
    }

    public static void roadToString(Path data, int index, StringBuilder sb) {
        if (data == null || sb == null) {
            return;
        }
        if (index > 0) {
            sb.append(",");
        }
        sb.append("{").append("\"roadId\": \"").append(data.getExternalId()).append("\",").append("\"roadName\": \"").append(data.getName()).append("\",");
        sb.append("\"pointList\": ").append("[");
        List<Element> pointList = data.getPointList();
        if (pointList != null && !pointList.isEmpty()) {
            int pointIndex = 0;
            for (Element item : pointList) {
                if (item != null && (item instanceof Point)) {
                    pointToString((Point) item, pointIndex, sb);
                    pointIndex++;
                }
            }
        }
        sb.append("]");
        sb.append("}");
    }

    public static void groupToString(Group data, int index, StringBuilder sb) {
        if (data == null || sb == null) {
            return;
        }
        if (index > 0) {
            sb.append(",");
        }
        sb.append("{").append("\"groupId\": \"").append(data.getExternalId()).append("\",").append("\"groupName\": \"").append(data.getName()).append("\",");
        sb.append("\"pointList\": ").append("[");
        List<Element> pointList = data.getPointList();
        if (pointList != null && !pointList.isEmpty()) {
            int pointIndex = 0;
            for (Element item : pointList) {
                if (item != null && (item instanceof Point)) {
                    pointToString((Point) item, pointIndex, sb);
                    pointIndex++;
                }
            }
        }
        sb.append("]");
        sb.append("}");
    }
}
