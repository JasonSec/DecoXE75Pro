package com.tplink.tmp.transport.tls;

import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tmp.transport.TransportLayerException;
import java.util.Map;

public class TlsTransportLayerException extends TransportLayerException {
    public static final int ERR_TRANSPORT_TLS_AUTH_ATTEMPTS_LIMIT = -1613;
    public static final int ERR_TRANSPORT_TLS_AUTH_NOC_PARAMS_INVALID = -1603;
    public static final int ERR_TRANSPORT_TLS_AUTH_PARAMS_INVALID = -1604;
    public static final int ERR_TRANSPORT_TLS_AUTH_SPAKE2P_PARAMS_INVALID = -1602;
    public static final int ERR_TRANSPORT_TLS_COMMON_FAIL = -1600;
    public static final int ERR_TRANSPORT_TLS_DECRYPTION_FAILED = -1611;
    public static final int ERR_TRANSPORT_TLS_ENCRYPTION_FAILED = -1610;
    public static final int ERR_TRANSPORT_TLS_ENCRYPTION_TYPE_UNSUPPORTED = -1612;
    public static final int ERR_TRANSPORT_TLS_INTERNAL = -1623;
    public static final int ERR_TRANSPORT_TLS_INVALID_ARG = -1624;
    public static final int ERR_TRANSPORT_TLS_NOC_AUTH_CERT_ILLEGAL = -1621;
    public static final int ERR_TRANSPORT_TLS_NOC_AUTH_CERT_SN = -1622;
    public static final int ERR_TRANSPORT_TLS_NOC_AUTH_CREDENTIALS_ILLEGAL = -1619;
    public static final int ERR_TRANSPORT_TLS_NOC_AUTH_SIGNATURE_ILLEGAL = -1620;
    public static final int ERR_TRANSPORT_TLS_NOC_UNSUPPORTED = -1618;
    public static final int ERR_TRANSPORT_TLS_SERVER_ADDRESS_INVALID = -1601;
    public static final int ERR_TRANSPORT_TLS_SESSION_NOT_CONNECTED = -1609;
    public static final int ERR_TRANSPORT_TLS_SOCKET_CONNECT_ABORT = -1607;
    public static final int ERR_TRANSPORT_TLS_SOCKET_CONNECT_RESET = -1606;
    public static final int ERR_TRANSPORT_TLS_SOCKET_NOT_CONNECTED = -1605;
    public static final int ERR_TRANSPORT_TLS_SPAKE_AUTH_CREDENTIALS_ILLEGAL = -1617;
    public static final int ERR_TRANSPORT_TLS_SPAKE_CIPHER_SUITES_UNSUPPORTED = -1615;
    public static final int ERR_TRANSPORT_TLS_SPAKE_PASSCODE_TYPE_UNSUPPORTED = -1616;
    public static final int ERR_TRANSPORT_TLS_SPAKE_UNSUPPORTED = -1614;
    public static final int ERR_TRANSPORT_TLS_TLS_HANDSHAKE_FAILED = -1608;

