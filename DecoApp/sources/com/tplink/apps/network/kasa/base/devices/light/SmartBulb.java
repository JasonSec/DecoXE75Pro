package com.tplink.apps.network.kasa.base.devices.light;

import com.google.gson.k;
import com.tplink.apps.network.kasa.base.client.TPDeviceResponse;
import com.tplink.apps.network.kasa.base.client.f;
import com.tplink.apps.network.kasa.base.common.DeviceCategory;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.common.DeviceState;
import com.tplink.apps.network.kasa.base.devices.common.AccessPoint;
import com.tplink.apps.network.kasa.base.devices.common.AccessPointCipherType;
import com.tplink.apps.network.kasa.base.devices.common.AccessPointKeyType;
import com.tplink.apps.network.kasa.base.devices.common.AccountSyncRequest;
import com.tplink.apps.network.kasa.base.devices.common.AccountSyncResponse;
import com.tplink.apps.network.kasa.base.devices.common.BindCloudRequest;
import com.tplink.apps.network.kasa.base.devices.common.BindCloudResponse;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllScheduledEventsRequest;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllScheduledEventsResponse;
import com.tplink.apps.network.kasa.base.devices.common.ErasePowerConsumptionStatsRequest;
import com.tplink.apps.network.kasa.base.devices.common.ErasePowerConsumptionStatsResponse;
import com.tplink.apps.network.kasa.base.devices.common.EraseRuntimeStatsRequest;
import com.tplink.apps.network.kasa.base.devices.common.EraseRuntimeStatsResponse;
import com.tplink.apps.network.kasa.base.devices.common.GetCloudInfoRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetCloudInfoResponse;
import com.tplink.apps.network.kasa.base.devices.common.GetSystemInfoRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetSystemInfoResponse;
import com.tplink.apps.network.kasa.base.devices.common.LightDeviceState;
import com.tplink.apps.network.kasa.base.devices.common.LightMode;
import com.tplink.apps.network.kasa.base.devices.common.LightState;
import com.tplink.apps.network.kasa.base.devices.common.LightSystemInfoResponse;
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
import com.tplink.apps.network.kasa.base.devices.common.TPTimeZone;
import com.tplink.apps.network.kasa.base.devices.common.UnbindCloudRequest;
import com.tplink.apps.network.kasa.base.devices.common.UnbindCloudResponse;
import com.tplink.apps.network.kasa.base.devices.light.TPSmartBulbCommand;
import com.tplink.apps.network.kasa.base.devices.system.methods.Reset;
import com.tplink.apps.network.kasa.base.devices.system.methods.SetDevAlias;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.response.IOTResponseStatus;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import com.tplink.apps.network.kasa.discovery.common.b;
import com.tplink.apps.network.kasa.util.d;
import com.tplink.apps.network.kasa.util.g;
import com.tplink.tpm5.component.more.firmware.repository.bo.UpdateProgressBean;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import ok.a;

public class SmartBulb extends AbstractLight {
    public static final String KEY_BSSID = "bssid";
    public static final String KEY_CHANNEL = "channel";
    public static final String KEY_CIPHER_TYPE = "cipher_type";
    public static final String KEY_KEY_TYPE = "key_type";
    public static final String KEY_RSSI = "rssi";
    public static final String KEY_SSID = "ssid";
    private static Logger logger = Logger.getLogger(SmartBulb.class.getName());

    private DeviceState getDeviceState(k kVar) {
        k b02;
        k b03 = kVar.b0("system");
        if (b03 == null || (b02 = b03.b0("get_sysinfo")) == null) {
            return null;
        }
        LightDeviceState lightDeviceState = new LightDeviceState();
        lightDeviceState.setDeviceState(b02.Z("dev_state").G());
        String G = b02.Z("active_mode").G();
        lightDeviceState.setActiveMode(G);
        lightDeviceState.setUpdating(Boolean.valueOf(G.equalsIgnoreCase(UpdateProgressBean.UpdateStatus.UPGRADING)));
        lightDeviceState.setIsDimmable(Integer.valueOf(b02.Z("is_dimmable").o()));
        lightDeviceState.setIsColor(Integer.valueOf(b02.Z("is_color").o()));
        lightDeviceState.setIsVariableColorTemp(Integer.valueOf(b02.Z("is_variable_color_temp").o()));
        if (b02.d0("length")) {
            lightDeviceState.setLength(Integer.valueOf(b02.Z("length").o()));
        }
        if (b02.d0("LEF")) {
            lightDeviceState.setIsSupportLightEffect(Integer.valueOf(b02.Z("LEF").o()));
        }
        lightDeviceState.setLightState(getLightState(b02));
        lightDeviceState.setPreferredState(getPreferredStates(b02));
        return lightDeviceState;
    }

