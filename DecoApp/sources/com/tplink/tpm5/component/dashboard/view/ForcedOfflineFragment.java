package com.tplink.tpm5.component.dashboard.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.b;
import com.tplink.tpm5.component.dashboard.adapter.f;
import com.tplink.tpm5.component.dashboard.adapter.g;
import com.tplink.tpm5.component.dashboard.viewmodel.d1;
import gk.b9;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class ForcedOfflineFragment extends BaseFragment<b9> {

    /* renamed from: l  reason: collision with root package name */
    private d1 f60727l = null;

    /* renamed from: m  reason: collision with root package name */
    private c f60728m;

    @NonNull
    private f s1() {
        f fVar = new f(this.f60727l.K0(), (GenericNetwork) null, this.f60727l.m1());
        fVar.p(new s0(this));
        return fVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t1(View view) {
        GenericNetwork genericNetwork;
        if (this.f60728m == null) {
            this.f60728m = new c();
        }
        if (!this.f60728m.b(d.b("com/tplink/tpm5/component/dashboard/view/ForcedOfflineFragment", "lambda$getMeshNetworkListAdapter$1", new Object[]{view})) && (genericNetwork = (GenericNetwork) view.getTag()) != null) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.E0, a.c.f59400l3);
            this.f60727l.x2(genericNetwork);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u1(View view) {
        if (this.f60728m == null) {
            this.f60728m = new c();
        }
        if (!this.f60728m.b(d.b("com/tplink/tpm5/component/dashboard/view/ForcedOfflineFragment", "lambda$setupNetworkList$0", new Object[]{view}))) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.E0, a.c.f59394k3);
            com.tplink.tpm5.component.quicksetup.view.common.d.h(requireActivity());
        }
    }

    private void v1() {
        ((b9) this.f21616j).f80696c.f81572c.setTitle(getString(R.string.dashboard_drop_down_view_header_title));
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        f s12 = s1();
        g gVar = new g();
        gVar.g(new r0(this));
        concatAdapter.f(s12);
        concatAdapter.f(gVar);
        ((b9) this.f21616j).f80695b.setAdapter(concatAdapter);
    }

    /* access modifiers changed from: private */
    public void w1(Boolean bool) {
        TPMaterialToolBar tPMaterialToolBar;
        String str;
        if (Boolean.TRUE.equals(bool)) {
            ((b9) this.f21616j).f80696c.f81576g.setNavigationIcon((int) R.drawable.layer_svg_nav_drawer_message_new);
            tPMaterialToolBar = ((b9) this.f21616j).f80696c.f81576g;
            str = com.tplink.design.util.accessibility.g.s(getString(R.string.sidebar_app_settings), getString(R.string.dashboard_network_unread));
        } else {
            ((b9) this.f21616j).f80696c.f81576g.setNavigationIcon((int) R.drawable.mp_svg_nav_drawer);
            tPMaterialToolBar = ((b9) this.f21616j).f80696c.f81576g;
            str = getString(R.string.sidebar_app_settings);
        }
        tPMaterialToolBar.setNavigationContentDescription((CharSequence) str);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        j1(((b9) this.f21616j).f80696c.f81576g);
        ((b9) this.f21616j).f80696c.f81576g.setNavigationContentDescription((CharSequence) getString(R.string.sidebar_app_settings));
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f60727l = (d1) new w0((a1) requireActivity(), (w0.b) new b(requireActivity())).a(d1.class);
        v1();
        this.f60727l.B0().j(getViewLifecycleOwner(), new t0(this));
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: r1 */
    public b9 q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return b9.d(layoutInflater, viewGroup, false);
    }
}
