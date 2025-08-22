package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.c;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;
import xj.b;
import xj.d;
import xj.e;
import xj.f;

public class a {

    /* renamed from: com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.a$a  reason: collision with other inner class name */
    static /* synthetic */ class C0513a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f76785a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode[] r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f76785a = r0
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_DSL_MODEM     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f76785a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_LTE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f76785a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_MOBILE_5G     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f76785a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_ROUTER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f76785a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_AP     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.a.C0513a.<clinit>():void");
        }
    }

    private a() {
        throw new IllegalStateException("Utility class");
    }

    @Nullable
    public static c<DefaultPagerPageViewModel<MeshGuidePageViewModel>, MeshGuidePageViewModel> a(OnboardingDeviceModel onboardingDeviceModel, @NonNull EnumOperationMode enumOperationMode, MeshOnboardingAttachmentBean meshOnboardingAttachmentBean) {
        int i10 = C0513a.f76785a[enumOperationMode.ordinal()];
        if (i10 == 1) {
            return new xj.c(onboardingDeviceModel);
        }
        if (i10 == 2 || i10 == 3) {
            return new b();
        }
        if (i10 == 4) {
            return onboardingDeviceModel.isSupportCombo() ? new xj.a(meshOnboardingAttachmentBean) : onboardingDeviceModel.isOutdoor() ? new d(meshOnboardingAttachmentBean) : onboardingDeviceModel.isPoE() ? new e(EnumOperationMode.MODE_ROUTER, meshOnboardingAttachmentBean) : new f(onboardingDeviceModel, meshOnboardingAttachmentBean);
        }
        if (i10 != 5) {
            return null;
        }
        return onboardingDeviceModel.isPoE() ? new e(EnumOperationMode.MODE_AP, meshOnboardingAttachmentBean) : new f(onboardingDeviceModel, meshOnboardingAttachmentBean);
    }
}
