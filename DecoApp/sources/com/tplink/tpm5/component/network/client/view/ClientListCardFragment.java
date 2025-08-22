package com.tplink.tpm5.component.network.client.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.adapter.y0;
import com.tplink.tpm5.component.network.client.adapter.z0;
import com.tplink.tpm5.component.network.client.viewmodel.o1;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import com.tplink.tpm5.component.network.scaffold.view.CardViewFragment;
import com.tplink.tpm5.util.extensions.b;
import gk.v8;
import java.util.ArrayList;
import java.util.List;
import kj.e;
import kj.f;
import sb.c;
import sb.d;

public class ClientListCardFragment extends CardViewFragment<v8> {

    /* renamed from: m  reason: collision with root package name */
    private o1 f72604m;

    /* renamed from: n  reason: collision with root package name */
    private y0 f72605n;

    /* renamed from: o  reason: collision with root package name */
    private z0 f72606o;

    /* renamed from: p  reason: collision with root package name */
    private GridLayoutManager f72607p;

    /* renamed from: q  reason: collision with root package name */
    private c f72608q;

    class a implements y0.d {
        a() {
        }

        public void a(View view) {
        }

        public void b(View view) {
            ClientListCardFragment.this.A1("client");
        }

        public void c(View view) {
        }

        public void d(View view) {
            ClientListCardFragment.this.A1("client");
        }
    }

    /* access modifiers changed from: private */
    public void A1(String str) {
        sk.c.k().v("CategoryNetwork", "ActionClick", str);
        Intent intent = new Intent(requireActivity(), ClientListActivity.class);
        intent.putExtra(b.f79482i, false);
        startActivity(intent);
    }

    private void B1() {
        g.g(((v8) this.f74768l).getRoot()).g().r(new w5(this)).h(new x5(this));
    }

