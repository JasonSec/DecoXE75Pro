package com.tplink.tpm5.component.more.firewall_ipv6.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.firewall_ipv6.adapter.h;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.FirewallBean;
import fh.t;
import gk.y2;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import x2.b;

public class FirewallRulesActivity extends BaseActivity {
    public static final String Z = "current_firewall_bean";
    private t Q;
    private y2 S;
    private h W;
    private final List<FirewallBean> X = new ArrayList();
    private c Y;

    private void A2() {
        l2(R.string.advanced_ipv6_firewall_rules);
        h hVar = new h(this.X);
        this.W = hVar;
        this.S.f86568d.setAdapter(hVar);
        this.W.g(new y(this));
        this.W.h(new z(this));
        this.S.f86566b.setBlankActionClickListener(new a0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        FirewallBean firewallBean;
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/firewall_ipv6/view/FirewallRulesActivity", "lambda$initView$1", new Object[]{view})) && (firewallBean = (FirewallBean) view.getTag()) != null) {
            x2(firewallBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean C2(View view) {
        FirewallBean firewallBean = (FirewallBean) view.getTag();
        if (firewallBean == null) {
            return true;
        }
        J2(view, firewallBean);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/firewall_ipv6/view/FirewallRulesActivity", "lambda$initView$3", new Object[]{view}))) {
            v2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(FirewallBean firewallBean, DialogInterface dialogInterface, int i10) {
        this.Q.i(firewallBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(FirewallBean firewallBean, AdapterView adapterView, View view, int i10, long j10) {
        H2(firewallBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(List list) {
        if (list != null) {
            this.X.clear();
            this.X.addAll(list);
        }
        K2();
    }

    private void H2(FirewallBean firewallBean) {
        new b(this).K(getString(R.string.family_care_delete_title, new Object[]{firewallBean.getName()})).m(R.string.ipv6_firewall_rule_delete).B(R.string.common_delete, new f0(this, firewallBean)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void I2() {
        new b(this).m(R.string.parent_control_add_client_range_out).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void J2(View view, FirewallBean firewallBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_delete, 0));
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new b0(this, firewallBean)).l(d0.f9815c).s();
    }

    private void K2() {
        h hVar = this.W;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
        if (this.X.isEmpty()) {
            this.S.f86566b.setVisibility(0);
            this.S.f86567c.setVisibility(8);
            return;
        }
        this.S.f86566b.setVisibility(8);
        this.S.f86567c.setVisibility(0);
    }

    private void v2() {
        if (this.X.size() < this.Q.l()) {
            w2();
        } else {
            I2();
        }
    }

    private void w2() {
        new FirewallRuleAddFragment().show(B0(), FirewallRuleAddFragment.class.getName());
    }

    private void x2(FirewallBean firewallBean) {
        Intent intent = new Intent(this, FirewallDetailActivity.class);
        intent.putExtra(Z, firewallBean);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public void y2(Boolean bool) {
        if (Boolean.FALSE.equals(bool)) {
            nk.b.D(getString(R.string.common_failed), this.S.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public void z2(Boolean bool) {
        TPBlankView tPBlankView;
        boolean z10;
        if (bool == null) {
            tPBlankView = this.S.f86566b;
            z10 = true;
        } else {
            K2();
            tPBlankView = this.S.f86566b;
            z10 = false;
        }
        tPBlankView.setLoading(z10);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q.m().j(this, new c0(this));
        this.Q.k().j(this, new d0(this));
        this.Q.j().j(this, new e0(this));
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        v2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        y2 c10 = y2.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
        this.Q = (t) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(t.class);
        A2();
        this.Q.n();
    }
}
