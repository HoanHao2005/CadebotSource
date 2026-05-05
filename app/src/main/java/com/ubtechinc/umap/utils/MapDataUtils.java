package com.ubtechinc.umap.utils;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.google.gson.Gson;
import com.ubtechinc.umap.data.Element;
import com.ubtechinc.umap.data.ElementContent;
import com.ubtechinc.umap.data.Group;
import com.ubtechinc.umap.data.Line;
import com.ubtechinc.umap.data.MapElementType;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.Path;
import com.ubtechinc.umap.data.Point;
import com.ubtechinc.umap.data.PointContentItem;
import com.ubtechinc.umap.data.RoadNetowrk;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.data.Zone;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MapDataUtils {
    public static void buildMapDataMap(MapFileData mapData) {
        if (mapData == null) {
            return;
        }
        List<Point> points = mapData.getPointList();
        if (points != null) {
            Map<String, Point> pointsMap = new ArrayMap<>(points.size());
            for (Point item : points) {
                if (item != null) {
                    pointsMap.put(item.getExternalId(), item);
                }
            }
            mapData.setPointMap(pointsMap);
        }
        List<Group> groups = mapData.getGroupList();
        if (groups != null) {
            Map<String, Group> groupMap = new ArrayMap<>(groups.size());
            for (Group item2 : groups) {
                if (item2 != null) {
                    groupMap.put(item2.getExternalId(), item2);
                }
            }
            mapData.setGroupMap(groupMap);
        }
        List<Line> lines = mapData.getLineList();
        if (lines != null) {
            Map<String, Line> lineMap = new ArrayMap<>(lines.size());
            for (Line item3 : lines) {
                if (item3 != null) {
                    lineMap.put(item3.getExternalId(), item3);
                }
            }
            mapData.setLineMap(lineMap);
        }
    }

    public static Map<String, Path> buildPathMap(List<Path> paths) {
        Map<String, Path> pathMap = null;
        if (paths != null) {
            pathMap = new ArrayMap<>(paths.size());
            for (Path item : paths) {
                if (item != null) {
                    pathMap.put(item.getExternalId(), item);
                }
            }
        }
        return pathMap;
    }

    public static Map<String, Zone> buildZoneMap(List<Zone> zones) {
        Map<String, Zone> zoneMap = null;
        if (zones != null) {
            zoneMap = new ArrayMap<>(zones.size());
            for (Zone item : zones) {
                if (item != null) {
                    zoneMap.put(item.getExternalId(), item);
                }
            }
        }
        return zoneMap;
    }

    public static List<Point> getPointByType(String type, List<Point> points) {
        List<ElementContent> contents;
        if (TextUtils.isEmpty(type) || points == null || points.isEmpty()) {
            return null;
        }
        List<Point> newPoints = new ArrayList<>();
        for (Point item : points) {
            if (item != null && (contents = item.getContentList()) != null) {
                for (ElementContent itemContent : contents) {
                    if (itemContent != null && type.equals(itemContent.getCode())) {
                        newPoints.add(item);
                    }
                }
            }
        }
        return newPoints;
    }

    public static List<Point> getPointByTypes(String[] types, List<Point> points) {
        List<ElementContent> contents;
        if (types == null || types.length < 1 || points == null || points.isEmpty()) {
            return null;
        }
        List<Point> newPoints = new ArrayList<>();
        for (Point item : points) {
            if (item != null && (contents = item.getContentList()) != null) {
                for (ElementContent itemContent : contents) {
                    if (itemContent != null) {
                        for (String type : types) {
                            if (!TextUtils.isEmpty(type) && type.equals(itemContent.getCode())) {
                                newPoints.add(item);
                            }
                        }
                    }
                }
            }
        }
        return newPoints;
    }

    public static List<Group> getGroupByPointType(String type, List<Point> points, List<Group> groups) {
        List<ElementContent> contents;
        List<Group> datas;
        if (TextUtils.isEmpty(type) || points == null || groups == null || points == null || points.isEmpty()) {
            return null;
        }
        List<Group> newDatas = new ArrayList<>();
        for (Point item : points) {
            if (item != null && (contents = item.getContentList()) != null) {
                for (ElementContent itemContent : contents) {
                    if (itemContent != null && type.equals(itemContent.getCode()) && (datas = getGroupByPointId(item.getExternalId(), groups)) != null && !datas.isEmpty()) {
                        newDatas.addAll(datas);
                    }
                }
            }
        }
        return newDatas;
    }

    public static List<Group> getGroupByPointId(String id, List<Group> groups) {
        List<Element> contents;
        if (TextUtils.isEmpty(id) || groups == null || groups.isEmpty()) {
            return null;
        }
        List<Group> newDatas = new ArrayList<>();
        for (Group item : groups) {
            if (item != null && (contents = item.getPointList()) != null) {
                for (Element itemContent : contents) {
                    if (itemContent != null && id.equals(itemContent.getExternalId())) {
                        newDatas.add(item);
                    }
                }
            }
        }
        return newDatas;
    }

    public static Point getPointById(String id, List<Point> points) {
        if (!TextUtils.isEmpty(id) && points != null && !points.isEmpty()) {
            for (Point item : points) {
                if (item != null && id.equals(item.getExternalId())) {
                    return item;
                }
            }
        }
        return null;
    }

    public static Path getPathById(String id, List<Path> points) {
        if (!TextUtils.isEmpty(id) && points != null && !points.isEmpty()) {
            for (Path item : points) {
                if (item != null && id.equals(item.getExternalId())) {
                    return item;
                }
            }
        }
        return null;
    }

    public static List<Path> getPathByType(String type, List<Path> paths) {
        List<ElementContent> contents;
        if (TextUtils.isEmpty(type) || paths == null || paths.isEmpty()) {
            return null;
        }
        List<Path> newPoints = new ArrayList<>();
        for (Path item : paths) {
            if (item != null && (contents = item.getContentList()) != null) {
                for (ElementContent itemContent : contents) {
                    if (itemContent != null && type.equals(itemContent.getCode())) {
                        newPoints.add(item);
                    }
                }
            }
        }
        return newPoints;
    }

    public static List<Path> buildFullRoutes(List<Path> routes, List<Point> points) {
        List<Element> routePoints;
        Point point;
        if (routes == null || routes.isEmpty() || points == null || points.isEmpty()) {
            return routes;
        }
        Map<String, Point> maps = new ArrayMap<>(points.size());
        for (Point point2 : points) {
            if (point2 != null) {
                String pointId = point2.getExternalId();
                if (!TextUtils.isEmpty(pointId)) {
                    maps.put(pointId, point2);
                }
            }
        }
        for (Path route : routes) {
            if (route != null) {
                List<Element> routePs = route.getPointList();
                if (routePs != null && !routePs.isEmpty()) {
                    routePoints = new ArrayList<>(routePs.size());
                    for (Element element : routePs) {
                        if (element != null && (point = maps.get(element.getExternalId())) != null) {
                            routePoints.add(point);
                        }
                    }
                } else {
                    routePoints = null;
                }
                route.setPointList(routePoints);
            }
        }
        return routes;
    }

    public static Path buildFullRoute(Path route, List<Point> points) {
        List<Element> routePoints;
        Point point;
        if (route == null || points == null || points.isEmpty()) {
            return route;
        }
        Map<String, Point> maps = new ArrayMap<>(points.size());
        for (Point point2 : points) {
            if (point2 != null) {
                maps.put(point2.getExternalId(), point2);
            }
        }
        List<Element> routePs = route.getPointList();
        if (routePs != null && !routePs.isEmpty()) {
            routePoints = new ArrayList<>(routePs.size());
            for (Element element : routePs) {
                if (element != null && (point = maps.get(element.getExternalId())) != null) {
                    routePoints.add(point);
                }
            }
        } else {
            routePoints = null;
        }
        route.setPointList(routePoints);
        return route;
    }

    public static Path buildFullPath(Path path, List<Point> points) {
        if (path == null || points == null || points.isEmpty()) {
            return path;
        }
        Map<String, Point> maps = new ArrayMap<>(points.size());
        for (Point point : points) {
            if (point != null) {
                maps.put(point.getExternalId(), point);
            }
        }
        return buildFullPath(path, maps);
    }

    public static Path buildFullPath(Path path, Map<String, Point> pointsMap) {
        List<Element> newPointList;
        Point point;
        if (path == null || pointsMap == null || pointsMap.isEmpty()) {
            return path;
        }
        List<Element> pointList = path.getPointList();
        if (pointList != null && !pointList.isEmpty()) {
            newPointList = new ArrayList<>(pointList.size());
            for (Element element : pointList) {
                if (element != null && (point = pointsMap.get(element.getExternalId())) != null) {
                    newPointList.add(point);
                }
            }
        } else {
            newPointList = null;
        }
        path.setPointList(newPointList);
        return path;
    }

    public static List<Path> buildFullPaths(List<Path> paths, List<Point> points) {
        if (paths == null || paths.isEmpty() || points == null || points.isEmpty()) {
            return paths;
        }
        Map<String, Point> maps = new ArrayMap<>(points.size());
        for (Point point : points) {
            if (point != null) {
                String pointId = point.getExternalId();
                if (!TextUtils.isEmpty(pointId)) {
                    maps.put(pointId, point);
                }
            }
        }
        return buildFullPaths(paths, maps);
    }

    public static List<Path> buildFullPaths(List<Path> paths, Map<String, Point> pointsMap) {
        List<Element> routePoints;
        Point point;
        if (paths == null || paths.isEmpty() || pointsMap == null || pointsMap.isEmpty()) {
            return paths;
        }
        for (Path path : paths) {
            if (path != null) {
                List<Element> pointList = path.getPointList();
                if (pointList != null && !pointList.isEmpty()) {
                    routePoints = new ArrayList(pointList.size());
                    for (Element element : pointList) {
                        if (element != null && (point = pointsMap.get(element.getExternalId())) != null) {
                            routePoints.add(point);
                        }
                    }
                } else {
                    routePoints = pointList;
                }
                path.setPointList(routePoints);
            }
        }
        return paths;
    }

    public static List<Zone> buildFullZones(List<Zone> zones, Map<String, Point> pointsMap) {
        List<Element> newElements;
        Point point;
        if (zones == null || zones.isEmpty() || pointsMap == null || pointsMap.isEmpty()) {
            return zones;
        }
        for (Zone zone : zones) {
            if (zone != null) {
                List<Element> pointList = zone.getPointList();
                if (pointList != null && !pointList.isEmpty()) {
                    newElements = new ArrayList(pointList.size());
                    for (Element element : pointList) {
                        if (element != null && (point = pointsMap.get(element.getExternalId())) != null) {
                            newElements.add(point);
                        }
                    }
                } else {
                    newElements = pointList;
                }
                zone.setPointList(newElements);
            }
        }
        return zones;
    }

    public static List<Line> getLinesByType(String type, List<Line> lines, Map<String, Point> pointsMap) {
        List<ElementContent> contentList;
        if (TextUtils.isEmpty(type) || lines == null || lines.isEmpty() || pointsMap == null || pointsMap.isEmpty()) {
            return null;
        }
        List<Line> newLines = new ArrayList<>();
        for (Line line : lines) {
            if (line != null && (contentList = line.getContentList()) != null && !contentList.isEmpty()) {
                for (ElementContent itemContent : contentList) {
                    if (itemContent != null && type.equals(itemContent.getCode())) {
                        newLines.add(line);
                    }
                }
            }
        }
        return newLines;
    }

    public static RoadNetowrk getRoadNetworks(List<Line> lines, Map<String, Point> pointsMap) {
        List<ElementContent> contentList;
        if (lines == null || lines.isEmpty() || pointsMap == null || pointsMap.isEmpty()) {
            return null;
        }
        RoadNetowrk roadNetowrk = new RoadNetowrk();
        List<Line> newLines = new ArrayList<>();
        List<Point> points = new ArrayList<>();
        for (Line line : lines) {
            if (line != null && (contentList = line.getContentList()) != null && !contentList.isEmpty()) {
                for (ElementContent itemContent : contentList) {
                    if (itemContent != null && MapElementType.LINE_ROAD_NETWORK.equals(itemContent.getCode())) {
                        String startId = line.getExternalStartPointId();
                        String endId = line.getExternalEndPointId();
                        if (!TextUtils.isEmpty(startId) && !TextUtils.isEmpty(endId)) {
                            Point startPoint = pointsMap.get(startId);
                            Point endPoint = pointsMap.get(endId);
                            if (startPoint != null && endPoint != null) {
                                points.add(startPoint);
                                points.add(endPoint);
                                newLines.add(line);
                            }
                        }
                    }
                }
            }
        }
        roadNetowrk.setLines(lines);
        roadNetowrk.setPoints(points);
        return roadNetowrk;
    }

    public static List<Line> buildFullRoadNetworks(String type, List<Line> lines, Map<String, Point> pointsMap) {
        List<ElementContent> contentList;
        if (TextUtils.isEmpty(type) || lines == null || lines.isEmpty() || pointsMap == null || pointsMap.isEmpty()) {
            return null;
        }
        List<Line> newLines = new ArrayList<>();
        for (Line line : lines) {
            if (line != null && (contentList = line.getContentList()) != null && !contentList.isEmpty()) {
                for (ElementContent itemContent : contentList) {
                    if (itemContent != null && type.equals(itemContent.getCode())) {
                        newLines.add(line);
                    }
                }
            }
        }
        return newLines;
    }

    public static PointContentItem.OriginCoordinate getPointOriginCoordinate(Point point, String code, Gson gson) {
        PointContentItem.OriginCoordinate originCoordinate = null;
        if (point == null) {
            return null;
        }
        if (gson == null) {
            gson = new Gson();
        }
        List<ElementContent> contentList = point.getContentList();
        if (contentList != null) {
            for (ElementContent itemContent : contentList) {
                if (itemContent != null) {
                    String content = itemContent.getContent();
                    String itemCode = itemContent.getCode();
                    if (TextUtils.isEmpty(code) || TextUtils.equals(code, itemCode)) {
                        if (TextUtils.isEmpty(content)) {
                            continue;
                        } else {
                            try {
                                PointContentItem pointContentItem = (PointContentItem) gson.fromJson(content, PointContentItem.class);
                                PointContentItem.OriginCoordinate originCoordinate2 = pointContentItem.getOriginCoordinate();
                                return originCoordinate2;
                            } catch (Throwable e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
        return originCoordinate;
    }

    public static List<Group> getFullGroups(List<Group> groups, Map<String, Point> pointMap) {
        List<Element> pointList;
        Point point;
        if (groups == null || groups.isEmpty() || pointMap == null || pointMap.isEmpty()) {
            return groups;
        }
        for (Group item : groups) {
            if (item != null && (pointList = item.getPointList()) != null && !pointList.isEmpty()) {
                int l = pointList.size();
                List<Element> newPointList = new ArrayList<>(l);
                for (int i = 0; i < l; i++) {
                    Element element = pointList.get(i);
                    if (element != null) {
                        String pointId = element.getExternalId();
                        if (!TextUtils.isEmpty(pointId) && (point = pointMap.get(pointId)) != null) {
                            newPointList.add(point);
                        }
                    }
                }
                item.setPointList(newPointList);
            }
        }
        return groups;
    }

    public static String[] uMapPointsToUserMakers(List<UMapData.Point> points) {
        int size = points == null ? 0 : points.size();
        if (size < 1) {
            return null;
        }
        String[] userMakers = new String[size];
        for (int i = 0; i < size; i++) {
            UMapData.Point item = points.get(i);
            userMakers[i] = item == null ? null : item.getId();
        }
        return userMakers;
    }

    public static String[] pointsToUserMakers(List<Point> points) {
        int size = points == null ? 0 : points.size();
        if (size < 1) {
            return null;
        }
        String[] userMakers = new String[size];
        for (int i = 0; i < size; i++) {
            Point item = points.get(i);
            userMakers[i] = item == null ? null : item.getExternalId();
        }
        return userMakers;
    }
}