    private void C1() {
        int i10;
        GridLayoutManager gridLayoutManager;
        ((v8) this.f74768l).f85875c.setOnClickListener(new y5(this));
        y0 y0Var = new y0(requireContext(), this.f72604m.n1());
        this.f72605n = y0Var;
        y0Var.S(new a());
        ((v8) this.f74768l).f85880h.setLayoutManager(new LinearLayoutManager(requireContext()));
        ((v8) this.f74768l).f85880h.setAdapter(this.f72605n);
        this.f72607p = new GridLayoutManager(getContext(), 3);
        if (g.E(requireContext())) {
            gridLayoutManager = this.f72607p;
            i10 = 0;
        } else {
            gridLayoutManager = this.f72607p;
            i10 = 1;
        }
        gridLayoutManager.setOrientation(i10);
        ((v8) this.f74768l).f85879g.setLayoutManager(this.f72607p);
        z0 z0Var = new z0();
        this.f72606o = z0Var;
        z0Var.g(new z5(this));
        ((v8) this.f74768l).f85879g.setAdapter(this.f72606o);
        L1();
        B1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String D1() {
        return getString(R.string.network_scaffold_device_card_view_detail_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(View view) {
        if (this.f72608q == null) {
            this.f72608q = new c();
        }
        if (!this.f72608q.b(d.b("com/tplink/tpm5/component/network/client/view/ClientListCardFragment", "lambda$initView$1", new Object[]{view}))) {
            A1("client");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(View view) {
        if (this.f72608q == null) {
            this.f72608q = new c();
        }
        if (!this.f72608q.b(d.b("com/tplink/tpm5/component/network/client/view/ClientListCardFragment", "lambda$initView$2", new Object[]{view}))) {
            A1(((f) view.getTag()).c());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(Void voidR) {
        M1();
    }

    /* access modifiers changed from: private */
    @NonNull
    public String H1() {
        String str;
        String string = getString(this.f72604m.i3() > 1 ? R.string.dashboard_network_online_clients_with_placeholder : R.string.dashboard_network_online_client_with_placeholder, Integer.valueOf(this.f72604m.i3()));
        if (((v8) this.f74768l).f85879g.getVisibility() != 0) {
            return string;
        }
        String[] strArr = new String[2];
        strArr[0] = getString(R.string.wireless_main_network);
        int h32 = this.f72604m.h3();
        int i10 = R.string.online_clients_with_placeholder;
        strArr[1] = getString(h32 != 1 ? R.string.online_clients_with_placeholder : R.string.online_client_with_placeholder, Integer.valueOf(this.f72604m.h3()));
        String s10 = g.s(strArr);
        String str2 = "";
        if (this.f72604m.w1()) {
            String[] strArr2 = new String[2];
            strArr2[0] = getString(R.string.wireless_guest_network);
            strArr2[1] = getString(this.f72604m.f3() != 1 ? R.string.online_clients_with_placeholder : R.string.online_client_with_placeholder, Integer.valueOf(this.f72604m.f3()));
            str = g.s(strArr2);
        } else {
            str = str2;
        }
        if (this.f72604m.k1()) {
            String[] strArr3 = new String[2];
            strArr3[0] = getString(R.string.wireless_other_network);
            if (this.f72604m.g3() == 1) {
                i10 = R.string.online_client_with_placeholder;
            }
            strArr3[1] = getString(i10, Integer.valueOf(this.f72604m.g3()));
            str2 = g.s(strArr3);
        }
        return g.s(string, s10, str, str2);
    }

    /* access modifiers changed from: private */
    public void I1(e eVar) {
        if (eVar != null) {
            L1();
            ((v8) this.f74768l).f85878f.setText(z1(this.f72604m.i3(), this.f72604m.i3() != 1 ? R.string.dashboard_network_online_clients_with_placeholder : R.string.dashboard_network_online_client_with_placeholder));
            if (this.f72604m.X0()) {
                ((v8) this.f74768l).f85879g.setVisibility(8);
                ((v8) this.f74768l).f85877e.setVisibility(8);
                J1(eVar.g());
                return;
            }
            int i10 = 0;
            ((v8) this.f74768l).f85877e.setVisibility((this.f72604m.w1() || this.f72604m.k1()) ? 8 : 0);
            RecyclerView recyclerView = ((v8) this.f74768l).f85879g;
            if (!this.f72604m.w1() && !this.f72604m.k1()) {
                i10 = 8;
            }
            recyclerView.setVisibility(i10);
            if (this.f72604m.w1() || this.f72604m.k1()) {
                K1();
            }
            ((v8) this.f74768l).f85880h.setVisibility(8);
            ((v8) this.f74768l).f85882j.setVisibility(8);
        }
    }

    private void J1(nj.e eVar) {
        List<NetworkDeviceBean> b10 = eVar == null ? null : eVar.b();
        if (b10 == null || b10.isEmpty()) {
            ((v8) this.f74768l).f85880h.setVisibility(8);
            ((v8) this.f74768l).f85882j.setVisibility(0);
            return;
        }
        ((v8) this.f74768l).f85880h.setVisibility(0);
        ((v8) this.f74768l).f85882j.setVisibility(8);
        this.f72605n.K(this.f72604m.d3(b10), 0, false, Boolean.valueOf(this.f72604m.n1()));
    }

    private void K1() {
        ((v8) this.f74768l).f85879g.setVisibility(0);
        boolean l10 = AccessibilityManager.f58274a.l();
        ArrayList arrayList = new ArrayList();
        String string = getString(R.string.common_main_deco);
        int h32 = this.f72604m.h3();
        int i10 = R.string.online_clients_with_placeholder;
        arrayList.add(new f(string, getString(h32 != 1 ? R.string.online_clients_with_placeholder : R.string.online_client_with_placeholder, Integer.valueOf(this.f72604m.h3())), l10 ? R.color.color_client_main_fill_bg_high_contrast : R.color.color_client_main_fill_bg, B0(R.attr.colorPrimary), R.drawable.svg_client_main_network, a.c.f59444t));
        if (this.f72604m.w1()) {
            arrayList.add(new f(getString(R.string.common_guest_title), getString(this.f72604m.f3() != 1 ? R.string.online_clients_with_placeholder : R.string.online_client_with_placeholder, Integer.valueOf(this.f72604m.f3())), l10 ? R.color.color_client_guest_fill_bg_high_contrast : R.color.color_client_guest_fill_bg, l10 ? R.color.color_client_guest_text_high_contrast : R.color.color_client_guest_text, R.drawable.svg_client_guest_network, a.c.f59450u));
        }
        if (this.f72604m.k1()) {
            String string2 = getString(R.string.client_type_other);
            if (this.f72604m.g3() == 1) {
                i10 = R.string.online_client_with_placeholder;
            }
            arrayList.add(new f(string2, getString(i10, Integer.valueOf(this.f72604m.g3())), l10 ? R.color.color_client_iot_fill_bg_high_contrast : R.color.color_client_iot_fill_bg, B0(R.attr.colorSecondaryVariant), R.drawable.svg_client_other_network, a.c.f59456v));
        }
        this.f72607p.E(arrayList.size());
        this.f72606o.h(arrayList);
    }

    private void L1() {
        if (this.f72604m.X0() || this.f72604m.k1() || this.f72604m.w1()) {
            ((v8) this.f74768l).f85881i.setText(getString(R.string.network_online_clients_with_placeholder, Integer.valueOf(this.f72604m.i3())));
            return;
        }
        ((v8) this.f74768l).f85881i.setText(R.string.dashboard_network_online_clients);
    }

    private void M1() {
        L1();
        if (this.f72604m.w1() || this.f72604m.k1() || this.f72604m.X0()) {
            ((v8) this.f74768l).f85881i.setVisibility(0);
            ((v8) this.f74768l).f85877e.setVisibility(8);
            if (this.f72604m.X0()) {
                ((v8) this.f74768l).f85879g.setVisibility(8);
                e f10 = this.f72604m.E0().f();
                if (f10 != null) {
                    J1(f10.g());
                    return;
                }
                return;
            }
            ((v8) this.f74768l).f85879g.setVisibility(0);
            ((v8) this.f74768l).f85880h.setVisibility(8);
            ((v8) this.f74768l).f85882j.setVisibility(8);
            K1();
            return;
        }
        ((v8) this.f74768l).f85880h.setVisibility(8);
        ((v8) this.f74768l).f85882j.setVisibility(8);
        ((v8) this.f74768l).f85879g.setVisibility(8);
        ((v8) this.f74768l).f85881i.setVisibility(0);
        ((v8) this.f74768l).f85877e.setVisibility(0);
        ((v8) this.f74768l).f85878f.setText(z1(this.f72604m.i3(), this.f72604m.i3() != 1 ? R.string.dashboard_network_online_clients_with_placeholder : R.string.dashboard_network_online_client_with_placeholder));
    }

    private SpannableString z1(int i10, int i11) {
        return com.tplink.tpm5.util.spannable.d.H().j(getContext(), i11, String.valueOf(i10), -1);
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        this.f72604m.L2();
        this.f72604m.M2();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        if (!S0()) {
            q1();
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f72604m = (o1) new w0((a1) this, (w0.b) new i((Fragment) this)).a(o1.class);
        C1();
        this.f72604m.e3().j(getViewLifecycleOwner(), new u5(this));
        this.f72604m.E0().j(getViewLifecycleOwner(), new v5(this));
    }

    /* access modifiers changed from: protected */
    public void q1() {
        this.f72604m.w2();
    }

    /* access modifiers changed from: protected */
    /* renamed from: y1 */
    public v8 o1(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return v8.d(layoutInflater, viewGroup, true);
    }
}
