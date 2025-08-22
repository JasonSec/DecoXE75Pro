package com.tplink.tmp.transport;

import com.tplink.tmp.exception.TPGeneralNetworkException;
import java.util.Map;

public class TransportLayerException extends TPGeneralNetworkException {
    public static final int ERR_TRANSPORT_DYNAMIC_SWITCHING = -1202;
    public static final int ERR_TRANSPORT_PARAMS_UNKNOWN_TRANSPORT_TYPE = -1200;
    public static final int ERR_TRANSPORT_PARAMS_UNSUPPORTED_TRANSPORT_TYPE = -1201;

    static {
        Map<Integer, String> map = TPGeneralNetworkException.ERR_CODE_SENSE;
        map.put(Integer.valueOf(ERR_TRANSPORT_PARAMS_UNKNOWN_TRANSPORT_TYPE), "ERR_TRANSPORT_PARAMS_UNKNOWN_TRANSPORT_TYPE");
        map.put(-1201, "ERR_TRANSPORT_PARAMS_UNKNOWN_TRANSPORT_TYPE");
        map.put(Integer.valueOf(ERR_TRANSPORT_DYNAMIC_SWITCHING), "ERR_TRANSPORT_DYNAMIC_SWITCHING");
    }

    public TransportLayerException(int i10) {
        super(i10);
    }

    public TransportLayerException(int i10, String str) {
        super(i10, str);
    }

    public TransportLayerException(int i10, String str, Throwable th2) {
        super(i10, str, th2);
    }

    public TransportLayerException(int i10, Throwable th2) {
        super(i10, th2);
    }

    public boolean isConnectableRetryException() {
        if (getErrCode() == -1202) {
            return true;
        }
        return super.isConnectableRetryException();
    }

    public boolean isConnectionException() {
        int errCode = getErrCode();
        if (errCode == -1202 || errCode == -1200) {
            return true;
        }
        return super.isConnectionException();
    }
}
