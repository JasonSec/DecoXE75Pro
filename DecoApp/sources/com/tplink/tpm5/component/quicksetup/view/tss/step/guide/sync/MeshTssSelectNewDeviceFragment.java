package com.tplink.tpm5.component.quicksetup.view.tss.step.guide.sync;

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
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.o;
import gk.nc;
import sb.c;
import sb.d;

public class MeshTssSelectNewDeviceFragment extends MeshOnboardingBaseFragment<nc, o> {

    /* renamed from: r  reason: collision with root package name */
    private c f78469r;

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(View view) {
        if (this.f78469r == null) {
            this.f78469r = new c();
        }
        if (!this.f78469r.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/guide/sync/MeshTssSelectNewDeviceFragment", "lambda$initView$0", new Object[]{view}))) {
            TssDeviceBean tssDeviceBean = (TssDeviceBean) view.getTag();
            ((o) this.f77872l).p(tssDeviceBean);
            this.f77875o.o3(tssDeviceBean.getDefaultSsid(), tssDeviceBean.getDefaultPassword());
            this.f77876p.b().setTssDeviceList(((o) this.f77872l).h());
            this.f77876p.b().setTssApDevice(tssDeviceBean);
            this.f77877q.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    @NonNull
    public static MeshTssSelectNewDeviceFragment F1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshTssSelectNewDeviceFragment meshTssSelectNewDeviceFragment = new MeshTssSelectNewDeviceFragment();
        meshTssSelectNewDeviceFragment.setArguments(bundle);
        return meshTssSelectNewDeviceFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D1 */
    public nc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return nc.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        p1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<o> r1() {
        return o.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((nc) this.f21616j).f83895b.f22378b);
        r0 r0Var = new r0(((o) this.f77872l).h());
        r0Var.i(new d(this));
        ((nc) this.f21616j).f83897d.setAdapter(r0Var);
        T t10 = this.f21616j;
        g.x(((nc) t10).f83895b.f22378b, ((nc) t10).f83898e);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
