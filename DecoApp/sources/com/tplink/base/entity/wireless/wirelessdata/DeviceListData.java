package com.tplink.base.entity.wireless.wirelessdata;

import android.text.TextUtils;
import com.tplink.base.util.wireless.kasa.a;
import com.tplink.toollibs.entity.DiscoverData;
import java.io.Serializable;
import java.util.HashMap;

public class DeviceListData implements Serializable {
    private final String VENDOR_FAST = "SHENZHEN FAST";
    private final String VENDOR_MERCURY = "SHENZHEN MERCURY";
    private final String VENDOR_TPLINK = "TP-Link";
    public HashMap<String, DeviceData> deviceList = new HashMap<>();
    public int progress;

    private DeviceData parseToDeviceData(a aVar) {
        DeviceData deviceData = new DeviceData();
        deviceData.f45019ip = aVar.b();
        deviceData.mac = aVar.c();
        deviceData.name = aVar.a();
        deviceData.model = aVar.d();
        deviceData.deviceType = ParseUtils.parseKasaType(aVar.d());
        deviceData.setVendor("TP-Link");
        deviceData.dataFrom = 8;
        return deviceData;
    }

    private int transformType(int i10) {
        if (i10 == 1 || i10 == 8 || i10 == 9) {
            return 1;
        }
        if (i10 == 5 || i10 == 15 || i10 == 23 || i10 == 24) {
            return 5;
        }
        if (i10 == 6 || i10 == 16) {
            return 6;
        }
        if (i10 == 21) {
            return 2;
        }
        if (i10 == 22 || i10 == 26) {
            return 3;
        }
        if (i10 == 10 || i10 == 17 || i10 == 27) {
            return 4;
        }
        if (i10 == 13) {
            return 7;
        }
        return i10 == 14 ? 8 : 0;
    }

    private int transformTypeForSsdp(String str) {
        if (str.startsWith(com.tplink.base.util.wireless.ssdp.a.f45804n)) {
            return 5;
        }
        return (str.startsWith(com.tplink.base.util.wireless.ssdp.a.f45805o) || str.startsWith(com.tplink.base.util.wireless.ssdp.a.f45806p) || str.startsWith(com.tplink.base.util.wireless.ssdp.a.f45807q)) ? 1 : 0;
    }

    public void add(String str, DeviceData deviceData, int i10) {
        if (this.deviceList.containsKey(str)) {
            DeviceData deviceData2 = this.deviceList.get(str);
            if (deviceData2 != null) {
                if (deviceData2.dataFrom <= i10) {
                    if (!TextUtils.isEmpty(deviceData.name)) {
                        deviceData2.name = deviceData.name;
                    }
                    if (deviceData2.deviceType == 0 || i10 == 7) {
                        deviceData2.deviceType = deviceData.deviceType;
                    }
                    if (TextUtils.isEmpty(deviceData2.getVendor())) {
                        deviceData2.setVendor(deviceData.getVendor());
                    }
                    deviceData2.dataFrom = i10;
                }
                if (i10 == 7) {
                    if (!TextUtils.isEmpty(deviceData.name)) {
                        deviceData2.name = deviceData.name;
                    }
                    deviceData2.deviceType = deviceData.deviceType;
                    deviceData2.setVendor("TP-Link");
                } else if (i10 == 0) {
                    if (deviceData.isHost) {
                        deviceData2.isHost = true;
                    }
                    if (!TextUtils.isEmpty(deviceData.mac)) {
                        deviceData2.mac = deviceData.mac;
                    }
                    if (deviceData.isSuspiciousCamera) {
                        deviceData2.isSuspiciousCamera = true;
                    }
                }
            }
        } else {
            deviceData.dataFrom = i10;
            this.deviceList.put(str, deviceData);
        }
    }

    public void addDiscoverData(String str, DiscoverData discoverData, int i10) {
        String str2 = str;
        int i11 = i10;
        if (this.deviceList.containsKey(str2)) {
            DeviceData deviceData = this.deviceList.get(str2);
            deviceData.mac = discoverData.getMac();
            if (!TextUtils.isEmpty(discoverData.getAlias())) {
                deviceData.name = discoverData.getAlias();
                deviceData.dataFrom = i11;
            }
            if (!TextUtils.isEmpty(discoverData.getModel())) {
                deviceData.model = discoverData.getModel();
            }
            int transformType = transformType(discoverData.getDevType());
            if (transformType != 0) {
                deviceData.deviceType = transformType;
            }
            int manufacturer = discoverData.getManufacturer();
            deviceData.manufacturer = manufacturer;
            if (manufacturer == 8) {
                deviceData.setVendor("SHENZHEN MERCURY");
            } else if (manufacturer != 9) {
                deviceData.setVendor("TP-Link");
            } else {
                deviceData.setVendor("SHENZHEN FAST");
            }
        } else {
            DeviceData deviceData2 = new DeviceData(discoverData.getIP(), discoverData.getMac(), discoverData.getAlias(), false, transformType(discoverData.getDevType()), false);
            deviceData2.model = discoverData.getModel();
            deviceData2.dataFrom = i11;
            int manufacturer2 = discoverData.getManufacturer();
            deviceData2.manufacturer = manufacturer2;
            if (manufacturer2 == 8) {
                deviceData2.setVendor("SHENZHEN MERCURY");
            } else if (manufacturer2 != 9) {
                deviceData2.setVendor("TP-Link");
            } else {
                deviceData2.setVendor("SHENZHEN FAST");
            }
            this.deviceList.put(str2, deviceData2);
        }
    }

    public void addKasaDevice(a aVar) {
        DeviceData parseToDeviceData = parseToDeviceData(aVar);
        String str = parseToDeviceData.f45019ip;
        if (this.deviceList.containsKey(str)) {
            DeviceData deviceData = this.deviceList.get(str);
            String str2 = deviceData.name;
            if (str2 == null || str2.isEmpty()) {
                deviceData.name = parseToDeviceData.name;
            }
            deviceData.mac = parseToDeviceData.mac;
            deviceData.model = parseToDeviceData.model;
            deviceData.deviceType = parseToDeviceData.deviceType;
            deviceData.setVendor("TP-Link");
            deviceData.dataFrom = parseToDeviceData.dataFrom;
            return;
        }
        this.deviceList.put(str, parseToDeviceData);
    }

    public void addSsdpData(String str, String str2, String str3, String str4, int i10, String str5) {
        if (this.deviceList.containsKey(str)) {
            DeviceData deviceData = this.deviceList.get(str);
            if (deviceData != null && deviceData.dataFrom <= i10) {
                if (!TextUtils.isEmpty(str2)) {
                    deviceData.name = str2;
                }
                deviceData.dataFrom = i10;
            }
            if (deviceData.deviceType == 0) {
                deviceData.deviceType = transformTypeForSsdp(str3);
            }
            if (TextUtils.isEmpty(deviceData.model)) {
                deviceData.model = str4;
            }
            if (TextUtils.isEmpty(deviceData.getVendor())) {
                deviceData.setVendor(str5);
                return;
            }
            return;
        }
        DeviceData deviceData2 = new DeviceData(str, "", str2, false, transformTypeForSsdp(str3), false);
        deviceData2.dataFrom = i10;
        deviceData2.model = str4;
        deviceData2.setVendor(str5);
        this.deviceList.put(str, deviceData2);
    }
}
