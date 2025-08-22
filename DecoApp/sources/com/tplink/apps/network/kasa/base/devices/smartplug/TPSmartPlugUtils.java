package com.tplink.apps.network.kasa.base.devices.smartplug;

import com.tplink.apps.network.kasa.base.client.TPDeviceResponse;
import com.tplink.apps.network.kasa.base.common.NextAction;
import com.tplink.apps.network.kasa.base.devices.common.SmartPlugSystemInfoResponse;
import com.tplink.apps.network.kasa.base.devices.smartplug.TPSmartPlugCommand;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.response.IOTResponseStatus;
import com.tplink.apps.network.kasa.util.g;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TPSmartPlugUtils {
    private static final int ID_SIZE = 2;
    public static final String NOT_SUPPORT_FLOATING = "not_support_floating";
    public static final String SUPPORT_FLOATING = "support_floating";
    private static Logger logger = Logger.getLogger(TPSmartPlugUtils.class.getName());

    private TPSmartPlugUtils() {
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

    public static IOTResponse checkError(IOTRequest iOTRequest, TPDeviceResponse tPDeviceResponse, TPSmartPlugCommand.Method method) {
        IOTResponse checkError = checkError(iOTRequest, tPDeviceResponse);
        return checkError == null ? checkError(iOTRequest, method) : checkError;
    }

    public static IOTResponse checkError(IOTRequest iOTRequest, TPSmartPlugCommand.Method method) {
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

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00b5, code lost:
        if (r6.intValue() == 1) goto L_0x00b9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x00a2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.tplink.apps.network.kasa.base.devices.common.SmartPlugSystemInfoResponse convert(com.tplink.apps.network.kasa.base.devices.smartplug.TPSmartPlugCommand.System.GetSysInfo r5, java.lang.String r6) {
        /*
            com.tplink.apps.network.kasa.base.devices.common.SmartPlugSystemInfoResponse r0 = new com.tplink.apps.network.kasa.base.devices.common.SmartPlugSystemInfoResponse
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
            java.lang.String r1 = r5.tid
            r0.setTerminalId(r1)
            java.lang.Integer r1 = r5.ntc_state
            r0.setOverheatState(r1)
            java.lang.String r1 = "not_support_floating"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L_0x008e
            java.lang.Integer r6 = r5.latitude_i
            double r1 = r6.doubleValue()
            r3 = 4666723172467343360(0x40c3880000000000, double:10000.0)
            double r1 = r1 / r3
            java.lang.Double r6 = java.lang.Double.valueOf(r1)
            r0.setLatitude(r6)
            java.lang.Integer r6 = r5.longitude_i
            double r1 = r6.doubleValue()
            double r1 = r1 / r3
            java.lang.Double r6 = java.lang.Double.valueOf(r1)
        L_0x008a:
            r0.setLongitude(r6)
            goto L_0x009e
        L_0x008e:
            java.lang.String r1 = "support_floating"
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L_0x009e
            java.lang.Double r6 = r5.latitude
            r0.setLatitude(r6)
            java.lang.Double r6 = r5.longitude
            goto L_0x008a
        L_0x009e:
            java.lang.String r6 = r5.type
            if (r6 == 0) goto L_0x00a5
            r0.setType(r6)
        L_0x00a5:
            java.lang.String r6 = r5.mic_type
            if (r6 == 0) goto L_0x00ac
            r0.setType(r6)
        L_0x00ac:
            java.lang.Integer r6 = r5.updating
            if (r6 == 0) goto L_0x00b8
            int r6 = r6.intValue()
            r1 = 1
            if (r6 != r1) goto L_0x00b8
            goto L_0x00b9
        L_0x00b8:
            r1 = 0
        L_0x00b9:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r1)
            r0.setUpdating(r6)
            java.lang.Integer r5 = r5.lnk_on
            if (r5 == 0) goto L_0x00c7
            r0.setLnkOn(r5)
        L_0x00c7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.base.devices.smartplug.TPSmartPlugUtils.convert(com.tplink.apps.network.kasa.base.devices.smartplug.TPSmartPlugCommand$System$GetSysInfo, java.lang.String):com.tplink.apps.network.kasa.base.devices.common.SmartPlugSystemInfoResponse");
    }

    private static SmartPlugSystemInfoResponse convertChild(TPSmartPlugCommand.System.GetSysInfo getSysInfo, TPSmartPlugCommand.Child child) {
        String str;
        SmartPlugSystemInfoResponse convert = convert(getSysInfo, NOT_SUPPORT_FLOATING);
        convert.setAlias(child.alias);
        convert.setRelayState(child.state);
        convert.setOnTime(child.on_time);
        if (child.next_action != null) {
            NextAction nextAction = new NextAction();
            convert.setNextAction(nextAction);
            nextAction.setId(child.next_action.f44179id);
            nextAction.setType(child.next_action.type);
            nextAction.setAction(child.next_action.action);
            nextAction.setScheduleTime(child.next_action.schd_time);
        }
        String str2 = child.f44178id;
        if (str2 == null || str2.length() <= 2) {
            str = getSysInfo.deviceId + child.f44178id;
        } else {
            str = child.f44178id;
        }
        convert.setDeviceId(str);
        return convert;
    }

    public static SmartPlugSystemInfoResponse convertWithChildren(TPSmartPlugCommand.System.GetSysInfo getSysInfo) {
        SmartPlugSystemInfoResponse convert = convert(getSysInfo, NOT_SUPPORT_FLOATING);
        convert.setNumChildren(getSysInfo.child_num);
        if (getSysInfo.children != null) {
            ArrayList arrayList = new ArrayList();
            for (TPSmartPlugCommand.Child convertChild : getSysInfo.children) {
                arrayList.add(convertChild(getSysInfo, convertChild));
            }
            convert.setChildSystemInfoResponses(arrayList);
        }
        return convert;
    }

    public static TPSmartPlugCommand getTPSmartPlugResponse(String str) {
        if (str != null) {
            return (TPSmartPlugCommand) g.x(str, TPSmartPlugCommand.class);
        }
        return null;
    }

    public static TPSmartPlugCommand newAntiTheftCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.AntiTheft.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPSmartPlugCommand newCloudCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.CnCloud.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPSmartPlugCommand newCommand(Class cls, Class cls2) throws Exception {
        return new TPSmartPlugCommand((TPSmartPlugCommand.Module) cls2.getConstructor(new Class[]{cls}).newInstance(new Object[]{(TPSmartPlugCommand.Method) cls.getConstructor(new Class[0]).newInstance(new Object[0])}));
    }

    public static TPSmartPlugCommand newCountDownCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.CountDown.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPSmartPlugCommand newEMeterCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.EMeter.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPSmartPlugCommand newNetIfCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.NetIf.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPSmartPlugCommand newScheduleCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.Schedule.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPSmartPlugCommand newSystemCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.System.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPSmartPlugCommand newTimeCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.Time.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }
}
