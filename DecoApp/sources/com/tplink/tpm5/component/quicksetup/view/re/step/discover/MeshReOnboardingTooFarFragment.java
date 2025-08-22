package com.tplink.tpm5.component.quicksetup.view.re.step.discover;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.c0;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.k0;
import gk.ob;
import sb.c;
import sb.d;

public class MeshReOnboardingTooFarFragment extends MeshOnboardingBaseFragment<ob, k0> {

    /* renamed from: t  reason: collision with root package name */
    private static final String f78322t = "IS_RE_ONBOARDING_DISCOVER";

    /* renamed from: r  reason: collision with root package name */
    private boolean f78323r;

    /* renamed from: s  reason: collision with root package name */
    private c f78324s;

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(View view) {
        if (this.f78324s == null) {
            this.f78324s = new c();
        }
        if (!this.f78324s.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/discover/MeshReOnboardingTooFarFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f78323r) {
                ((k0) this.f77872l).C();
            } else {
                ((c0) new w0(getActivity() == null ? this : getActivity(), (w0.b) getActivity() == null ? new u0((Fragment) this) : new u0(getActivity())).a(c0.class)).L();
            }
            p1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f78324s == null) {
            this.f78324s = new c();
        }
        if (!this.f78324s.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/discover/MeshReOnboardingTooFarFragment", "lambda$initView$1", new Object[]{view}))) {
            s1();
        }
    }

    @NonNull
    public static MeshReOnboardingTooFarFragment H1(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f78322t, z10);
        MeshReOnboardingTooFarFragment meshReOnboardingTooFarFragment = new MeshReOnboardingTooFarFragment();
        meshReOnboardingTooFarFragment.setArguments(bundle);
        return meshReOnboardingTooFarFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public ob q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ob.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<k0> r1() {
        return k0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null && getArguments().containsKey(f78322t)) {
            this.f78323r = getArguments().getBoolean(f78322t);
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((ob) this.f21616j).f84175h.f22378b);
        ((ob) this.f21616j).f84175h.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((ob) this.f21616j).f84175h.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((ob) this.f21616j).f84176i.setOnClickListener(new r(this));
        ((ob) this.f21616j).f84173f.setOnClickListener(new s(this));
        g.g(((ob) this.f21616j).f84174g).t();
        T t10 = this.f21616j;
        g.x(((ob) t10).f84175h.f22378b, ((ob) t10).f84174g);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
