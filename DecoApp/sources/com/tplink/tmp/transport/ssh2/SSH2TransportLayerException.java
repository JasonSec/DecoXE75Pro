package com.tplink.tmp.transport.ssh2;

import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tmp.transport.TransportLayerException;
import java.util.Map;

public class SSH2TransportLayerException extends TransportLayerException {
    public static final int ERR_SSH2_AUTH_FAIL = -1420;
    public static final int ERR_SSH2_EXEC_SCP_FAIL = -1422;
    public static final int ERR_SSH2_NIO_SOCKET_CLOSE_EXCEPTION = -1417;
    public static final int ERR_SSH2_NIO_SOCKET_CONNECT_FAIL = -1414;
    public static final int ERR_SSH2_NIO_SOCKET_DISCONNECTED = -1413;
    public static final int ERR_SSH2_NIO_SOCKET_NULL = -1415;
    public static final int ERR_SSH2_NIO_SOCKET_SESSION_CLOSED = -1419;
    public static final int ERR_SSH2_NIO_SOCKET_SESSION_NULL = -1416;
    public static final int ERR_SSH2_NIO_SOCKET_THROW_EXCEPTION = -1418;
    public static final int ERR_SSH2_SESSION_CONNECT_FAIL = -1410;
    public static final int ERR_SSH2_SESSION_DISCONNECT_EXCEPTION = -1412;
    public static final int ERR_SSH2_SESSION_PORT_FORWARDING_FAIL = -1411;
    public static final int ERR_SSH2_TIMEOUT = -1421;
    public static final int ERR_TRANSPORT_PARAMS_PASSWORD_EMPTY = -1402;
    public static final int ERR_TRANSPORT_PARAMS_SSH2_SERVER_IP_EMPTY = -1400;
    public static final int ERR_TRANSPORT_PARAMS_USERNAME_EMPTY = -1401;

    static {
        Map<Integer, String> map = TPGeneralNetworkException.ERR_CODE_SENSE;
        map.put(Integer.valueOf(ERR_TRANSPORT_PARAMS_SSH2_SERVER_IP_EMPTY), "ERR_INVALID_TRANSPORT_PARAMS_SSH2_SERVER_IP_EMPTY");
        map.put(-1401, "ERR_INVALID_TRANSPORT_PARAMS_USERNAME_EMPTY");
        map.put(-1402, "ERR_INVALID_TRANSPORT_PARAMS_PASSWORD_EMPTY");
        map.put(Integer.valueOf(ERR_SSH2_SESSION_CONNECT_FAIL), "ERR_SSH2_SESSION_CONNECT_FAIL");
        map.put(Integer.valueOf(ERR_SSH2_SESSION_PORT_FORWARDING_FAIL), "ERR_SSH2_SESSION_PORT_FORWARDING_FAIL");
        map.put(Integer.valueOf(ERR_SSH2_SESSION_DISCONNECT_EXCEPTION), "ERR_SSH2_SESSION_DISCONNECT_EXCEPTION");
        map.put(Integer.valueOf(ERR_SSH2_NIO_SOCKET_DISCONNECTED), "ERR_SSH2_NIO_SOCKET_DISCONNECTED");
        map.put(Integer.valueOf(ERR_SSH2_NIO_SOCKET_CONNECT_FAIL), "ERR_SSH2_NIO_SOCKET_CONNECT_FAIL");
        map.put(Integer.valueOf(ERR_SSH2_NIO_SOCKET_NULL), "ERR_SSH2_NIO_SOCKET_NULL");
        map.put(Integer.valueOf(ERR_SSH2_NIO_SOCKET_SESSION_NULL), "ERR_SSH2_NIO_SOCKET_SESSION_NULL");
        map.put(Integer.valueOf(ERR_SSH2_NIO_SOCKET_CLOSE_EXCEPTION), "ERR_SSH2_NIO_SOCKET_CLOSE_EXCEPTION");
        map.put(Integer.valueOf(ERR_SSH2_NIO_SOCKET_THROW_EXCEPTION), "ERR_SSH2_NIO_SOCKET_THROW_EXCEPTION");
        map.put(Integer.valueOf(ERR_SSH2_NIO_SOCKET_SESSION_CLOSED), "ERR_SSH2_NIO_SOCKET_SESSION_CLOSED");
        map.put(Integer.valueOf(ERR_SSH2_AUTH_FAIL), "ERR_SSH2_AUTH_FAIL");
        map.put(Integer.valueOf(ERR_SSH2_TIMEOUT), "ERR_SSH2_TIMEOUT");
        map.put(Integer.valueOf(ERR_SSH2_EXEC_SCP_FAIL), "ERR_SSH2_EXEC_SCP_FAIL");
    }

