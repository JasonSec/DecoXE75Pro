package com.tplink.tpm5.component.quicksetup.view.tss.step.guide.ap;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.adapter.r0;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.nc;
import java.util.List;
import sb.c;
import sb.d;

public class MeshTssSelectFragment extends MeshOnboardingBaseFragment<nc, a> {

    /* renamed from: r  reason: collision with root package name */
    private c f78461r;

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(View view) {
        if (this.f78461r == null) {
            this.f78461r = new c();
        }
        if (!this.f78461r.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/guide/ap/MeshTssSelectFragment", "lambda$initView$0", new Object[]{view}))) {
            G1((TssDeviceBean) view.getTag());
        }
    }

    @NonNull
    public static MeshTssSelectFragment F1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshTssSelectFragment meshTssSelectFragment = new MeshTssSelectFragment();
        meshTssSelectFragment.setArguments(bundle);
        return meshTssSelectFragment;
    }

    private void G1(TssDeviceBean tssDeviceBean) {
        if (this.f77877q != null && tssDeviceBean != null) {
            this.f77876p.b().setTssApDevice(tssDeviceBean);
            this.f77877q.g(MeshTssGuideFragment.J1(this.f77876p), MeshTssSelectFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: protected */
    public void B1() {
        if (getActivity() == null) {
            super.B1();
            return;
        }
        getActivity().setResult(MeshOnboardingActivity.f76510x1);
        getActivity().finish();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D1 */
    public nc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return nc.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        B1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        List<TssDeviceBean> tssDeviceList = this.f77876p.b().getTssDeviceList();
        if (tssDeviceList == null || tssDeviceList.isEmpty()) {
            B1();
            return;
        }
        j1(((nc) this.f21616j).f83895b.f22378b);
        r0 r0Var = new r0(tssDeviceList);
        r0Var.i(new d(this));
        ((nc) this.f21616j).f83897d.setAdapter(r0Var);
        T t10 = this.f21616j;
        g.x(((nc) t10).f83895b.f22378b, ((nc) t10).f83898e);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
