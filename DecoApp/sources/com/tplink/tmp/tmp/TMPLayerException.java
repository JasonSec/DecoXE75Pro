package com.tplink.tmp.tmp;

import com.tplink.tmp.exception.TPGeneralNetworkException;
import java.util.Map;

public class TMPLayerException extends TPGeneralNetworkException {
    public static final int ERR_TMP_CONTROL_CODE = -2003;
    public static final int ERR_TMP_GENERAL_CONFIG_CHECKSUM = -2015;
    public static final int ERR_TMP_GENERAL_CONFIG_FAILED = -2011;
    public static final int ERR_TMP_GENERAL_CONFIG_PAYLOAD_LEN = -2013;
    public static final int ERR_TMP_GENERAL_CONFIG_SN = -2014;
    public static final int ERR_TMP_GENERAL_CONFIG_VERSION = -2012;
    public static final int ERR_TMP_INVALID_CHECKSUM = -2004;
    public static final int ERR_TMP_MAIN_VERSION = -2001;
    public static final int ERR_TMP_SECOND_VERSION = -2002;
    public static final int ERR_TMP_STATUS_UNKNOWN = -2000;
    public static final int ERR_TMP_VER_ASSOC_FAIL = -2021;
    public static final int ERR_TMP_VER_ASSOC_REFUSE = -2020;

    static {
        Map<Integer, String> map = TPGeneralNetworkException.ERR_CODE_SENSE;
        map.put(-2000, "ERR_UNKNOWN_TRANSPORT");
        map.put(-2001, "ERR_INVALID_TMP_MAIN_VERSION");
        map.put(-2002, "ERR_INVALID_TMP_SECOND_VERSION");
        map.put(-2003, "ERR_INVALID_TMP_CONTROL_CODE");
        map.put(-2004, "ERR_INVALID_TMP_INVALID_CHECKSUM");
        map.put(Integer.valueOf(ERR_TMP_GENERAL_CONFIG_FAILED), "ERR_TMP_GENERAL_CONFIG_FAILED");
        map.put(Integer.valueOf(ERR_TMP_GENERAL_CONFIG_VERSION), "ERR_TMP_GENERAL_CONFIG_VERSION");
        map.put(Integer.valueOf(ERR_TMP_GENERAL_CONFIG_PAYLOAD_LEN), "ERR_TMP_GENERAL_CONFIG_PAYLOAD_LEN");
        map.put(Integer.valueOf(ERR_TMP_GENERAL_CONFIG_SN), "ERR_TMP_GENERAL_CONFIG_SN");
        map.put(Integer.valueOf(ERR_TMP_GENERAL_CONFIG_CHECKSUM), "ERR_TMP_GENERAL_CONFIG_CHECKSUM");
        map.put(Integer.valueOf(ERR_TMP_VER_ASSOC_REFUSE), "ERR_TMP_VER_ASSOC_REFUSE");
        map.put(Integer.valueOf(ERR_TMP_VER_ASSOC_FAIL), "ERR_TMP_VER_ASSOC_FAIL");
    }

    public TMPLayerException(int i10) {
        super(i10);
    }

    public TMPLayerException(int i10, String str) {
        super(i10, str);
    }

    public TMPLayerException(int i10, String str, Throwable th2) {
        super(i10, str, th2);
    }

    public TMPLayerException(int i10, Throwable th2) {
        super(i10, th2);
    }

    public boolean isConnectableRetryException() {
        int errCode = getErrCode();
        if (errCode == -2021 || errCode == -2020) {
            return false;
        }
        switch (errCode) {
            case ERR_TMP_GENERAL_CONFIG_CHECKSUM /*-2015*/:
            case ERR_TMP_GENERAL_CONFIG_SN /*-2014*/:
            case ERR_TMP_GENERAL_CONFIG_PAYLOAD_LEN /*-2013*/:
            case ERR_TMP_GENERAL_CONFIG_VERSION /*-2012*/:
                return false;
            default:
                switch (errCode) {
                    case -2004:
                    case -2003:
                    case -2002:
                    case -2001:
                    case -2000:
                        return false;
                    default:
                        return super.isConnectableRetryException();
                }
        }
    }

    public boolean isConnectionException() {
        int errCode = getErrCode();
        if (errCode == -2021 || errCode == -2020) {
            return true;
        }
        switch (errCode) {
            case -2003:
            case -2002:
            case -2001:
            case -2000:
                return true;
            default:
                return super.isConnectionException();
        }
    }
}
