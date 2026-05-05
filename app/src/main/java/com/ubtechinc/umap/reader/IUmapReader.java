package com.ubtechinc.umap.reader;

import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapPoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapRoute;
import com.ubtechinc.coreservice.robotcontrol.message.map.QrcodePoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.Zone;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IUmapReader {
    MapInfo getMapInfo(String mapId);

    LogicMapPoint getPointById(String mapId, String pointId);

    List<LogicMapPoint> getPointByType(String mapId, String pointType);

    List<LogicMapPoint> getPoints(String mapId);

    List<QrcodePoint> getQrcodes(String mapId);

    MapRoute getRoute(String mapId, String routeId);

    List<MapRoute> getRoutes(String mapId);

    List<VirtualPathLine> getTracks(String mapId);

    List<VirtualWallLine> getVirtualWalls(String mapId);

    List<Zone> getZones(String mapId);
}
