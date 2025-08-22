package com.tplink.apps.network.kasa.base.devices.smartplug;

import android.text.TextUtils;
import com.google.gson.k;
import com.tplink.apps.network.kasa.base.client.TPDeviceResponse;
import com.tplink.apps.network.kasa.base.client.f;
import com.tplink.apps.network.kasa.base.common.DeviceCategory;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.common.DeviceState;
import com.tplink.apps.network.kasa.base.common.NextAction;
import com.tplink.apps.network.kasa.base.devices.common.AccessPoint;
import com.tplink.apps.network.kasa.base.devices.common.AccessPointKeyType;
import com.tplink.apps.network.kasa.base.devices.common.AccountSyncRequest;
import com.tplink.apps.network.kasa.base.devices.common.AccountSyncResponse;
import com.tplink.apps.network.kasa.base.devices.common.BindCloudRequest;
import com.tplink.apps.network.kasa.base.devices.common.BindCloudResponse;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllAwayModeScheduledEventsRequest;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllAwayModeScheduledEventsResponse;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllScheduledEventsRequest;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllScheduledEventsResponse;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllTimersRequest;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllTimersResponse;
import com.tplink.apps.network.kasa.base.devices.common.ErasePowerConsumptionStatsRequest;
import com.tplink.apps.network.kasa.base.devices.common.ErasePowerConsumptionStatsResponse;
import com.tplink.apps.network.kasa.base.devices.common.EraseRuntimeStatsRequest;
import com.tplink.apps.network.kasa.base.devices.common.EraseRuntimeStatsResponse;
import com.tplink.apps.network.kasa.base.devices.common.GetCloudInfoRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetCloudInfoResponse;
import com.tplink.apps.network.kasa.base.devices.common.GetSystemInfoRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetSystemInfoResponse;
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
import com.tplink.apps.network.kasa.base.devices.common.SmartPlugDeviceState;
import com.tplink.apps.network.kasa.base.devices.common.TPTimeZone;
import com.tplink.apps.network.kasa.base.devices.common.UnbindCloudRequest;
import com.tplink.apps.network.kasa.base.devices.common.UnbindCloudResponse;
import com.tplink.apps.network.kasa.base.devices.light.SmartBulb;
import com.tplink.apps.network.kasa.base.devices.smartplug.TPSmartPlugCommand;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.response.IOTResponseStatus;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import com.tplink.apps.network.kasa.discovery.common.b;
import com.tplink.apps.network.kasa.util.d;
import com.tplink.apps.network.kasa.util.g;
import com.tplink.lib.networktoolsbox.common.utils.h;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import ok.a;

public class TPSmartPlug extends AbstractSmartPlug {
    private static Logger logger = Logger.getLogger(TPSmartPlug.class.getName());

    private void setAccessPoints(TPSmartPlugCommand.NetIf.GetScanInfo getScanInfo, List<AccessPoint> list) {
        for (k next : getScanInfo.ap_list) {
            AccessPoint accessPoint = new AccessPoint();
            if (next.d0(SmartBulb.KEY_SSID)) {
                accessPoint.setSsid(next.Z(SmartBulb.KEY_SSID).G());
            }
            if (next.d0(SmartBulb.KEY_KEY_TYPE)) {
                accessPoint.setKeyType(AccessPointKeyType.fromId(Integer.valueOf(next.Z(SmartBulb.KEY_KEY_TYPE).o())));
            }
            if (!g.Z(accessPoint.getSsid())) {
                list.add(accessPoint);
            }
        }
    }

