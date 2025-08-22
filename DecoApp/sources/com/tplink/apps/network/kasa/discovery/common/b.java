package com.tplink.apps.network.kasa.discovery.common;

import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.f;
import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.network.kasa.base.common.DeviceRegistry;
import com.tplink.apps.network.kasa.base.devices.smartplug.AbstractSmartPlug;
import com.tplink.apps.network.kasa.util.g;
import com.tplink.nbu.bean.kidshield.AgeGroup;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import ob.a;
import sa.a;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f44231a = "cnCloud";

    /* renamed from: b  reason: collision with root package name */
    private static final String f44232b = "smartlife.iot.common.cloud";

    /* renamed from: c  reason: collision with root package name */
    private static final String f44233c = "get_info";

    /* renamed from: d  reason: collision with root package name */
    private static Map<String, String> f44234d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private static Map<a, String> f44235e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    private static String f44236f = "sdk.discovery";

    static {
        try {
            InputStream resourceAsStream = b.class.getClassLoader().getResourceAsStream("discovery_mapping.json");
            k j02 = g.j0(a.f(resourceAsStream));
            resourceAsStream.close();
            Iterator<Map.Entry<String, i>> it2 = j02.b0("deviceTypes").Y().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry next = it2.next();
                String str = (String) next.getKey();
                f p10 = ((i) next.getValue()).p();
                for (int i10 = 0; i10 < p10.size(); i10++) {
                    f44234d.put(p10.a0(i10).G().trim().toUpperCase(), str);
                }
            }
            for (Map.Entry next2 : j02.b0("models").Y()) {
                String str2 = (String) next2.getKey();
                f p11 = ((i) next2.getValue()).p();
                for (int i11 = 0; i11 < p11.size(); i11++) {
                    f44235e.put(new a(p11.a0(i11).p().a0(0).G(), p11.a0(i11).p().a0(1).G()), str2);
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private b() {
    }

    public static String a(String str, String str2) {
        String p10 = p(str);
        if (p10 == null) {
            return null;
        }
        if (g.Z(str2)) {
            return o(p10);
        }
        String str3 = f44235e.get(new a(p10, str2.trim()));
        if (!g.Z(str3)) {
            return str3;
        }
        String o10 = o(p10);
        return g.Z(o10) ? p10 : o10;
    }

    public static String b(String str) {
        if (g.Z(str)) {
            return null;
        }
        String trim = str.trim();
        if (g.Z(trim)) {
            return null;
        }
        String upperCase = trim.trim().toUpperCase();
        String str2 = f44234d.get(upperCase);
        if (!g.Z(str2)) {
            return str2;
        }
        if ("IoTRouter".equalsIgnoreCase(upperCase)) {
            str2 = DeviceRegistry.IOT_ROUTER;
        } else if ("Wi-Fi Smart Plug With Energy Monitoring".equalsIgnoreCase(upperCase) || "smartlightswitch".equalsIgnoreCase(upperCase) || "Wi-Fi Smart Light Switch".equalsIgnoreCase(upperCase) || AbstractSmartPlug.MODULE.equalsIgnoreCase(upperCase) || "smartswitch".equalsIgnoreCase(upperCase)) {
            str2 = "IOT.SMARTPLUGSWITCH";
        } else if ("Range Extender".equalsIgnoreCase(upperCase)) {
            str2 = DeviceRegistry.IOT_RANGEEXTENDER;
        }
        return g.Z(str2) ? trim : str2;
    }

    public static byte[] c(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            byte b10 = -85;
            int i10 = 0;
            while (i10 < bArr.length) {
                byte b11 = bArr[i10];
                bArr[i10] = (byte) (b10 ^ b11);
                i10++;
                b10 = b11;
            }
        }
        return bArr;
    }

    public static String d() {
        return g.A("sdk.discovery");
    }

    public static String e(String str) {
        return f44236f + " ." + str;
    }

    public static byte[] f(byte[] bArr) {
        byte b10 = -85;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            b10 = (byte) (b10 ^ bArr[i10]);
            bArr[i10] = b10;
        }
        return bArr;
    }

    public static byte[] g() {
        k kVar = new k();
        k kVar2 = new k();
        kVar.Q("system", kVar2);
        kVar2.Q("get_sysinfo", new k());
        k kVar3 = new k();
        kVar.Q("cnCloud", kVar3);
        kVar3.Q(f44233c, new k());
        k kVar4 = new k();
        kVar.Q(f44232b, kVar4);
        kVar4.Q(f44233c, new k());
        return com.tplink.apps.network.kasa.base.client.f.i(kVar.toString().getBytes());
    }

    public static k h(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        return g.j0(new String(c(bArr)));
    }

    @Nullable
    public static f i(k kVar) {
        k b02;
        k b03 = kVar.b0("system");
        if (b03 == null || (b02 = b03.b0("get_sysinfo")) == null || !b02.d0(AgeGroup.CHILDREN)) {
            return null;
        }
        return b02.Z(AgeGroup.CHILDREN).p();
    }

    public static String j(k kVar) {
        i Z;
        k b02 = kVar.b0("system");
        if (b02 == null) {
            String m10 = m(kVar);
            if (m10 == null) {
                return null;
            }
            return m10;
        }
        k b03 = b02.b0("get_sysinfo");
        if (b03 == null) {
            return null;
        }
        k b04 = b03.b0("system");
        if (b03.d0("type")) {
            Z = b03.Z("type");
        } else if (b03.d0("mic_type")) {
            Z = b03.Z("mic_type");
        } else if (b04 == null || !b04.d0("type")) {
            return null;
        } else {
            Z = b04.Z("type");
        }
        return Z.G();
    }

    public static String k(k kVar) {
        k b02;
        i Z;
        k b03 = kVar.b0("system");
        if (b03 == null || (b02 = b03.b0("get_sysinfo")) == null) {
            return null;
        }
        k b04 = b02.b0("system");
        if (b02.d0("hw_ver")) {
            Z = b02.Z("hw_ver");
        } else if (b04 == null || !b04.d0("hw_ver")) {
            return null;
        } else {
            Z = b04.Z("hw_ver");
        }
        return Z.G();
    }

    public static String l(k kVar) {
        i Z;
        k b02 = kVar.b0("system");
        if (b02 == null) {
            return n(kVar);
        }
        k b03 = b02.b0("get_sysinfo");
        if (b03 == null) {
            return null;
        }
        k b04 = b03.b0("system");
        if (b03.d0(a.e.f49635i)) {
            Z = b03.Z(a.e.f49635i);
        } else if (b04 == null || !b04.d0(a.e.f49635i)) {
            return null;
        } else {
            Z = b04.Z(a.e.f49635i);
        }
        return Z.G();
    }

    public static String m(k kVar) {
        if (kVar.d0("Device Type")) {
            return kVar.Z("Device Type").G();
        }
        return null;
    }

    public static String n(k kVar) {
        if (kVar.d0(ExifInterface.TAG_MODEL)) {
            return kVar.Z(ExifInterface.TAG_MODEL).G();
        }
        return null;
    }

    public static String o(String str) {
        String p10 = p(str);
        if (p10 == null) {
            return null;
        }
        return p10.matches(".*\\(.*\\)$") ? p10.substring(0, p10.indexOf("(")) : p10;
    }

    public static String p(String str) {
        if (g.Z(str)) {
            return null;
        }
        return str.trim().toUpperCase();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00fc, code lost:
        if (r1.d0(r2) != false) goto L_0x00ed;
     */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0151  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0184  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.tplink.apps.network.kasa.bean.DeviceContextImpl q(com.google.gson.k r6) {
        /*
            java.lang.String r0 = "system"
            com.google.gson.k r1 = r6.b0(r0)
            java.lang.String r2 = "get_sysinfo"
            com.google.gson.k r1 = r1.b0(r2)
            boolean r2 = r1.d0(r0)
            if (r2 == 0) goto L_0x0016
            com.google.gson.k r1 = r1.b0(r0)
        L_0x0016:
            com.tplink.apps.network.kasa.bean.DeviceContextImpl r0 = new com.tplink.apps.network.kasa.bean.DeviceContextImpl
            r0.<init>()
            java.lang.String r2 = "type"
            boolean r3 = r1.d0(r2)
            r4 = 0
            if (r3 == 0) goto L_0x002d
        L_0x0024:
            com.google.gson.i r2 = r1.Z(r2)
            java.lang.String r2 = r2.G()
            goto L_0x0036
        L_0x002d:
            java.lang.String r2 = "mic_type"
            boolean r3 = r1.d0(r2)
            if (r3 == 0) goto L_0x018c
            goto L_0x0024
        L_0x0036:
            java.lang.String r2 = b(r2)
            r0.setDeviceType(r2)
            java.lang.String r2 = "sw_ver"
            boolean r3 = r1.d0(r2)
            if (r3 == 0) goto L_0x0050
            com.google.gson.i r2 = r1.Z(r2)
            java.lang.String r2 = r2.G()
            r0.setSoftwareVersion(r2)
        L_0x0050:
            java.lang.String r2 = "hw_ver"
            boolean r3 = r1.d0(r2)
            if (r3 == 0) goto L_0x0064
            com.google.gson.i r2 = r1.Z(r2)
            java.lang.String r2 = r2.G()
            r0.setHardwareVersion(r2)
            goto L_0x0065
        L_0x0064:
            r2 = r4
        L_0x0065:
            java.lang.String r3 = "model"
            boolean r5 = r1.d0(r3)
            if (r5 == 0) goto L_0x007c
            com.google.gson.i r5 = r1.Z(r3)
            java.lang.String r5 = r5.G()
            java.lang.String r2 = a(r5, r2)
            r0.setModel(r2)
        L_0x007c:
            boolean r2 = r1.d0(r3)
            if (r2 == 0) goto L_0x008d
            com.google.gson.i r2 = r1.Z(r3)
            java.lang.String r2 = r2.G()
            r0.setDeviceModel(r2)
        L_0x008d:
            java.lang.String r2 = "mac"
            boolean r3 = r1.d0(r2)
            if (r3 == 0) goto L_0x009e
        L_0x0095:
            com.google.gson.i r2 = r1.Z(r2)
            java.lang.String r2 = r2.G()
            goto L_0x00b1
        L_0x009e:
            java.lang.String r2 = "mic_mac"
            boolean r3 = r1.d0(r2)
            if (r3 == 0) goto L_0x00a7
            goto L_0x0095
        L_0x00a7:
            java.lang.String r2 = "ethernet_mac"
            boolean r3 = r1.d0(r2)
            if (r3 == 0) goto L_0x00b0
            goto L_0x0095
        L_0x00b0:
            r2 = r4
        L_0x00b1:
            java.lang.String r2 = com.tplink.apps.network.kasa.util.g.h(r2)
            r0.setDeviceAddress(r2)
            java.lang.String r2 = "deviceId"
            java.lang.String r2 = com.tplink.apps.network.kasa.util.g.O(r1, r2)
            r0.setDeviceId(r2)
            java.lang.String r2 = "hwId"
            java.lang.String r2 = com.tplink.apps.network.kasa.util.g.O(r1, r2)
            r0.setHardwareId(r2)
            java.lang.String r2 = "fwId"
            java.lang.String r2 = com.tplink.apps.network.kasa.util.g.O(r1, r2)
            r0.setFirmwareId(r2)
            java.lang.String r2 = "oemId"
            java.lang.String r2 = com.tplink.apps.network.kasa.util.g.O(r1, r2)
            r0.setOemId(r2)
            java.lang.String r2 = "alias"
            java.lang.String r2 = com.tplink.apps.network.kasa.util.g.O(r1, r2)
            r0.setDeviceAlias(r2)
            java.lang.String r2 = "dev_name"
            boolean r3 = r1.d0(r2)
            if (r3 == 0) goto L_0x00f6
        L_0x00ed:
            com.google.gson.i r2 = r1.Z(r2)
            java.lang.String r4 = r2.G()
            goto L_0x00ff
        L_0x00f6:
            java.lang.String r2 = "description"
            boolean r3 = r1.d0(r2)
            if (r3 == 0) goto L_0x00ff
            goto L_0x00ed
        L_0x00ff:
            java.lang.String r2 = "rssi"
            java.lang.Integer r3 = com.tplink.apps.network.kasa.util.g.N(r1, r2)
            r0.setRSSI(r3)
            r0.setDeviceName(r4)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r0.setIsLocal(r3)
            java.lang.String r3 = "ipAddress"
            java.lang.String r6 = com.tplink.apps.network.kasa.util.g.O(r6, r3)
            r0.setIPAddress(r6)
            java.lang.String r6 = "cloud_bind_email"
            java.lang.String r6 = com.tplink.apps.network.kasa.util.g.O(r1, r6)
            r0.setBoundEmail(r6)
            java.lang.String r6 = "tid"
            java.lang.String r6 = com.tplink.apps.network.kasa.util.g.O(r1, r6)
            r0.setTerminalId(r6)
            java.lang.String r6 = "bind_status"
            boolean r3 = r1.d0(r6)
            if (r3 == 0) goto L_0x013a
            java.lang.Boolean r6 = com.tplink.apps.network.kasa.util.g.M(r1, r6)
            r0.setIsBoundToCloud(r6)
        L_0x013a:
            java.lang.String r6 = "account_id"
            boolean r3 = r1.d0(r6)
            if (r3 == 0) goto L_0x0149
            java.lang.String r6 = com.tplink.apps.network.kasa.util.g.O(r1, r6)
            r0.setBoundEmail(r6)
        L_0x0149:
            java.lang.String r6 = "status"
            boolean r3 = r1.d0(r6)
            if (r3 == 0) goto L_0x015c
            java.lang.String r6 = com.tplink.apps.network.kasa.util.g.O(r1, r6)
            com.tplink.apps.network.kasa.base.common.OnboardingStatus r6 = com.tplink.apps.network.kasa.base.common.OnboardingStatus.fromValue(r6)
            r0.setOnboardingStatus(r6)
        L_0x015c:
            java.lang.String r6 = "obd_src"
            boolean r3 = r1.d0(r6)
            if (r3 == 0) goto L_0x016f
            java.lang.String r6 = com.tplink.apps.network.kasa.util.g.O(r1, r6)
            com.tplink.apps.network.kasa.base.common.OnboardingSource r6 = com.tplink.apps.network.kasa.base.common.OnboardingSource.fromValue(r6)
            r0.setOnboardingSource(r6)
        L_0x016f:
            boolean r6 = r1.d0(r2)
            if (r6 == 0) goto L_0x017c
            java.lang.Integer r6 = com.tplink.apps.network.kasa.util.g.N(r1, r2)
            r0.setRSSI(r6)
        L_0x017c:
            java.lang.String r6 = "lnk_on"
            boolean r2 = r1.d0(r6)
            if (r2 == 0) goto L_0x018b
            java.lang.Integer r6 = com.tplink.apps.network.kasa.util.g.N(r1, r6)
            r0.setLnkOn(r6)
        L_0x018b:
            return r0
        L_0x018c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.discovery.common.b.q(com.google.gson.k):com.tplink.apps.network.kasa.bean.DeviceContextImpl");
    }
}
