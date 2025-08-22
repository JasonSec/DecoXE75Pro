package com.tplink.apps.feature.smart.onboarding.view.utils;

import android.content.Context;
import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.onboarding.model.g;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class a {

    /* renamed from: a  reason: collision with root package name */
    static final int f41846a = 4;

    /* renamed from: b  reason: collision with root package name */
    private static List<g> f41847b = new ArrayList();

    /* renamed from: com.tplink.apps.feature.smart.onboarding.view.utils.a$a  reason: collision with other inner class name */
    static /* synthetic */ class C0355a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f41848a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f41849b;

        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|26) */
        /* JADX WARNING: Can't wrap try/catch for region: R(23:0|1|2|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|26) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0038 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0059 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0064 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x006f */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotModuleType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f41849b = r0
                r1 = 1
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r2 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TAPO     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f41849b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r3 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TPRA     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r2 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f41848a = r2
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r3 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r1 = f41848a     // Catch:{ NoSuchFieldError -> 0x0038 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r2 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                int[] r0 = f41848a     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = f41848a     // Catch:{ NoSuchFieldError -> 0x004e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x004e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f41848a     // Catch:{ NoSuchFieldError -> 0x0059 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                int[] r0 = f41848a     // Catch:{ NoSuchFieldError -> 0x0064 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                int[] r0 = f41848a     // Catch:{ NoSuchFieldError -> 0x006f }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x006f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006f }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006f }
            L_0x006f:
                int[] r0 = f41848a     // Catch:{ NoSuchFieldError -> 0x007b }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.HUEBRIDGE     // Catch:{ NoSuchFieldError -> 0x007b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x007b }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x007b }
            L_0x007b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.utils.a.C0355a.<clinit>():void");
        }
    }

    private a() {
    }

    private static String a(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (g next : f41847b) {
                if (str.equals(next.c())) {
                    return next.a();
                }
            }
        }
        return "";
    }

    private static String b(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (g next : f41847b) {
                if (str.equals(next.c())) {
                    return next.b();
                }
            }
        }
        return "";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000e, code lost:
        r0 = r2.indexOf("(");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String c(java.lang.String r2) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L_0x001f
            java.lang.String r0 = "("
            boolean r1 = r2.contains(r0)
            if (r1 == 0) goto L_0x001f
            int r0 = r2.indexOf(r0)
            if (r0 <= 0) goto L_0x001f
            int r1 = r2.length()
            if (r0 >= r1) goto L_0x001f
            r1 = 0
            java.lang.String r2 = r2.substring(r1, r0)
        L_0x001f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.utils.a.c(java.lang.String):java.lang.String");
    }

    private static String d(String str) {
        String b10 = b(str);
        return TextUtils.isEmpty(b10) ? b(c(str)) : b10;
    }

    public static int e(IotClientBean iotClientBean) {
        int i10 = c.h.mp_iot_ill_iotdevice_smart_device;
        switch (C0355a.f41848a[iotClientBean.getCategory().ordinal()]) {
            case 1:
                return c.C0344c.mp_iot_svg_iot_smart_light_strip;
            case 2:
                return c.C0344c.mp_iot_svg_iot_smart_light;
            case 3:
                return m(iotClientBean.getSubcategory()) ? c.C0344c.mp_iot_svg_iot_smart_plug : c.C0344c.mp_iot_svg_iot_smart_switch;
            case 4:
                return c.C0344c.mp_iot_svg_network_contact_sensor;
            case 5:
                return c.C0344c.mp_iot_svg_network_thermostat;
            case 6:
                return c.C0344c.mp_iot_svg_iot_smart_lock;
            case 7:
                return c.C0344c.mp_iot_svg_iot_smart_occupancy_tag;
            default:
                return i10;
        }
    }

    public static int f(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        Map<String, Integer> d10 = IotInfoXmlParser.a().d(context, c.k.m6_general_device_model_icon);
        String l10 = l(str);
        if (d10.get(l10) != null) {
            return d10.get(l10).intValue();
        }
        return -1;
    }

    public static String g(IoTOnboardingDeviceModel ioTOnboardingDeviceModel, Context context) {
        if (ioTOnboardingDeviceModel == null) {
            return context.getString(c.k.client_type_iot_device);
        }
        int i10 = C0355a.f41849b[ioTOnboardingDeviceModel.getModule().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return ioTOnboardingDeviceModel.getDeviceNameId() == -1 ? ioTOnboardingDeviceModel.getDeviceName() : context.getString(ioTOnboardingDeviceModel.getDeviceNameId());
            }
            if (ioTOnboardingDeviceModel.getDeviceNameId() == -1) {
                return String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{"Kasa", ioTOnboardingDeviceModel.getDeviceName()});
            }
            return String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{"Kasa", context.getString(ioTOnboardingDeviceModel.getDeviceNameId())});
        } else if (ioTOnboardingDeviceModel.getDeviceNameId() == -1) {
            return String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{"Tapo", ioTOnboardingDeviceModel.getDeviceName()});
        } else {
            return String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{"Tapo", context.getString(ioTOnboardingDeviceModel.getDeviceNameId())});
        }
    }

    public static String h(String str, EnumIotModuleType enumIotModuleType) {
        int i10 = C0355a.f41849b[enumIotModuleType.ordinal()];
        if (i10 == 1) {
            return String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{"Tapo", str});
        } else if (i10 != 2) {
            return str;
        } else {
            return String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{"Kasa", str});
        }
    }

    public static int i(Context context, IotClientBean iotClientBean) {
        IoTOnboardingDeviceModel fromDeviceModel;
        int i10 = c.h.mp_iot_ill_iotdevice_smart_device;
        if (iotClientBean == null) {
            return i10;
        }
        String type_name = iotClientBean.getType_name();
        if (!TextUtils.isEmpty(type_name)) {
            type_name = type_name.trim();
        }
        if (EnumIotModuleType.TPRA == iotClientBean.getModule()) {
            type_name = c(type_name);
        }
        int f10 = "ZBT-ExtendedColor".equals(iotClientBean.getType_name()) ? c.h.mp_iot_ill_tint_new_light : f(context, type_name);
        int f11 = (f10 >= 0 || (fromDeviceModel = IoTOnboardingDeviceModel.fromDeviceModel(type_name)) == null) ? f10 : f(context, fromDeviceModel.getDeviceName());
        return f11 < 0 ? e(iotClientBean) : f11;
    }

    public static int j(Context context, IotClientBean iotClientBean) {
        return iotClientBean != null ? i(context, iotClientBean) : c.h.mp_iot_ill_iotdevice_smart_device;
    }

    public static String k(IotClientBean iotClientBean) {
        StringBuilder sb2;
        if (iotClientBean == null) {
            return "";
        }
        String displayName = iotClientBean.getCategory().getDisplayName();
        String type_name = iotClientBean.getType_name();
        if (!TextUtils.isEmpty(type_name)) {
            type_name = type_name.trim();
        }
        String d10 = d(type_name);
        String n10 = n(type_name);
        EnumIotModuleType module = iotClientBean.getModule();
        if (TextUtils.isEmpty(n10) || TextUtils.isEmpty(d10)) {
            return displayName;
        }
        if (module != EnumIotModuleType.TPRA && module != EnumIotModuleType.TAPO) {
            sb2 = new StringBuilder();
            sb2.append(n10);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(d10);
        } else if (!type_name.contains("(") || !type_name.contains(")")) {
            sb2 = new StringBuilder();
            sb2.append(n10);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(d10);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(type_name);
        } else {
            int indexOf = type_name.indexOf("(");
            if (indexOf <= 0 || indexOf >= type_name.length()) {
                return displayName;
            }
            return n10 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + d10 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + type_name.substring(0, indexOf);
        }
        return sb2.toString();
    }

    public static String l(String str) {
        for (IoTOnboardingDeviceModel ioTOnboardingDeviceModel : IoTOnboardingDeviceModel.values()) {
            if (!ioTOnboardingDeviceModel.getDeviceName().isEmpty() && str.toLowerCase().startsWith(ioTOnboardingDeviceModel.getDeviceName().toLowerCase())) {
                return ioTOnboardingDeviceModel.getDeviceName();
            }
        }
        return str;
    }

    public static boolean m(Integer num) {
        return num != null && (num.intValue() & 4) > 0;
    }

    public static String n(String str) {
        String a10 = a(str);
        return TextUtils.isEmpty(a10) ? a(c(str)) : a10;
    }

    public static void o(List<g> list) {
        f41847b = list;
    }
}
