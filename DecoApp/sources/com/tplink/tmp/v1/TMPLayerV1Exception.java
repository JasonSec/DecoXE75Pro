package com.tplink.tmp.v1;

import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tmp.tmp.TMPLayerException;
import java.util.Map;

public class TMPLayerV1Exception extends TMPLayerException {
    public static final int ERR_TMP_BYE_AUTH_CHANGED = -2208;
    public static final int ERR_TMP_BYE_CLIENT_LIMIT = -2203;
    public static final int ERR_TMP_BYE_COMPONENT_CHANGED = -2210;
    public static final int ERR_TMP_BYE_HEART_BEAT_TIME_OUT = -2202;
    public static final int ERR_TMP_BYE_KICK_OUT = -2209;
    public static final int ERR_TMP_BYE_NO_REASON = -2200;
    public static final int ERR_TMP_BYE_SYSTEM_REBOOT = -2204;
    public static final int ERR_TMP_BYE_SYSTEM_UPGRADE = -2206;
    public static final int ERR_TMP_BYE_UNKNOWN_REASON = -2201;
    public static final int ERR_TMP_BYE_USER_COUNT_EXCEED = -2207;
    public static final int ERR_TMP_BYE_WIRELESS_DOWN = -2205;

    static {
        Map<Integer, String> map = TPGeneralNetworkException.ERR_CODE_SENSE;
        map.put(-2200, "ERR_TMP_BYE_NO_REASON");
        map.put(-2201, "ERR_TMP_BYE_UNKNOWN_REASON");
        map.put(-2202, "ERR_TMP_BYE_HEART_BEAT_TIME_OUT");
        map.put(-2203, "ERR_TMP_BYE_CLIENT_LIMIT");
        map.put(-2204, "ERR_TMP_BYE_SYSTEM_REBOOT");
        map.put(-2205, "ERR_TMP_BYE_WIRELESS_DOWN");
        map.put(-2206, "ERR_TMP_BYE_SYSTEM_UPGRADE");
        map.put(-2207, "ERR_TMP_BYE_USER_COUNT_EXCEED");
        map.put(-2208, "ERR_TMP_BYE_AUTH_CHANGED");
        map.put(-2209, "ERR_TMP_BYE_KICK_OUT");
        map.put(-2210, "ERR_TMP_BYE_COMPONENT_CHANGED");
    }

    public TMPLayerV1Exception(int i10) {
        super(i10);
    }

    public TMPLayerV1Exception(int i10, String str) {
        super(i10, str);
    }

    public TMPLayerV1Exception(int i10, String str, Throwable th2) {
        super(i10, str, th2);
    }

    public TMPLayerV1Exception(int i10, Throwable th2) {
        super(i10, th2);
    }

    public boolean isConnectableRetryException() {
        switch (getErrCode()) {
            case -2210:
            case -2208:
            case -2202:
                return true;
            case -2209:
            case -2207:
            case -2206:
            case -2205:
            case -2204:
            case -2203:
            case -2201:
            case -2200:
                return false;
            default:
                return super.isConnectableRetryException();
        }
    }

    public boolean isConnectionException() {
        switch (getErrCode()) {
            case -2210:
            case -2209:
            case -2208:
            case -2207:
            case -2206:
            case -2205:
            case -2204:
            case -2203:
            case -2202:
            case -2201:
            case -2200:
                return true;
            default:
                return super.isConnectionException();
        }
    }

    public boolean isConnectionFatalException() {
        switch (getErrCode()) {
            case -2209:
            case -2207:
            case -2206:
            case -2205:
            case -2204:
            case -2203:
                return true;
            default:
                return super.isConnectionFatalException();
        }
    }
}
