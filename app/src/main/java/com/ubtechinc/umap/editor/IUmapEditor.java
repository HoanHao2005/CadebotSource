package com.ubtechinc.umap.editor;

import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapPoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapRoute;
import com.ubtechinc.coreservice.robotcontrol.message.map.QrcodePoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.Zone;
import com.ubtechinc.umap.callback.IUMapCallback;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IUmapEditor<C extends IUMapCallback> {
    void apply(C callback);

    IUmapEditor writeMapInfo(MapInfo mapInfo);

    IUmapEditor writePoints(List<LogicMapPoint> points);

    IUmapEditor writeQrcodes(List<QrcodePoint> qrcodes);

    IUmapEditor writeRoutes(List<MapRoute> routes);

    IUmapEditor writeTracks(List<VirtualPathLine> tracks);

    IUmapEditor writeVirtualWalls(List<VirtualWallLine> virtualWalls);

    IUmapEditor writeZones(List<Zone> zones);
}
