package com.tplink.apps.network.kasa.base.devices;

import com.tplink.apps.network.kasa.base.client.e;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.devices.common.AccountSyncRequest;
import com.tplink.apps.network.kasa.base.devices.common.AccountSyncResponse;
import com.tplink.apps.network.kasa.base.devices.common.BindCloudRequest;
import com.tplink.apps.network.kasa.base.devices.common.BindCloudResponse;
import com.tplink.apps.network.kasa.base.devices.common.DeviceCommandQueue;
import com.tplink.apps.network.kasa.base.devices.common.GetCloudInfoRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetCloudInfoResponse;
import com.tplink.apps.network.kasa.base.devices.common.GetDeviceContextRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetDeviceContextResponse;
import com.tplink.apps.network.kasa.base.devices.common.GetSystemInfoRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetSystemInfoResponse;
import com.tplink.apps.network.kasa.base.devices.common.GetWiFiInfoRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetWiFiInfoResponse;
import com.tplink.apps.network.kasa.base.devices.common.ResetRequest;
import com.tplink.apps.network.kasa.base.devices.common.ResetResponse;
import com.tplink.apps.network.kasa.base.devices.common.ScanWiFiRequest;
import com.tplink.apps.network.kasa.base.devices.common.ScanWiFiResponse;
import com.tplink.apps.network.kasa.base.devices.common.SetDeviceAliasRequest;
import com.tplink.apps.network.kasa.base.devices.common.SetDeviceAliasResponse;
import com.tplink.apps.network.kasa.base.devices.common.SetDeviceServerRequest;
import com.tplink.apps.network.kasa.base.devices.common.SetDeviceServerResponse;
import com.tplink.apps.network.kasa.base.devices.common.SetTimeZoneRequest;
import com.tplink.apps.network.kasa.base.devices.common.SetTimeZoneResponse;
import com.tplink.apps.network.kasa.base.devices.common.SetWiFiInfoRequest;
import com.tplink.apps.network.kasa.base.devices.common.SetWiFiInfoResponse;
import com.tplink.apps.network.kasa.base.devices.common.UnbindCloudRequest;
import com.tplink.apps.network.kasa.base.devices.common.UnbindCloudResponse;
import com.tplink.apps.network.kasa.base.exceptions.InvalidRequestException;
import com.tplink.apps.network.kasa.base.exceptions.UnsupportedCapabilityException;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.response.ResponseHandler;
import com.tplink.apps.network.kasa.base.service.a;
import io.netty.util.internal.StringUtil;
import java.util.List;

public abstract class AbstractSmartDevice extends a implements SmartDevice {
    public static final String ACCOUNT_SYNC = "account_sync";
    public static final String BIND_CLOUD = "bindCloud";
    public static final String DISCOVER_DEVICE = "discover";
    public static final String GET_CLOUD_INFO = "getCloudInfo";
    public static final String GET_DEVICE_CONTEXT = "getDeviceContext";
    public static final String GET_SYSTEM_INFO = "getSystemInfo";
    public static final String GET_TIME = "getTime";
    public static final String GET_WI_FI_INFO = "getWiFiInfo";
    public static final String MODULE = "smartdevice";
    public static final String REBOOT = "reboot";
    public static final String RESET_DEVICE = "reset";
    public static final String SCAN_WIFI = "scanWiFi";
    public static final String SET_DEVICE_ALIAS = "setDeviceAlias";
    public static final String SET_DEVICE_SERVER = "setDeviceServer";
    public static final String SET_TIMEZONE = "setTimeZone";
    public static final String SET_WI_FI_INFO = "setWiFiInfo";
    public static final String UNBIND_CLOUD = "unbindCloud";
    protected e clientManager = new e();

