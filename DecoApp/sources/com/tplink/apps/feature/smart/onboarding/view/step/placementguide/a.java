package com.tplink.apps.feature.smart.onboarding.view.step.placementguide;

import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.d;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.view.step.placementguide.lightstrip.b;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;

public class a {

    /* renamed from: com.tplink.apps.feature.smart.onboarding.view.step.placementguide.a$a  reason: collision with other inner class name */
    static /* synthetic */ class C0353a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f41437a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType[] r0 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f41437a = r0
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_TAPO_SMART_LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f41437a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.step.placementguide.a.C0353a.<clinit>():void");
        }
    }

    private a() {
    }

    public static d<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel, boolean z10) {
        int i10 = C0353a.f41437a[ioTOnboardingDeviceModel.getAddDeviceType().ordinal()];
        if (i10 == 1) {
            return new b(ioTOnboardingDeviceModel, z10);
        }
        if (i10 != 2) {
            return null;
        }
        return new com.tplink.apps.feature.smart.onboarding.view.step.placementguide.lightstrip.a(ioTOnboardingDeviceModel, z10);
    }
}
