package com.tplink.apps.network.kasa.base.devices;

import com.tplink.apps.network.kasa.base.common.DeviceRegistry;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import ob.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006J\u0018\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0002J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¨\u0006\f"}, d2 = {"Lcom/tplink/apps/network/kasa/base/devices/DeviceUtil;", "", "()V", "getAllDevices", "Ljava/util/ArrayList;", "Lcom/tplink/apps/network/kasa/base/devices/Device;", "Lkotlin/collections/ArrayList;", "getDeviceList", "resolve", "deviceType", "", "model", "kasa_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceUtil {
    private final ArrayList<Device> getDeviceList() {
        ArrayList<Device> arrayList = new ArrayList<>();
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.LB100));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.LB110));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.LB120));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.LB130));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.KL110));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.KL110B));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.KL120));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.KL125));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.KL130));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.KL130B));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.KL135));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.LB200));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.LB230));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.KL50));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.KL50B));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.KL60));
        arrayList.add(new WifiSmartBulb(DeviceRegistry.Light.KL60B));
        arrayList.add(new WifiSmartPlug(DeviceRegistry.SmartPlug.HS100));
        arrayList.add(new WifiSmartPlug(DeviceRegistry.SmartPlug.HS110));
        arrayList.add(new WifiSmartPlug(DeviceRegistry.SmartPlug.HS103));
        arrayList.add(new WifiSmartPlug(DeviceRegistry.SmartPlug.EP10));
        arrayList.add(new WifiSmartPlug(DeviceRegistry.SmartPlug.EP25));
        arrayList.add(new WifiSmartPlug(DeviceRegistry.SmartPlug.HS105));
        arrayList.add(new WifiSmartPlug(DeviceRegistry.SmartPlug.KP100));
        arrayList.add(new WifiSmartPlug(DeviceRegistry.SmartPlug.KP105));
        arrayList.add(new WifiSmartPlug(DeviceRegistry.SmartPlug.KP125));
        arrayList.add(new WifiSmartPlug(DeviceRegistry.SmartPlug.KP115));
        arrayList.add(new WifiSmartPlug(DeviceRegistry.SmartPlug.KP401));
        arrayList.add(new WifiSmartPlug(DeviceRegistry.SmartPlug.HS200));
        arrayList.add(new BleSmartPlug(DeviceRegistry.SmartPlug.KS200));
        arrayList.add(new WifiSmartPlug(DeviceRegistry.SmartPlug.KS200M));
        arrayList.add(new WifiSmartPlug(DeviceRegistry.SmartPlug.HS210));
        arrayList.add(new WifiClassASmartPlug(DeviceRegistry.SmartPlug.HS107));
        arrayList.add(new WifiClassASmartPlug(DeviceRegistry.SmartPlug.KP200));
        arrayList.add(new WifiClassASmartPlug(DeviceRegistry.SmartPlug.KP400));
        arrayList.add(new WifiClassASmartPlug(DeviceRegistry.SmartPlug.EP40));
        arrayList.add(new WifiClassASmartPlug(DeviceRegistry.SmartPlug.HS300));
        arrayList.add(new WifiClassASmartPlug(DeviceRegistry.SmartPlug.KP303));
        arrayList.add(new WifiDimmableSmartSwitch(DeviceRegistry.SmartPlug.KP405));
        arrayList.add(new WifiDimmableSmartSwitch(DeviceRegistry.SmartPlug.HS220));
        arrayList.add(new BleDimmableSmartSwitch(DeviceRegistry.SmartPlug.KS220));
        arrayList.add(new WifiDimmableSmartSwitch(DeviceRegistry.SmartPlug.KS220M));
        arrayList.add(new WifiDimmableSmartSwitch(DeviceRegistry.SmartPlug.ES20M));
        arrayList.add(new WifiDimmableSmartSwitch(DeviceRegistry.SmartPlug.KS230));
        arrayList.add(new WifiSmartLightStrip(DeviceRegistry.Light.KL400L5));
        arrayList.add(new WifiSmartLightStrip(DeviceRegistry.Light.KL400L10));
        arrayList.add(new WifiSmartLightStrip(DeviceRegistry.Light.KL400L20));
        arrayList.add(new WifiSmartLightStrip(DeviceRegistry.Light.KL420L5));
        arrayList.add(new WifiSmartLightStrip(DeviceRegistry.Light.KL420L10));
        return arrayList;
    }

    @NotNull
    public final ArrayList<Device> getAllDevices() {
        return getDeviceList();
    }

    @NotNull
    public final Device resolve(@NotNull String str, @NotNull String str2) {
        boolean z10;
        f0.p(str, "deviceType");
        f0.p(str2, a.e.f49635i);
        for (Device device : getAllDevices()) {
            if (!f0.g(device.getDeviceType(), str) || !f0.g(device.getModel(), str2)) {
                z10 = false;
                continue;
            } else {
                z10 = true;
                continue;
            }
            if (z10) {
                return device;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
