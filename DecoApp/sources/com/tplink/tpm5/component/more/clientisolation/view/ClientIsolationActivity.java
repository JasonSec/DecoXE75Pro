package com.tplink.tpm5.component.more.clientisolation.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.clientisolation.repository.bo.ClientIsolationBean;
import gk.f1;
import java.util.ArrayList;
import java.util.List;
import jg.e;
import kg.a;
import lg.i0;
import sb.c;
import sb.d;
import x2.b;

public class ClientIsolationActivity extends BaseActivity {
    private boolean Q = false;
    private e S;
    private i0 W;
    private f1 X;
    private c Y;

    private void A2() {
        int i10;
        TextView textView;
        l2(R.string.setting_client_isolation);
        if (this.W.B()) {
            textView = this.X.f81779p.getRoot();
            i10 = 0;
        } else {
            textView = this.X.f81779p.getRoot();
            i10 = 8;
        }
        textView.setVisibility(i10);
        e eVar = new e();
        this.S = eVar;
        eVar.q(new h(this));
        this.S.o(new i(this));
        this.X.f81770g.setAdapter(this.S);
        this.X.f81776m.setOnClickListener(new j(this));
        this.X.f81765b.setActionIcon((int) R.drawable.mp_svg_add);
        this.X.f81765b.setActionIconTint(C1(R.attr.colorPrimary));
        this.X.f81765b.setActionListener(new k(this));
        g.g(this.X.f81765b.getAction()).r(new l(this));
        this.X.f81767d.setOnClickListener(new m(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean B2(View view) {
        N2(view, (a) view.getTag());
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        a aVar = (a) view.getTag();
        if (this.W.B()) {
            onPageReadOnly(this.X.getRoot());
        } else {
            K2(aVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/clientisolation/view/ClientIsolationActivity", "lambda$initView$2", new Object[]{view}))) {
            TPSingleLineItemView tPSingleLineItemView = this.X.f81776m;
            tPSingleLineItemView.setActionChecked(!tPSingleLineItemView.I());
            if (this.W.B()) {
                onPageReadOnly(this.X.getRoot());
                TPSingleLineItemView tPSingleLineItemView2 = this.X.f81776m;
                tPSingleLineItemView2.setActionChecked(true ^ tPSingleLineItemView2.I());
            } else if (this.X.f81776m.I()) {
                this.W.U(true);
            } else {
                M2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/clientisolation/view/ClientIsolationActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.W.B()) {
                onPageReadOnly(this.X.getRoot());
            } else {
                L2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String F2() {
        return getString(R.string.common_add);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/clientisolation/view/ClientIsolationActivity", "lambda$initView$5", new Object[]{view}))) {
            if (this.W.B()) {
                onPageReadOnly(this.X.getRoot());
                return;
            }
            this.Q = true;
            this.W.V();
            this.W.U(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(DialogInterface dialogInterface, int i10) {
        this.W.U(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(DialogInterface dialogInterface, int i10) {
        TPSingleLineItemView tPSingleLineItemView = this.X.f81776m;
        tPSingleLineItemView.setActionChecked(!tPSingleLineItemView.I());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(a aVar, AdapterView adapterView, View view, int i10, long j10) {
        if (this.W.B()) {
            onPageReadOnly(this.X.getRoot());
        } else {
            K2(aVar);
        }
    }

    private void K2(a aVar) {
        if (aVar.h() != null) {
            this.W.T(aVar.h());
        } else if (aVar.e() != null) {
            this.W.S(aVar.e());
        }
    }

    private void L2() {
        new ClientIsolationSelectFragment().show(B0(), ClientIsolationSelectFragment.class.getName());
    }

    private void M2() {
        new b(this).J(R.string.client_isolation_disable_title).m(R.string.client_isolation_disable_note).B(R.string.advanced_notify_disable, new f(this)).r(R.string.common_cancel, new g(this)).O();
    }

    private void N2(View view, a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_remove, 0));
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new e(this, aVar)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public void O2(k<ClientIsolationBean> kVar) {
        if (kVar == null || kVar.c() == null || !kVar.c().isEnable()) {
            this.X.f81776m.setActionChecked(false);
            this.X.f81775l.setVisibility(8);
        } else {
            this.X.f81776m.setActionChecked(true);
            this.X.f81775l.setVisibility(0);
            if (this.Q) {
                L2();
            }
        }
        if (this.W.A()) {
            this.X.f81771h.setVisibility(0);
            if (this.W.B()) {
                this.X.f81778o.getRoot().setVisibility(0);
                this.X.f81778o.f81672b.setText(R.string.manager_permission_note_tip);
            } else {
                this.X.f81778o.getRoot().setVisibility(8);
            }
            this.X.f81777n.setVisibility(8);
            return;
        }
        this.X.f81771h.setVisibility(8);
        this.X.f81777n.setVisibility(0);
        if (this.W.B()) {
            this.X.f81779p.getRoot().setVisibility(0);
        } else {
            this.X.f81779p.getRoot().setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public void P2(List<a> list) {
        if (list == null || list.isEmpty()) {
            this.X.f81766c.setVisibility(0);
            this.X.f81770g.setVisibility(8);
        } else {
            this.X.f81766c.setVisibility(8);
            this.X.f81770g.setVisibility(0);
        }
        this.S.p(list);
    }

    /* access modifiers changed from: private */
    public void z2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.l(this);
            return;
        }
        boolean booleanValue = bool.booleanValue();
        com.tplink.design.dialog.b.d();
        if (booleanValue) {
            com.tplink.design.dialog.b.t(this, Integer.valueOf(R.string.common_succeeded));
            this.X.f81771h.setVisibility(8);
            this.X.f81777n.setVisibility(0);
            if (this.W.B()) {
                this.X.f81779p.getRoot().setVisibility(0);
            } else {
                this.X.f81779p.getRoot().setVisibility(8);
            }
        } else {
            nk.b.D(getString(R.string.common_failed), this.X.getRoot());
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.W.v();
        this.W.w().j(this, new n(this));
        this.W.y().j(this, new o(this));
        this.W.x().j(this, new p(this));
        this.W.z().j(this, new p(this));
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        f1 c10 = f1.c(getLayoutInflater());
        this.X = c10;
        setContentView((View) c10.getRoot());
        this.W = (i0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(i0.class);
        A2();
        g.g(this.X.f81774k).t();
    }
}
