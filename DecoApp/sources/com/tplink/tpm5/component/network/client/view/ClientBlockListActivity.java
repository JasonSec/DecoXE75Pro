package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.adapter.q;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.viewmodel.g0;
import gk.b1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kj.a;
import kotlin.d1;
import nk.b;
import sb.c;
import sb.d;

public class ClientBlockListActivity extends BaseActivity {
    private g0 Q;
    private b1 S;
    private q W;
    private c X;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(AdapterView adapterView, View view, int i10, long j10) {
        FragmentManager B0;
        Class cls;
        TPModalBottomSheet tPModalBottomSheet;
        if (this.Q.t()) {
            onPageReadOnly(this.S.getRoot());
            return;
        }
        if (i10 == 0) {
            B0 = B0();
            cls = ClientBlockListSelectFragment.class;
            tPModalBottomSheet = (ClientBlockListSelectFragment) B0.G0().a(getClassLoader(), cls.getName());
        } else if (i10 == 1) {
            B0 = B0();
            cls = ClientBlockListCustomFragment.class;
            tPModalBottomSheet = (ClientBlockListCustomFragment) B0.G0().a(getClassLoader(), cls.getName());
        } else {
            return;
        }
        tPModalBottomSheet.setCancelable(false);
        tPModalBottomSheet.show(B0, cls.getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/network/client/view/ClientBlockListActivity", "lambda$initView$0", new Object[]{view}))) {
            N2((a) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean C2(View view) {
        N2((a) view.getTag());
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(Boolean bool) {
        if (bool == null || Boolean.FALSE.equals(bool)) {
            L2();
            b.D(getString(R.string.common_save_failed), this.S.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(List list) {
        if (list != null) {
            L2();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 F2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(Integer num) {
        if (num != null) {
            if (num.intValue() == -5201) {
                P2();
            } else if (num.intValue() != 0) {
                TPSnackBar.p(this.S.getRoot(), getString(R.string.common_save_failed), new f1());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(a aVar, DialogInterface dialogInterface, int i10) {
        if (this.Q.t()) {
            onPageReadOnly(this.S.getRoot());
            return;
        }
        dialogInterface.dismiss();
        Q2(aVar.e());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 K2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return null;
    }

    private void L2() {
        List<ClientBlockBean> n10 = this.Q.n();
        ArrayList arrayList = new ArrayList();
        if (n10 != null && !n10.isEmpty()) {
            Map<String, ClientBean> j10 = this.Q.j();
            Map<String, IotClientBean> i10 = this.Q.i();
            for (ClientBlockBean l10 : n10) {
                arrayList.add(q7.l(j10, i10, l10));
            }
            q7.v(arrayList);
            this.W.s(arrayList);
        }
        if (arrayList.isEmpty()) {
            this.S.f80642d.setVisibility(8);
            this.S.f80643e.setVisibility(0);
            return;
        }
        this.S.f80642d.setVisibility(0);
        this.S.f80643e.setVisibility(8);
    }

    private void N2(a aVar) {
        x2.b bVar = new x2.b(this);
        Object[] objArr = new Object[1];
        objArr[0] = (aVar.f() == null || aVar.f().isEmpty()) ? aVar.e() : aVar.f();
        TextView textView = (TextView) bVar.K(getString(R.string.network_client_unblock_tip, objArr)).B(R.string.unblock, new b1(this, aVar)).r(R.string.common_cancel, new d1()).O().findViewById(R.id.alertTitle);
        if (textView != null) {
            g.g(textView).t();
        }
    }

    private void O2(String str) {
        new x2.b(this).n(str).B(R.string.common_ok, new e1()).O();
    }

    private void P2() {
        TPSnackBar.p(this.S.getRoot(), getString(R.string.blacklist_maximum_number_exceeded_warning), new g1());
    }

    private void Q2(String str) {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59158l0, a.c.I2);
        this.W.r(str);
        if (this.W.j().isEmpty()) {
            this.S.f80642d.setVisibility(8);
            this.S.f80643e.setVisibility(0);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.Q.B(arrayList);
    }

    private void y2() {
        View findViewById = this.S.f80644f.f22378b.findViewById(R.id.common_add);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.blacklist_add_client_select_clients, 0));
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.block_list_add_by_mac_address, 0));
        new TPListPopupWindow(this, findViewById).k(new TPSimplePopupAdapter(this, arrayList)).o(new h1(this)).l(d0.f9815c).m(-getResources().getDimensionPixelSize(R.dimen.tpds_card_view_margin_horizontal)).f().a();
    }

    private void z2() {
        l2(R.string.block_list_title);
        this.S.f80642d.setLayoutManager(new LinearLayoutManager(this));
        q qVar = new q(new ArrayList(), this.Q.t());
        this.W = qVar;
        this.S.f80642d.setAdapter(qVar);
        this.W.t(new l1(this));
        this.W.u(new c1(this));
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.f59624x;
    }

    public void M2() {
        this.Q.s().j(this, new i1(this));
        this.Q.r().j(this, new j1(this));
        this.Q.m().j(this, new k1(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q = (g0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(g0.class);
        z2();
        M2();
        L2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        if (!this.Q.t()) {
            getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        }
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.Q.v(1)) {
            O2(getString(R.string.blocklist_limit_reached, new Object[]{Integer.valueOf(this.Q.q())}));
        } else {
            y2();
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        this.Q.o();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        b1 c10 = b1.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
    }
}
