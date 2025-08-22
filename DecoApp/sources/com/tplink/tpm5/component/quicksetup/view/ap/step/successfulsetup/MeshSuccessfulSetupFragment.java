package com.tplink.tpm5.component.quicksetup.view.ap.step.successfulsetup;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import b.b;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.iac.bean.IAMPageId;
import com.tplink.tpm5.component.account.iac.view.IacContainerActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.f;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.ic;
import java.util.List;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import sb.c;
import sb.d;

public class MeshSuccessfulSetupFragment extends MeshOnboardingBaseFragment<ic, f> {

    /* renamed from: u  reason: collision with root package name */
    private static final String f77213u = "pag/onboarding/success/mesh_onboarding_setup_success_1.pag";

    /* renamed from: v  reason: collision with root package name */
    private static final String f77214v = "pag/onboarding/success/mesh_onboarding_setup_success_2.pag";

    /* renamed from: r  reason: collision with root package name */
    private PAGView.PAGViewListener f77215r;

    /* renamed from: s  reason: collision with root package name */
    private final g<Intent> f77216s = M1();

    /* renamed from: t  reason: collision with root package name */
    private c f77217t;

    class a implements PAGView.PAGViewListener {
        a() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
            ((ic) MeshSuccessfulSetupFragment.this.f21616j).f82654d.removeListener(this);
            if (MeshSuccessfulSetupFragment.this.W1()) {
                MeshSuccessfulSetupFragment.this.X1();
            } else {
                MeshSuccessfulSetupFragment.this.V1(MeshSuccessfulSetupFragment.f77214v, 0);
            }
        }

