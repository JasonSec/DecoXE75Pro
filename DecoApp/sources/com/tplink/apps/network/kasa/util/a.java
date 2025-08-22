package com.tplink.apps.network.kasa.util;

import android.util.Log;
import androidx.annotation.Nullable;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.common.DeviceRegistry;
import com.tplink.apps.network.kasa.base.common.DeviceState;
import com.tplink.apps.network.kasa.base.common.Protocol;
import com.tplink.apps.network.kasa.base.devices.common.LightDeviceState;
import com.tplink.apps.network.kasa.base.devices.common.LightMode;
import com.tplink.apps.network.kasa.base.devices.common.LightState;
import com.tplink.apps.network.kasa.base.devices.common.SmartDimmerDeviceState;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.response.IOTResponseStatus;
import java.util.List;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f44283a = "a";

    public static boolean a(DeviceContext deviceContext, IOTResponse iOTResponse) {
        return deviceContext.getProtocol() != null && deviceContext.getProtocol() == Protocol.UDP && iOTResponse != null && "failed to resolve command".equalsIgnoreCase(iOTResponse.getMsg()) && iOTResponse.getErrorCode() == null && iOTResponse.getException() == null && iOTResponse.getStatus() != null && iOTResponse.getStatus() == IOTResponseStatus.FAILED;
    }

    public static <T extends DeviceState> T b(@Nullable DeviceContext deviceContext, Class<T> cls) {
        if (deviceContext == null || deviceContext.getDeviceState() == null) {
            return null;
        }
        try {
            T deviceState = deviceContext.getDeviceState();
            if (cls.isInstance(deviceState)) {
                return deviceState;
            }
            return null;
        } catch (ClassCastException e10) {
            td.a.g(f44283a, Log.getStackTraceString(e10));
            return null;
        }
    }

    public static boolean c(String str) {
        if (str == null) {
            return false;
        }
        return DeviceRegistry.Light.KL430.equals(str) || DeviceRegistry.Light.KL400L5.equals(str) || DeviceRegistry.Light.KL400L10.equals(str) || DeviceRegistry.Light.KL400L20.equals(str) || DeviceRegistry.Light.KL420L5.equals(str) || DeviceRegistry.Light.KL420L10.equals(str);
    }

    public static boolean d(LightState lightState) {
        if (lightState == null) {
            return false;
        }
        if (LightMode.LIGHTING_EFFECT.equals(lightState.getMode())) {
            return true;
        }
        return lightState.getLightingEffectState() != null && lightState.getLightingEffectState().isOn();
    }

    public static boolean e(String str) {
        if (str == null) {
            return false;
        }
        return DeviceRegistry.SmartPlug.HS220.equalsIgnoreCase(str) || DeviceRegistry.SmartPlug.KS230.equalsIgnoreCase(str) || DeviceRegistry.SmartPlug.KS220.equalsIgnoreCase(str) || DeviceRegistry.SmartPlug.KS220M.equalsIgnoreCase(str) || DeviceRegistry.SmartPlug.ES20M.equalsIgnoreCase(str);
    }

    public static List<LightState> f(DeviceContext deviceContext) {
        SmartDimmerDeviceState smartDimmerDeviceState;
        if (deviceContext == null) {
            return null;
        }
        if (deviceContext.getDeviceState() instanceof LightDeviceState) {
            LightDeviceState lightDeviceState = (LightDeviceState) b(deviceContext, LightDeviceState.class);
            if (lightDeviceState == null) {
                return null;
            }
            return lightDeviceState.getPreferredState();
        } else if (!(deviceContext.getDeviceState() instanceof SmartDimmerDeviceState) || (smartDimmerDeviceState = (SmartDimmerDeviceState) b(deviceContext, SmartDimmerDeviceState.class)) == null) {
            return null;
        } else {
            return smartDimmerDeviceState.getPreferredStates();
        }
    }
}
