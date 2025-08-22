package com.tplink.tpm5.component.quicksetup.view.fastswitch.flow;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingTag;
import com.tplink.tpm5.component.onboarding.flow.OnboardingFlowControlState;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.ap.step.poeguide.MeshPoeGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wificonnect.MeshShowWiFiInfoFragment;
import com.tplink.tpm5.component.quicksetup.view.fastswitch.step.connectguide.MeshConnectDeviceGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.fastswitch.step.internetdetect.MeshFastSwitchInternetDetectFragment;
import com.tplink.tpm5.component.quicksetup.view.fastswitch.step.removedevice.MeshFastSwitchRemoveDeviceFragment;
import com.tplink.tpm5.component.quicksetup.view.fastswitch.step.restart.MeshFastSwitchRestartFragment;
import com.tplink.tpm5.component.quicksetup.view.fastswitch.step.selectdevice.MeshFastSwitchSelectDeviceFragment;
import com.tplink.tpm5.component.quicksetup.view.fastswitch.step.setfap.MeshFastSwitchFapFragment;
import com.tplink.tpm5.component.quicksetup.view.fastswitch.step.switchguide.MeshFastSwitchGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.re.step.communication.MeshReOnboardingCommunicationFragment;
import com.tplink.tpm5.component.quicksetup.view.re.step.discover.MeshReOnboardingDiscoverFragment;
import com.tplink.tpm5.component.quicksetup.view.re.step.successful.MeshReOnboardingSuccessfulFragment;

abstract class a extends com.tplink.tpm5.component.onboarding.flow.a<MeshOnboardingCriteria> {

    /* renamed from: com.tplink.tpm5.component.quicksetup.view.fastswitch.flow.a$a  reason: collision with other inner class name */
    static /* synthetic */ class C0516a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f78126a;

        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|(3:25|26|28)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep[] r0 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f78126a = r0
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.WIFI_CONNECT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f78126a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.FAST_SWITCH_GUIDE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f78126a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.RE_DEVICE_DISCOVER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f78126a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.RE_DEVICE_COMMUNICATION     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f78126a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.FAST_SWITCH_DEVICE_SELECT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f78126a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.FAST_SWITCH_SETUP_FAP     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f78126a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.FAST_SWITCH_CONNECT_GUIDE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f78126a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.FAST_SWITCH_INTERNET_DETECT     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f78126a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.FAST_SWITCH_REMOVE_DEVICE     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f78126a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.RE_DEVICE_SUCCESSFUL     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f78126a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.POE_MOUNT_GUIDE     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f78126a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.OUTDOOR_MOUNT_GUIDE     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f78126a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.FAST_SWITCH_RESTART     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.fastswitch.flow.a.C0516a.<clinit>():void");
        }
    }

    a() {
    }

    private void k(Activity activity, Fragment fragment, int i10, int i11) {
        ((FragmentActivity) activity).B0().u().M(i10, i11).D(R.id.fragment_content_view, fragment, fragment.getClass().getSimpleName()).o(fragment.getClass().getSimpleName()).r();
    }

    /* access modifiers changed from: protected */
    public boolean i(Activity activity, b<MeshOnboardingCriteria> bVar, OnboardingStep onboardingStep, OnboardingFlowControlState onboardingFlowControlState) {
        switch (C0516a.f78126a[onboardingStep.ordinal()]) {
            case 1:
                k(activity, MeshShowWiFiInfoFragment.k3(bVar), 0, 0);
                return true;
            case 2:
                k(activity, MeshFastSwitchGuideFragment.D1(bVar), 0, 0);
                return true;
            case 3:
                k(activity, MeshReOnboardingDiscoverFragment.E3(bVar), 0, 0);
                return true;
            case 4:
                k(activity, MeshReOnboardingCommunicationFragment.i2(bVar), 0, R.anim.fade_out);
                return true;
            case 5:
                k(activity, MeshFastSwitchSelectDeviceFragment.U1(bVar), 0, 0);
                return true;
            case 6:
                k(activity, MeshFastSwitchFapFragment.o2(bVar), 0, 0);
                return true;
            case 7:
                k(activity, MeshConnectDeviceGuideFragment.D1(bVar), 0, 0);
                return true;
            case 8:
                k(activity, MeshFastSwitchInternetDetectFragment.N1(bVar), 0, 0);
                return true;
            case 9:
                k(activity, MeshFastSwitchRemoveDeviceFragment.P1(bVar), 0, 0);
                return true;
            case 10:
                k(activity, MeshReOnboardingSuccessfulFragment.a2(bVar), 0, 0);
                return true;
            case 11:
                k(activity, MeshPoeGuideFragment.T1(bVar, EnumMountingTag.TAG_POE_MOUNTING), 0, 0);
                return true;
            case 12:
                k(activity, MeshPoeGuideFragment.T1(bVar, EnumMountingTag.TAG_OUTDOOR_MOUNTING), 0, 0);
                return true;
            case 13:
                k(activity, MeshFastSwitchRestartFragment.D1(bVar), 0, 0);
                return true;
            default:
                return super.i(activity, bVar, onboardingStep, onboardingFlowControlState);
        }
    }
}
