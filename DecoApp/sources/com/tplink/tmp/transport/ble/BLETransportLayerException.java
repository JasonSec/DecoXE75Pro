package com.tplink.tmp.transport.ble;

import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tmp.transport.TransportLayerException;
import java.util.Map;

public class BLETransportLayerException extends TransportLayerException {
    public static final int ERR_BLE_ADAPTER_NULL = -1501;
    public static final int ERR_BLE_ADDRESS_NULL = -1502;
    public static final int ERR_BLE_DEVICE_NULL = -1504;
    public static final int ERR_BLE_GATT_NULL = -1513;
    public static final int ERR_BLE_MTU_CHANGED_FAIL = -1510;
    public static final int ERR_BLE_NO_READABLE = -1505;
    public static final int ERR_BLE_NO_WRITABLE = -1506;
    public static final int ERR_BLE_RECONNECTION_FAIL = -1503;
    public static final int ERR_BLE_SERVICES_DISCOVER_FAIL = -1507;
    public static final int ERR_BLE_STATE_DISCONNECTED = -1511;
    public static final int ERR_BLE_STATE_FAIL_CONNECTED = -1509;
    public static final int ERR_BLE_STATE_FAIL_NO_CONNECTED = -1508;
    public static final int ERR_BLE_STATE_UNKNOWN = -1512;
    public static final int ERR_TRANSPORT_PARAMS_BLE_DEVICE_ADDRESS_EMPTY = -1500;

    static {
        Map<Integer, String> map = TPGeneralNetworkException.ERR_CODE_SENSE;
        map.put(Integer.valueOf(ERR_TRANSPORT_PARAMS_BLE_DEVICE_ADDRESS_EMPTY), "ERR_TRANSPORT_PARAMS_BLE_DEVICE_ADDRESS_EMPTY");
        map.put(-1501, "ERR_BLE_ADAPTER_NULL");
        map.put(Integer.valueOf(ERR_BLE_ADDRESS_NULL), "ERR_BLE_ADDRESS_NULL");
        map.put(Integer.valueOf(ERR_BLE_RECONNECTION_FAIL), "ERR_BLE_RECONNECTION_FAIL");
        map.put(Integer.valueOf(ERR_BLE_DEVICE_NULL), "ERR_BLE_DEVICE_NULL");
        map.put(Integer.valueOf(ERR_BLE_NO_READABLE), "ERR_BLE_NO_READABLE");
        map.put(Integer.valueOf(ERR_BLE_NO_WRITABLE), "ERR_BLE_NO_WRITABLE");
        map.put(Integer.valueOf(ERR_BLE_SERVICES_DISCOVER_FAIL), "ERR_BLE_SERVICES_DISCOVER_FAIL");
        map.put(Integer.valueOf(ERR_BLE_STATE_FAIL_NO_CONNECTED), "ERR_BLE_STATE_FAIL_NO_CONNECTED");
        map.put(Integer.valueOf(ERR_BLE_STATE_FAIL_CONNECTED), "ERR_BLE_STATE_FAIL_CONNECTED");
        map.put(Integer.valueOf(ERR_BLE_MTU_CHANGED_FAIL), "ERR_BLE_MTU_CHANGED_FAIL");
        map.put(Integer.valueOf(ERR_BLE_STATE_DISCONNECTED), "ERR_BLE_STATE_DISCONNECTED");
        map.put(Integer.valueOf(ERR_BLE_STATE_UNKNOWN), "ERR_BLE_STATE_UNKNOWN");
        map.put(Integer.valueOf(ERR_BLE_GATT_NULL), "ERR_BLE_GATT_NULL");
    }

    public BLETransportLayerException(int i10) {
        super(i10);
    }

    public BLETransportLayerException(int i10, String str) {
        super(i10, str);
    }

    public BLETransportLayerException(int i10, String str, Throwable th2) {
        super(i10, str, th2);
    }

    public BLETransportLayerException(int i10, Throwable th2) {
        super(i10, th2);
    }

    public boolean isConnectableRetryException() {
        switch (getErrCode()) {
            case ERR_BLE_GATT_NULL /*-1513*/:
            case ERR_BLE_STATE_UNKNOWN /*-1512*/:
            case ERR_BLE_STATE_DISCONNECTED /*-1511*/:
            case ERR_BLE_DEVICE_NULL /*-1504*/:
            case ERR_BLE_ADDRESS_NULL /*-1502*/:
            case -1501:
            case ERR_TRANSPORT_PARAMS_BLE_DEVICE_ADDRESS_EMPTY /*-1500*/:
                return false;
            case ERR_BLE_MTU_CHANGED_FAIL /*-1510*/:
            case ERR_BLE_STATE_FAIL_CONNECTED /*-1509*/:
            case ERR_BLE_STATE_FAIL_NO_CONNECTED /*-1508*/:
            case ERR_BLE_SERVICES_DISCOVER_FAIL /*-1507*/:
            case ERR_BLE_NO_WRITABLE /*-1506*/:
            case ERR_BLE_NO_READABLE /*-1505*/:
            case ERR_BLE_RECONNECTION_FAIL /*-1503*/:
                return true;
            default:
                return super.isConnectableRetryException();
        }
    }

    public boolean isConnectionException() {
        switch (getErrCode()) {
            case ERR_BLE_GATT_NULL /*-1513*/:
            case ERR_BLE_STATE_UNKNOWN /*-1512*/:
            case ERR_BLE_STATE_DISCONNECTED /*-1511*/:
            case ERR_BLE_MTU_CHANGED_FAIL /*-1510*/:
            case ERR_BLE_STATE_FAIL_CONNECTED /*-1509*/:
            case ERR_BLE_STATE_FAIL_NO_CONNECTED /*-1508*/:
            case ERR_BLE_SERVICES_DISCOVER_FAIL /*-1507*/:
            case ERR_BLE_NO_WRITABLE /*-1506*/:
            case ERR_BLE_NO_READABLE /*-1505*/:
            case ERR_BLE_DEVICE_NULL /*-1504*/:
            case ERR_BLE_RECONNECTION_FAIL /*-1503*/:
            case ERR_BLE_ADDRESS_NULL /*-1502*/:
            case -1501:
            case ERR_TRANSPORT_PARAMS_BLE_DEVICE_ADDRESS_EMPTY /*-1500*/:
                return true;
            default:
                return super.isConnectionException();
        }
    }
}
