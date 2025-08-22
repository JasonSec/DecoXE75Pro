package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.adapter.ClientAccessControlAdapter;
import com.tplink.tpm5.component.network.client.adapter.d;
import com.tplink.tpm5.component.network.client.adapter.g;
import com.tplink.tpm5.component.network.client.adapter.t1;
import com.tplink.tpm5.component.network.client.adapter.v;
import com.tplink.tpm5.component.network.client.repository.bo.AccessControlModeBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.viewmodel.b0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.z0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kj.b;
import kotlin.d1;
import sb.c;

public class ClientAccessControlActivity extends BaseActivity {

    /* renamed from: b2  reason: collision with root package name */
    private static int f72551b2 = 5;
    /* access modifiers changed from: private */
    public b0 Q;
    /* access modifiers changed from: private */
    public z0 S;
    private c V1;
    private d W;
    private t1 X;
    private t1 Y;
    private ClientAccessControlAdapter Z;

    /* renamed from: b1  reason: collision with root package name */
    private g f72552b1;

    /* renamed from: i1  reason: collision with root package name */
    private g f72553i1;

    /* renamed from: v1  reason: collision with root package name */
    private v f72554v1;

    /* renamed from: x1  reason: collision with root package name */
    private ConcatAdapter f72555x1;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f72556y1 = false;

    class a implements ClientAccessControlAdapter.a {
        a() {
        }

        public void a(View view) {
            if (ClientAccessControlActivity.this.Q.h0()) {
                ClientAccessControlActivity clientAccessControlActivity = ClientAccessControlActivity.this;
                clientAccessControlActivity.onPageReadOnly(clientAccessControlActivity.S.getRoot());
                return;
            }
            b bVar = (b) view.getTag();
            if (bVar != null) {
                ClientAccessControlActivity.this.W2(bVar.b(), true);
            }
        }

        public void b(View view) {
            if (ClientAccessControlActivity.this.Q.h0()) {
                ClientAccessControlActivity clientAccessControlActivity = ClientAccessControlActivity.this;
                clientAccessControlActivity.onPageReadOnly(clientAccessControlActivity.S.getRoot());
                return;
            }
            b bVar = (b) view.getTag();
            if (bVar != null) {
                ClientAccessControlActivity.this.A3(bVar.b());
            }
        }
    }

    /* access modifiers changed from: private */
    public void A3(String str) {
        new x2.b(this).m(R.string.reject_client_access_request).B(R.string.common_reject, new h(this, str)).r(R.string.common_cancel, new i(this, str)).x(new j(this, str)).O();
    }

