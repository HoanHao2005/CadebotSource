package com.ubtechinc.cadebot_demo.service;

import android.content.Context;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IBatteryService;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IEmergencyStopService;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IOdomService;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRadarService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis.DiagnosisService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.lamp.LampService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.nofity.BatteryService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.nofity.EmergencyService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.nofity.RadarService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.odom.OdomService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.UMapConst;

/* JADX INFO: loaded from: classes6.dex */
public class ServiceFactory {
    public static final String TAG = "ServiceFactory";

    public static ServiceFactory getInstance() {
        return HOLDER.INSTANCE;
    }

    static class HOLDER {
        private static ServiceFactory INSTANCE = new ServiceFactory();

        HOLDER() {
        }
    }

    private ServiceFactory() {
    }

    public void init(Context context) {
        RobotControlManager.INSTANCE.get().init(context);
        RobotControlManager.INSTANCE.get().startMapService();
        RobotControlManager.INSTANCE.get().startDiagnosisService();
        RobotControlManager.INSTANCE.get().startPropertyService();
        LampService.INSTANCE.get().init();
        OdomService.INSTANCE.get();
        BatteryService.INSTANCE.get().init();
        UMapManager.getInstance().init(context, UMapConst.FileProvider.HOST, false);
    }

    public IMapService getMapService() {
        return MapService.INSTANCE.get();
    }

    public IEmergencyStopService getEmergencyService() {
        return EmergencyService.INSTANCE.get();
    }

    public LampService getLampManager() {
        return LampService.INSTANCE.get();
    }

    public IRadarService getRadarManager() {
        return RadarService.INSTANCE.get();
    }

    public IDiagnosisService getDiagnosisService() {
        return DiagnosisService.INSTANCE.get();
    }

    public IBatteryService getBatteryService() {
        return BatteryService.INSTANCE.get();
    }

    public IOdomService getOdomService() {
        return OdomService.INSTANCE.get();
    }

    public IPropertyService getPropertyService() {
        return PropertyService.INSTANCE.get();
    }
}