    private void setAccessPoints(TPSmartBulbCommand.SoftAPOnboarding.GetScanInfo getScanInfo, List<AccessPoint> list) {
        for (k next : getScanInfo.ap_list) {
            AccessPoint accessPoint = new AccessPoint();
            if (next.d0(KEY_SSID)) {
                accessPoint.setSsid(next.Z(KEY_SSID).G());
            }
            if (next.d0(KEY_BSSID)) {
                accessPoint.setBssid(next.Z(KEY_BSSID).G());
            }
            if (next.d0(KEY_KEY_TYPE)) {
                accessPoint.setKeyType(AccessPointKeyType.fromId(Integer.valueOf(next.Z(KEY_KEY_TYPE).o())));
            }
            if (next.d0(KEY_CIPHER_TYPE)) {
                accessPoint.setCipherType(AccessPointCipherType.fromId(Integer.valueOf(next.Z(KEY_CIPHER_TYPE).o())));
            }
            if (next.d0("channel")) {
                accessPoint.setChannel(Integer.valueOf(next.Z("channel").o()));
            }
            if (next.d0(KEY_RSSI)) {
                accessPoint.setRssi(Integer.valueOf(next.Z(KEY_RSSI).o()));
            }
            list.add(accessPoint);
        }
    }

    private ScanWiFiResponse setScanInfoResponse(TPSmartBulbCommand.SoftAPOnboarding.GetScanInfo getScanInfo) {
        ScanWiFiResponse scanWiFiResponse = new ScanWiFiResponse();
        ArrayList arrayList = new ArrayList();
        scanWiFiResponse.setAccessPoints(arrayList);
        if (getScanInfo != null) {
            String str = getScanInfo.wpa3_supported;
            scanWiFiResponse.setWpa3Support(str == null ? null : Boolean.valueOf(a.f87262g.equalsIgnoreCase(str)));
            if (getScanInfo.ap_list != null) {
                setAccessPoints(getScanInfo, arrayList);
            }
        }
        return scanWiFiResponse;
    }