        public void onAnimationRepeat(PAGView pAGView) {
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    private void L1() {
        if (this.f77877q != null) {
            Intent intent = new Intent();
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, true);
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h, this.f77876p.b().getMasterResult());
            this.f77877q.y(Integer.valueOf(MeshOnboardingActivity.f76511y1), intent);
        }
    }

    @NonNull
    private g<Intent> M1() {
        return registerForActivityResult(new b.n(), new j(this));
    }

    private boolean N1() {
        return this.f77876p.b().getTssReDeviceList() != null && !this.f77876p.b().getTssReDeviceList().isEmpty();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            if (!N1()) {
                if (this.f77873m.isIndoorOutdoorSuit()) {
                    b2();
                    return;
                } else if (T1()) {
                    Y1();
                    return;
                } else if (S1()) {
                    Z1();
                    return;
                }
            }
            L1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(View view) {
        if (this.f77217t == null) {
            this.f77217t = new c();
        }
        if (!this.f77217t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/successfulsetup/MeshSuccessfulSetupFragment", "lambda$initView$0", new Object[]{view}))) {
            Intent intent = new Intent();
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, true);
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h, this.f77876p.b().getMasterResult());
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.y(Integer.valueOf(MeshOnboardingActivity.V1), intent);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        Intent intent;
        g<Intent> gVar;
        if (this.f77217t == null) {
            this.f77217t = new c();
        }
        if (!this.f77217t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/successfulsetup/MeshSuccessfulSetupFragment", "lambda$initView$1", new Object[]{view}))) {
            if (((f) this.f77872l).m()) {
                n<String, Bundle> c10 = rf.a.c("trial", a.c.Z4, "security", a.c.Z4);
                gVar = this.f77216s;
                intent = r0((String) c10.f9452a, (Bundle) c10.f9453b, (Integer) null);
            } else {
                intent = new Intent(requireContext(), IacContainerActivity.class);
                intent.putExtra(IacContainerActivity.W, this.f77876p.b().getRealDeviceModel());
                intent.putExtra(IacContainerActivity.S, IAMPageId.PAGE_AP_ONBOARDING_DONE);
                intent.putExtra(IacContainerActivity.X, this.f77875o.i1());
                gVar = this.f77216s;
            }
            gVar.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        L1();
    }

    private boolean S1() {
        return this.f77873m.isPoE() || this.f77873m.isOutdoor();
    }

    private boolean T1() {
        List<EnumOperationMode> supportedOperationMode = this.f77873m.getSupportedOperationMode();
        if (supportedOperationMode == null) {
            return false;
        }
        return supportedOperationMode.contains(EnumOperationMode.MODE_LTE) || supportedOperationMode.contains(EnumOperationMode.MODE_MOBILE_5G);
    }

    @NonNull
    public static MeshSuccessfulSetupFragment U1(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshSuccessfulSetupFragment meshSuccessfulSetupFragment = new MeshSuccessfulSetupFragment();
        meshSuccessfulSetupFragment.setArguments(bundle);
        return meshSuccessfulSetupFragment;
    }

    /* access modifiers changed from: private */
    public void V1(String str, int i10) {
        if (getContext() != null) {
            PAGFile R = ExtensionsKt.R(getContext(), str);
            R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), q1())));
            ((ic) this.f21616j).f82654d.setComposition(R);
            ((ic) this.f21616j).f82654d.setRepeatCount(i10);
            g7.b bVar = this.f21617k;
            PAGView pAGView = ((ic) this.f21616j).f82654d;
            Objects.requireNonNull(pAGView);
            bVar.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
        }
    }

    /* access modifiers changed from: private */
    public boolean W1() {
        if (this.f77876p.b().isSupportAutoMesh()) {
            return this.f77876p.b().isTssV2Setup() ? !N1() : !this.f77873m.isIndoorOutdoorSuit();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public void X1() {
        if (this.f77877q != null) {
            MeshAutoMeshGuideFragment N1 = MeshAutoMeshGuideFragment.N1(this.f77876p);
            this.f77877q.g(N1, N1.getClass().getSimpleName());
        }
    }

    private void Y1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshCpePlaceGuideFragment.J1(this.f77876p), MeshCpePlaceGuideFragment.class.getSimpleName());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Z1() {
        /*
            r2 = this;
            com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r0 = r2.f77873m
            boolean r0 = r0.isOutdoor()
            if (r0 == 0) goto L_0x0010
            com.tplink.tpm5.component.quicksetup.viewmodel.common.t0 r0 = r2.f77875o
            com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.OUTDOOR_MOUNT_GUIDE
        L_0x000c:
            r0.f3(r1)
            goto L_0x001d
        L_0x0010:
            com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r0 = r2.f77873m
            boolean r0 = r0.isPoE()
            if (r0 == 0) goto L_0x001d
            com.tplink.tpm5.component.quicksetup.viewmodel.common.t0 r0 = r2.f77875o
            com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.POE_MOUNT_GUIDE
            goto L_0x000c
        L_0x001d:
            com.tplink.tpm5.component.onboarding.template.d<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r0 = r2.f77877q
            if (r0 == 0) goto L_0x0024
            r0.l()
        L_0x0024:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.successfulsetup.MeshSuccessfulSetupFragment.Z1():void");
    }

    private void a2() {
        new x2.b(requireContext()).n(Html.fromHtml(getString(R.string.poe_mounting_guide_entry_tips))).B(R.string.common_ok, new g(this)).O();
    }

    private void b2() {
        OnboardingStep onboardingStep;
        int i10;
        t0 t0Var = this.f77875o;
        OnboardingStep onboardingStep2 = OnboardingStep.SUCCESSFUL_SUIT_SETUP;
        t0Var.f3(onboardingStep2);
        if (this.f77877q != null) {
            com.tplink.tpm5.component.quicksetup.view.ap.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.ap.flow.b();
            if (this.f77873m.isOutdoor()) {
                bVar.n(bVar.o(), OnboardingStep.OUTDOOR_MOUNT_GUIDE);
                i10 = bVar.o();
                onboardingStep = OnboardingStep.PLUG_IN_SUIT;
            } else {
                bVar.n(bVar.o(), OnboardingStep.PLUG_IN_SUIT);
                i10 = bVar.o();
                onboardingStep = OnboardingStep.OUTDOOR_MOUNT_GUIDE;
            }
            bVar.n(i10, onboardingStep);
            bVar.n(bVar.o(), onboardingStep2);
            this.f77877q.G(bVar);
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: K1 */
    public ic q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ic.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        if (!S1()) {
            return super.m();
        }
        a2();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<f> r1() {
        return f.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77215r = new a();
        this.f77875o.T3();
        this.f77875o.S3();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        TextView textView;
        int i10;
        Button button;
        int i11;
        Button button2;
        j1(((ic) this.f21616j).f82658h.f22378b);
        ((ic) this.f21616j).f82658h.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((ic) this.f21616j).f82658h.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((ic) this.f21616j).f82652b.setOnClickListener(new h(this));
        ((ic) this.f21616j).f82653c.setOnClickListener(new i(this));
        ((ic) this.f21616j).f82657g.setText(R.string.quicksetup_auto_pair_single_title);
        if (!W1()) {
            ((ic) this.f21616j).f82656f.setVisibility(0);
            if (N1()) {
                textView = ((ic) this.f21616j).f82656f;
                i10 = R.string.tss_v2_mesh_ap_add_re_auto_tip;
            } else if (this.f77873m.isDslOnzGuide()) {
                textView = ((ic) this.f21616j).f82656f;
                i10 = R.string.quicksetup_auto_pair_single_tip_new;
            } else {
                textView = ((ic) this.f21616j).f82656f;
                i10 = R.string.quicksetup_auto_pair_single_tip;
            }
            textView.setText(i10);
            if (this.f77875o.p1()) {
                ((ic) this.f21616j).f82655e.setVisibility(0);
                p.t().f0(this.f77875o.o1());
            } else {
                ((ic) this.f21616j).f82655e.setVisibility(8);
            }
            if (N1()) {
                button2 = ((ic) this.f21616j).f82653c;
            } else {
                if (S1()) {
                    ((ic) this.f21616j).f82653c.setVisibility(0);
                    button = ((ic) this.f21616j).f82653c;
                    i11 = R.string.quicksetup_add_new_device_success_outdoor_mount_deco;
                } else if (T1() || this.f77873m.isIndoorOutdoorSuit()) {
                    ((ic) this.f21616j).f82653c.setVisibility(0);
                    button = ((ic) this.f21616j).f82653c;
                    i11 = R.string.common_next;
                } else {
                    ((ic) this.f21616j).f82653c.setVisibility(0);
                    button2 = ((ic) this.f21616j).f82652b;
                }
                button.setText(i11);
            }
            button2.setVisibility(0);
        }
        ((ic) this.f21616j).f82654d.addListener(this.f77215r);
        V1(f77213u, 1);
        T t10 = this.f21616j;
        com.tplink.design.util.accessibility.g.x(((ic) t10).f82658h.f22378b, ((ic) t10).f82657g);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
