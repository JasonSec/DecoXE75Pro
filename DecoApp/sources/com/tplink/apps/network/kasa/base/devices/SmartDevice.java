package com.tplink.apps.network.kasa.base.devices;

import com.tplink.apps.network.kasa.base.common.DeviceCategory;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.devices.common.AccountSyncRequest;
import com.tplink.apps.network.kasa.base.devices.common.AccountSyncResponse;
import com.tplink.apps.network.kasa.base.devices.common.BindCloudRequest;
import com.tplink.apps.network.kasa.base.devices.common.BindCloudResponse;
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
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.response.ResponseHandler;
import java.util.List;

public interface SmartDevice extends Discoverable {
    IOTResponse<AccountSyncResponse> accountSync(IOTRequest<AccountSyncRequest> iOTRequest);

    IOTResponse<BindCloudResponse> bindCloud(IOTRequest<BindCloudRequest> iOTRequest);

    IOTResponse<GetCloudInfoResponse> getCloudInfo(IOTRequest<GetCloudInfoRequest> iOTRequest);

    DeviceCategory getDeviceCategory();

    IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest);

    String getDeviceType();

    @Deprecated
    IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest);

    IOTResponse<GetWiFiInfoResponse> getWiFiInfo(IOTRequest<GetWiFiInfoRequest> iOTRequest);

    IOTResponse invoke(IOTRequest iOTRequest);

    void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler);

    void invokeNotThreadPool(IOTRequest iOTRequest, ResponseHandler responseHandler);

    IOTResponse<ResetResponse> reset(IOTRequest<ResetRequest> iOTRequest);

    List<DeviceContext> resolveVirtualDevices(DeviceContext deviceContext);

    IOTResponse<ScanWiFiResponse> scanWiFi(IOTRequest<ScanWiFiRequest> iOTRequest);

    IOTResponse<SetDeviceAliasResponse> setDeviceAlias(IOTRequest<SetDeviceAliasRequest> iOTRequest);

    IOTResponse<SetDeviceServerResponse> setDeviceServer(IOTRequest<SetDeviceServerRequest> iOTRequest);

    IOTResponse<SetTimeZoneResponse> setTimeZone(IOTRequest<SetTimeZoneRequest> iOTRequest);

    IOTResponse<SetWiFiInfoResponse> setWiFiInfo(IOTRequest<SetWiFiInfoRequest> iOTRequest);

    IOTResponse<UnbindCloudResponse> unbindCloud(IOTRequest<UnbindCloudRequest> iOTRequest);
}
