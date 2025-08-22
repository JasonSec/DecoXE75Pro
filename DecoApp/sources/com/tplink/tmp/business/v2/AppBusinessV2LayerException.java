package com.tplink.tmp.business.v2;

import com.tplink.tmp.business.AppBusinessLayerException;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import java.util.Map;

public class AppBusinessV2LayerException extends AppBusinessLayerException {
    public static final int ERR_APP_V2_BUSINESS_FAILED = -3222;
    public static final int ERR_APP_V2_BUSINESS_TYPE = -3212;
    public static final int ERR_APP_V2_BUSINESS_VERSION = -3213;
    public static final int ERR_APP_V2_CONFIG_INFO_LACKED = -3204;
    public static final int ERR_APP_V2_FLAGS = -3215;
    public static final int ERR_APP_V2_OPERATION = -3214;
    public static final int ERR_APP_V2_TOKEN_ALLOC = -3221;
    public static final int ERR_APP_V2_TOKEN_EXPIRED = -3220;
    public static final int ERR_APP_V2_TRANS_CRC32 = -3217;
    public static final int ERR_APP_V2_TRANS_ID = -3216;
    public static final int ERR_APP_V2_TRANS_START_BYTE = -3219;
    public static final int ERR_APP_V2_TRANS_TOTAL_BYTES = -3218;
    public static final int ERR_APP_V2_UNKNOWN = -3211;
    public static final int ERR_INVALID_TOTAL_PAYLOAD_LENGTH = -3203;
    public static final int ERR_TRANSACTION_ALL_PAYLOAD_CHECKSUM = -3200;
    public static final int ERR_TRANSACTION_DATA_PULL_ENQUEUE = -3202;
    public static final int ERR_TRANSACTION_DATA_PUSH_ENQUEUE = -3201;

    static {
        Map<Integer, String> map = TPGeneralNetworkException.ERR_CODE_SENSE;
        map.put(Integer.valueOf(ERR_TRANSACTION_ALL_PAYLOAD_CHECKSUM), "ERR_TRANSACTION_ALL_PAYLOAD_CHECKSUM");
        map.put(-3201, "ERR_TRANSACTION_DATA_PUSH_ENQUEUE");
        map.put(Integer.valueOf(ERR_TRANSACTION_DATA_PULL_ENQUEUE), "ERR_TRANSACTION_DATA_PULL_ENQUEUE");
        map.put(Integer.valueOf(ERR_INVALID_TOTAL_PAYLOAD_LENGTH), "ERR_INVALID_TOTAL_PAYLOAD_LENGTH");
        map.put(Integer.valueOf(ERR_APP_V2_CONFIG_INFO_LACKED), "ERR_APP_V2_CONFIG_INFO_LACKED");
        map.put(Integer.valueOf(ERR_APP_V2_UNKNOWN), "ERR_APP_V2_UNKNOWN");
        map.put(Integer.valueOf(ERR_APP_V2_BUSINESS_TYPE), "ERR_APP_V2_BUSINESS_TYPE");
        map.put(Integer.valueOf(ERR_APP_V2_BUSINESS_VERSION), "ERR_APP_V2_BUSINESS_VERSION");
        map.put(Integer.valueOf(ERR_APP_V2_OPERATION), "ERR_APP_V2_OPERATION");
        map.put(Integer.valueOf(ERR_APP_V2_FLAGS), "ERR_APP_V2_FLAGS");
        map.put(Integer.valueOf(ERR_APP_V2_TRANS_ID), "ERR_APP_V2_TRANS_ID");
        map.put(Integer.valueOf(ERR_APP_V2_TRANS_CRC32), "ERR_APP_V2_TRANS_CRC32");
        map.put(Integer.valueOf(ERR_APP_V2_TRANS_TOTAL_BYTES), "ERR_APP_V2_TRANS_TOTAL_BYTES");
        map.put(Integer.valueOf(ERR_APP_V2_TRANS_START_BYTE), "ERR_APP_V2_TRANS_START_BYTE");
        map.put(Integer.valueOf(ERR_APP_V2_TOKEN_EXPIRED), "ERR_APP_V2_TOKEN_EXPIRED");
        map.put(Integer.valueOf(ERR_APP_V2_TOKEN_ALLOC), "ERR_APP_V2_TOKEN_ALLOC");
        map.put(Integer.valueOf(ERR_APP_V2_BUSINESS_FAILED), "ERR_APP_V2_BUSINESS_FAILED");
    }

    public AppBusinessV2LayerException(int i10) {
        super(i10);
    }

    public AppBusinessV2LayerException(int i10, String str) {
        super(i10, str);
    }

    public AppBusinessV2LayerException(int i10, String str, Throwable th2) {
        super(i10, str, th2);
    }

    public AppBusinessV2LayerException(int i10, Throwable th2) {
        super(i10, th2);
    }

    public boolean isConnectableRetryException() {
        int errCode = getErrCode();
        switch (errCode) {
            case ERR_APP_V2_BUSINESS_FAILED /*-3222*/:
            case ERR_APP_V2_TRANS_START_BYTE /*-3219*/:
            case ERR_APP_V2_TRANS_TOTAL_BYTES /*-3218*/:
            case ERR_APP_V2_TRANS_CRC32 /*-3217*/:
            case ERR_APP_V2_TRANS_ID /*-3216*/:
            case ERR_APP_V2_FLAGS /*-3215*/:
            case ERR_APP_V2_OPERATION /*-3214*/:
            case ERR_APP_V2_BUSINESS_VERSION /*-3213*/:
            case ERR_APP_V2_BUSINESS_TYPE /*-3212*/:
                return false;
            case ERR_APP_V2_TOKEN_ALLOC /*-3221*/:
            case ERR_APP_V2_TOKEN_EXPIRED /*-3220*/:
                return true;
            default:
                switch (errCode) {
                    case ERR_APP_V2_CONFIG_INFO_LACKED /*-3204*/:
                    case ERR_INVALID_TOTAL_PAYLOAD_LENGTH /*-3203*/:
                    case ERR_TRANSACTION_DATA_PULL_ENQUEUE /*-3202*/:
                    case -3201:
                    case ERR_TRANSACTION_ALL_PAYLOAD_CHECKSUM /*-3200*/:
                        return false;
                    default:
                        return super.isConnectableRetryException();
                }
        }
    }
}