    private void B3(String str) {
        this.Y.w(str);
        if (this.Y.l().isEmpty()) {
            this.f72554v1.j(false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.Q.E0(arrayList);
    }

    private void D3(kj.a aVar) {
        new x2.b(this).n(getString(R.string.remove_clients_from_the_allow_list, new Object[]{com.tplink.tpm5.util.extensions.b.n(new ClientBean(aVar.f(), aVar.b()), this)})).B(R.string.common_remove, new d(this, aVar)).r(R.string.common_cancel, new e()).O();
    }

    private void E3(int i10) {
        TPModalBottomSheet tPModalBottomSheet;
        Class cls;
        FragmentManager fragmentManager;
        if (this.f72556y1) {
            if (i10 == 0) {
                tPModalBottomSheet = ClientWhiteListSelectFragment.K3();
                tPModalBottomSheet.setCancelable(false);
                fragmentManager = B0();
                cls = ClientWhiteListSelectFragment.class;
            } else {
                tPModalBottomSheet = ClientWhiteListCustomFragment.W3();
                tPModalBottomSheet.setCancelable(false);
                fragmentManager = B0();
                cls = ClientWhiteListCustomFragment.class;
            }
        } else if (i10 == 0) {
            tPModalBottomSheet = ClientBlockListSelectFragment.T3();
            tPModalBottomSheet.setCancelable(false);
            fragmentManager = B0();
            cls = ClientBlockListSelectFragment.class;
        } else {
            tPModalBottomSheet = ClientBlockListCustomFragment.T3();
            tPModalBottomSheet.setCancelable(false);
            fragmentManager = B0();
            cls = ClientBlockListCustomFragment.class;
        }
        tPModalBottomSheet.show(fragmentManager, cls.getName());
    }

    private void F3(kj.a aVar) {
        x2.b bVar = new x2.b(this);
        Object[] objArr = new Object[1];
        objArr[0] = (aVar.f() == null || aVar.f().isEmpty()) ? aVar.e() : aVar.f();
        bVar.n(getString(R.string.network_client_unblock_tip, objArr)).B(R.string.unblock, new b0(this, aVar)).r(R.string.common_cancel, new c0()).O();
    }

    private void G3(String str) {
        new x2.b(this).n(str).B(R.string.common_ok, new b()).O();
    }

    private void H3(String str) {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59158l0, a.c.I2);
        this.X.w(str);
        this.f72553i1.l(this.X.l().size());
        if (this.X.l().isEmpty()) {
            this.f72554v1.j(false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.Q.K0(arrayList);
    }

    /* access modifiers changed from: private */
    public void I3(AccessControlModeBean accessControlModeBean) {
        if (accessControlModeBean != null) {
            boolean equals = AccessControlModeBean.Mode.WHITE_LIST.equals(accessControlModeBean.getAccessControlMode());
            this.f72556y1 = equals;
            this.W.i(equals);
            if (this.f72556y1) {
                this.X.y(true);
            } else {
                this.f72552b1.m(true);
                this.Y.y(true);
                this.Z.l(true);
            }
            z3();
        }
    }

    /* access modifiers changed from: private */
    public void J3(List<ClientAccessBean> list) {
        if (list != null) {
            if (list.isEmpty() || !this.f72556y1) {
                this.f72552b1.m(true);
                this.Z.l(true);
                this.f72555x1.notifyDataSetChanged();
                return;
            }
            this.Z.l(false);
            if (list.size() - f72551b2 > 0) {
                this.f72552b1.m(false);
            } else {
                this.f72552b1.m(true);
            }
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (ClientAccessBean next : list) {
                arrayList.add(new b(next.getMac(), next.getClientType(), next.getTimestamp()));
                i10++;
                if (i10 >= f72551b2) {
                    break;
                }
            }
            Collections.sort(arrayList, new f());
            if (!arrayList.isEmpty()) {
                arrayList.add(0, new b());
            }
            this.Z.o(arrayList);
        }
    }

    /* access modifiers changed from: private */
    public void K3(List<ClientBlockBean> list) {
        if (list != null) {
            z3();
        }
    }

    private void L3() {
        List<ClientBlockBean> S2 = this.f72556y1 ? this.Q.S() : this.Q.R();
        ArrayList arrayList = new ArrayList();
        if (S2 == null || S2.isEmpty()) {
            this.X.y(true);
            this.Y.y(true);
            this.f72553i1.l(0);
            this.f72554v1.j(false);
        } else {
            Map<String, ClientBean> J = this.Q.J();
            Map<String, IotClientBean> I = this.Q.I();
            kj.a aVar = null;
            for (ClientBlockBean l10 : S2) {
                kj.a l11 = q7.l(J, I, l10);
                if (ExtensionsKt.C(this, l11.e(), l11.d())) {
                    aVar = l11;
                } else {
                    arrayList.add(l11);
                }
            }
            if (this.f72556y1) {
                q7.v(arrayList);
                if (aVar != null) {
                    arrayList.add(0, aVar);
                }
                this.Q.L0(arrayList);
                this.Y.y(false);
                this.X.y(true);
                this.Y.x(arrayList);
            } else {
                if (aVar != null) {
                    arrayList.add(0, aVar);
                }
                q7.v(arrayList);
                this.Y.y(true);
                this.X.x(arrayList);
                this.Z.l(true);
                this.X.y(false);
            }
            this.f72553i1.l(arrayList.size());
            this.f72554v1.j(true);
        }
        this.f72553i1.m(false);
        this.f72553i1.k(this.f72556y1);
        this.f72554v1.i(this.f72556y1);
        this.f72555x1.notifyDataSetChanged();
    }

    /* access modifiers changed from: private */
    public void W2(String str, boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.Q.F0(z10, arrayList);
    }

    private void X2(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.blacklist_add_client_select_clients, 0));
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.block_list_add_by_mac_address, 0));
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new c(this)).l(d0.f9815c).m(-getResources().getDimensionPixelSize(R.dimen.tpds_card_view_margin_horizontal)).f().a();
    }

    private void Y2() {
        l2(R.string.wifi_access_control_title);
        if (this.Q.h0()) {
            this.S.f86788g.getRoot().setVisibility(0);
        }
        this.S.f86787f.setLayoutManager(new LinearLayoutManager(this));
        this.W = new d(this.f72556y1);
        this.X = new t1(this, new ArrayList(), true);
        this.Y = new t1(this, new ArrayList(), false);
        this.f72552b1 = new g(this, true, true, this.f72556y1, 0);
        this.f72553i1 = new g(this, false, false, this.f72556y1, 0);
        this.f72554v1 = new v(true, this.f72556y1);
        this.Z = new ClientAccessControlAdapter(this, new ArrayList());
        this.W.j(new k(this));
        this.f72554v1.k(new m(this));
        this.Z.m(new a());
        this.X.z(new n(this));
        this.X.A(new o(this));
        this.Y.z(new p(this));
        this.Y.A(new q(this));
        this.f72553i1.n(new r(this));
        this.f72552b1.n(new s(this));
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        this.f72555x1 = concatAdapter;
        concatAdapter.f(this.W);
        this.f72555x1.f(this.Z);
        this.f72555x1.f(this.f72552b1);
        this.f72555x1.f(this.f72553i1);
        this.f72555x1.f(this.Y);
        this.f72555x1.f(this.X);
        this.f72555x1.f(this.f72554v1);
        this.S.f86787f.setAdapter(this.f72555x1);
        com.tplink.design.util.accessibility.g.g(this.S.f86784c).r(new t(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(AdapterView adapterView, View view, int i10, long j10) {
        E3(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientAccessControlActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.Q.h0()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                K1(ClientAccessModeActivity.class);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientAccessControlActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.Q.h0()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                X2(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientAccessControlActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.Q.h0()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                F3((kj.a) view.getTag());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean d3(View view) {
        if (this.Q.h0()) {
            onPageReadOnly(this.S.getRoot());
            return true;
        }
        F3((kj.a) view.getTag());
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientAccessControlActivity", "lambda$initView$4", new Object[]{view}))) {
            if (this.Q.h0()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                D3((kj.a) view.getTag());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean f3(View view) {
        if (this.Q.h0()) {
            onPageReadOnly(this.S.getRoot());
            return true;
        }
        D3((kj.a) view.getTag());
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientAccessControlActivity", "lambda$initView$6", new Object[]{view}))) {
            if (this.Q.h0()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                X2(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientAccessControlActivity", "lambda$initView$7", new Object[]{view}))) {
            f72551b2 += 5;
            J3(this.Q.N().f());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i3() {
        return this.S.f86786e.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(String str, DialogInterface dialogInterface, int i10) {
        this.Z.n(str, false);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(String str, DialogInterface dialogInterface) {
        this.Z.n(str, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(String str, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        W2(str, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(Boolean bool) {
        if (bool == null || Boolean.FALSE.equals(bool)) {
            z3();
            nk.b.D(getString(R.string.common_save_failed), this.S.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(List list) {
        if (list != null) {
            z3();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 o3(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(Integer num) {
        if (num != null) {
            if (num.intValue() == -5201) {
                G3(getString(R.string.blocklist_limit_reached, new Object[]{Integer.valueOf(this.Q.X())}));
            } else if (num.intValue() != 0) {
                TPSnackBar.p(this.S.getRoot(), getString(R.string.common_save_failed), new u());
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 q3(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(Pair pair) {
        String str;
        if (pair != null) {
            if (((Integer) pair.second).intValue() == -5701) {
                G3(getString(R.string.allowlist_limit_reached, new Object[]{Integer.valueOf(this.Q.W())}));
                str = null;
            } else if (((Integer) pair.second).intValue() == 1) {
                str = getString(R.string.client_approved_to_join_this_network, new Object[]{pair.first});
            } else if (((Integer) pair.second).intValue() == 2) {
                str = getString(R.string.client_rejected_to_join_this_network, new Object[]{pair.first});
            } else {
                str = getString(R.string.common_save_failed);
            }
            if (str != null) {
                TPSnackBar.p(this.S.getRoot(), str, new g());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(Boolean bool) {
        this.S.f86784c.setVisibility(bool.booleanValue() ? 0 : 8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(kj.a aVar, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        B3(aVar.e());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(kj.a aVar, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        H3(aVar.e());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int y3(b bVar, b bVar2) {
        return (int) (bVar2.c() - bVar.c());
    }

    private void z3() {
        if (this.f72556y1) {
            J3(this.Q.N().f());
        } else {
            this.f72552b1.m(true);
            this.Z.l(true);
        }
        L3();
    }

    public void C3() {
        this.Q.a0().j(this, new a(this));
        this.Q.Y().j(this, new l(this));
        this.Q.M().j(this, new v(this));
        this.Q.F().j(this, new w(this));
        this.Q.N().j(this, new x(this));
        this.Q.P().j(this, new y(this));
        this.Q.C().j(this, new z(this));
        this.Q.Q().j(this, new a0(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        b0 b0Var = (b0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(b0.class);
        this.Q = b0Var;
        b0Var.E();
        this.Q.T();
        Y2();
        C3();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        z0 c10 = z0.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
    }
}
