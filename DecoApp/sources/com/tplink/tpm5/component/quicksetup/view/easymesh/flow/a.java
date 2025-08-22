package com.tplink.tpm5.component.quicksetup.view.easymesh.flow;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.OnboardingFlowControlState;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.easymesh.step.controlleralias.EasyMeshAliasInfoFragment;
import com.tplink.tpm5.component.quicksetup.view.easymesh.step.controllerlink.EasyMeshSelectLinkDecoFragment;
import com.tplink.tpm5.component.quicksetup.view.easymesh.step.controllersetup.EasyMeshAccessFragment;
import com.tplink.tpm5.component.quicksetup.view.easymesh.step.installguide.EasyMeshControllerGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.easymesh.step.successful.EasyMeshSuccessfulFragment;
import com.tplink.tpm5.component.quicksetup.view.easymesh.step.wps.EasyMeshWpsPrepareFragment;
import com.tplink.tpm5.component.quicksetup.view.re.step.installguide.MeshReOnboardingInstallGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.re.step.placespot.MeshReOnboardingPlaceSpotFragment;

abstract class a extends com.tplink.tpm5.component.onboarding.flow.a<MeshOnboardingCriteria> {

    /* renamed from: com.tplink.tpm5.component.quicksetup.view.easymesh.flow.a$a  reason: collision with other inner class name */
    static /* synthetic */ class C0515a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f78016a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep[] r0 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f78016a = r0
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.EASY_MESH_CONTROLLER_GUIDE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f78016a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.EASY_MESH_CONTROLLER_SELECT_LINK     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f78016a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.EASY_MESH_CONTROLLER_PREPARE_WPS     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f78016a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.EASY_MESH_CONTROLLER_ACCESS_DEVICE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f78016a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.EASY_MESH_CONTROLLER_ALIAS_SETTING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f78016a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.RE_DEVICE_PLACE_SUITABLE_SPOT     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f78016a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.RE_DEVICE_INSTALL_GUIDE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f78016a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.EASY_MESH_CONTROLLER_SETUP_SUCCESSFUL     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.easymesh.flow.a.C0515a.<clinit>():void");
        }
    }

    a() {
    }

    private void k(Activity activity, Fragment fragment, int i10, int i11) {
        FragmentManager B0 = ((FragmentActivity) activity).B0();
        f0 u10 = B0.u();
        Fragment r02 = B0.r0(R.id.fragment_content_view);
        if (r02 != null && r02.isAdded() && r02.isVisible()) {
            u10.y(r02);
        }
        u10.M(i10, i11).D(R.id.fragment_content_view, fragment, fragment.getClass().getSimpleName()).o(fragment.getClass().getSimpleName()).r();
    }

    /* access modifiers changed from: protected */
    public boolean i(Activity activity, b<MeshOnboardingCriteria> bVar, OnboardingStep onboardingStep, OnboardingFlowControlState onboardingFlowControlState) {
        Fragment M1;
        switch (C0515a.f78016a[onboardingStep.ordinal()]) {
            case 1:
                M1 = EasyMeshControllerGuideFragment.M1(bVar);
                break;
            case 2:
                M1 = EasyMeshSelectLinkDecoFragment.O1(bVar);
                break;
            case 3:
                M1 = EasyMeshWpsPrepareFragment.Q1(bVar);
                break;
            case 4:
                M1 = EasyMeshAccessFragment.L1(bVar);
                break;
            case 5:
                M1 = EasyMeshAliasInfoFragment.M1(bVar);
                break;
            case 6:
                M1 = MeshReOnboardingPlaceSpotFragment.S1(bVar);
                break;
            case 7:
                MeshReOnboardingInstallGuideFragment t12 = MeshReOnboardingInstallGuideFragment.t1(bVar);
                if (activity instanceof d) {
                    t12.k0((d) activity);
                }
                k(activity, t12, 0, 0);
                return true;
            case 8:
                M1 = EasyMeshSuccessfulFragment.M1(bVar);
                break;
            default:
                return super.i(activity, bVar, onboardingStep, onboardingFlowControlState);
        }
        k(activity, M1, 0, 0);
        return true;
    }
}
