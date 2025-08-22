package com.tplink.tpm5.component.more.voip.telephonebook.view;

import aj.j;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult;
import gk.c7;
import java.util.ArrayList;
import java.util.List;
import nk.b;
import org.jetbrains.annotations.Nullable;
import sb.d;
import zi.c;

public class TelephoneBookActivity extends BaseActivity {
    private String Q;
    private c S;
    private c7 W;
    private j X;
    private sb.c Y;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            b.D(getString(R.string.common_failed), this.W.getRoot());
        }
    }

    private void B2() {
        if (!this.X.r()) {
            ContactFragment.l4((ContactBean) null, ContactFragment.f68926y2, false).show(B0(), ContactFragment.class.getName());
            return;
        }
        b.D(String.format(getString(R.string.parent_control_reach_limit), new Object[]{Integer.valueOf(this.X.p())}), this.W.getRoot());
    }

    private void C2() {
        if (this.Q != null) {
            new x2.b(this).m(R.string.voip_delete_contact).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_delete, new o(this)).d(false).O();
        }
    }

    private void D2(View view, String str) {
        this.Q = str;
        new TPPopupMenu(this, view, R.menu.mp_menu_delete).i(d0.f9815c).l(new s(this)).o();
    }

    private void E2() {
        this.X.m().j(this, new m(this));
        this.X.q().j(this, new n(this));
    }

    /* access modifiers changed from: private */
    public void F2(k<ContactInfoResult> kVar) {
        ContactInfoResult c10 = kVar != null ? kVar.c() : null;
        if (c10 != null) {
            List<ContactBean> contactList = c10.getContactList();
            if (contactList == null || contactList.isEmpty()) {
                this.W.f80958d.setVisibility(8);
                this.W.f80957c.setVisibility(0);
                this.W.f80956b.getRoot().setVisibility(8);
                return;
            }
            this.W.f80958d.setVisibility(0);
            this.W.f80957c.setVisibility(8);
            this.S.n(contactList);
            if (this.X.s()) {
                this.W.f80956b.getRoot().setVisibility(0);
            }
        }
    }

    private void u2() {
        l2(R.string.voip_telephone_book);
        c cVar = new c(new ArrayList());
        this.S = cVar;
        cVar.m(new p(this));
        this.S.k(new q(this));
        this.S.l(new r(this));
        this.W.f80958d.setAdapter(this.S);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(View view) {
        if (this.Y == null) {
            this.Y = new sb.c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/voip/telephonebook/view/TelephoneBookActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.X.s()) {
                onPageReadOnly(this.W.getRoot());
            } else {
                ContactFragment.l4((ContactBean) view.getTag(), ContactFragment.O2, false).show(B0(), ContactFragment.class.getName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean w2(View view) {
        if (this.X.s()) {
            onPageReadOnly(this.W.getRoot());
            return true;
        }
        D2(view, ((ContactBean) view.getTag()).getContactId());
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view) {
        if (this.Y == null) {
            this.Y = new sb.c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/voip/telephonebook/view/TelephoneBookActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.X.s()) {
                onPageReadOnly(this.W.getRoot());
                return;
            }
            this.Q = ((ContactBean) view.getTag()).getContactId();
            C2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(DialogInterface dialogInterface, int i10) {
        this.X.D(this.Q);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean z2(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_delete) {
            return false;
        }
        C2();
        return false;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.X = (j) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(j.class);
        E2();
        u2();
        this.X.o();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (this.X.s()) {
            onPageReadOnly(this.W.getRoot());
        } else if (menuItem.getItemId() == R.id.common_add) {
            B2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        c7 c10 = c7.c(getLayoutInflater());
        this.W = c10;
        setContentView((View) c10.getRoot());
    }
}
