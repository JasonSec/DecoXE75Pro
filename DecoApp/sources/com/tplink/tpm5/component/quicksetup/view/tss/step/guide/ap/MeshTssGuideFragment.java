package com.tplink.tpm5.component.quicksetup.view.tss.step.guide.ap;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.o;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import gk.lc;
import kotlin.d1;
import sb.c;
import sb.d;

public class MeshTssGuideFragment extends MeshOnboardingBaseFragment<lc, o> {

    /* renamed from: r  reason: collision with root package name */
    private TssDeviceBean f78459r;

    /* renamed from: s  reason: collision with root package name */
    private c f78460s;

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f78460s == null) {
            this.f78460s = new c();
        }
        if (!this.f78460s.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/guide/ap/MeshTssGuideFragment", "lambda$initView$0", new Object[]{view}))) {
            B1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 H1(Drawable drawable) {
        ((lc) this.f21616j).f83478d.setImageDrawable(drawable);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f78460s == null) {
            this.f78460s = new c();
        }
        if (!this.f78460s.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/guide/ap/MeshTssGuideFragment", "lambda$initView$2", new Object[]{view}))) {
            if (this.f77876p.b().getTssDeviceList().size() <= 1) {
                this.f77876p.b().setTssApDevice(this.f78459r);
            }
            K1();
            this.f77875o.o3(this.f78459r.getDefaultSsid(), this.f78459r.getDefaultPassword());
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.Z(this.f77876p);
                this.f77877q.l();
            }
        }
    }

    @NonNull
    public static MeshTssGuideFragment J1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshTssGuideFragment meshTssGuideFragment = new MeshTssGuideFragment();
        meshTssGuideFragment.setArguments(bundle);
        return meshTssGuideFragment;
    }

    private void K1() {
        TssNetworkBean f10 = ((o) this.f77872l).f(this.f78459r.getDeviceMac());
        if (f10 != null) {
            ((o) this.f77872l).q(this.f78459r, f10);
            this.f77876p.b().setSyncFromIotDevice(true);
        }
    }

    /* access modifiers changed from: protected */
    public void B1() {
        if (this.f77876p.b().getTssDeviceList().size() > 1) {
            p1();
        } else if (getActivity() == null) {
            super.B1();
        } else {
            getActivity().setResult(MeshOnboardingActivity.f76510x1);
            getActivity().finish();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: F1 */
    public lc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return lc.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        B1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<o> r1() {
        return o.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f78459r = this.f77876p.b().getTssDeviceList().size() > 1 ? this.f77876p.b().getTssApDevice() : this.f77876p.b().getTssDeviceList().get(0);
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((lc) this.f21616j).f83480f.f22378b);
        ((lc) this.f21616j).f83480f.f22378b.setNavigationOnClickListener(new a(this));
        if ("Deco".equalsIgnoreCase(this.f78459r.getBrandType())) {
            ((lc) this.f21616j).f83478d.setImageResource(OnboardingDeviceModel.fromModelOrDefault(this.f78459r.getDeviceModel()).getCategoryImageResource());
        } else {
            TPResUpdateUtils.d(((lc) this.f28066b).f83478d.getContext(), com.tplink.tpm5.util.extensions.b.b(this.f78459r), new b(this));
        }
        ((lc) this.f28066b).f83479e.setOnClickListener(new c(this));
        T t10 = this.f21616j;
        g.x(((lc) t10).f83480f.f22378b, ((lc) t10).f83482h);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
