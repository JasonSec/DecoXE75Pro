package com.tplink.tpm5.component.quicksetup.view.tss.step.guide.sync;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.o;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import gk.dc;
import java.util.List;
import kotlin.d1;
import sb.c;
import sb.d;

public class MeshTssReplaceRouterFragment extends MeshOnboardingBaseFragment<dc, o> {

    /* renamed from: r  reason: collision with root package name */
    private List<TssNetworkBean> f78466r;

    /* renamed from: s  reason: collision with root package name */
    private c f78467s;

    private void F1() {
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

    private void G1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshTssSelectNewDeviceFragment.F1(this.f77876p), MeshTssSelectNewDeviceFragment.class.getSimpleName());
        }
    }

    private void H1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshTssSelectNetworkFragment.H1(this.f77876p), MeshTssSelectNetworkFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 I1(Drawable drawable) {
        ((dc) this.f21616j).f81289f.setImageDrawable(drawable);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f78467s == null) {
            this.f78467s = new c();
        }
        if (!this.f78467s.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/guide/sync/MeshTssReplaceRouterFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.f78466r.size() > 1) {
                H1();
            } else if (((o) this.f77872l).h().size() > 1) {
                G1();
            } else {
                F1();
            }
        }
    }

    @NonNull
    public static MeshTssReplaceRouterFragment K1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshTssReplaceRouterFragment meshTssReplaceRouterFragment = new MeshTssReplaceRouterFragment();
        meshTssReplaceRouterFragment.setArguments(bundle);
        return meshTssReplaceRouterFragment;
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
    /* renamed from: E1 */
    public dc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return dc.d(layoutInflater, viewGroup, false);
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
        ((o) this.f77872l).l(this.f77876p.b().getTssDeviceList());
        List<TssNetworkBean> g10 = ((o) this.f77872l).g();
        this.f78466r = g10;
        if (g10.size() == 1) {
            ((o) this.f77872l).k(this.f78466r.get(0).getDeviceMac());
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        String str;
        TextView textView;
        j1(((dc) this.f21616j).f81294k.f22378b);
        ((dc) this.f21616j).f81290g.setText(R.string.tss_v2_mesh_sync_replace_title);
        ((dc) this.f21616j).f81286c.setText(R.string.tss_v2_mesh_sync_replace_content);
        if (this.f78466r.size() == 1) {
            TPResUpdateUtils.d(((dc) this.f28066b).f81289f.getContext(), com.tplink.tpm5.util.extensions.b.c(this.f78466r.get(0)), new a(this));
            ((dc) this.f21616j).f81292i.setText(this.f78466r.get(0).getDeviceModel());
            textView = ((dc) this.f21616j).f81293j;
            str = this.f78466r.get(0).getSsid();
        } else {
            ((dc) this.f21616j).f81292i.setText(R.string.fing_client_type_router);
            textView = ((dc) this.f21616j).f81293j;
            str = null;
        }
        textView.setText(str);
        ((dc) this.f21616j).f81285b.setOnClickListener(new b(this));
        T t10 = this.f21616j;
        g.x(((dc) t10).f81294k.f22378b, ((dc) t10).f81290g);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
