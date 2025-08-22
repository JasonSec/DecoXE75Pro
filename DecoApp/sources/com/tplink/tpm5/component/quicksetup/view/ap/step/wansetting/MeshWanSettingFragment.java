package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import gk.ja;
import org.jetbrains.annotations.NotNull;

public class MeshWanSettingFragment extends MeshOnboardingBaseFragment<ja, v> {
    /* access modifiers changed from: private */
    public /* synthetic */ void E1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            p1();
        }
    }

    @NonNull
    public static MeshWanSettingFragment F1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshWanSettingFragment meshWanSettingFragment = new MeshWanSettingFragment();
        meshWanSettingFragment.setArguments(bundle);
        return meshWanSettingFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public ja q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ja.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<v> r1() {
        return v.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.cpe.MeshCpeWanFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.cpe.MeshCpeWanFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.cpe.MeshCpeWanFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v27, resolved type: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl.MeshDslWanFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v28, resolved type: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.cpe.MeshCpeWanFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v29, resolved type: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshRouterWanV2Fragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v30, resolved type: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.cpe.MeshCpeWanFragment} */
    /* JADX WARNING: type inference failed for: r0v19, types: [java.lang.String] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u1() {
        /*
            r10 = this;
            V r0 = r10.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r0 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.v) r0
            java.lang.String r0 = r0.S()
            r0.hashCode()
            int r1 = r0.hashCode()
            r2 = 1
            r3 = 0
            r4 = -1
            switch(r1) {
                case -1624936158: goto L_0x002c;
                case 1415724238: goto L_0x0021;
                case 1690175357: goto L_0x0016;
                default: goto L_0x0015;
            }
        L_0x0015:
            goto L_0x0036
        L_0x0016:
            java.lang.String r1 = "CPE_WAN"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x001f
            goto L_0x0036
        L_0x001f:
            r4 = 2
            goto L_0x0036
        L_0x0021:
            java.lang.String r1 = "ROUTER_WAN"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x002a
            goto L_0x0036
        L_0x002a:
            r4 = r2
            goto L_0x0036
        L_0x002c:
            java.lang.String r1 = "DSL_WAN"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0035
            goto L_0x0036
        L_0x0035:
            r4 = r3
        L_0x0036:
            r0 = 0
            switch(r4) {
                case 0: goto L_0x0049;
                case 1: goto L_0x0042;
                case 2: goto L_0x003b;
                default: goto L_0x003a;
            }
        L_0x003a:
            goto L_0x008c
        L_0x003b:
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r0 = r10.f77876p
            com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.cpe.MeshCpeWanFragment r0 = com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.cpe.MeshCpeWanFragment.U2(r0)
            goto L_0x008c
        L_0x0042:
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r0 = r10.f77876p
            com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshRouterWanV2Fragment r0 = com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshRouterWanV2Fragment.K1(r0)
            goto L_0x008c
        L_0x0049:
            V r1 = r10.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r1 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.v) r1
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r1 = r1.w()
            if (r1 != 0) goto L_0x0054
            goto L_0x0060
        L_0x0054:
            V r0 = r10.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r0 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.v) r0
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r0 = r0.w()
            java.lang.String r0 = r0.getDslMode()
        L_0x0060:
            r5 = r0
            V r0 = r10.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r0 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.v) r0
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r0 = r0.w()
            if (r0 == 0) goto L_0x007b
            V r0 = r10.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r0 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.v) r0
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r0 = r0.w()
            boolean r0 = r0.isTelephonySupport()
            if (r0 == 0) goto L_0x007b
            r8 = r2
            goto L_0x007c
        L_0x007b:
            r8 = r3
        L_0x007c:
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r4 = r10.f77876p
            r6 = 0
            r7 = 0
            V r0 = r10.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r0 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.v) r0
            java.lang.String r9 = r0.K()
            com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl.MeshDslWanFragment r0 = com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl.MeshDslWanFragment.A4(r4, r5, r6, r7, r8, r9)
        L_0x008c:
            if (r0 == 0) goto L_0x009d
            com.tplink.tpm5.component.onboarding.template.d<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r1 = r10.f77877q
            if (r1 == 0) goto L_0x009d
            V r2 = r10.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r2 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.v) r2
            java.lang.String r2 = r2.S()
            r1.g(r0, r2)
        L_0x009d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.MeshWanSettingFragment.u1():void");
    }

    /* access modifiers changed from: protected */
    public void z1() {
        this.f77875o.L0().j(getViewLifecycleOwner(), new b(this));
    }
}