    public IOTResponse<AccountSyncResponse> accountSync(IOTRequest<AccountSyncRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<BindCloudResponse> bindCloud(IOTRequest<BindCloudRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DiscoveryResponse> discover(IOTRequest<DiscoveryRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetCloudInfoResponse> getCloudInfo(IOTRequest<GetCloudInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public DeviceContext getDeviceContext(String str) {
        return null;
    }

    public IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetWiFiInfoResponse> getWiFiInfo(IOTRequest<GetWiFiInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse invoke(IOTRequest iOTRequest) {
        if (!isValidRequest(iOTRequest)) {
            return iOTRequest.clone((Exception) new InvalidRequestException("invalid request"));
        }
        String method = iOTRequest.getMethod();
        method.hashCode();
        char c10 = 65535;
        switch (method.hashCode()) {
            case -1284784445:
                if (method.equals(GET_DEVICE_CONTEXT)) {
                    c10 = 0;
                    break;
                }
                break;
            case -956110856:
                if (method.equals(BIND_CLOUD)) {
                    c10 = 1;
                    break;
                }
                break;
            case -890413230:
                if (method.equals(SCAN_WIFI)) {
                    c10 = 2;
                    break;
                }
                break;
            case -887671425:
                if (method.equals(UNBIND_CLOUD)) {
                    c10 = 3;
                    break;
                }
                break;
            case -436075059:
                if (method.equals(GET_CLOUD_INFO)) {
                    c10 = 4;
                    break;
                }
                break;
            case -267747323:
                if (method.equals(SET_WI_FI_INFO)) {
                    c10 = 5;
                    break;
                }
                break;
            case -179167495:
                if (method.equals(GET_WI_FI_INFO)) {
                    c10 = 6;
                    break;
                }
                break;
            case -87860581:
                if (method.equals(SET_TIMEZONE)) {
                    c10 = 7;
                    break;
                }
                break;
            case 108404047:
                if (method.equals(RESET_DEVICE)) {
                    c10 = 8;
                    break;
                }
                break;
            case 273184745:
                if (method.equals("discover")) {
                    c10 = 9;
                    break;
                }
                break;
            case 312133592:
                if (method.equals(SET_DEVICE_ALIAS)) {
                    c10 = 10;
                    break;
                }
                break;
            case 344806259:
                if (method.equals(GET_SYSTEM_INFO)) {
                    c10 = 11;
                    break;
                }
                break;
            case 1091411309:
                if (method.equals("account_sync")) {
                    c10 = 12;
                    break;
                }
                break;
            case 1595354811:
                if (method.equals(SET_DEVICE_SERVER)) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return getDeviceContext((IOTRequest<GetDeviceContextRequest>) iOTRequest);
            case 1:
                return bindCloud(iOTRequest);
            case 2:
                return scanWiFi(iOTRequest);
            case 3:
                return unbindCloud(iOTRequest);
            case 4:
                return getCloudInfo(iOTRequest);
            case 5:
                return setWiFiInfo(iOTRequest);
            case 6:
                return getWiFiInfo(iOTRequest);
            case 7:
                return setTimeZone(iOTRequest);
            case 8:
                return reset(iOTRequest);
            case 9:
                return discover(iOTRequest);
            case 10:
                return setDeviceAlias(iOTRequest);
            case 11:
                return getSystemInfo(iOTRequest);
            case 12:
                return accountSync(iOTRequest);
            case 13:
                return setDeviceServer(iOTRequest);
            default:
                return iOTRequest.clone((Exception) new UnsupportedCapabilityException(method + " not supported."));
        }
    }

    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        iOTRequest.setResponseHandler(responseHandler);
        DeviceCommandQueue.getInstance().insert(this, iOTRequest);
    }

    public void invokeNotThreadPool(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        iOTRequest.setResponseHandler(responseHandler);
        invoke(iOTRequest);
    }

    public IOTResponse<ResetResponse> reset(IOTRequest<ResetRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public List<DeviceContext> resolveVirtualDevices(DeviceContext deviceContext) {
        return null;
    }

    public IOTResponse<ScanWiFiResponse> scanWiFi(IOTRequest<ScanWiFiRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetDeviceAliasResponse> setDeviceAlias(IOTRequest<SetDeviceAliasRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetDeviceServerResponse> setDeviceServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetTimeZoneResponse> setTimeZone(IOTRequest<SetTimeZoneRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetWiFiInfoResponse> setWiFiInfo(IOTRequest<SetWiFiInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UnbindCloudResponse> unbindCloud(IOTRequest<UnbindCloudRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }
}
