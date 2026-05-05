package com.ubtechinc.umap.utils;

import android.content.Context;
import android.text.TextUtils;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.umap.R;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.response.BaseResponse;

/* JADX INFO: loaded from: classes.dex */
public class UMapCodeUtils {
    public static void convertCodeByTcp(BaseResponse response, CodeException exception) {
        if (response == null || exception == null) {
            return;
        }
        convertCodeByTcp(response, exception.getCode());
    }

    public static void convertCodeByTcp(BaseResponse response, int tcpCode) {
        if (response == null) {
            return;
        }
        if (!RobotControlManager.INSTANCE.get().isTcpConnected()) {
            response.setCode(UMapCode.ERR_TCP_NOT_CONNECT);
            response.setOriginCode(tcpCode);
            return;
        }
        switch (tcpCode) {
            case 4:
            case 5:
                response.setCode(UMapCode.ERR_TCP_NOT_CONNECT);
                break;
            case 6:
                response.setCode(UMapCode.ERR_TCP_TIMEOUT);
                break;
        }
        response.setOriginCode(tcpCode);
    }

    public static String getCodeMsg(Context context, int code, int originCode) {
        String msg = null;
        if (context == null) {
            return null;
        }
        int msgId = 0;
        if (code != 0 && code != 1) {
            msgId = code == 4 ? R.string.umap_err_timeout : code == 5 ? R.string.umap_err_canceled : code == 6 ? R.string.umap_err_operate_not_support : code == 300 ? R.string.umap_err_param : code == 460 ? R.string.umap_err_dispatch : code == 1000 ? R.string.umap_err_no_permission : code == 1001 ? R.string.umap_err_file_sys_un_mounted : code == 1002 ? R.string.umap_err_file_no_enough_space : code == 1003 ? R.string.umap_err_file_not_exists : code == 1004 ? R.string.umap_err_file_damaged : code == 1005 ? R.string.umap_err_file_parse : code == 1006 ? R.string.umap_err_file_zip : code == 1007 ? R.string.umap_err_file_bak : code == 2000 ? R.string.umap_err_ftp_not_connect : code == 2001 ? R.string.umap_err_ftp_connect_fail : code == 2002 ? R.string.umap_err_ftp_upload : code == 2003 ? R.string.umap_err_ftp_download : code == 2200 ? R.string.umap_err_tcp_not_connect : code == 2201 ? R.string.umap_err_tcp_timeout : code == 2202 ? R.string.umap_err_tcp : code == 3200 ? R.string.umap_err_write_u_map : code == 3500 ? R.string.umap_err_delete : code == 4000 ? R.string.umap_err_upgrade : code == 5000 ? R.string.umap_err_set_map : code == 6000 ? R.string.umap_err_switch_pallet : code == 3 ? R.string.umap_err_unknow : (code == 2501 || code == 2502) ? R.string.umap_err_file_bak : code == 2503 ? R.string.umap_err_file_zip : code == 2505 ? R.string.umap_err_upgrade : R.string.umap_err_unknow;
        }
        if (msgId == 0) {
            return null;
        }
        try {
            msg = context.getString(msgId);
        } catch (Throwable e) {
            e.printStackTrace();
        }
        if (TextUtils.isEmpty(msg)) {
            if (originCode != 0) {
                String msg2 = "Error" + originCode;
                return msg2;
            }
            return msg;
        }
        String msg3 = "Error" + code + ":" + msg;
        if (originCode != 0) {
            return msg3 + "(" + originCode + ")";
        }
        return msg3;
    }
}
