package com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch;

import com.tplink.apps.network.kasa.base.client.TPDeviceResponse;
import com.tplink.apps.network.kasa.base.devices.common.LightState;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.response.IOTResponseStatus;
import com.tplink.apps.network.kasa.util.g;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TPDimmableSmartSwitchUtils {
    private static final double LOCATION_DIVISOR = 10000.0d;
    private static Logger logger = Logger.getLogger(TPDimmableSmartSwitchUtils.class.getName());

    private TPDimmableSmartSwitchUtils() {
    }

    public static IOTResponse checkError(IOTRequest iOTRequest, TPDeviceResponse tPDeviceResponse) {
        Exception exception;
        IOTResponse cloudResponse = tPDeviceResponse.getCloudResponse();
        if (tPDeviceResponse.getException() != null) {
            exception = tPDeviceResponse.getException();
        } else if (cloudResponse != null && cloudResponse.getException() != null) {
            exception = cloudResponse.getException();
        } else if (cloudResponse == null || cloudResponse.getStatus() == IOTResponseStatus.SUCCESS) {
            return null;
        } else {
            return iOTRequest.clone(cloudResponse.getErrorCode().intValue(), cloudResponse.getMsg());
        }
        return iOTRequest.clone(exception);
    }

    public static IOTResponse checkError(IOTRequest iOTRequest, TPDeviceResponse tPDeviceResponse, TPDimmableSmartSwitchCommand.Method method) {
        IOTResponse checkError = checkError(iOTRequest, tPDeviceResponse);
        return checkError == null ? checkError(iOTRequest, method) : checkError;
    }

    public static IOTResponse checkError(IOTRequest iOTRequest, TPDimmableSmartSwitchCommand.Method method) {
        if (method == null) {
            IOTResponse clone = iOTRequest.clone(IOTResponseStatus.FAILED, null);
            clone.setMsg("failed to resolve command");
            return clone;
        } else if (method.err_code.intValue() != 0) {
            return iOTRequest.clone(method.err_code.intValue(), method.err_msg);
        } else {
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x00a5, code lost:
        if (r1.intValue() == 1) goto L_0x00a9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.tplink.apps.network.kasa.base.devices.common.SmartDimmerGetSystemInfoResponse convert(com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand.System.GetSysInfo r5) {
        /*
            com.tplink.apps.network.kasa.base.devices.common.SmartDimmerGetSystemInfoResponse r0 = new com.tplink.apps.network.kasa.base.devices.common.SmartDimmerGetSystemInfoResponse
            r0.<init>()
            java.lang.String r1 = r5.active_mode
            r0.setActiveMode(r1)
            java.lang.String r1 = r5.feature
            r0.setFeature(r1)
            java.lang.Integer r1 = r5.relay_state
            r0.setRelayState(r1)
            java.lang.String r1 = r5.alias
            r0.setAlias(r1)
            java.lang.String r1 = r5.deviceId
            r0.setDeviceId(r1)
            java.lang.String r1 = r5.dev_name
            r0.setDeviceName(r1)
            java.lang.String r1 = r5.fwId
            r0.setFirmwareId(r1)
            java.lang.String r1 = r5.hwId
            r0.setHardwareId(r1)
            java.lang.String r1 = r5.hw_ver
            r0.setHardwareVersion(r1)
            java.lang.String r1 = r5.icon_hash
            r0.setIconHash(r1)
            java.lang.Integer r1 = r5.led_off
            r0.setLedOff(r1)
            java.lang.String r1 = r5.mac
            r0.setMac(r1)
            java.lang.String r1 = r5.model
            r0.setModel(r1)
            java.lang.String r1 = r5.oemId
            r0.setOemId(r1)
            java.lang.Integer r1 = r5.on_time
            r0.setOnTime(r1)
            java.lang.Integer r1 = r5.rssi
            r0.setRssi(r1)
            java.lang.String r1 = r5.sw_ver
            r0.setSoftwareVersion(r1)
            java.lang.Integer r1 = r5.latitude_i
            double r1 = r1.doubleValue()
            r3 = 4666723172467343360(0x40c3880000000000, double:10000.0)
            double r1 = r1 / r3
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r0.setLatitude(r1)
            java.lang.Integer r1 = r5.longitude_i
            double r1 = r1.doubleValue()
            double r1 = r1 / r3
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r0.setLongitude(r1)
            java.lang.Integer r1 = r5.brightness
            r0.setBrightness(r1)
            java.lang.Integer r1 = r5.led_off
            r0.setLedOff(r1)
            java.util.List<com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$PreferredState> r1 = r5.preferred_state
            java.util.List r1 = copyFrom(r1)
            r0.setPreferredStates(r1)
            java.lang.String r1 = r5.type
            if (r1 == 0) goto L_0x0095
            r0.setType(r1)
        L_0x0095:
            java.lang.String r1 = r5.mic_type
            if (r1 == 0) goto L_0x009c
            r0.setType(r1)
        L_0x009c:
            java.lang.Integer r1 = r5.updating
            if (r1 == 0) goto L_0x00a8
            int r1 = r1.intValue()
            r2 = 1
            if (r1 != r2) goto L_0x00a8
            goto L_0x00a9
        L_0x00a8:
            r2 = 0
        L_0x00a9:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            r0.setUpdating(r1)
            com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$System$NextAction r1 = r5.next_action
            if (r1 == 0) goto L_0x0101
            com.tplink.apps.network.kasa.base.common.NextAction r1 = new com.tplink.apps.network.kasa.base.common.NextAction
            r1.<init>()
            r0.setNextAction(r1)
            com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$System$NextAction r2 = r5.next_action
            java.lang.String r2 = r2.f44175id
            r1.setId(r2)
            com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$System$NextAction r2 = r5.next_action
            java.lang.Integer r2 = r2.type
            r1.setType(r2)
            com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$System$NextAction r2 = r5.next_action
            java.lang.Integer r2 = r2.action
            r1.setAction(r2)
            com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$System$NextAction r2 = r5.next_action
            java.lang.Integer r2 = r2.schd_time
            r1.setScheduleTime(r2)
            com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$System$NextAction r2 = r5.next_action
            com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$DimmerState r2 = r2.dimmer
            if (r2 == 0) goto L_0x0101
            com.tplink.apps.network.kasa.base.devices.common.LightState r2 = new com.tplink.apps.network.kasa.base.devices.common.LightState
            r2.<init>()
            com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$System$NextAction r3 = r5.next_action
            com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$DimmerState r3 = r3.dimmer
            java.lang.Integer r3 = r3.on_off
            r2.setRelayState(r3)
            com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$System$NextAction r3 = r5.next_action
            com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$DimmerState r3 = r3.dimmer
            java.lang.Integer r3 = r3.brightness
            r2.setBrightness(r3)
            com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$System$NextAction r3 = r5.next_action
            com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$DimmerState r3 = r3.dimmer
            java.lang.Integer r3 = r3.transition_period
            r2.setTransitionPeriod(r3)
            r1.setData(r2)
        L_0x0101:
            java.lang.Integer r5 = r5.lnk_on
            if (r5 == 0) goto L_0x0108
            r0.setLnkOn(r5)
        L_0x0108:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchUtils.convert(com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand$System$GetSysInfo):com.tplink.apps.network.kasa.base.devices.common.SmartDimmerGetSystemInfoResponse");
    }

    private static List<LightState> copyFrom(List<TPDimmableSmartSwitchCommand.PreferredState> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (TPDimmableSmartSwitchCommand.PreferredState next : list) {
                if (next != null) {
                    LightState lightState = new LightState();
                    lightState.setIndex(next.index);
                    lightState.setBrightness(next.brightness);
                    arrayList.add(lightState);
                }
            }
        }
        return arrayList;
    }

    public static TPDimmableSmartSwitchCommand getTPDimmableSmartSwitchResponse(String str) {
        if (str != null) {
            return (TPDimmableSmartSwitchCommand) g.x(str, TPDimmableSmartSwitchCommand.class);
        }
        return null;
    }

    public static TPDimmableSmartSwitchCommand newCommand(Class cls, Class cls2) throws Exception {
        return new TPDimmableSmartSwitchCommand((TPDimmableSmartSwitchCommand.Module) cls2.getConstructor(new Class[]{cls}).newInstance(new Object[]{(TPDimmableSmartSwitchCommand.Method) cls.getConstructor(new Class[0]).newInstance(new Object[0])}));
    }

    public static TPDimmableSmartSwitchCommand newDimmerCommand(Class cls) {
        try {
            return newCommand(cls, TPDimmableSmartSwitchCommand.Dimmer.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPDimmableSmartSwitchCommand newScheduleCommand(Class cls) {
        try {
            return newCommand(cls, TPDimmableSmartSwitchCommand.Schedule.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPDimmableSmartSwitchCommand newSystemCommand(Class cls) {
        try {
            return newCommand(cls, TPDimmableSmartSwitchCommand.System.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }
}
