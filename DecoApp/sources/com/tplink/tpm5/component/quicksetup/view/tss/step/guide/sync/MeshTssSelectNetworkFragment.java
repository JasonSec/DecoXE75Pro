package com.tplink.tpm5.component.quicksetup.view.tss.step.guide.sync;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.adapter.x0;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.o;
import gk.nc;
import sb.c;
import sb.d;

public class MeshTssSelectNetworkFragment extends MeshOnboardingBaseFragment<nc, o> {

    /* renamed from: r  reason: collision with root package name */
    private c f78468r;

    private void E1() {
        if (this.f77877q != null) {
            TssDeviceBean tssDeviceBean = ((o) this.f77872l).h().get(0);
            ((o) this.f77872l).p(tssDeviceBean);
            this.f77875o.o3(tssDeviceBean.getDefaultSsid(), tssDeviceBean.getDefaultPassword());
            this.f77876p.b().setTssDeviceList(((o) this.f77872l).h());
            this.f77876p.b().setTssApDevice(tssDeviceBean);
            this.f77877q.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    private void F1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshTssSelectNewDeviceFragment.F1(this.f77876p), MeshTssSelectNewDeviceFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f78468r == null) {
            this.f78468r = new c();
        }
        if (!this.f78468r.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/guide/sync/MeshTssSelectNetworkFragment", "lambda$initView$0", new Object[]{view}))) {
            ((o) this.f77872l).k((String) view.getTag());
            if (((o) this.f77872l).h().size() > 1) {
                F1();
            } else {
                E1();
            }
        }
    }

    @NonNull
    public static MeshTssSelectNetworkFragment H1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshTssSelectNetworkFragment meshTssSelectNetworkFragment = new MeshTssSelectNetworkFragment();
        meshTssSelectNetworkFragment.setArguments(bundle);
        return meshTssSelectNetworkFragment;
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
        ((nc) this.f21616j).f83898e.setText(R.string.tss_v2_mesh_sync_select_network_title);
        ((nc) this.f21616j).f83896c.setVisibility(8);
        x0 x0Var = new x0(((o) this.f77872l).g());
        x0Var.i(new c(this));
        ((nc) this.f21616j).f83897d.setAdapter(x0Var);
        T t10 = this.f21616j;
        g.x(((nc) t10).f83895b.f22378b, ((nc) t10).f83898e);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
