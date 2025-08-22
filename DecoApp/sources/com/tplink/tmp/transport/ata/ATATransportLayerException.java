package com.tplink.tmp.transport.ata;

import com.tplink.cloud.define.CloudException;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tmp.transport.TransportLayerException;
import java.util.Map;

public class ATATransportLayerException extends TransportLayerException {
    public static final int ERR_ATA_DISCONNECTED_CONNECT = -1314;
    public static final int ERR_ATA_DISCONNECTED_HANDLING = -1311;
    public static final int ERR_ATA_DISCONNECTED_MANUALLY = -1316;
    public static final int ERR_ATA_DISCONNECTED_NETWORK = -1310;
    public static final int ERR_ATA_DISCONNECTED_RAW_DATA = -1312;
    public static final int ERR_ATA_DISCONNECTED_SN = -1313;
    public static final int ERR_ATA_DISCONNECTED_TOKEN_EXPIRED = -1315;
    public static final int ERR_ATA_TRY_TO_CONNECT = -1302;
    public static final int ERR_INVALID_TRANSPORT_PARAMS_DEVICE_ID_EMPTY = -1301;
    public static final int ERR_INVALID_TRANSPORT_PARAMS_HOST_EMPTY = -1300;

    static {
        Map<Integer, String> map = TPGeneralNetworkException.ERR_CODE_SENSE;
        map.put(Integer.valueOf(ERR_INVALID_TRANSPORT_PARAMS_HOST_EMPTY), "ERR_INVALID_TRANSPORT_PARAMS_HOST_EMPTY");
        map.put(-1301, "ERR_INVALID_TRANSPORT_PARAMS_DEVICE_ID_EMPTY");
        map.put(-1302, "ERR_ATA_TRY_TO_CONNECT");
        map.put(Integer.valueOf(ERR_ATA_DISCONNECTED_NETWORK), "ERR_ATA_DISCONNECTED_NETWORK");
        map.put(Integer.valueOf(ERR_ATA_DISCONNECTED_HANDLING), "ERR_ATA_DISCONNECTED_HANDLING");
        map.put(Integer.valueOf(ERR_ATA_DISCONNECTED_RAW_DATA), "ERR_ATA_DISCONNECTED_RAW_DATA");
        map.put(Integer.valueOf(ERR_ATA_DISCONNECTED_SN), "ERR_ATA_DISCONNECTED_SN");
        map.put(Integer.valueOf(ERR_ATA_DISCONNECTED_CONNECT), "ERR_ATA_DISCONNECTED_CONNECT");
        map.put(Integer.valueOf(ERR_ATA_DISCONNECTED_TOKEN_EXPIRED), "ERR_ATA_DISCONNECTED_TOKEN_EXPIRED");
        map.put(Integer.valueOf(ERR_ATA_DISCONNECTED_MANUALLY), "ERR_ATA_DISCONNECTED_MANUALLY");
    }

    public ATATransportLayerException(int i10) {
        super(i10);
    }

    public ATATransportLayerException(int i10, String str) {
        super(i10, str);
    }

    public ATATransportLayerException(int i10, String str, Throwable th2) {
        super(i10, str, th2);
    }

    public ATATransportLayerException(int i10, Throwable th2) {
        super(i10, th2);
    }

    public boolean isConnectableRetryException() {
        Throwable cause = getCause();
        if ((cause instanceof CloudException) && ((CloudException) cause).getErrCode() == -20571) {
            return false;
        }
        int errCode = getErrCode();
        switch (errCode) {
            case ERR_ATA_DISCONNECTED_MANUALLY /*-1316*/:
            case ERR_ATA_DISCONNECTED_TOKEN_EXPIRED /*-1315*/:
                break;
            case ERR_ATA_DISCONNECTED_CONNECT /*-1314*/:
            case ERR_ATA_DISCONNECTED_SN /*-1313*/:
            case ERR_ATA_DISCONNECTED_RAW_DATA /*-1312*/:
            case ERR_ATA_DISCONNECTED_HANDLING /*-1311*/:
            case ERR_ATA_DISCONNECTED_NETWORK /*-1310*/:
                return true;
            default:
                switch (errCode) {
                    case -1302:
                    case -1301:
                    case ERR_INVALID_TRANSPORT_PARAMS_HOST_EMPTY /*-1300*/:
                        break;
                    default:
                        return super.isConnectableRetryException();
                }
        }
        return false;
    }

    public boolean isConnectionException() {
        int errCode = getErrCode();
        switch (errCode) {
            case ERR_ATA_DISCONNECTED_MANUALLY /*-1316*/:
            case ERR_ATA_DISCONNECTED_TOKEN_EXPIRED /*-1315*/:
            case ERR_ATA_DISCONNECTED_CONNECT /*-1314*/:
            case ERR_ATA_DISCONNECTED_SN /*-1313*/:
            case ERR_ATA_DISCONNECTED_RAW_DATA /*-1312*/:
            case ERR_ATA_DISCONNECTED_NETWORK /*-1310*/:
                return true;
            case ERR_ATA_DISCONNECTED_HANDLING /*-1311*/:
                return false;
            default:
                switch (errCode) {
                    case -1302:
                    case -1301:
                    case ERR_INVALID_TRANSPORT_PARAMS_HOST_EMPTY /*-1300*/:
                        return true;
                    default:
                        return super.isConnectionException();
                }
        }
    }

    public boolean isConnectionFatalException() {
        Throwable cause = getCause();
        if (((cause instanceof CloudException) && ((CloudException) cause).getErrCode() == -20571) || getErrCode() == -1315 || getErrCode() == -1302) {
            return true;
        }
        return super.isConnectionFatalException();
    }
}
