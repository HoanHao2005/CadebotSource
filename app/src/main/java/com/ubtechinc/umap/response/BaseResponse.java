package com.ubtechinc.umap.response;

import com.ubtechinc.umap.request.BaseRequest;

/* JADX INFO: loaded from: classes.dex */
public class BaseResponse<R extends BaseRequest, T> {
    int code = 0;
    protected T data;
    protected boolean hadAutoUpgraded;
    protected String mapZipMd5;
    protected String message;
    protected int originCode;
    protected String originErrMsg;
    protected R originRequest;

    public boolean isSuccess() {
        return this.code == 0;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public R getOriginRequest() {
        return this.originRequest;
    }

    public void setOriginRequest(R originRequest) {
        this.originRequest = originRequest;
    }

    public T getData() {
        return this.data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void updateByResponse(BaseResponse baseResponse) {
        if (baseResponse == null) {
            return;
        }
        this.code = baseResponse.getCode();
        this.message = baseResponse.getMessage();
        this.data = (T) baseResponse.getData();
        this.mapZipMd5 = baseResponse.getMapZipMd5();
        this.originCode = baseResponse.originCode;
        this.originErrMsg = baseResponse.originErrMsg;
        this.hadAutoUpgraded = baseResponse.hadAutoUpgraded;
        this.originRequest = (R) baseResponse.getOriginRequest();
    }

    public int getOriginCode() {
        return this.originCode;
    }

    public void setOriginCode(int originCode) {
        this.originCode = originCode;
    }

    public String getOriginErrMsg() {
        return this.originErrMsg;
    }

    public void setOriginErrMsg(String originErrMsg) {
        this.originErrMsg = originErrMsg;
    }

    public boolean isHadAutoUpgraded() {
        return this.hadAutoUpgraded;
    }

    public void setHadAutoUpgraded(boolean hadAutoUpgraded) {
        this.hadAutoUpgraded = hadAutoUpgraded;
    }

    public String getMapZipMd5() {
        return this.mapZipMd5;
    }

    public void setMapZipMd5(String mapZipMd5) {
        this.mapZipMd5 = mapZipMd5;
    }
}