    private void setLegacyDeviceSefServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand newCloudCommand = TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.LegacySetSefServerUrl.class);
            newCloudCommand.cnCloud.set_sefserver_url.server = d.Q(iOTRequest.getData().getSefServer());
            this.clientManager.e(iOTRequest, newCloudCommand).e();
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
        }
    }

    private void setLegacyDeviceServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand newCloudCommand = TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.LegacySetServerUrl.class);
            newCloudCommand.cnCloud.set_server_url.server = d.Q(iOTRequest.getData().getDeviceServer());
            this.clientManager.e(iOTRequest, newCloudCommand).e();
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
        }
    }

    private ScanWiFiResponse setScanInfoResponse(TPSmartPlugCommand.NetIf.GetScanInfo getScanInfo) {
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

    private IOTResponse<SetDeviceServerResponse> setSefServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand newCloudCommand = TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.SetSefServerUrl.class);
            newCloudCommand.cnCloud.set_n_sefserver_url.server = iOTRequest.getData().getSefServer();
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, newCloudCommand).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<RES> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.set_n_sefserver_url : null);
            if (e11 == null) {
                e11 = iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceServerResponse());
            }
            setLegacyDeviceSefServer(iOTRequest);
            return e11;
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public IOTResponse<AccountSyncResponse> accountSync(IOTRequest<AccountSyncRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand newCloudCommand = TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.AccountSync.class);
            if (iOTRequest.getData().getNewKlap() == null || !iOTRequest.getData().getNewKlap().booleanValue()) {
                newCloudCommand.cnCloud.account_sync.username_md5 = iOTRequest.getData().getUsernameMd5();
                newCloudCommand.cnCloud.account_sync.pwd_md5 = iOTRequest.getData().getPasswordMd5();
            } else {
                newCloudCommand.cnCloud.account_sync.username_sha1 = iOTRequest.getData().getUsernameSha1();
                newCloudCommand.cnCloud.account_sync.pwd_sha1 = iOTRequest.getData().getPasswordSha1();
            }
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, newCloudCommand).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<AccountSyncResponse> checkError = TPSmartPlugUtils.checkError(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.bind : null);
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
            TPSmartPlugCommand newCloudCommand = TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.Bind.class);
            newCloudCommand.cnCloud.bind.username = iOTRequest.getData().getUsername();
            newCloudCommand.cnCloud.bind.password = iOTRequest.getData().getPassword();
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, newCloudCommand).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<BindCloudResponse> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.bind : null);
            if (e11 != null) {
                return e11;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new BindCloudResponse());
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public IOTResponse<DeleteAllAwayModeScheduledEventsResponse> deleteAllAwayModeScheduledEvents(IOTRequest<DeleteAllAwayModeScheduledEventsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand newAntiTheftCommand = TPSmartPlugUtils.newAntiTheftCommand(TPSmartPlugCommand.AntiTheft.DeleteAllRules.class);
            if (d.C0(iOTRequest)) {
                this.clientManager.l(iOTRequest, newAntiTheftCommand);
            }
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, newAntiTheftCommand).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<DeleteAllAwayModeScheduledEventsResponse> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.anti_theft.delete_all_rules : null);
            return e11 == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteAllAwayModeScheduledEventsResponse()) : e11;
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, TPSmartPlugUtils.newScheduleCommand(TPSmartPlugCommand.Schedule.DeleteAllRules.class)).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<DeleteAllScheduledEventsResponse> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.delete_all_rules : null);
            return e11 == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteAllScheduledEventsResponse()) : e11;
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public IOTResponse<DeleteAllTimersResponse> deleteAllTimers(IOTRequest<DeleteAllTimersRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand newCountDownCommand = TPSmartPlugUtils.newCountDownCommand(TPSmartPlugCommand.CountDown.DeleteAllRules.class);
            if (d.C0(iOTRequest)) {
                this.clientManager.l(iOTRequest, newCountDownCommand);
            }
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, newCountDownCommand).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<DeleteAllTimersResponse> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.count_down.delete_all_rules : null);
            DeleteAllTimersResponse deleteAllTimersResponse = new DeleteAllTimersResponse();
            if (e11 == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, deleteAllTimersResponse);
            }
            e11.setData(deleteAllTimersResponse);
            return e11;
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public IOTResponse<ErasePowerConsumptionStatsResponse> erasePowerConsumptionStats(IOTRequest<ErasePowerConsumptionStatsRequest> iOTRequest) {
        checkRequired(iOTRequest);
        try {
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, TPSmartPlugUtils.newEMeterCommand(TPSmartPlugCommand.EMeter.EraseEMeterStat.class)).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<ErasePowerConsumptionStatsResponse> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.emeter.erase_emeter_stat : null);
            if (e11 != null) {
                return e11;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ErasePowerConsumptionStatsResponse());
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public IOTResponse<EraseRuntimeStatsResponse> eraseRuntimeStats(IOTRequest<EraseRuntimeStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, TPSmartPlugUtils.newScheduleCommand(TPSmartPlugCommand.Schedule.EraseRuntimeStat.class)).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<EraseRuntimeStatsResponse> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.erase_runtime_stat : null);
            if (e11 != null) {
                return e11;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new EraseRuntimeStatsResponse());
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public IOTResponse<GetCloudInfoResponse> getCloudInfo(IOTRequest<GetCloudInfoRequest> iOTRequest) {
        try {
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.GetInfo.class)).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<GetCloudInfoResponse> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.get_info : null);
            if (e11 != null || tPSmartPlugResponse == null) {
                return e11;
            }
            TPSmartPlugCommand.CnCloud.GetInfo getInfo = tPSmartPlugResponse.cnCloud.get_info;
            GetCloudInfoResponse getCloudInfoResponse = new GetCloudInfoResponse();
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
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getCloudInfoResponse);
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_SWITCH;
    }

    public DeviceContext getDeviceContext(String str) {
        k j02 = g.j0(str);
        DeviceContextImpl q10 = b.q(j02);
        if (q10 == null) {
            q10 = new DeviceContextImpl();
        }
        q10.setDeviceState(getDeviceState(j02));
        return q10;
    }

    public DeviceState getDeviceState(k kVar) {
        k b02;
        k b03 = kVar.b0("system");
        if (b03 == null || (b02 = b03.b0("get_sysinfo")) == null) {
            return null;
        }
        SmartPlugDeviceState smartPlugDeviceState = new SmartPlugDeviceState();
        smartPlugDeviceState.setRelayState(Integer.valueOf(b02.Z("relay_state").o()));
        smartPlugDeviceState.setOnTime(Integer.valueOf(b02.Z("on_time").o()));
        smartPlugDeviceState.setActiveMode(b02.Z("active_mode").G());
        smartPlugDeviceState.setFeature(b02.Z("feature").G());
        if (b02.d0("ntc_state")) {
            smartPlugDeviceState.setOverheatState(Integer.valueOf(b02.Z("ntc_state").o()));
        }
        if (b02.d0("relay_mode")) {
            smartPlugDeviceState.setRelayMode(b02.Z("relay_mode").G());
        }
        k b04 = b02.b0("next_action");
        if (b04 != null) {
            NextAction nextAction = new NextAction();
            nextAction.setId(g.O(b04, "id"));
            nextAction.setScheduleTime(g.N(b04, "schd_sec"));
            nextAction.setType(g.N(b04, "type"));
            nextAction.setAction(g.N(b04, h.f54092e));
            smartPlugDeviceState.setNextAction(nextAction);
        }
        Integer valueOf = Integer.valueOf(b02.Z("updating").o());
        smartPlugDeviceState.setUpdating(Boolean.valueOf(valueOf != null && valueOf.intValue() > 0));
        return smartPlugDeviceState;
    }

    public String getDeviceType() {
        return "IOT.SMARTPLUGSWITCH";
    }

    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        try {
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.GetSysInfo.class)).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<GetSystemInfoResponse> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.get_sysinfo : null);
            if (e11 != null) {
                return e11;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, TPSmartPlugUtils.convert(tPSmartPlugResponse.system.get_sysinfo, TPSmartPlugUtils.SUPPORT_FLOATING));
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public IOTResponse<ResetResponse> reset(IOTRequest<ResetRequest> iOTRequest) {
        try {
            TPSmartPlugCommand newSystemCommand = TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.Reset.class);
            newSystemCommand.system.reset.delay = iOTRequest.getData().getDelay();
            newSystemCommand.system.reset.no_reboot = iOTRequest.getData().getNoReboot();
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, newSystemCommand).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<ResetResponse> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.reset : null);
            if (e11 != null) {
                return e11;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ResetResponse());
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public IOTResponse<ScanWiFiResponse> scanWiFi(IOTRequest<ScanWiFiRequest> iOTRequest) {
        try {
            TPSmartPlugCommand newNetIfCommand = TPSmartPlugUtils.newNetIfCommand(TPSmartPlugCommand.NetIf.GetScanInfo.class);
            newNetIfCommand.netif.get_scaninfo.refresh = iOTRequest.getData().getRefresh();
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, newNetIfCommand).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<ScanWiFiResponse> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.netif.get_scaninfo : null);
            if (e11 != null) {
                return e11;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, setScanInfoResponse(tPSmartPlugResponse.netif.get_scaninfo));
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public IOTResponse<SetDeviceAliasResponse> setDeviceAlias(IOTRequest<SetDeviceAliasRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand newSystemCommand = TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.SetDeviceAlias.class);
            newSystemCommand.system.set_dev_alias.alias = iOTRequest.getData().getAlias();
            if (d.C0(iOTRequest)) {
                this.clientManager.l(iOTRequest, newSystemCommand);
            }
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, newSystemCommand).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<SetDeviceAliasResponse> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.set_dev_alias : null);
            if (e11 != null) {
                return e11;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceAliasResponse());
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public IOTResponse<SetDeviceServerResponse> setDeviceServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand newCloudCommand = TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.SetServerUrl.class);
            SetDeviceServerRequest data = iOTRequest.getData();
            newCloudCommand.cnCloud.set_n_server_url.server = data.getDeviceServer();
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, newCloudCommand).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<RES> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.set_n_server_url : null);
            if (e11 == null) {
                e11 = iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceServerResponse());
            }
            if (!TextUtils.isEmpty(data.getSefServer())) {
                setSefServer(iOTRequest);
            }
            setLegacyDeviceServer(iOTRequest);
            return e11;
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public IOTResponse<SetTimeZoneResponse> setTimeZone(IOTRequest<SetTimeZoneRequest> iOTRequest) {
        try {
            d.e(iOTRequest.getData().getTimezoneId(), "SetTimeZoneRequest.timezoneId");
            TPSmartPlugCommand newTimeCommand = TPSmartPlugUtils.newTimeCommand(TPSmartPlugCommand.Time.SetTimeZone.class);
            Calendar instance = Calendar.getInstance();
            newTimeCommand.time.set_timezone.mday = Integer.valueOf(instance.get(5));
            newTimeCommand.time.set_timezone.month = Integer.valueOf(instance.get(2) + 1);
            newTimeCommand.time.set_timezone.year = Integer.valueOf(instance.get(1));
            newTimeCommand.time.set_timezone.hour = Integer.valueOf(instance.get(11));
            newTimeCommand.time.set_timezone.min = Integer.valueOf(instance.get(12));
            newTimeCommand.time.set_timezone.sec = Integer.valueOf(instance.get(13));
            TPTimeZone resolveFromStandardId = TPTimeZone.resolveFromStandardId(iOTRequest.getData().getTimezoneId());
            if (resolveFromStandardId != null) {
                newTimeCommand.time.set_timezone.index = Integer.valueOf(resolveFromStandardId.getId());
            }
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, newTimeCommand).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<SetTimeZoneResponse> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.time.set_timezone : null);
            if (e11 != null) {
                return e11;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetTimeZoneResponse());
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public IOTResponse<SetWiFiInfoResponse> setWiFiInfo(IOTRequest<SetWiFiInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand newNetIfCommand = TPSmartPlugUtils.newNetIfCommand(TPSmartPlugCommand.NetIf.SetStaInfo.class);
            newNetIfCommand.netif.set_stainfo.ssid = iOTRequest.getData().getSsid();
            newNetIfCommand.netif.set_stainfo.key_type = Integer.valueOf(iOTRequest.getData().getKeyType().getId());
            newNetIfCommand.netif.set_stainfo.password = iOTRequest.getData().getPassword();
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, newNetIfCommand).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<SetWiFiInfoResponse> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.netif.set_stainfo : null);
            if (e11 != null) {
                return e11;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetWiFiInfoResponse());
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }

    public IOTResponse<UnbindCloudResponse> unbindCloud(IOTRequest<UnbindCloudRequest> iOTRequest) {
        try {
            TPDeviceResponse e10 = this.clientManager.e(iOTRequest, TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.Unbind.class)).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<UnbindCloudResponse> e11 = f.e(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.unbind : null);
            if (e11 != null) {
                return e11;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new UnbindCloudResponse());
        } catch (Exception e12) {
            return d.r0(iOTRequest, e12);
        }
    }
}
