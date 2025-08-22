package com.tplink.apps.network.kasa.base.devices.smartplug;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.f;
import com.google.gson.k;
import com.tplink.apps.network.kasa.base.client.TPDeviceResponse;
import com.tplink.apps.network.kasa.base.common.DeviceCategory;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.common.DeviceState;
import com.tplink.apps.network.kasa.base.common.NextAction;
import com.tplink.apps.network.kasa.base.devices.common.ClassADeviceState;
import com.tplink.apps.network.kasa.base.devices.common.GetSystemInfoRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetSystemInfoResponse;
import com.tplink.apps.network.kasa.base.devices.common.SmartPlugDeviceState;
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
import java.util.HashMap;
import java.util.List;
import java.util.logging.Logger;

public class TPClassASmartPlug extends TPSmartPlug {
    private static Logger logger = Logger.getLogger(TPClassASmartPlug.class.getName());

    @Nullable
    private DeviceContextImpl getChildDeviceContext(k kVar, DeviceContext deviceContext) {
        if (kVar == null) {
            return null;
        }
        DeviceContextImpl mergeFrom = new DeviceContextImpl().mergeFrom((DeviceContextImpl) deviceContext);
        mergeFrom.setParentDeviceContext(deviceContext);
        mergeFrom.setChildDevices((List<DeviceContext>) null);
        mergeFrom.setIsParent(Boolean.FALSE);
        mergeFrom.setDeviceState(getChildDeviceState(kVar));
        if (kVar.d0("id")) {
            String O = g.O(kVar, "id");
            if (!TextUtils.isEmpty(O)) {
                if (O.length() > 2) {
                    mergeFrom.setDeviceId(O);
                } else {
                    mergeFrom.setDeviceId(deviceContext.getDeviceId() + O);
                }
            }
        }
        if (kVar.d0("alias")) {
            mergeFrom.setDeviceAlias(g.O(kVar, "alias"));
        }
        return mergeFrom;
    }

    private DeviceState getChildDeviceState(k kVar) {
        SmartPlugDeviceState smartPlugDeviceState = new SmartPlugDeviceState();
        smartPlugDeviceState.setOnTime(g.N(kVar, "on_time"));
        smartPlugDeviceState.setRelayState(g.N(kVar, "state"));
        k b02 = kVar.b0("next_action");
        if (b02 != null) {
            NextAction nextAction = new NextAction();
            nextAction.setId(g.O(b02, "id"));
            nextAction.setScheduleTime(g.N(b02, "schd_sec"));
            nextAction.setType(g.N(b02, "type"));
            nextAction.setAction(g.N(b02, h.f54092e));
            smartPlugDeviceState.setNextAction(nextAction);
        }
        return smartPlugDeviceState;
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
        HashMap hashMap = new HashMap();
        f i10 = b.i(j02);
        if (i10 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < i10.size(); i11++) {
                DeviceContextImpl childDeviceContext = getChildDeviceContext(i10.a0(i11).t(), q10);
                if (childDeviceContext != null) {
                    arrayList.add(childDeviceContext);
                    hashMap.put(childDeviceContext.getDeviceId(), Integer.valueOf(i11));
                }
            }
            q10.setChildDevices(arrayList);
        }
        DeviceState deviceState = getDeviceState(j02);
        if (deviceState instanceof ClassADeviceState) {
            ((ClassADeviceState) deviceState).setChildSlotsInfo(hashMap);
        }
        q10.setDeviceState(deviceState);
        return q10;
    }

    public DeviceState getDeviceState(k kVar) {
        k b02;
        k b03 = kVar.b0("system");
        if (b03 == null || (b02 = b03.b0("get_sysinfo")) == null) {
            return null;
        }
        ClassADeviceState classADeviceState = new ClassADeviceState();
        classADeviceState.setNumChildren(Integer.valueOf(b02.Z("child_num").o()));
        return classADeviceState;
    }

    public String getDeviceType() {
        return "IOT.SMARTPLUGSWITCH";
    }

    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        try {
            TPDeviceResponse e10 = this.clientManager.f(iOTRequest, TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.GetSysInfo.class), false).e();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(e10.getResponse());
            IOTResponse<GetSystemInfoResponse> checkError = TPSmartPlugUtils.checkError(iOTRequest, e10, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.get_sysinfo : null);
            if (checkError != null || tPSmartPlugResponse == null) {
                return checkError;
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, TPSmartPlugUtils.convertWithChildren(tPSmartPlugResponse.system.get_sysinfo));
        } catch (Exception e11) {
            return d.r0(iOTRequest, e11);
        }
    }
}
