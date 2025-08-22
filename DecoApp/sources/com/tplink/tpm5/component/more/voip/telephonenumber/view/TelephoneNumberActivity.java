package com.tplink.tpm5.component.more.voip.telephonenumber.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberSettingBean;
import com.tplink.tpm5.component.more.voip.telephonenumber.adapter.h;
import com.tplink.tpm5.component.more.voip.telephonenumber.viewmodel.p;
import gk.d7;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import nk.b;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class TelephoneNumberActivity extends BaseActivity {
    private d7 Q;
    private p S;
    private h W;
    private c X;

    /* access modifiers changed from: private */
    public /* synthetic */ boolean A2(View view) {
        if (this.S.C()) {
            onPageReadOnly(this.Q.getRoot());
            return false;
        }
        F2((PhoneNumberBean) view.getTag());
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/voip/telephonenumber/view/TelephoneNumberActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.S.C()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                F2((PhoneNumberBean) view.getTag());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(PhoneNumberBean phoneNumberBean, DialogInterface dialogInterface, int i10) {
        this.S.V(phoneNumberBean.getId());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(Integer num) {
        if (num != null && num.intValue() != 0) {
            b.D(getString(num.intValue() == -4822 ? R.string.call_blocking_not_enough_storage : R.string.common_failed), this.Q.getRoot());
        }
    }

    private void E2() {
        this.S.u();
        this.S.y();
    }

    private void F2(PhoneNumberBean phoneNumberBean) {
        new x2.b(this).m(R.string.telephone_number_delete_content).B(R.string.common_delete, new k(this, phoneNumberBean)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).d(true).O();
    }

    private void G2(PhoneNumberBean phoneNumberBean) {
        this.S.Y();
        k f10 = this.S.z().f();
        String str = null;
        PhoneNumberSettingBean phoneNumberSettingBean = f10 != null ? (PhoneNumberSettingBean) f10.c() : null;
        if (phoneNumberSettingBean != null) {
            str = phoneNumberSettingBean.getCountry();
        }
        boolean z10 = true;
        boolean z11 = phoneNumberBean == null;
        if (phoneNumberSettingBean == null || phoneNumberSettingBean.getSecRegAddress() == null || !phoneNumberSettingBean.getSecRegAddress().booleanValue()) {
            z10 = false;
        }
        TelephoneNumberFragment R5 = TelephoneNumberFragment.R5(z11, phoneNumberBean, str, this.S, z10);
        p pVar = this.S;
        Objects.requireNonNull(pVar);
        R5.W5(new l(pVar));
        R5.show(B0(), TelephoneNumberFragment.class.getName());
    }

    private void H2() {
        this.S.v().j(this, new h(this));
        this.S.x().j(this, new i(this));
        this.S.s().j(this, new j(this));
    }

    /* access modifiers changed from: private */
    public void I2(List<PhoneNumberBean> list) {
        if (list != null) {
            this.W.z(this.S.w(), list);
        }
    }

    private void v2() {
        K1(TelephoneNumberSettingActivity.class);
    }

    /* access modifiers changed from: private */
    public void w2(Integer num) {
        int i10;
        String string;
        if (num != null) {
            if (num.intValue() == -4821) {
                i10 = R.string.voip_common_already_exists;
            } else if (num.intValue() == -4822) {
                string = getString(R.string.advanced_port_forwarding_list_capacity_limited_tip, new Object[]{Integer.valueOf(this.S.w())});
                b.D(string, this.Q.getRoot());
            } else if (num.intValue() != 0) {
                i10 = R.string.common_failed;
            } else {
                return;
            }
            string = getString(i10);
            b.D(string, this.Q.getRoot());
        }
    }

    private void x2() {
        l2(R.string.telephone_numbers);
        if (this.S.C()) {
            this.Q.f81251b.getRoot().setVisibility(0);
        }
        h hVar = new h(false, this.S.w(), new ArrayList());
        this.W = hVar;
        hVar.w(new d(this));
        this.W.x(new e(this));
        this.W.y(new f(this));
        this.W.u(new g(this));
        this.Q.f81252c.setAdapter(this.W);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/voip/telephonenumber/view/TelephoneNumberActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.S.C()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                v2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/voip/telephonenumber/view/TelephoneNumberActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.S.C()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                G2((PhoneNumberBean) view.getTag());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (p) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(p.class);
        x2();
        H2();
        E2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (this.S.C()) {
            onPageReadOnly(this.Q.getRoot());
            return true;
        }
        if (menuItem.getItemId() == R.id.common_add) {
            if (this.W.l() < this.S.w()) {
                G2((PhoneNumberBean) null);
            } else {
                b.D(getString(R.string.advanced_port_forwarding_list_capacity_limited_tip), this.Q.getRoot());
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        p pVar = this.S;
        if (pVar != null) {
            pVar.Y();
        }
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        d7 c10 = d7.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
