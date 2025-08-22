package com.tplink.tpm5.component.quicksetup.view.ap.step.successfulsetup;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import b.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.tip.PlacementGuideContainerFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.f;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.qa;
import org.libpag.PAGView;
import sb.c;
import sb.d;

public class MeshAutoMeshGuideFragment extends MeshOnboardingBaseFragment<qa, f> {

    /* renamed from: v  reason: collision with root package name */
    private static final String f77197v = "pag/onboarding/success/mesh_onboarding_auto_mesh_guide.pag";

    /* renamed from: w  reason: collision with root package name */
    private static final String f77198w = "pag/dashboard/plug_deco_guide.pag";

    /* renamed from: x  reason: collision with root package name */
    private static final String f77199x = "pag/dashboard/setup_led_guide.pag";

    /* renamed from: y  reason: collision with root package name */
    private static final int f77200y = 0;

    /* renamed from: z  reason: collision with root package name */
    private static final int f77201z = 1;

    /* renamed from: r  reason: collision with root package name */
    private int f77202r = 0;

    /* renamed from: s  reason: collision with root package name */
    private PAGView.PAGViewListener f77203s;

    /* renamed from: t  reason: collision with root package name */
    private final g<Intent> f77204t = I1();

    /* renamed from: u  reason: collision with root package name */
    private c f77205u;

    class a implements PAGView.PAGViewListener {
        a() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
            ((qa) MeshAutoMeshGuideFragment.this.f21616j).f84705i.removeListener(this);
            MeshAutoMeshGuideFragment.this.O1(MeshAutoMeshGuideFragment.f77199x, 0);
        }

        public void onAnimationRepeat(PAGView pAGView) {
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    @NonNull
    private g<Intent> I1() {
        return registerForActivityResult(new b.n(), new c(this));
    }

    private void J1() {
        if (this.f77877q != null) {
            Intent intent = new Intent();
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, true);
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h, this.f77876p.b().getMasterResult());
            requireActivity().setResult(MeshOnboardingActivity.f76511y1, intent);
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            J1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        if (this.f77205u == null) {
            this.f77205u = new c();
        }
        if (!this.f77205u.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/successfulsetup/MeshAutoMeshGuideFragment", "lambda$initView$0", new Object[]{view}))) {
            PlacementGuideContainerFragment.u3(this.f77876p).show(getChildFragmentManager(), PlacementGuideContainerFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f77205u == null) {
            this.f77205u = new c();
        }
        if (!this.f77205u.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/successfulsetup/MeshAutoMeshGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.f77202r == 0) {
                Q1();
            } else if (((f) this.f77872l).m()) {
                n<String, Bundle> c10 = rf.a.c("trial", a.c.Z4, "security", a.c.Z4);
                this.f77204t.b(r0((String) c10.f9452a, (Bundle) c10.f9453b, (Integer) null));
            } else {
                J1();
            }
        }
    }

    @NonNull
    public static MeshAutoMeshGuideFragment N1(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshAutoMeshGuideFragment meshAutoMeshGuideFragment = new MeshAutoMeshGuideFragment();
        meshAutoMeshGuideFragment.setArguments(bundle);
        return meshAutoMeshGuideFragment;
    }

    /* access modifiers changed from: private */
    public void O1(String str, int i10) {
        if (getContext() != null) {
            ((qa) this.f21616j).f84705i.setComposition(ExtensionsKt.R(getContext(), str));
            ((qa) this.f21616j).f84705i.setRepeatCount(i10);
            ((qa) this.f21616j).f84705i.play();
        }
    }

    private void P1() {
        this.f77202r = 0;
        ((qa) this.f21616j).f84704h.setText(R.string.onboarding_optimize_auto_mesh_guide_title);
        ((qa) this.f21616j).f84700d.setText(R.string.onboarding_optimize_auto_mesh_guide_content);
        ((qa) this.f21616j).f84702f.setVisibility(this.f77875o.p1() ? 0 : 8);
        ((qa) this.f21616j).f84699c.setVisibility(8);
        ((qa) this.f21616j).f84701e.setVisibility(8);
        ((qa) this.f21616j).f84706j.setVisibility(0);
        ((qa) this.f21616j).f84703g.setText(R.string.common_next);
        ((qa) this.f21616j).f84705i.removeListener(this.f77203s);
        O1(f77197v, 0);
        com.tplink.design.util.accessibility.g.b(((qa) this.f21616j).f84704h);
    }

    private void Q1() {
        this.f77202r = 1;
        ((qa) this.f21616j).f84704h.setText(R.string.onboarding_optimize_device_led_guide_title);
        ((qa) this.f21616j).f84700d.setText(R.string.onboarding_optimize_device_led_guide_content);
        ((qa) this.f21616j).f84702f.setVisibility(8);
        int i10 = 0;
        ((qa) this.f21616j).f84699c.setVisibility(0);
        TextView textView = ((qa) this.f21616j).f84701e;
        if (!this.f77876p.b().isSupportAvs()) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        ((qa) this.f21616j).f84706j.setVisibility(8);
        ((qa) this.f21616j).f84703g.setText(R.string.common_done);
        if (this.f77875o.p1()) {
            p.t().f0(this.f77875o.o1());
        }
        ((qa) this.f21616j).f84705i.addListener(this.f77203s);
        O1(f77198w, 1);
        com.tplink.design.util.accessibility.g.b(((qa) this.f21616j).f84704h);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: H1 */
    public qa q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return qa.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        if (this.f77202r != 1) {
            return super.m();
        }
        P1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<f> r1() {
        return f.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77203s = new a();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((qa) this.f21616j).f84707k.f22378b);
        ((qa) this.f21616j).f84706j.setOnClickListener(new a(this));
        ((qa) this.f21616j).f84703g.setOnClickListener(new b(this));
        P1();
        com.tplink.design.util.accessibility.g.g(((qa) this.f21616j).f84706j).g();
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
