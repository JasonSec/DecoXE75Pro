package com.tplink.tmp.business;

import com.tplink.tmp.exception.TPGeneralNetworkException;
import java.util.Map;

public class AppBusinessLayerException extends TPGeneralNetworkException {
    public static final int ERR_INVALID_BUSINESS_CONFIG_INFO_LACKED = -3002;
    public static final int ERR_INVALID_BUSINESS_TYPE = -3000;
    public static final int ERR_INVALID_BUSINESS_VER = -3001;

    static {
        Map<Integer, String> map = TPGeneralNetworkException.ERR_CODE_SENSE;
        map.put(-3000, "ERR_INVALID_BUSINESS_TYPE");
        map.put(-3001, "ERR_INVALID_BUSINESS_VER");
        map.put(-3002, "ERR_INVALID_BUSINESS_CONFIG_INFO_LACKED");
    }

    public AppBusinessLayerException(int i10) {
        super(i10);
    }

    public AppBusinessLayerException(int i10, String str) {
        super(i10, str);
    }

    public AppBusinessLayerException(int i10, String str, Throwable th2) {
        super(i10, str, th2);
    }

    public AppBusinessLayerException(int i10, Throwable th2) {
        super(i10, th2);
    }

    public boolean isConnectionException() {
        int errCode = getErrCode();
        if (errCode == -3001 || errCode == -3000) {
            return true;
        }
        return super.isConnectionException();
    }
}
