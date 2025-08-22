package com.tplink.tpm5.component.more.voip.callblocking.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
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
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallBlockingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.NumberBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.OutgoingType;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.NumberParams;
import gk.n0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nk.b;
import org.jetbrains.annotations.Nullable;
import pi.c;
import qi.n;
import sb.d;

public class CallNumberListActivity extends BaseActivity {
    private List<NumberBean> Q;
    private List<NumberBean> S;
    private String W;
    private String X;
    private c Y;
    /* access modifiers changed from: private */
    public n0 Z;
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public n f68553b1;

    class a implements c.a {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f68555b;

        a() {
        }

        public void onClick(View view) {
            if (this.f68555b == null) {
                this.f68555b = new sb.c();
            }
            if (!this.f68555b.b(d.b("com/tplink/tpm5/component/more/voip/callblocking/view/CallNumberListActivity$1", "onClick", new Object[]{view}))) {
                if (CallNumberListActivity.this.f68553b1.h()) {
                    CallNumberListActivity callNumberListActivity = CallNumberListActivity.this;
                    callNumberListActivity.onPageReadOnly(callNumberListActivity.Z.getRoot());
                    return;
                }
                NumberBean numberBean = (NumberBean) view.getTag();
                if (numberBean != null) {
                    CallNumberListActivity.this.E2(numberBean.getId(), numberBean.getNumber());
                }
            }
        }

        public boolean onLongClick(View view) {
            if (CallNumberListActivity.this.f68553b1.h()) {
                CallNumberListActivity callNumberListActivity = CallNumberListActivity.this;
                callNumberListActivity.onPageReadOnly(callNumberListActivity.Z.getRoot());
                return false;
            }
            CallNumberListActivity.this.F2(view);
            return false;
        }
    }

    /* access modifiers changed from: private */
    public void A2(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            this.Q.clear();
            this.Q.addAll(this.S);
            this.Y.k(this.Q);
            b.D(getString(R.string.common_save_failed), this.Z.getRoot());
        }
    }

    private void B2() {
        l2(OutgoingType.SPECIFY_NUMBER.equals(this.X) ? R.string.call_blocking_specific_number : R.string.call_blocking_number_prefix);
        c cVar = new c(this.Q);
        this.Y = cVar;
        cVar.l(new a());
        this.Z.f83831e.setAdapter(this.Y);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(NumberBean numberBean, AdapterView adapterView, View view, int i10, long j10) {
        List<NumberBean> list = this.Q;
        this.S = list;
        list.remove(numberBean);
        H2();
        NumberParams numberParams = new NumberParams();
        if (numberBean != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(numberBean.getId());
            numberParams.setNumberList(arrayList);
        }
        numberParams.setType(this.W);
        if ("incoming".equals(this.W)) {
            numberParams.setIncomingType(this.X);
        } else {
            numberParams.setOutgoingType(this.X);
        }
        this.f68553b1.l(numberParams);
    }

    /* access modifiers changed from: private */
    public void D2(k<CallBlockingBean> kVar) {
        List<NumberBean> y22;
        CallBlockingBean c10 = kVar != null ? kVar.c() : null;
        if ("incoming".equals(this.W)) {
            if (OutgoingType.SPECIFY_NUMBER.equals(this.X)) {
                y22 = x2(c10);
            }
            H2();
        }
        if ("outgoing".equals(this.W)) {
            if (OutgoingType.SPECIFY_NUMBER.equals(this.X)) {
                y22 = y2(c10);
            } else {
                this.Q = z2(c10);
                this.Z.f83828b.setBlankLabel((int) R.string.call_blocking_specific_number_prefixes_empty);
            }
        }
        H2();
        this.Q = y22;
        this.Z.f83828b.setBlankLabel((int) R.string.call_blocking_specific_number_empty);
        H2();
    }

    /* access modifiers changed from: private */
    public void E2(String str, String str2) {
        NumberParams numberParams = new NumberParams(str, this.W, str2);
        if ("incoming".equals(this.W)) {
            numberParams.setIncomingType(this.X);
        } else {
            numberParams.setOutgoingType(this.X);
        }
        NumberInputFragment.Q3(numberParams).show(B0(), NumberInputFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void F2(View view) {
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, Collections.singletonList(new TPSimplePopupMenuItem((int) R.string.common_remove, 0)))).o(new n(this, (NumberBean) view.getTag())).l(d0.f9815c).s();
    }

    private void G2() {
        this.f68553b1.g().j(this, new o(this));
        this.f68553b1.f().j(this, new p(this));
    }

    private void H2() {
        c cVar = this.Y;
        if (cVar != null) {
            cVar.k(this.Q);
            if (this.Y.getItemCount() == 0) {
                this.Z.f83828b.setVisibility(0);
                this.Z.f83830d.setVisibility(8);
                if (this.f68553b1.h()) {
                    this.Z.f83829c.getRoot().setVisibility(0);
                    return;
                }
                return;
            }
            this.Z.f83828b.setVisibility(8);
            this.Z.f83830d.setVisibility(0);
        } else {
            this.Z.f83828b.setVisibility(0);
            this.Z.f83830d.setVisibility(8);
        }
        this.Z.f83829c.getRoot().setVisibility(8);
    }

    private void w2() {
        if (getIntent() != null) {
            this.W = getIntent().getStringExtra(CallBlockingActivity.X);
            this.X = getIntent().getStringExtra(CallBlockingActivity.Y);
            D2((k<CallBlockingBean>) null);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f68553b1 = (n) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(n.class);
        G2();
        B2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (this.f68553b1.h()) {
            onPageReadOnly(this.Z.getRoot());
        } else if (menuItem.getItemId() == R.id.common_add) {
            E2((String) null, "");
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        n0 c10 = n0.c(getLayoutInflater());
        this.Z = c10;
        setContentView((View) c10.getRoot());
        w2();
    }

    public List<NumberBean> x2(CallBlockingBean callBlockingBean) {
        return (callBlockingBean == null || callBlockingBean.getIncoming() == null || callBlockingBean.getIncoming().getSpecifyNumber() == null) ? Collections.emptyList() : callBlockingBean.getIncoming().getSpecifyNumber().getNumberList();
    }

    public List<NumberBean> y2(CallBlockingBean callBlockingBean) {
        return (callBlockingBean == null || callBlockingBean.getOutgoing() == null || callBlockingBean.getOutgoing().getSpecifyNumber() == null) ? Collections.emptyList() : callBlockingBean.getOutgoing().getSpecifyNumber().getNumberList();
    }

    public List<NumberBean> z2(CallBlockingBean callBlockingBean) {
        return (callBlockingBean == null || callBlockingBean.getOutgoing() == null || callBlockingBean.getOutgoing().getSpecifyPrefix() == null) ? Collections.emptyList() : callBlockingBean.getOutgoing().getSpecifyPrefix().getNumberList();
    }
}
