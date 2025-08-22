package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.template.navigation.PageNavigationAction;
import com.tplink.tpm5.component.onboarding.template.navigation.data.PageNavigationData;
import com.tplink.tpm5.component.onboarding.template.page.PagerPageFragment;
import com.tplink.tpm5.component.onboarding.template.page.PagerPageViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import sk.c;
import td.a;

public class MeshPageBaseFragment extends PagerPageFragment<MeshGuidePageViewModel> {

    /* renamed from: q  reason: collision with root package name */
    public static final String f76786q = "has_modem";

    /* renamed from: r  reason: collision with root package name */
    public static final String f76787r = "has_router";

    /* renamed from: s  reason: collision with root package name */
    public static final String f76788s = "not_has_modem";

    /* renamed from: t  reason: collision with root package name */
    public static final String f76789t = "has_combo_port_has_modem";

    /* renamed from: u  reason: collision with root package name */
    public static final String f76790u = "has_combo_port_not_has_modem";

    /* renamed from: v  reason: collision with root package name */
    public static final String f76791v = "not_has_combo_port_has_modem";

    /* renamed from: w  reason: collision with root package name */
    public static final String f76792w = "not_has_combo_port_not_has_modem";

    /* renamed from: p  reason: collision with root package name */
    private t0 f76793p;

    @NonNull
    public static MeshPageBaseFragment u1(PagerPageViewModel<MeshGuidePageViewModel> pagerPageViewModel) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("EXTRA_PAGE_VIEW_MODEL", pagerPageViewModel);
        MeshPageBaseFragment meshPageBaseFragment = new MeshPageBaseFragment();
        meshPageBaseFragment.setArguments(bundle);
        return meshPageBaseFragment;
    }

    private void v1(PageNavigationData pageNavigationData) {
        t0 t0Var;
        int i10;
        if (pageNavigationData != null) {
            if (f76787r.equals(pageNavigationData.b())) {
                a.f("have router !!!");
                this.f76793p.b3(true);
            } else if (f76786q.equals(pageNavigationData.b())) {
                a.f("have modem !!!");
                this.f76793p.a3(true);
            } else if (f76788s.equals(pageNavigationData.b())) {
                a.f("not have modem !!!");
                this.f76793p.a3(false);
            } else {
                if (f76789t.equals(pageNavigationData.b())) {
                    a.f("sfp+ port have modem !!!");
                    this.f76793p.a3(true);
                } else if (f76790u.equals(pageNavigationData.b())) {
                    a.f("sfp+ port not have modem !!!");
                    this.f76793p.a3(false);
                } else {
                    if (f76791v.equals(pageNavigationData.b())) {
                        a.f("combo port have modem !!!");
                        this.f76793p.a3(true);
                    } else if (f76792w.equals(pageNavigationData.b())) {
                        a.f("combo port not have modem !!!");
                        this.f76793p.a3(false);
                    } else {
                        return;
                    }
                    t0Var = this.f76793p;
                    i10 = 0;
                    t0Var.R2(i10);
                }
                t0Var = this.f76793p;
                i10 = 1;
                t0Var.R2(i10);
            }
        }
    }

    private void w1(MeshGuidePageViewModel meshGuidePageViewModel) {
        if (meshGuidePageViewModel != null && meshGuidePageViewModel.p() != null) {
            c.k().y(meshGuidePageViewModel.p());
        }
    }

    /* access modifiers changed from: protected */
    public void g1() {
        PageNavigationAction pageNavigationAction;
        PageNavigationAction pageNavigationAction2;
        super.g1();
        this.f76793p = (t0) new w0(getActivity() == null ? this : getActivity(), (w0.b) new u0(getActivity())).a(t0.class);
        PagerPageViewModel<T> pagerPageViewModel = this.f75314m;
        if (!(pagerPageViewModel == null || pagerPageViewModel.j() == null || this.f75314m.j().get(Integer.valueOf(R.id.primary_button)) == null || (pageNavigationAction2 = this.f75314m.j().get(Integer.valueOf(R.id.primary_button))) == null)) {
            v1((PageNavigationData) pageNavigationAction2.getData());
        }
        PagerPageViewModel<T> pagerPageViewModel2 = this.f75314m;
        if (!(pagerPageViewModel2 == null || pagerPageViewModel2.j() == null || this.f75314m.j().get(Integer.valueOf(R.id.next_button)) == null || (pageNavigationAction = this.f75314m.j().get(Integer.valueOf(R.id.next_button))) == null)) {
            v1((PageNavigationData) pageNavigationAction.getData());
        }
        PagerPageViewModel<T> pagerPageViewModel3 = this.f75314m;
        if (pagerPageViewModel3 != null) {
            w1((MeshGuidePageViewModel) pagerPageViewModel3.e());
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public com.tplink.tpm5.component.onboarding.template.a<MeshGuidePageViewModel> p1(View view) {
        return new com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.c(view);
    }

    /* access modifiers changed from: protected */
    public PagerPageViewModel<MeshGuidePageViewModel> q1(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return (PagerPageViewModel) bundle.getParcelable("EXTRA_PAGE_VIEW_MODEL");
    }
}