    static {
        Map<Integer, String> map = TPGeneralNetworkException.ERR_CODE_SENSE;
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_COMMON_FAIL), "ERR_TRANSPORT_TLS_COMMON_FAIL");
        map.put(-1601, "ERR_TRANSPORT_TLS_SERVER_ADDRESS_INVALID");
        map.put(-1602, "ERR_TRANSPORT_TLS_AUTH_SPAKE2P_PARAMS_INVALID");
        map.put(-1603, "ERR_TRANSPORT_TLS_AUTH_NOC_PARAMS_INVALID");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_AUTH_PARAMS_INVALID), "ERR_TRANSPORT_TLS_AUTH_PARAMS_INVALID");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SOCKET_NOT_CONNECTED), "ERR_TRANSPORT_TLS_SOCKET_NOT_CONNECTED");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SOCKET_CONNECT_RESET), "ERR_TRANSPORT_TLS_SOCKET_CONNECT_RESET");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SOCKET_CONNECT_ABORT), "ERR_TRANSPORT_TLS_SOCKET_CONNECT_ABORT");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_TLS_HANDSHAKE_FAILED), "ERR_TRANSPORT_TLS_TLS_HANDSHAKE_FAILED");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SESSION_NOT_CONNECTED), "ERR_TRANSPORT_TLS_SESSION_NOT_CONNECTED");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_ENCRYPTION_FAILED), "ERR_TRANSPORT_TLS_ENCRYPTION_FAILED");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_DECRYPTION_FAILED), "ERR_TRANSPORT_TLS_DECRYPTION_FAILED");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_ENCRYPTION_TYPE_UNSUPPORTED), "ERR_TRANSPORT_TLS_ENCRYPTION_TYPE_UNSUPPORTED");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_AUTH_ATTEMPTS_LIMIT), "ERR_TRANSPORT_TLS_AUTH_ATTEMPTS_LIMIT");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SPAKE_UNSUPPORTED), "ERR_TRANSPORT_TLS_SPAKE_UNSUPPORTED");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SPAKE_CIPHER_SUITES_UNSUPPORTED), "ERR_TRANSPORT_TLS_SPAKE_CIPHER_SUITES_UNSUPPORTED");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SPAKE_PASSCODE_TYPE_UNSUPPORTED), "ERR_TRANSPORT_TLS_SPAKE_PASSCODE_TYPE_UNSUPPORTED");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_SPAKE_AUTH_CREDENTIALS_ILLEGAL), "ERR_TRANSPORT_TLS_SPAKE_AUTH_CREDENTIALS_ILLEGAL");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_NOC_UNSUPPORTED), "ERR_TRANSPORT_TLS_NOC_UNSUPPORTED");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_NOC_AUTH_CREDENTIALS_ILLEGAL), "ERR_TRANSPORT_TLS_NOC_AUTH_CREDENTIALS_ILLEGAL");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_NOC_AUTH_SIGNATURE_ILLEGAL), "ERR_TRANSPORT_TLS_NOC_AUTH_SIGNATURE_ILLEGAL");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_NOC_AUTH_CERT_ILLEGAL), "ERR_TRANSPORT_TLS_NOC_AUTH_CERT_ILLEGAL");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_NOC_AUTH_CERT_SN), "ERR_TRANSPORT_TLS_NOC_AUTH_CERT_SN");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_INTERNAL), "ERR_TRANSPORT_TLS_INTERNAL");
        map.put(Integer.valueOf(ERR_TRANSPORT_TLS_INVALID_ARG), "ERR_TRANSPORT_TLS_INVALID_ARG");
    }

    public TlsTransportLayerException(int i10) {
        super(i10);
    }

    public TlsTransportLayerException(int i10, String str) {
        super(i10, str);
    }

    public TlsTransportLayerException(int i10, String str, Throwable th2) {
        super(i10, str, th2);
    }

    public TlsTransportLayerException(int i10, Throwable th2) {
        super(i10, th2);
    }

    public boolean isConnectableRetryException() {
        switch (getErrCode()) {
            case ERR_TRANSPORT_TLS_INVALID_ARG /*-1624*/:
            case ERR_TRANSPORT_TLS_INTERNAL /*-1623*/:
            case ERR_TRANSPORT_TLS_NOC_AUTH_CERT_SN /*-1622*/:
            case ERR_TRANSPORT_TLS_NOC_AUTH_CERT_ILLEGAL /*-1621*/:
            case ERR_TRANSPORT_TLS_NOC_AUTH_SIGNATURE_ILLEGAL /*-1620*/:
            case ERR_TRANSPORT_TLS_NOC_AUTH_CREDENTIALS_ILLEGAL /*-1619*/:
            case ERR_TRANSPORT_TLS_NOC_UNSUPPORTED /*-1618*/:
            case ERR_TRANSPORT_TLS_SPAKE_AUTH_CREDENTIALS_ILLEGAL /*-1617*/:
            case ERR_TRANSPORT_TLS_SPAKE_PASSCODE_TYPE_UNSUPPORTED /*-1616*/:
            case ERR_TRANSPORT_TLS_SPAKE_CIPHER_SUITES_UNSUPPORTED /*-1615*/:
            case ERR_TRANSPORT_TLS_SPAKE_UNSUPPORTED /*-1614*/:
            case ERR_TRANSPORT_TLS_AUTH_ATTEMPTS_LIMIT /*-1613*/:
            case ERR_TRANSPORT_TLS_ENCRYPTION_TYPE_UNSUPPORTED /*-1612*/:
            case ERR_TRANSPORT_TLS_TLS_HANDSHAKE_FAILED /*-1608*/:
            case ERR_TRANSPORT_TLS_AUTH_PARAMS_INVALID /*-1604*/:
            case -1603:
            case -1602:
            case -1601:
            case ERR_TRANSPORT_TLS_COMMON_FAIL /*-1600*/:
                return false;
            case ERR_TRANSPORT_TLS_SESSION_NOT_CONNECTED /*-1609*/:
            case ERR_TRANSPORT_TLS_SOCKET_CONNECT_ABORT /*-1607*/:
            case ERR_TRANSPORT_TLS_SOCKET_CONNECT_RESET /*-1606*/:
            case ERR_TRANSPORT_TLS_SOCKET_NOT_CONNECTED /*-1605*/:
                return true;
            default:
                return super.isConnectableRetryException();
        }
    }

    public boolean isConnectionException() {
        switch (getErrCode()) {
            case ERR_TRANSPORT_TLS_INVALID_ARG /*-1624*/:
            case ERR_TRANSPORT_TLS_INTERNAL /*-1623*/:
            case ERR_TRANSPORT_TLS_NOC_AUTH_CERT_SN /*-1622*/:
            case ERR_TRANSPORT_TLS_NOC_AUTH_CERT_ILLEGAL /*-1621*/:
            case ERR_TRANSPORT_TLS_NOC_AUTH_SIGNATURE_ILLEGAL /*-1620*/:
            case ERR_TRANSPORT_TLS_NOC_AUTH_CREDENTIALS_ILLEGAL /*-1619*/:
            case ERR_TRANSPORT_TLS_NOC_UNSUPPORTED /*-1618*/:
            case ERR_TRANSPORT_TLS_SPAKE_AUTH_CREDENTIALS_ILLEGAL /*-1617*/:
            case ERR_TRANSPORT_TLS_SPAKE_PASSCODE_TYPE_UNSUPPORTED /*-1616*/:
            case ERR_TRANSPORT_TLS_SPAKE_CIPHER_SUITES_UNSUPPORTED /*-1615*/:
            case ERR_TRANSPORT_TLS_SPAKE_UNSUPPORTED /*-1614*/:
            case ERR_TRANSPORT_TLS_AUTH_ATTEMPTS_LIMIT /*-1613*/:
            case ERR_TRANSPORT_TLS_ENCRYPTION_TYPE_UNSUPPORTED /*-1612*/:
            case ERR_TRANSPORT_TLS_SESSION_NOT_CONNECTED /*-1609*/:
            case ERR_TRANSPORT_TLS_TLS_HANDSHAKE_FAILED /*-1608*/:
            case ERR_TRANSPORT_TLS_SOCKET_CONNECT_ABORT /*-1607*/:
            case ERR_TRANSPORT_TLS_SOCKET_CONNECT_RESET /*-1606*/:
            case ERR_TRANSPORT_TLS_SOCKET_NOT_CONNECTED /*-1605*/:
            case ERR_TRANSPORT_TLS_AUTH_PARAMS_INVALID /*-1604*/:
            case -1603:
            case -1602:
            case -1601:
            case ERR_TRANSPORT_TLS_COMMON_FAIL /*-1600*/:
                return true;
            default:
                return super.isConnectionException();
        }
    }

    public boolean isConnectionFatalException() {
        int errCode = getErrCode();
        if (errCode == -1608) {
            return true;
        }
        switch (errCode) {
            case ERR_TRANSPORT_TLS_NOC_AUTH_CERT_SN /*-1622*/:
            case ERR_TRANSPORT_TLS_NOC_AUTH_CERT_ILLEGAL /*-1621*/:
            case ERR_TRANSPORT_TLS_NOC_AUTH_SIGNATURE_ILLEGAL /*-1620*/:
            case ERR_TRANSPORT_TLS_NOC_AUTH_CREDENTIALS_ILLEGAL /*-1619*/:
            case ERR_TRANSPORT_TLS_NOC_UNSUPPORTED /*-1618*/:
            case ERR_TRANSPORT_TLS_SPAKE_AUTH_CREDENTIALS_ILLEGAL /*-1617*/:
            case ERR_TRANSPORT_TLS_SPAKE_PASSCODE_TYPE_UNSUPPORTED /*-1616*/:
            case ERR_TRANSPORT_TLS_SPAKE_CIPHER_SUITES_UNSUPPORTED /*-1615*/:
            case ERR_TRANSPORT_TLS_SPAKE_UNSUPPORTED /*-1614*/:
            case ERR_TRANSPORT_TLS_AUTH_ATTEMPTS_LIMIT /*-1613*/:
            case ERR_TRANSPORT_TLS_ENCRYPTION_TYPE_UNSUPPORTED /*-1612*/:
                return true;
            default:
                return super.isConnectionFatalException();
        }
    }
}
