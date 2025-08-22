package com.tplink.tpm5.component.more.voip.callforwarding.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.callforwarding.adapter.e;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallForwardingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.RuleBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.RuleRemoveParams;
import gk.m0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nk.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import si.j;

public class CallForwardingActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public m0 Q;
    /* access modifiers changed from: private */
    public j S;
    private e W;
    private List<RuleBean> X;
    private c Y;

    class a implements e.a {

        /* renamed from: b  reason: collision with root package name */
        private c f68628b;

        a() {
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            if (CallForwardingActivity.this.S.j()) {
                CallForwardingActivity callForwardingActivity = CallForwardingActivity.this;
                callForwardingActivity.onPageReadOnly(callForwardingActivity.Q.getRoot());
                return;
            }
            RuleBean ruleBean = (RuleBean) compoundButton.getTag();
            ruleBean.setEnable(z10);
            CallForwardingActivity.this.S.m(ruleBean);
        }

        public void onClick(View view) {
            if (this.f68628b == null) {
                this.f68628b = new c();
            }
            if (!this.f68628b.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/view/CallForwardingActivity$1", "onClick", new Object[]{view}))) {
                if (CallForwardingActivity.this.S.j()) {
                    CallForwardingActivity callForwardingActivity = CallForwardingActivity.this;
                    callForwardingActivity.onPageReadOnly(callForwardingActivity.Q.getRoot());
                    return;
                }
                RuleBean ruleBean = (RuleBean) view.getTag();
                if (ruleBean != null) {
                    CallForwardingActivity.this.F2(ruleBean);
                }
            }
        }

        public boolean onLongClick(View view) {
            if (CallForwardingActivity.this.S.j()) {
                CallForwardingActivity callForwardingActivity = CallForwardingActivity.this;
                callForwardingActivity.onPageReadOnly(callForwardingActivity.Q.getRoot());
                return false;
            }
            CallForwardingActivity.this.E2(view);
            return false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/view/CallForwardingActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.S.j()) {
                onPageReadOnly(this.Q.getRoot());
                return;
            }
            RuleBean ruleBean = (RuleBean) view.getTag();
            if (ruleBean != null) {
                F2(ruleBean);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/view/CallForwardingActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.S.j()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                E2(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(RuleBean ruleBean, AdapterView adapterView, View view, int i10, long j10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ruleBean.getRuleID());
        this.S.n(new RuleRemoveParams(arrayList));
        List<RuleBean> list = this.X;
        list.remove(ruleBean);
        this.W.s(list);
        G2();
    }

    /* access modifiers changed from: private */
    public void D2(Boolean bool) {
        if (Boolean.FALSE.equals(bool)) {
            b.D(getString(R.string.common_save_failed), this.Q.getRoot());
            this.W.s(this.X);
        }
    }

    /* access modifiers changed from: private */
    public void E2(View view) {
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, Collections.singletonList(new TPSimplePopupMenuItem((int) R.string.common_remove, 0)))).o(new d(this, (RuleBean) view.getTag())).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public void F2(RuleBean ruleBean) {
        CallForwardingNewFragment.k4(ruleBean).show(B0(), CallForwardingNewFragment.class.getName());
    }

    private void G2() {
        View view;
        if (this.W.getItemCount() == 0) {
            this.Q.f83619c.setVisibility(8);
            view = this.Q.f83618b;
        } else {
            this.Q.f83618b.setVisibility(8);
            view = this.Q.f83619c;
        }
        view.setVisibility(0);
    }

    private void H2() {
        this.S.h().j(this, new g(this));
        this.S.f().j(this, new h(this));
    }

    /* access modifiers changed from: private */
    public void I2(k<CallForwardingBean> kVar) {
        CallForwardingBean c10 = kVar != null ? kVar.c() : null;
        if (this.W != null) {
            if (c10 != null) {
                List<RuleBean> ruleList = c10.getRuleList();
                this.X = ruleList;
                this.W.s(ruleList);
            }
            G2();
        }
    }

    private void z2() {
        l2(R.string.voip_call_forwarding);
        if (this.S.j()) {
            this.Q.f83621e.getRoot().setVisibility(0);
        }
        e eVar = new e(this, (List<RuleBean>) null, this.S.i());
        this.W = eVar;
        eVar.q(new a());
        this.W.p(new e(this));
        this.W.r(new f(this));
        this.Q.f83619c.setAdapter(this.W);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (j) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(j.class);
        H2();
        this.S.e();
        z2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (this.S.j()) {
            onPageReadOnly(this.Q.getRoot());
        } else if (menuItem.getItemId() == R.id.common_add) {
            F2(new RuleBean());
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        m0 c10 = m0.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
