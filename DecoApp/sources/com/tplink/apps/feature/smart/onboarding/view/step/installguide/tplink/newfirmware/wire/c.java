package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire;

import androidx.fragment.app.Fragment;
import com.tplink.apps.design.view.flow.template.d;
import com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.ThreeWaySwitchWireInGuideFragment;
import j9.b;
import j9.e;
import org.jetbrains.annotations.NotNull;

public class c {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f41348a;

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|(3:19|20|22)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|22) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType[] r0 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f41348a = r0
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_TAPO_SMART_SWITCH_WIFI     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f41348a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_TAPO_SMART_SWITCH_BLE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f41348a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_TAPO_SMART_SWITCH_DIMMER_WIFI     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f41348a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_TAPO_SMART_SWITCH_DIMMER_BLE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f41348a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_INDOOR_POWER_OUTLET     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f41348a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_SWITCH     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f41348a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_DIMMER_KS220     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f41348a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_DIMMER_HS220     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f41348a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_DIMMER_KS230     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f41348a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_SWITCH_KS200     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.c.a.<clinit>():void");
        }
    }

    private c() {
    }

    public static d a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        switch (a.f41348a[ioTOnboardingDeviceModel.getAddDeviceType().ordinal()]) {
            case 1:
            case 2:
                return new j9.d();
            case 3:
            case 4:
                return new b();
            case 5:
                return new i9.a();
            case 6:
                return ioTOnboardingDeviceModel.equals(IoTOnboardingDeviceModel.KS200M) ? new j9.c() : new e();
            case 7:
            case 8:
                return (ioTOnboardingDeviceModel.equals(IoTOnboardingDeviceModel.KS220M) || ioTOnboardingDeviceModel.equals(IoTOnboardingDeviceModel.ES20M)) ? new h9.b() : ioTOnboardingDeviceModel.equals(IoTOnboardingDeviceModel.KS220) ? new h9.a() : new h9.d();
            case 9:
                return new h9.c();
            case 10:
                return new j9.a();
            default:
                return null;
        }
    }

    @NotNull
    public static Fragment b(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        return ioTOnboardingDeviceModel.getAddDeviceType().equals(AddDeviceType.ADD_DEVICE_SMART_SWITCH_210_SERIES) ? new ThreeWaySwitchWireInGuideFragment() : DefaultWireInGuideFragment.y1(ioTOnboardingDeviceModel);
    }
}
