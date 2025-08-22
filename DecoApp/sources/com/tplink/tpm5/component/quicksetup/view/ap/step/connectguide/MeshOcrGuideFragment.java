package com.tplink.tpm5.component.quicksetup.view.ap.step.connectguide;

import android.annotation.TargetApi;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import b.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrAnalyzeResult;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OnboardingOcrActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.ib;
import sb.c;
import sb.d;

public class MeshOcrGuideFragment extends MeshOnboardingBaseFragment<ib, a> {

    /* renamed from: r  reason: collision with root package name */
    private g<Intent> f76712r;

    /* renamed from: s  reason: collision with root package name */
    private g<String> f76713s;

    /* renamed from: t  reason: collision with root package name */
    private c f76714t;

    private void J1(String str) {
        if (this.f77877q != null) {
            this.f77877q.g(MeshManuallyGuideFragment.f3(str), MeshManuallyGuideFragment.class.getSimpleName());
        }
    }

    private void K1(OcrAnalyzeResult ocrAnalyzeResult) {
        if (this.f77877q != null) {
            this.f77876p.b().updateDeviceAttachment(ocrAnalyzeResult);
            this.f77877q.Z(this.f77876p);
            this.f77877q.g(MeshOcrResultFragment.J1(this.f77876p), MeshOcrResultFragment.class.getSimpleName());
        }
    }

    private void L1() {
        if (getActivity() != null) {
            this.f76712r.b(new Intent(getActivity(), OnboardingOcrActivity.class));
        }
    }

    private void M1() {
        T t10 = this.f21616j;
        com.tplink.design.util.accessibility.g.x(((ib) t10).f82650g.f22378b, ((ib) t10).f82649f);
    }

    private boolean N1() {
        return getContext() != null && ContextCompat.checkSelfPermission(getContext(), "android.permission.CAMERA") == 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            if (b10.hasExtra("ocr")) {
                K1((OcrAnalyzeResult) b10.getSerializableExtra("ocr"));
            } else {
                J1(OnboardingOcrActivity.class.getSimpleName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            p.t().k0();
            L1();
        } else {
            J1(MeshOcrGuideFragment.class.getSimpleName());
        }
        this.f77875o.setCameraPermissionApply();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        if (this.f76714t == null) {
            this.f76714t = new c();
        }
        if (!this.f76714t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/connectguide/MeshOcrGuideFragment", "lambda$initView$2", new Object[]{view}))) {
            if (N1()) {
                L1();
            } else if (this.f77875o.isFirstTimeApplyCameraPermission() || V1()) {
                this.f76713s.b("android.permission.CAMERA");
            } else {
                W1();
            }
            p.t().a1(a.C0470a.H2, (String) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        if (this.f76714t == null) {
            this.f76714t = new c();
        }
        if (!this.f76714t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/connectguide/MeshOcrGuideFragment", "lambda$initView$3", new Object[]{view}))) {
            J1(MeshOcrGuideFragment.class.getSimpleName());
            p.t().a1(a.C0470a.K2, (String) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(DialogInterface dialogInterface, int i10) {
        startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getActivity().getPackageName())));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(DialogInterface dialogInterface, int i10) {
        J1(MeshOcrGuideFragment.class.getSimpleName());
    }

    @NonNull
    public static MeshOcrGuideFragment U1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshOcrGuideFragment meshOcrGuideFragment = new MeshOcrGuideFragment();
        meshOcrGuideFragment.setArguments(bundle);
        return meshOcrGuideFragment;
    }

    @TargetApi(23)
    private boolean V1() {
        if (N1()) {
            return true;
        }
        return shouldShowRequestPermissionRationale("android.permission.CAMERA");
    }

    private void W1() {
        if (getActivity() != null) {
            new x2.b(getActivity()).m(R.string.ocr_guide_camera_permission).B(R.string.common_go_to_settings, new k(this)).r(R.string.ocr_set_up_manually, new l(this)).O();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: I1 */
    public ib q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ib.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        j1(((ib) this.f21616j).f82650g.f22378b);
        if (S0()) {
            M1();
        }
        super.g1();
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return com.tplink.tpm5.component.quicksetup.viewmodel.common.a.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f76712r = registerForActivityResult(new b.n(), new g(this));
        this.f76713s = registerForActivityResult(new b.m(), new h(this));
    }

    /* access modifiers changed from: protected */
    public void u1() {
        ((ib) this.f21616j).f82650g.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((ib) this.f21616j).f82650g.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((ib) this.f21616j).f82645b.setOnClickListener(new i(this));
        ((ib) this.f21616j).f82646c.setOnClickListener(new j(this));
        if (this.f77876p.b().getOcrAnalyzeResult() != null) {
            K1(this.f77876p.b().getOcrAnalyzeResult());
        } else if (this.f77876p.b().getManuallyGuideEntry() != null) {
            J1(this.f77876p.b().getManuallyGuideEntry());
        }
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
