package com.tplink.tpm5.component.antivirus.tm.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.antivirus.tm.adapter.v;
import com.tplink.tpm5.component.antivirus.tm.viewmodel.w0;
import com.tplink.tpm5.component.core.i;
import gk.z5;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;

public class SecurityWhitelistActivity extends BaseActivity {
    private z5 Q;
    private v S = null;
    private w0 W = null;
    private c X;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(Boolean bool) {
        this.Q.f86841e.setActionChecked(bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(List list) {
        this.S.o(list);
    }

    /* access modifiers changed from: private */
    public void C2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/antivirus/tm/view/SecurityWhitelistActivity", "showRemoveWhitelistPopMenu", new Object[]{view}))) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_delete, 0));
            new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new f0(this, view)).l(d0.f9815c).s();
        }
    }

    private void D2() {
        FragmentManager B0 = B0();
        Class<SecurityWhitelistEditFragment> cls = SecurityWhitelistEditFragment.class;
        SecurityWhitelistEditFragment securityWhitelistEditFragment = (SecurityWhitelistEditFragment) B0.G0().a(getClassLoader(), cls.getName());
        securityWhitelistEditFragment.setCancelable(false);
        securityWhitelistEditFragment.show(B0, cls.getName());
    }

    private void E2() {
        new b(this).n(getString(R.string.security_whitelist_up_to_max_tip, new Object[]{Integer.valueOf(this.W.m())})).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void F2(Integer num) {
        if (num != null && num.intValue() != 0) {
            nk.b.D(getString(R.string.common_failed), this.Q.getRoot());
        }
    }

    private void G2() {
        this.W.j().j(this, new g0(this));
        this.W.k().j(this, new h0(this));
        this.W.n().j(this, new i0(this));
    }

    private void v2() {
        l2(R.string.security_item_interception_title);
        this.Q.f86841e.getDivider().setVisibility(4);
        this.Q.f86846j.setLayoutManager(new LinearLayoutManager(this));
        v vVar = new v(new ArrayList());
        this.S = vVar;
        this.Q.f86846j.setAdapter(vVar);
        this.S.n(new j0(this));
        this.S.m(new k0(this));
        this.Q.f86839c.setOnClickListener(new l0(this));
        this.Q.f86841e.setActionCheckedChangeListener(new m0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/antivirus/tm/view/SecurityWhitelistActivity", "lambda$initView$0", new Object[]{view}))) {
            this.W.v((String) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/antivirus/tm/view/SecurityWhitelistActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.W.o()) {
                E2();
            } else {
                D2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(CompoundButton compoundButton, boolean z10, boolean z11) {
        Group group = this.Q.f86844h;
        if (z10) {
            group.setVisibility(0);
            this.Q.f86842f.setVisibility(0);
            this.Q.f86845i.setVisibility(8);
        } else {
            group.setVisibility(8);
            this.Q.f86842f.setVisibility(8);
            this.Q.f86845i.setVisibility(0);
        }
        if (z11) {
            sk.c.k().v("CategoryButtonClicks", "ActionSecurity", a.c.Z2);
            this.W.w(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view, AdapterView adapterView, View view2, int i10, long j10) {
        if (i10 == 0) {
            this.W.v((String) view.getTag());
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.W = (w0) new androidx.lifecycle.w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(com.tplink.tpm5.component.antivirus.tm.viewmodel.w0.class);
        G2();
        this.W.l();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        z5 c10 = z5.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        v2();
    }
}
