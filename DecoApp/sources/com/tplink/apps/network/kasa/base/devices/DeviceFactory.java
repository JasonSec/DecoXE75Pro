package com.tplink.apps.network.kasa.base.devices;

import android.text.TextUtils;
import android.util.Log;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.exceptions.InvalidRequestException;
import com.tplink.apps.network.kasa.base.exceptions.UnknownDeviceException;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.discovery.common.b;
import com.tplink.apps.network.kasa.util.g;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import ob.a;
import td.a;

public class DeviceFactory {
    private static final String DEVICE_KEY = "%s";
    private static Map<String, Constructor> deviceConstructors = new HashMap();
    private static Map<String, SmartDevice> devices = new HashMap();
    private static Set<String> devicesUsingTerminalID = new HashSet();
    private static Map<String, Set<String>> registeredDevicesTypes = new LinkedHashMap();

    static {
        initDeviceTypes();
    }

    private DeviceFactory() {
    }

    private static void addDeviceUsingTerminalID(String str, String str2) {
        String prepareDeviceType = prepareDeviceType(str, str2);
        if (!TextUtils.isEmpty(prepareDeviceType)) {
            devicesUsingTerminalID.add(prepareDeviceType);
        }
    }

    private static void addToRegisteredDeviceTypes(String str, String str2) {
        Set set = registeredDevicesTypes.get(str);
        if (set == null) {
            set = new LinkedHashSet();
            registeredDevicesTypes.put(str, set);
        }
        set.add(str2);
    }

    public static boolean deviceUsesTerminalID(String str, String str2) {
        String prepareDeviceType = prepareDeviceType(str, str2);
        if (TextUtils.isEmpty(prepareDeviceType)) {
            return false;
        }
        return devicesUsingTerminalID.contains(prepareDeviceType);
    }

    private static String getDevicesCacheKey(String str) {
        return String.format(DEVICE_KEY, new Object[]{prepareDeviceType(str, (String) null)});
    }

    public static String getModel(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        String hardwareVersion = deviceContext.getHardwareVersion();
        String model = deviceContext.getModel();
        if (g.Z(model)) {
            model = deviceContext.getDeviceModel();
        }
        if (g.Z(model)) {
            return null;
        }
        return b.a(model, hardwareVersion);
    }

    public static String getModule(String str, String str2) {
        return ((AbstractSmartDevice) resolve(str, str2)).getModule();
    }

    private static void initDeviceTypes() {
        try {
            Iterator<Device> it2 = new DeviceUtil().getAllDevices().iterator();
            while (it2.hasNext()) {
                Device next = it2.next();
                String deviceType = next.getDeviceType();
                String model = next.getModel();
                registerDeviceType(deviceType, model, next.getImplementation());
                if (g.J(Boolean.valueOf(next.getUseTerminalID()), false)) {
                    addDeviceUsingTerminalID(deviceType, model);
                }
            }
        } catch (Exception unused) {
            throw new RuntimeException("Device Factory could not be initialized");
        }
    }

    public static boolean isAvailable(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        String model = getModel(deviceContext);
        String b10 = b.b(deviceContext.getDeviceType());
        if (g.X(model, b10)) {
            return false;
        }
        if (isAvailable(b10, model)) {
            return true;
        }
        DeviceContext parentDeviceContext = deviceContext.getParentDeviceContext();
        if (parentDeviceContext != null) {
            return isAvailable(parentDeviceContext);
        }
        return false;
    }

    private static boolean isAvailable(String str, String str2) {
        try {
            String prepareDeviceType = prepareDeviceType(str, str2);
            if (prepareDeviceType == null) {
                return false;
            }
            Constructor constructor = deviceConstructors.get(prepareDeviceType);
            return (constructor != null || g.Z(str2)) ? constructor != null : isAvailable(str, (String) null);
        } catch (Exception unused) {
            return false;
        }
    }

    public static String prepareDeviceType(String str, String str2) {
        if (g.Z(str)) {
            return null;
        }
        if (!g.Z(str2)) {
            str = str + com.alibaba.android.arouter.utils.b.f17338h + str2;
        }
        return str.trim().toLowerCase();
    }

    public static void registerDeviceType(String str, String str2, String str3) {
        addToRegisteredDeviceTypes(str, str2);
        String prepareDeviceType = prepareDeviceType(str, str2);
        if (deviceConstructors.get(prepareDeviceType) == null) {
            try {
                deviceConstructors.put(prepareDeviceType, Class.forName(str3).getConstructor(new Class[0]));
            } catch (Exception e10) {
                a.b(e10);
            }
        }
    }

    @Deprecated
    public static SmartDevice resolve(DeviceContext deviceContext) throws UnknownDeviceException {
        return resolve(new IOTRequest(), deviceContext);
    }

    public static SmartDevice resolve(IOTRequest iOTRequest, DeviceContext deviceContext) throws UnknownDeviceException {
        String model = getModel(deviceContext);
        Log.d("DeviceFactory", a.e.f49635i + model);
        String b10 = b.b(deviceContext.getDeviceType());
        Log.d("DeviceFactory", "deviceType" + b10);
        return resolve(iOTRequest.getRequestId(), b10, model);
    }

    @Deprecated
    public static SmartDevice resolve(String str, String str2) throws UnknownDeviceException {
        return resolve(g.z(), str, str2);
    }

    @Deprecated
    public static SmartDevice resolve(String str, String str2, String str3) throws UnknownDeviceException {
        try {
            String prepareDeviceType = prepareDeviceType(str2, str3);
            if (prepareDeviceType != null) {
                SmartDevice smartDevice = devices.get(getDevicesCacheKey(prepareDeviceType));
                if (smartDevice != null) {
                    return smartDevice;
                }
                Constructor constructor = deviceConstructors.get(prepareDeviceType);
                if (constructor == null && !g.Z(str3)) {
                    return resolve(str2, (String) null);
                }
                if (constructor != null) {
                    try {
                        smartDevice = (SmartDevice) constructor.newInstance(new Object[0]);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    if (smartDevice != null) {
                        devices.put(getDevicesCacheKey(prepareDeviceType), smartDevice);
                        return smartDevice;
                    }
                    throw new UnknownDeviceException("Unable to resolve implementation.");
                }
                throw new UnknownDeviceException("Unable to resolve implementation.");
            }
            throw new InvalidRequestException("deviceType is required to resolve the device client and cannot be empty.");
        } catch (UnknownDeviceException unused) {
            throw new UnknownDeviceException("DeviceFactory: Could not find any registered implementation for DeviceType: " + str2 + ", Model: " + str3);
        }
    }
}
