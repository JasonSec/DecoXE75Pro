package com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch;

import com.google.gson.f;
import com.google.gson.k;
import com.tplink.apps.network.kasa.base.client.TPDeviceResponse;
import com.tplink.apps.network.kasa.base.common.DeviceCategory;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.common.DeviceState;
import com.tplink.apps.network.kasa.base.common.NextAction;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllScheduledEventsRequest;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllScheduledEventsResponse;
import com.tplink.apps.network.kasa.base.devices.common.GetSystemInfoRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetSystemInfoResponse;
import com.tplink.apps.network.kasa.base.devices.common.LightState;
import com.tplink.apps.network.kasa.base.devices.common.ResetDimmerSettingsRequest;
import com.tplink.apps.network.kasa.base.devices.common.ResetDimmerSettingsResponse;
import com.tplink.apps.network.kasa.base.devices.common.SmartDimmerDeviceState;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl.CalibrateBrightnessRequest;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl.CalibrateBrightnessResponse;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl.GetDimmerParameterRequest;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl.GetDimmerParameterResponse;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl.TestDimmerCalibrationRequest;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl.TestDimmerCalibrationResponse;
import com.tplink.apps.network.kasa.base.devices.smartplug.TPSmartPlug;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.response.IOTResponseStatus;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import com.tplink.apps.network.kasa.discovery.common.b;
import com.tplink.apps.network.kasa.util.d;
import com.tplink.apps.network.kasa.util.g;
import com.tplink.lib.networktoolsbox.common.utils.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TPDimmableSmartSwitch extends AbstractDimmableSmartSwitch<TPSmartPlug> {
    private List<LightState> getPreferredStates(f fVar) {
        ArrayList arrayList = new ArrayList();
        if (fVar != null) {
            for (int i10 = 0; i10 < fVar.size(); i10++) {
                LightState lightState = new LightState();
                k t10 = fVar.a0(i10).t();
                lightState.setIndex(Integer.valueOf(t10.Z("index").o()));
                lightState.setBrightness(Integer.valueOf(t10.Z("brightness").o()));
                arrayList.add(lightState);
            }
            Collections.sort(arrayList, new Comparator<LightState>() {
                public int compare(LightState lightState, LightState lightState2) {
                    return lightState.getIndex().intValue() - lightState2.getIndex().intValue();
                }
            });
        }
        return arrayList;
    }

    private void setLightState(k kVar, NextAction nextAction) {
        k b02 = kVar.b0("dimmer");
        if (b02 != null) {
            LightState lightState = new LightState();
            if (b02.d0("on_off")) {
                lightState.setRelayState(Integer.valueOf(b02.Z("on_off").o()));
            }
            if (b02.d0("brightness")) {
                lightState.setBrightness(Integer.valueOf(b02.Z("brightness").o()));
            }
            if (b02.d0("transition_period")) {
                lightState.setTransitionPeriod(Integer.valueOf(b02.Z("transition_period").o()));
            }
            nextAction.setData(lightState);
        }
    }

    public IOTResponse<CalibrateBrightnessResponse> calibrateBrightness(IOTRequest<CalibrateBrightnessRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDimmableSmartSwitchCommand newDimmerCommand = TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.CalibrateBrightness.class);
            if (newDimmerCommand != null) {
                newDimmerCommand.dimmer.calibrate_brightness.minThreshold = iOTRequest.getData().getMinThreshold();
            }
            TPDeviceResponse e10 = this.clientManager.b(iOTRequest, newDimmerCommand).e();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(e10.getResponse());
            IOTResponse<CalibrateBrightnessResponse> d10 = com.tplink.apps.network.kasa.base.client.f.d(iOTRequest, e10, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.calibrate_brightness : null);
            if (d10 != null) {
                return d10;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new CalibrateBrightnessResponse());
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse e10 = this.clientManager.b(iOTRequest, TPDimmableSmartSwitchUtils.newScheduleCommand(TPDimmableSmartSwitchCommand.Schedule.DeleteAllRules.class)).e();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(e10.getResponse());
            IOTResponse<DeleteAllScheduledEventsResponse> d10 = com.tplink.apps.network.kasa.base.client.f.d(iOTRequest, e10, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.schedule.delete_all_rules : null);
            return d10 == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteAllScheduledEventsResponse()) : d10;
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_DIMMER_SWITCH;
    }

    public DeviceContext getDeviceContext(String str) {
        k j02 = g.j0(str);
        DeviceContextImpl q10 = b.q(j02);
        if (q10 != null) {
            q10.setDeviceState(getDeviceState(j02));
        }
        return q10;
    }

    /* access modifiers changed from: protected */
    public DeviceState getDeviceState(k kVar) {
        k b02;
        DeviceState deviceState = ((TPSmartPlug) this.smartDevice).getDeviceState(kVar);
        SmartDimmerDeviceState smartDimmerDeviceState = new SmartDimmerDeviceState();
        smartDimmerDeviceState.merge(deviceState);
        k b03 = kVar.b0("system");
        if (b03 == null || (b02 = b03.b0("get_sysinfo")) == null) {
            return smartDimmerDeviceState;
        }
        if (b02.d0("brightness")) {
            smartDimmerDeviceState.setBrightness(Integer.valueOf(b02.Z("brightness").o()));
        }
        if (b02.d0("led_off")) {
            smartDimmerDeviceState.setLedStatus(Integer.valueOf(b02.Z("led_off").o() == 0 ? 1 : 0));
        }
        if (b02.d0("preferred_state")) {
            smartDimmerDeviceState.setPreferredStates(getPreferredStates(b02.a0("preferred_state")));
        }
        k b04 = b02.b0("next_action");
        if (b04 != null) {
            NextAction nextAction = new NextAction();
            nextAction.setId(g.O(b04, "id"));
            nextAction.setScheduleTime(g.N(b04, "schd_time"));
            nextAction.setType(g.N(b04, "type"));
            nextAction.setAction(g.N(b04, h.f54092e));
            if (b04.d0("dimmer")) {
                setLightState(b04, nextAction);
            }
            smartDimmerDeviceState.setNextAction(nextAction);
        }
        return smartDimmerDeviceState;
    }

    public String getDeviceType() {
        return "IOT.SMARTPLUGSWITCH";
    }

    public IOTResponse<GetDimmerParameterResponse> getDimmerParameter(IOTRequest<GetDimmerParameterRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse e10 = this.clientManager.b(iOTRequest, TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.GetDimmerParameters.class)).e();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(e10.getResponse());
            IOTResponse<GetDimmerParameterResponse> d10 = com.tplink.apps.network.kasa.base.client.f.d(iOTRequest, e10, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.get_dimmer_parameters : null);
            if (d10 != null || tPDimmableSmartSwitchResponse == null) {
                return d10;
            }
            TPDimmableSmartSwitchCommand.Dimmer.GetDimmerParameters getDimmerParameters = tPDimmableSmartSwitchResponse.dimmer.get_dimmer_parameters;
            GetDimmerParameterResponse getDimmerParameterResponse = new GetDimmerParameterResponse();
            getDimmerParameterResponse.setBulbType(getDimmerParameters.bulb_type);
            getDimmerParameterResponse.setFadeOffTime(getDimmerParameters.fadeOffTime);
            getDimmerParameterResponse.setFadeOnTime(getDimmerParameters.fadeOnTime);
            getDimmerParameterResponse.setGentleOffTime(getDimmerParameters.gentleOffTime);
            getDimmerParameterResponse.setGentleOnTime(getDimmerParameters.gentleOnTime);
            getDimmerParameterResponse.setMinimumThreshold(getDimmerParameters.minThreshold);
            getDimmerParameterResponse.setRampRate(getDimmerParameters.rampRate);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDimmerParameterResponse);
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public Class<TPSmartPlug> getGenericClass() {
        return TPSmartPlug.class;
    }

    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        try {
            TPDeviceResponse e10 = this.clientManager.b(iOTRequest, TPDimmableSmartSwitchUtils.newSystemCommand(TPDimmableSmartSwitchCommand.System.GetSysInfo.class)).e();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(e10.getResponse());
            IOTResponse<GetSystemInfoResponse> checkError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, e10, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.system.get_sysinfo : null);
            if (checkError != null || tPDimmableSmartSwitchResponse == null) {
                return checkError;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, TPDimmableSmartSwitchUtils.convert(tPDimmableSmartSwitchResponse.system.get_sysinfo));
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<ResetDimmerSettingsResponse> resetDimmerSettings(IOTRequest<ResetDimmerSettingsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse e10 = this.clientManager.b(iOTRequest, TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.ResetDimmerSettings.class)).e();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(e10.getResponse());
            IOTResponse<ResetDimmerSettingsResponse> d10 = com.tplink.apps.network.kasa.base.client.f.d(iOTRequest, e10, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.reset_dimmer_settings : null);
            if (d10 != null) {
                return d10;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ResetDimmerSettingsResponse());
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }

    public IOTResponse<TestDimmerCalibrationResponse> testDimmerCalibration(IOTRequest<TestDimmerCalibrationRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDimmableSmartSwitchCommand newDimmerCommand = TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.TestDimmerCalibration.class);
            TestDimmerCalibrationRequest data = iOTRequest.getData();
            if (!(data == null || newDimmerCommand == null)) {
                newDimmerCommand.dimmer.test_dimmer_calibration.delay = Integer.valueOf(g.D(data.getDelay(), 0));
                newDimmerCommand.dimmer.test_dimmer_calibration.duration = Integer.valueOf(g.D(data.getDuration(), 0));
            }
            TPDeviceResponse e10 = this.clientManager.b(iOTRequest, newDimmerCommand).e();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(e10.getResponse());
            IOTResponse<TestDimmerCalibrationResponse> d10 = com.tplink.apps.network.kasa.base.client.f.d(iOTRequest, e10, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.test_dimmer_calibration : null);
            if (d10 != null) {
                return d10;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new CalibrateBrightnessResponse());
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }
}