    private void writeLegacyDeviceURL(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand newCloudCommand = TPSmartBulbUtils.newCloudCommand(TPSmartBulbCommand.Cloud.LegacySetServerURL.class);
            String deviceServer = iOTRequest.getData().getDeviceServer();
            newCloudCommand.cloud.set_server_url.server = d.Q(deviceServer);
            if (deviceServer.contains("devs-beta")) {
                newCloudCommand.cloud.set_sefserver_url = new TPSmartBulbCommand.Cloud.LegacySetServerURL();
                newCloudCommand.cloud.set_sefserver_url.server = "deventry-beta.tplinkcloud.com";
            }
            this.clientManager.d(iOTRequest, newCloudCommand).e();
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
        }
    }

    public IOTResponse<AccountSyncResponse> accountSync(IOTRequest<AccountSyncRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand newCloudCommand = TPSmartBulbUtils.newCloudCommand(TPSmartBulbCommand.Cloud.AccountSync.class);
            if (iOTRequest.getData().getNewKlap() == null || !iOTRequest.getData().getNewKlap().booleanValue()) {
                newCloudCommand.cloud.account_sync.username_md5 = iOTRequest.getData().getUsernameMd5();
                newCloudCommand.cloud.account_sync.pwd_md5 = iOTRequest.getData().getPasswordMd5();
            } else {
                newCloudCommand.cloud.account_sync.username_sha1 = iOTRequest.getData().getUsernameSha1();
                newCloudCommand.cloud.account_sync.pwd_sha1 = iOTRequest.getData().getPasswordSha1();
            }
            TPDeviceResponse e10 = this.clientManager.d(iOTRequest, newCloudCommand).e();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(e10.getResponse());
            IOTResponse<AccountSyncResponse> checkError = TPSmartBulbUtils.checkError(iOTRequest, e10, tPSmartBulbResponse != null ? tPSmartBulbResponse.cloud.account_sync : null);
            if (checkError != null) {
                return checkError;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new AccountSyncResponse());
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<BindCloudResponse> bindCloud(IOTRequest<BindCloudRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand newCloudCommand = TPSmartBulbUtils.newCloudCommand(TPSmartBulbCommand.Cloud.Bind.class);
            newCloudCommand.cloud.bind.username = iOTRequest.getData().getUsername();
            newCloudCommand.cloud.bind.password = iOTRequest.getData().getPassword();
            TPDeviceResponse e10 = this.clientManager.d(iOTRequest, newCloudCommand).e();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(e10.getResponse());
            IOTResponse<BindCloudResponse> c10 = f.c(iOTRequest, e10, tPSmartBulbResponse != null ? tPSmartBulbResponse.cloud.bind : null);
            if (c10 != null) {
                return c10;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new BindCloudResponse());
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse e10 = this.clientManager.d(iOTRequest, TPSmartBulbUtils.newScheduleCommand(TPSmartBulbCommand.Schedule.DeleteAllRules.class)).e();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(e10.getResponse());
            IOTResponse<DeleteAllScheduledEventsResponse> c10 = f.c(iOTRequest, e10, tPSmartBulbResponse != null ? tPSmartBulbResponse.schedule.delete_all_rules : null);
            if (c10 != null) {
                return c10;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteAllScheduledEventsResponse());
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<ErasePowerConsumptionStatsResponse> erasePowerConsumptionStats(IOTRequest<ErasePowerConsumptionStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse e10 = this.clientManager.d(iOTRequest, TPSmartBulbUtils.newEmeterCommand(TPSmartBulbCommand.Emeter.EraseEmeterStat.class)).e();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(e10.getResponse());
            IOTResponse<ErasePowerConsumptionStatsResponse> c10 = f.c(iOTRequest, e10, tPSmartBulbResponse != null ? tPSmartBulbResponse.emeter.erase_emeter_stat : null);
            if (c10 != null) {
                return c10;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ErasePowerConsumptionStatsResponse());
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<EraseRuntimeStatsResponse> eraseRuntimeStats(IOTRequest<EraseRuntimeStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse e10 = this.clientManager.d(iOTRequest, TPSmartBulbUtils.newScheduleCommand(TPSmartBulbCommand.Schedule.EraseRuntimeStat.class)).e();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(e10.getResponse());
            IOTResponse<EraseRuntimeStatsResponse> c10 = f.c(iOTRequest, e10, tPSmartBulbResponse != null ? tPSmartBulbResponse.schedule.erase_runtime_stat : null);
            if (c10 != null) {
                return c10;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new EraseRuntimeStatsResponse());
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<GetCloudInfoResponse> getCloudInfo(IOTRequest<GetCloudInfoRequest> iOTRequest) {
        TPSmartBulbCommand.Cloud cloud;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse e10 = this.clientManager.d(iOTRequest, TPSmartBulbUtils.newCloudCommand(TPSmartBulbCommand.Cloud.GetInfo.class)).e();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(e10.getResponse());
            IOTResponse<GetCloudInfoResponse> c10 = f.c(iOTRequest, e10, tPSmartBulbResponse != null ? tPSmartBulbResponse.cloud.get_info : null);
            if (c10 != null) {
                return c10;
            }
            GetCloudInfoResponse getCloudInfoResponse = new GetCloudInfoResponse();
            if (!(tPSmartBulbResponse == null || (cloud = tPSmartBulbResponse.cloud) == null)) {
                TPSmartBulbCommand.Cloud.GetInfo getInfo = cloud.get_info;
                getCloudInfoResponse.setCertificationStatus(getInfo.illegalType);
                getCloudInfoResponse.setFwDownloadInfoPage(getInfo.fwDIPage);
                getCloudInfoResponse.setFwNotifyType(getInfo.fwNotifyType);
                boolean z10 = false;
                getCloudInfoResponse.setIsBinded(Boolean.valueOf(getInfo.binded.intValue() == 1));
                if (getInfo.cld_connection.intValue() == 1) {
                    z10 = true;
                }
                getCloudInfoResponse.setIsCloudConnectionActive(Boolean.valueOf(z10));
                getCloudInfoResponse.setServer(getInfo.server);
                getCloudInfoResponse.setStopConnect(getInfo.stopConnect);
                getCloudInfoResponse.setTcspInfo(getInfo.tcspInfo);
                getCloudInfoResponse.setTcspStatus(getInfo.tcspStatus);
                getCloudInfoResponse.setUsername(getInfo.username);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getCloudInfoResponse);
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_LIGHT_BULB;
    }

    public DeviceContext getDeviceContext(String str) {
        k j02 = g.j0(str);
        DeviceContextImpl q10 = b.q(j02);
        q10.setDeviceState(getDeviceState(j02));
        return q10;
    }

    public String getDeviceType() {
        return "IOT.SMARTBULB";
    }

    /* access modifiers changed from: protected */
    public LightState getLightState(k kVar) {
        k b02 = kVar.b0("light_state");
        if (b02 == null) {
            return null;
        }
        LightState lightState = new LightState();
        lightState.setRelayState(Integer.valueOf(b02.Z("on_off").o()));
        if (lightState.getRelayState().intValue() != 1) {
            b02 = b02.Z("dft_on_state").t();
        }
        lightState.setMode(LightMode.fromValue(b02.Z("mode").G()));
        lightState.setHue(Integer.valueOf(b02.Z("hue").o()));
        lightState.setSaturation(Integer.valueOf(b02.Z("saturation").o()));
        lightState.setColorTemperature(Integer.valueOf(b02.Z("color_temp").o()));
        lightState.setBrightness(Integer.valueOf(b02.Z("brightness").o()));
        return lightState;
    }

    /* access modifiers changed from: protected */
    public List<LightState> getPreferredStates(k kVar) {
        com.google.gson.f a02 = kVar.a0("preferred_state");
        if (a02 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < a02.size(); i10++) {
            LightState lightState = new LightState();
            k t10 = a02.a0(i10).t();
            lightState.setIndex(Integer.valueOf(t10.Z("index").o()));
            lightState.setHue(Integer.valueOf(t10.Z("hue").o()));
            lightState.setSaturation(Integer.valueOf(t10.Z("saturation").o()));
            lightState.setColorTemperature(Integer.valueOf(t10.Z("color_temp").o()));
            lightState.setBrightness(Integer.valueOf(t10.Z("brightness").o()));
            arrayList.add(lightState);
        }
        Collections.sort(arrayList, new Comparator<LightState>() {
            public int compare(LightState lightState, LightState lightState2) {
                return lightState.getIndex().intValue() - lightState2.getIndex().intValue();
            }
        });
        return arrayList;
    }

    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        String str;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse e10 = this.clientManager.d(iOTRequest, TPSmartBulbUtils.newSysInfoCommand(TPSmartBulbCommand.SysInfo.GetSysInfo.class)).e();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(e10.getResponse());
            IOTResponse<GetSystemInfoResponse> checkError = TPSmartBulbUtils.checkError(iOTRequest, e10, tPSmartBulbResponse != null ? tPSmartBulbResponse.sysInfo.get_sysinfo : null);
            if (checkError != null) {
                return checkError;
            }
            LightSystemInfoResponse lightSystemInfoResponse = new LightSystemInfoResponse();
            IOTResponse<RES> clone = iOTRequest.clone(IOTResponseStatus.SUCCESS, lightSystemInfoResponse);
            TPSmartBulbCommand.SysInfo.GetSysInfo getSysInfo = tPSmartBulbResponse.sysInfo.get_sysinfo;
            lightSystemInfoResponse.setSoftwareVersion(getSysInfo.sw_ver);
            lightSystemInfoResponse.setHardwareVersion(getSysInfo.hw_ver);
            lightSystemInfoResponse.setModel(getSysInfo.model);
            lightSystemInfoResponse.setDeviceName(getSysInfo.description);
            lightSystemInfoResponse.setAlias(getSysInfo.alias);
            lightSystemInfoResponse.setMac(getSysInfo.mic_mac);
            lightSystemInfoResponse.setDeviceId(getSysInfo.deviceId);
            lightSystemInfoResponse.setOemId(getSysInfo.oemId);
            lightSystemInfoResponse.setHardwareId(getSysInfo.hwId);
            lightSystemInfoResponse.setRelayState(getSysInfo.relay_state);
            lightSystemInfoResponse.setIsDimmable(getSysInfo.is_dimmable);
            lightSystemInfoResponse.setIsColor(getSysInfo.is_color);
            lightSystemInfoResponse.setIsVariableColorTemp(getSysInfo.is_variable_color_temp);
            lightSystemInfoResponse.setRssi(getSysInfo.rssi);
            lightSystemInfoResponse.setActiveMode(getSysInfo.active_mode);
            lightSystemInfoResponse.setType(getSysInfo.mic_type);
            lightSystemInfoResponse.setDeviceState(getSysInfo.dev_state);
            lightSystemInfoResponse.setTerminalId(getSysInfo.tid);
            lightSystemInfoResponse.setIsSupportLightEffect(getSysInfo.LEF);
            Integer num5 = getSysInfo.lnk_on;
            if (num5 != null) {
                lightSystemInfoResponse.setLnkOn(num5);
            }
            Integer num6 = getSysInfo.fade_on_off;
            if (num6 != null) {
                lightSystemInfoResponse.setIsSupportFadeOnOff(num6);
            }
            Integer num7 = getSysInfo.re_power;
            if (num7 != null) {
                lightSystemInfoResponse.setIsSupportRePower(num7);
            }
            if (getSysInfo.light_state != null) {
                LightState lightState = new LightState();
                lightSystemInfoResponse.setLightState(lightState);
                String str2 = getSysInfo.light_state.mode;
                if (str2 != null) {
                    lightState.setMode(LightMode.fromValue(str2));
                }
                lightState.setRelayState(getSysInfo.light_state.on_off);
                lightSystemInfoResponse.setRelayState(getSysInfo.light_state.on_off);
                Integer num8 = getSysInfo.light_state.hue;
                if (num8 != null) {
                    lightState.setHue(num8);
                }
                Integer num9 = getSysInfo.light_state.saturation;
                if (num9 != null) {
                    lightState.setSaturation(num9);
                }
                Integer num10 = getSysInfo.light_state.color_temp;
                if (num10 != null) {
                    lightState.setColorTemperature(num10);
                }
                Integer num11 = getSysInfo.light_state.brightness;
                if (num11 != null) {
                    lightState.setBrightness(num11);
                }
                TPSmartBulbCommand.LightState lightState2 = getSysInfo.light_state.dft_on_state;
                if (!(lightState2 == null || (str = lightState2.mode) == null)) {
                    lightState.setMode(LightMode.fromValue(str));
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
                TPSmartBulbCommand.LightState lightState3 = getSysInfo.light_state.dft_on_state;
                if (!(lightState3 == null || (num4 = lightState3.hue) == null)) {
                    lightState.setHue(num4);
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
                TPSmartBulbCommand.LightState lightState4 = getSysInfo.light_state.dft_on_state;
                if (!(lightState4 == null || (num3 = lightState4.saturation) == null)) {
                    lightState.setSaturation(num3);
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
                TPSmartBulbCommand.LightState lightState5 = getSysInfo.light_state.dft_on_state;
                if (!(lightState5 == null || (num2 = lightState5.color_temp) == null)) {
                    lightState.setColorTemperature(num2);
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
                TPSmartBulbCommand.LightState lightState6 = getSysInfo.light_state.dft_on_state;
                if (!(lightState6 == null || (num = lightState6.brightness) == null)) {
                    lightState.setBrightness(num);
                    lightSystemInfoResponse.setDftOnState(lightState);
                }
            }
            ArrayList arrayList = new ArrayList();
            lightSystemInfoResponse.setPreferredStates(arrayList);
            for (TPSmartBulbCommand.PreferredState next : getSysInfo.preferred_state) {
                LightState lightState7 = new LightState();
                arrayList.add(lightState7);
                lightState7.setIndex(next.index);
                lightState7.setHue(next.hue);
                lightState7.setSaturation(next.saturation);
                lightState7.setColorTemperature(next.color_temp);
                lightState7.setBrightness(next.brightness);
            }
            return clone;
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<ResetResponse> reset(IOTRequest<ResetRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand newSystemCommand = TPSmartBulbUtils.newSystemCommand(Reset.class);
            newSystemCommand.system.reset.noReboot = iOTRequest.getData().getNoReboot();
            TPDeviceResponse e10 = this.clientManager.d(iOTRequest, newSystemCommand).e();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(e10.getResponse());
            IOTResponse<ResetResponse> c10 = f.c(iOTRequest, e10, tPSmartBulbResponse != null ? tPSmartBulbResponse.system.reset : null);
            if (c10 != null) {
                return c10;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ResetResponse());
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<ScanWiFiResponse> scanWiFi(IOTRequest<ScanWiFiRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand newSoftAPOnboardingCommand = TPSmartBulbUtils.newSoftAPOnboardingCommand(TPSmartBulbCommand.SoftAPOnboarding.GetScanInfo.class);
            newSoftAPOnboardingCommand.softAPOnboarding.get_scaninfo.refresh = iOTRequest.getData().getRefresh();
            TPDeviceResponse e10 = this.clientManager.d(iOTRequest, newSoftAPOnboardingCommand).e();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(e10.getResponse());
            IOTResponse<ScanWiFiResponse> c10 = f.c(iOTRequest, e10, tPSmartBulbResponse != null ? tPSmartBulbResponse.softAPOnboarding.get_scaninfo : null);
            if (c10 != null) {
                return c10;
            }
            ScanWiFiResponse scanWiFiResponse = new ScanWiFiResponse();
            TPSmartBulbCommand.SoftAPOnboarding softAPOnboarding = tPSmartBulbResponse.softAPOnboarding;
            if (softAPOnboarding != null) {
                scanWiFiResponse = setScanInfoResponse(softAPOnboarding.get_scaninfo);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, scanWiFiResponse);
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<SetDeviceAliasResponse> setDeviceAlias(IOTRequest<SetDeviceAliasRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand newSystemCommand = TPSmartBulbUtils.newSystemCommand(SetDevAlias.class);
            newSystemCommand.system.set_dev_alias.alias = iOTRequest.getData().getAlias();
            TPDeviceResponse e10 = this.clientManager.d(iOTRequest, newSystemCommand).e();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(e10.getResponse());
            IOTResponse<SetDeviceAliasResponse> c10 = f.c(iOTRequest, e10, tPSmartBulbResponse != null ? tPSmartBulbResponse.system.set_dev_alias : null);
            if (c10 != null) {
                return c10;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceAliasResponse());
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<SetDeviceServerResponse> setDeviceServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand newCloudCommand = TPSmartBulbUtils.newCloudCommand(TPSmartBulbCommand.Cloud.SetServerURL.class);
            String deviceServer = iOTRequest.getData().getDeviceServer();
            newCloudCommand.cloud.set_n_server_url = new TPSmartBulbCommand.Cloud.SetServerURL();
            newCloudCommand.cloud.set_n_server_url.server = deviceServer;
            if (deviceServer.contains("devs-beta")) {
                newCloudCommand.cloud.set_n_sefserver_url = new TPSmartBulbCommand.Cloud.SetServerURL();
                newCloudCommand.cloud.set_n_sefserver_url.server = "n-deventry-beta.tplinkcloud.com";
            }
            TPDeviceResponse e10 = this.clientManager.d(iOTRequest, newCloudCommand).e();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(e10.getResponse());
            writeLegacyDeviceURL(iOTRequest);
            IOTResponse<SetDeviceServerResponse> c10 = f.c(iOTRequest, e10, tPSmartBulbResponse != null ? tPSmartBulbResponse.cloud.set_server_url : null);
            if (c10 != null) {
                return c10;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceServerResponse());
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<SetTimeZoneResponse> setTimeZone(IOTRequest<SetTimeZoneRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            d.e(iOTRequest.getData().getTimezoneId(), "SetTimeZoneRequest.timezoneId");
            TPSmartBulbCommand newTimeCommand = TPSmartBulbUtils.newTimeCommand(TPSmartBulbCommand.TimeSetting.SetTimeZone.class);
            Calendar instance = Calendar.getInstance();
            newTimeCommand.timeSetting.set_timezone.year = Integer.valueOf(instance.get(1));
            newTimeCommand.timeSetting.set_timezone.month = Integer.valueOf(instance.get(2) + 1);
            newTimeCommand.timeSetting.set_timezone.mday = Integer.valueOf(instance.get(5));
            newTimeCommand.timeSetting.set_timezone.hour = Integer.valueOf(instance.get(11));
            newTimeCommand.timeSetting.set_timezone.min = Integer.valueOf(instance.get(12));
            newTimeCommand.timeSetting.set_timezone.sec = Integer.valueOf(instance.get(13));
            TPTimeZone resolveFromStandardId = TPTimeZone.resolveFromStandardId(iOTRequest.getData().getTimezoneId());
            if (resolveFromStandardId != null) {
                newTimeCommand.timeSetting.set_timezone.index = Integer.valueOf(resolveFromStandardId.getId());
            }
            TPDeviceResponse e10 = this.clientManager.d(iOTRequest, newTimeCommand).e();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(e10.getResponse());
            IOTResponse<SetTimeZoneResponse> c10 = f.c(iOTRequest, e10, tPSmartBulbResponse != null ? tPSmartBulbResponse.timeSetting.set_timezone : null);
            if (c10 != null) {
                return c10;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetTimeZoneResponse());
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<SetWiFiInfoResponse> setWiFiInfo(IOTRequest<SetWiFiInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartBulbCommand newSoftAPOnboardingCommand = TPSmartBulbUtils.newSoftAPOnboardingCommand(TPSmartBulbCommand.SoftAPOnboarding.SetStaInfo.class);
            newSoftAPOnboardingCommand.softAPOnboarding.set_stainfo.ssid = iOTRequest.getData().getSsid();
            if (iOTRequest.getData().getKeyType() != null) {
                newSoftAPOnboardingCommand.softAPOnboarding.set_stainfo.key_type = Integer.valueOf(iOTRequest.getData().getKeyType().getId());
            }
            if (iOTRequest.getData().getCipherType() != null) {
                newSoftAPOnboardingCommand.softAPOnboarding.set_stainfo.cipher_type = Integer.valueOf(iOTRequest.getData().getCipherType().getId());
            }
            newSoftAPOnboardingCommand.softAPOnboarding.set_stainfo.password = iOTRequest.getData().getPassword();
            newSoftAPOnboardingCommand.softAPOnboarding.set_stainfo.key_index = iOTRequest.getData().getKeyIndex();
            newSoftAPOnboardingCommand.softAPOnboarding.set_stainfo.wep_mode = iOTRequest.getData().getWepMode();
            TPDeviceResponse e10 = this.clientManager.d(iOTRequest, newSoftAPOnboardingCommand).e();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(e10.getResponse());
            IOTResponse<SetWiFiInfoResponse> c10 = f.c(iOTRequest, e10, tPSmartBulbResponse != null ? tPSmartBulbResponse.softAPOnboarding.set_stainfo : null);
            if (c10 != null) {
                return c10;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetWiFiInfoResponse());
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<UnbindCloudResponse> unbindCloud(IOTRequest<UnbindCloudRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse e10 = this.clientManager.d(iOTRequest, TPSmartBulbUtils.newCloudCommand(TPSmartBulbCommand.Cloud.Unbind.class)).e();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(e10.getResponse());
            IOTResponse<UnbindCloudResponse> c10 = f.c(iOTRequest, e10, tPSmartBulbResponse != null ? tPSmartBulbResponse.cloud.unbind : null);
            if (c10 != null) {
                return c10;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new UnbindCloudResponse());
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }
}
