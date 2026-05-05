package com.ubtechinc.umap.task.write;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.FileUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.data.Element;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SwitchPalletMapTask extends BaseUMapTask<WriteRequest, BaseResponse<WriteRequest, Boolean>> {
    boolean asyncTaskSuccess;
    CodeException exception;
    private String mapBakPalletPath;
    private String mapPath;
    final String TAG = "SwitchPalletMapTask";
    Gson gson = new Gson();
    Object lock = new Object();

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 8;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public boolean cancel() {
        super.cancel();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0206, code lost:
    
        r33 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02ca, code lost:
    
        r34 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02cd, code lost:
    
        r34 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02d9, code lost:
    
        r34 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x032d, code lost:
    
        r36 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0330, code lost:
    
        r36 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01ae, code lost:
    
        r33 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01b2, code lost:
    
        r33 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01be, code lost:
    
        r33 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01ca, code lost:
    
        r33 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d6, code lost:
    
        r33 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01e2, code lost:
    
        r33 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01ee, code lost:
    
        r33 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01fa, code lost:
    
        r33 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0212 A[PHI: r33
      0x0212: PHI (r33v14 'readRequest' com.ubtechinc.umap.request.ReadRequest) = 
      (r33v5 'readRequest' com.ubtechinc.umap.request.ReadRequest)
      (r33v6 'readRequest' com.ubtechinc.umap.request.ReadRequest)
      (r33v7 'readRequest' com.ubtechinc.umap.request.ReadRequest)
      (r33v8 'readRequest' com.ubtechinc.umap.request.ReadRequest)
      (r33v9 'readRequest' com.ubtechinc.umap.request.ReadRequest)
      (r33v10 'readRequest' com.ubtechinc.umap.request.ReadRequest)
      (r33v11 'readRequest' com.ubtechinc.umap.request.ReadRequest)
      (r33v12 'readRequest' com.ubtechinc.umap.request.ReadRequest)
      (r33v15 'readRequest' com.ubtechinc.umap.request.ReadRequest)
     binds: [B:102:0x020e, B:99:0x0202, B:96:0x01f6, B:93:0x01ea, B:90:0x01de, B:87:0x01d2, B:84:0x01c6, B:81:0x01ba, B:79:0x01ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02e5 A[PHI: r34
      0x02e5: PHI (r34v7 'pathList' java.util.List<com.ubtechinc.umap.data.Path>) = 
      (r34v4 'pathList' java.util.List<com.ubtechinc.umap.data.Path>)
      (r34v5 'pathList' java.util.List<com.ubtechinc.umap.data.Path>)
      (r34v8 'pathList' java.util.List<com.ubtechinc.umap.data.Path>)
     binds: [B:150:0x02e1, B:147:0x02d5, B:145:0x02ca] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ubtechinc.umap.response.BaseResponse<com.ubtechinc.umap.request.WriteRequest, java.lang.Boolean> run() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1158
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.umap.task.write.SwitchPalletMapTask.run():com.ubtechinc.umap.response.BaseResponse");
    }

    private boolean restoreMapFolder() {
        if (TextUtils.isEmpty(this.mapPath) || TextUtils.isEmpty(this.mapBakPalletPath)) {
            return false;
        }
        FileUtils.deleteFile(this.mapPath);
        if (!FileUtils.copyFile(this.mapBakPalletPath, this.mapPath, false)) {
            LogUtils.d(UMapConst.TAG, " SwitchPalletMapTask run restoreMapFolder fail by copy");
            return false;
        }
        return true;
    }

    private List<Element> deleteElementsByDeletedPoints(List<Element> elements, Map<String, Boolean> deletedPointMap) {
        if (deletedPointMap == null || deletedPointMap.isEmpty()) {
            return elements;
        }
        Iterator<Element> it = elements.iterator();
        while (it.hasNext()) {
            Element item = it.next();
            if (item != null) {
                String pointId = item.getExternalId();
                if (deletedPointMap.containsKey(pointId)) {
                    it.remove();
                }
            }
        }
        return elements;
    }
}
