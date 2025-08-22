package com.tplink.tmp.transport.tls.scp;

import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tmp.transport.tls.TlsTransportLayerException;
import java.util.Map;

public class ScpChannelLayerException extends TlsTransportLayerException {
    public static final int ERR_TRANSPORT_TLS_SCP_CONTROL_FIELD_INVALID = -1654;
    public static final int ERR_TRANSPORT_TLS_SCP_CONTROL_ID_NOT_EXIST = -1653;
    public static final int ERR_TRANSPORT_TLS_SCP_CONTROL_PARAMS = -1652;
    public static final int ERR_TRANSPORT_TLS_SCP_CONTROL_PARSE_FAILED = -1651;
    public static final int ERR_TRANSPORT_TLS_SCP_FILE_CHECKSUM_INVALID = -1660;
    public static final int ERR_TRANSPORT_TLS_SCP_FILE_DAMAGED = -1659;
    public static final int ERR_TRANSPORT_TLS_SCP_FILE_NOT_FOUND = -1656;
    public static final int ERR_TRANSPORT_TLS_SCP_FILE_OCCUPIED = -1657;
    public static final int ERR_TRANSPORT_TLS_SCP_FILE_SIZE_EXCEEDS = -1658;
    public static final int ERR_TRANSPORT_TLS_SCP_PERMISSION_LACKED = -1655;
    public static final int ERR_TRANSPORT_TLS_SCP_UNAVAILABLE = -1650;

    static {
        Map<Integer, String> map = TPGeneralNetworkException.ERR_CODE_SENSE;
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SCP_UNAVAILABLE), "ERR_TRANSPORT_TLS_SCP_UNAVAILABLE");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SCP_CONTROL_PARSE_FAILED), "ERR_TRANSPORT_TLS_SCP_CONTROL_PARSE_FAILED");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SCP_CONTROL_PARAMS), "ERR_TRANSPORT_TLS_SCP_CONTROL_PARAMS");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SCP_CONTROL_ID_NOT_EXIST), "ERR_TRANSPORT_TLS_SCP_CONTROL_ID_NOT_EXIST");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SCP_CONTROL_FIELD_INVALID), "ERR_TRANSPORT_TLS_SCP_CONTROL_FIELD_INVALID");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SCP_PERMISSION_LACKED), "ERR_TRANSPORT_TLS_SCP_PERMISSION_LACKED");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SCP_FILE_NOT_FOUND), "ERR_TRANSPORT_TLS_SCP_FILE_NOT_FOUND");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SCP_FILE_OCCUPIED), "ERR_TRANSPORT_TLS_SCP_FILE_OCCUPIED");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SCP_FILE_SIZE_EXCEEDS), "ERR_TRANSPORT_TLS_SCP_FILE_SIZE_EXCEEDS");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SCP_FILE_DAMAGED), "ERR_TRANSPORT_TLS_SCP_FILE_DAMAGED");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SCP_FILE_CHECKSUM_INVALID), "ERR_TRANSPORT_TLS_SCP_FILE_CHECKSUM_INVALID");
    }

    public ScpChannelLayerException(int i10) {
        super(i10);
    }

    public ScpChannelLayerException(int i10, String str) {
        super(i10, str);
    }

    public ScpChannelLayerException(int i10, String str, Throwable th2) {
        super(i10, str, th2);
    }

    public ScpChannelLayerException(int i10, Throwable th2) {
        super(i10, th2);
    }
}