    public SSH2TransportLayerException(int i10) {
        super(i10);
    }

    public SSH2TransportLayerException(int i10, String str) {
        super(i10, str);
    }

    public SSH2TransportLayerException(int i10, String str, Throwable th2) {
        super(i10, str, th2);
    }

    public SSH2TransportLayerException(int i10, Throwable th2) {
        super(i10, th2);
    }

    public boolean isConnectableRetryException() {
        int errCode = getErrCode();
        switch (errCode) {
            case ERR_SSH2_EXEC_SCP_FAIL /*-1422*/:
            case ERR_SSH2_AUTH_FAIL /*-1420*/:
            case ERR_SSH2_NIO_SOCKET_CLOSE_EXCEPTION /*-1417*/:
            case ERR_SSH2_NIO_SOCKET_SESSION_NULL /*-1416*/:
            case ERR_SSH2_NIO_SOCKET_NULL /*-1415*/:
            case ERR_SSH2_NIO_SOCKET_DISCONNECTED /*-1413*/:
            case ERR_SSH2_SESSION_DISCONNECT_EXCEPTION /*-1412*/:
            case ERR_SSH2_SESSION_CONNECT_FAIL /*-1410*/:
                return false;
            case ERR_SSH2_TIMEOUT /*-1421*/:
            case ERR_SSH2_NIO_SOCKET_SESSION_CLOSED /*-1419*/:
            case ERR_SSH2_NIO_SOCKET_THROW_EXCEPTION /*-1418*/:
            case ERR_SSH2_NIO_SOCKET_CONNECT_FAIL /*-1414*/:
            case ERR_SSH2_SESSION_PORT_FORWARDING_FAIL /*-1411*/:
                return true;
            default:
                switch (errCode) {
                    case -1402:
                    case -1401:
                    case ERR_TRANSPORT_PARAMS_SSH2_SERVER_IP_EMPTY /*-1400*/:
                        return false;
                    default:
                        return super.isConnectableRetryException();
                }
        }
    }

    public boolean isConnectionException() {
        int errCode = getErrCode();
        switch (errCode) {
            case ERR_SSH2_EXEC_SCP_FAIL /*-1422*/:
                return false;
            case ERR_SSH2_TIMEOUT /*-1421*/:
            case ERR_SSH2_AUTH_FAIL /*-1420*/:
            case ERR_SSH2_NIO_SOCKET_SESSION_CLOSED /*-1419*/:
            case ERR_SSH2_NIO_SOCKET_THROW_EXCEPTION /*-1418*/:
            case ERR_SSH2_NIO_SOCKET_CLOSE_EXCEPTION /*-1417*/:
            case ERR_SSH2_NIO_SOCKET_SESSION_NULL /*-1416*/:
            case ERR_SSH2_NIO_SOCKET_NULL /*-1415*/:
            case ERR_SSH2_NIO_SOCKET_CONNECT_FAIL /*-1414*/:
            case ERR_SSH2_NIO_SOCKET_DISCONNECTED /*-1413*/:
            case ERR_SSH2_SESSION_DISCONNECT_EXCEPTION /*-1412*/:
            case ERR_SSH2_SESSION_PORT_FORWARDING_FAIL /*-1411*/:
            case ERR_SSH2_SESSION_CONNECT_FAIL /*-1410*/:
                return true;
            default:
                switch (errCode) {
                    case -1402:
                    case -1401:
                    case ERR_TRANSPORT_PARAMS_SSH2_SERVER_IP_EMPTY /*-1400*/:
                        return true;
                    default:
                        return super.isConnectionException();
                }
        }
    }

    public boolean isConnectionFatalException() {
        if (getErrCode() == -1420) {
            return true;
        }
        return super.isConnectionFatalException();
    }
}
