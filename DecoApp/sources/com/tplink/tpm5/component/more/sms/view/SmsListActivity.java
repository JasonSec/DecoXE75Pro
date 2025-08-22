package com.tplink.tpm5.component.more.sms.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.paging.h;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.sms.adapter.e;
import com.tplink.tpm5.component.more.sms.repository.bo.BoxType;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsBean;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsDeleteParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsMarkParams;
import com.tplink.tpm5.component.more.sms.viewmodel.y;
import gk.g6;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import z3.f;

public class SmsListActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: i2  reason: collision with root package name */
    private static final String f65052i2 = "boxType";

    /* renamed from: v2  reason: collision with root package name */
    private static final String f65053v2 = "smsDetail";
    /* access modifiers changed from: private */
    public y Q;
    /* access modifiers changed from: private */
    public e S;
    /* access modifiers changed from: private */
    public g6 V1;
    /* access modifiers changed from: private */
    public String W;
    /* access modifiers changed from: private */
    public boolean X;
    /* access modifiers changed from: private */
    public boolean Y;
    /* access modifiers changed from: private */
    public MenuItem Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private MenuItem f65054b1 = null;

    /* renamed from: b2  reason: collision with root package name */
    private c f65055b2;

    /* renamed from: i1  reason: collision with root package name */
    private MenuItem f65056i1 = null;

    /* renamed from: v1  reason: collision with root package name */
    private MenuItem f65057v1 = null;

    /* renamed from: x1  reason: collision with root package name */
    private MenuItem f65058x1 = null;

    /* renamed from: y1  reason: collision with root package name */
    private h<SmsBean> f65059y1;

    class a implements b4.h {
        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void f() {
            if (!SmsListActivity.this.Q.t()) {
                SmsListActivity.this.V1.f82033k.X();
            }
        }

        public void b(@NonNull f fVar) {
            if (fVar.g0()) {
                SmsListActivity.this.Q.E();
            }
        }

        public void m(@NonNull f fVar) {
            SmsListActivity.this.M.postDelayed(new m(this), 1000);
        }
    }

    class b implements e.c {
        b() {
        }

        public void a(View view, int i10) {
            SmsListActivity.this.S2(view, i10);
        }

        public void onClick(View view) {
            MenuItem menuItem;
            int i10;
            if (SmsListActivity.this.X) {
                SmsListActivity smsListActivity = SmsListActivity.this;
                smsListActivity.P2(smsListActivity.S.q().isEmpty());
                if (SmsListActivity.this.S.q().size() < SmsListActivity.this.S.getItemCount()) {
                    boolean unused = SmsListActivity.this.Y = false;
                    menuItem = SmsListActivity.this.Z;
                    i10 = R.string.m6_automation_add_new_task_trigger_select_all;
                } else {
                    boolean unused2 = SmsListActivity.this.Y = true;
                    menuItem = SmsListActivity.this.Z;
                    i10 = R.string.m6_automation_add_new_task_trigger_deselect_all;
                }
                menuItem.setTitle(i10);
                return;
            }
            SmsListActivity smsListActivity2 = SmsListActivity.this;
            Intent intent = new Intent(smsListActivity2, smsListActivity2.F2());
            intent.putExtra(SmsListActivity.f65053v2, (SmsBean) view.getTag());
            intent.putExtra(SmsListActivity.f65052i2, SmsListActivity.this.W);
            SmsListActivity.this.startActivity(intent);
        }
    }

    private void D2(boolean z10) {
        this.Z.setTitle(z10 ? R.string.m6_automation_add_new_task_trigger_deselect_all : R.string.m6_automation_add_new_task_trigger_select_all);
        this.Y = z10;
        e eVar = this.S;
        if (z10) {
            eVar.z();
        } else {
            eVar.B();
        }
        P2(!z10);
    }

    private void E2() {
        Intent intent = getIntent();
        if (intent != null) {
            this.W = intent.getStringExtra(f65052i2);
        }
    }

    private void I2() {
        SmsEditFragment G2 = G2();
        G2.show(B0(), SmsEditFragment.class.getName());
        G2.P3(new k(this));
    }

    /* access modifiers changed from: private */
    public void J2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
            return;
        }
        com.tplink.design.dialog.b.d();
        if (bool.booleanValue()) {
            Q2(false);
            this.V1.f82033k.n0();
            this.Q.E();
            return;
        }
        nk.b.D(getString(R.string.common_failed), this.V1.getRoot());
    }

    /* access modifiers changed from: private */
    public void K2(Boolean bool) {
        if (bool != null) {
            if (bool.booleanValue()) {
                this.V1.f82033k.X();
            }
            this.V1.f82033k.w();
            R2(!this.Q.u());
            this.S.i(this.f65059y1);
        }
    }

    private void L2() {
        this.Q.G(this.W);
        if (BoxType.IN_BOX.equals(this.W)) {
            l2(R.string.sms_inbox_title);
            this.V1.f82025c.setVisibility(0);
            this.V1.f82024b.setVisibility(8);
            this.V1.f82027e.setVisibility(0);
            this.V1.f82025c.setOnClickListener(this);
            this.V1.f82027e.setOnClickListener(this);
            this.V1.f82030h.setBlankLabel((int) R.string.sms_no_message_inbox);
            this.V1.f82030h.setBlankActionTextVisibility(false);
        } else {
            l2(R.string.m6_automation_add_new_task_action_complete_notification);
            this.V1.f82025c.setVisibility(8);
            this.V1.f82024b.setVisibility(0);
            this.V1.f82027e.setVisibility(8);
            this.V1.f82024b.setOnClickListener(this);
            this.V1.f82030h.setBlankLabel((int) R.string.sms_no_message_sent);
            this.V1.f82030h.setBlankActionTextVisibility(true);
        }
        this.V1.f82033k.n0();
        this.V1.f82033k.a0(new a());
        e eVar = new e(this, this.W);
        this.S = eVar;
        this.V1.f82031i.setAdapter(eVar);
        this.V1.f82030h.setBlankActionText((int) R.string.sms_new_message);
        this.V1.f82030h.setBlankActionTextVisibility(BoxType.OUT_BOX.equals(this.W));
        this.V1.f82030h.setBlankActionClickListener(new l(this));
        this.S.A(new b());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2() {
        if (BoxType.OUT_BOX.equals(this.W)) {
            this.Q.E();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        if (this.f65055b2 == null) {
            this.f65055b2 = new c();
        }
        if (!this.f65055b2.b(d.b("com/tplink/tpm5/component/more/sms/view/SmsListActivity", "lambda$initView$0", new Object[]{view}))) {
            I2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean O2(SmsDeleteParams smsDeleteParams, MenuItem menuItem) {
        com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
        this.Q.F(smsDeleteParams);
        return false;
    }

    /* access modifiers changed from: private */
    public void P2(boolean z10) {
        TextView textView;
        float f10;
        if (z10) {
            this.V1.f82024b.setClickable(false);
            this.V1.f82025c.setClickable(false);
            this.V1.f82027e.setClickable(false);
            textView = this.V1.f82024b;
            f10 = 0.3f;
        } else {
            this.V1.f82024b.setClickable(true);
            this.V1.f82025c.setClickable(true);
            this.V1.f82027e.setClickable(true);
            textView = this.V1.f82024b;
            f10 = 1.0f;
        }
        textView.setAlpha(f10);
        this.V1.f82025c.setAlpha(f10);
        this.V1.f82027e.setAlpha(f10);
    }

    private void Q2(boolean z10) {
        int i10;
        MenuItem menuItem;
        this.X = z10;
        this.S.x(z10);
        this.Y = false;
        if (this.X) {
            this.V1.f82026d.setVisibility(0);
            this.V1.f82033k.setEnabled(false);
            menuItem = this.Z;
            i10 = R.string.m6_automation_add_new_task_trigger_select_all;
        } else {
            this.V1.f82026d.setVisibility(8);
            this.V1.f82033k.setEnabled(true);
            menuItem = this.Z;
            i10 = R.string.common_edit;
        }
        menuItem.setTitle(i10);
        U2(true);
        P2(z10);
    }

    private void R2(boolean z10) {
        TPBlankView tPBlankView = this.V1.f82030h;
        if (z10) {
            tPBlankView.setVisibility(8);
            this.V1.f82032j.setVisibility(0);
        } else {
            tPBlankView.setVisibility(0);
            this.V1.f82032j.setVisibility(8);
        }
        U2(z10);
    }

    /* access modifiers changed from: private */
    public void S2(View view, int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i10));
        new TPPopupMenu(this, view, R.menu.mp_menu_remove).l(new j(this, new SmsDeleteParams(this.W, arrayList))).i(d0.f9815c).o();
    }

    private void T2() {
        this.Q.p().j(this, new g(this));
        this.Q.m().j(this, new h(this));
        this.Q.n().j(this, new i(this));
        this.Q.o().j(this, new h(this));
    }

    private void U2(boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15 = false;
        if (z10) {
            z14 = true;
            if (this.X) {
                z11 = false;
                z13 = false;
                z12 = false;
                z15 = true;
            } else if (BoxType.OUT_BOX.equals(this.W)) {
                z11 = true;
                z13 = true;
                z12 = true;
                z14 = false;
            } else {
                z11 = false;
                z13 = false;
                z12 = false;
                z15 = true;
                z14 = false;
            }
        } else {
            z11 = false;
            z14 = false;
            z13 = false;
            z12 = false;
        }
        MenuItem menuItem = this.Z;
        if (menuItem != null) {
            menuItem.setVisible(z15);
        }
        MenuItem menuItem2 = this.f65054b1;
        if (menuItem2 != null) {
            menuItem2.setVisible(z14);
        }
        MenuItem menuItem3 = this.f65056i1;
        if (menuItem3 != null) {
            menuItem3.setVisible(z11);
        }
        MenuItem menuItem4 = this.f65057v1;
        if (menuItem4 != null) {
            menuItem4.setVisible(z13);
        }
        MenuItem menuItem5 = this.f65058x1;
        if (menuItem5 != null) {
            menuItem5.setVisible(z12);
        }
    }

    /* access modifiers changed from: private */
    public void V2(h<SmsBean> hVar) {
        this.f65059y1 = hVar;
        R2(true);
    }

    /* access modifiers changed from: protected */
    public Class<? extends SmsDetailActivity> F2() {
        return SmsDetailActivity.class;
    }

    /* access modifiers changed from: protected */
    public SmsEditFragment G2() {
        return SmsEditFragment.M3();
    }

    /* access modifiers changed from: protected */
    public Class<? extends y> H2() {
        return y.class;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (y) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(H2());
        E2();
        L2();
        T2();
        g.g(this.V1.f82027e).g();
        g.g(this.V1.f82024b).g();
        g.g(this.V1.f82025c).g();
    }

    public void onBackPressed() {
        if (this.X) {
            Q2(false);
        } else {
            super.onBackPressed();
        }
    }

    public void onClick(View view) {
        if (this.f65055b2 == null) {
            this.f65055b2 = new c();
        }
        if (!this.f65055b2.b(d.b("com/tplink/tpm5/component/more/sms/view/SmsListActivity", "onClick", new Object[]{view}))) {
            if (view.getId() == R.id.bottom_delete_middle_tv || view.getId() == R.id.bottom_delete_right_tv) {
                this.Q.F(new SmsDeleteParams(this.W, this.S.q()));
            } else if (view.getId() == R.id.new_message_button) {
                I2();
            } else if (view.getId() == R.id.bottom_read_tv) {
                this.Q.D(new SmsMarkParams(this.S.q()));
            }
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_sms, menu);
        this.Z = menu.findItem(R.id.menu_edit);
        this.f65054b1 = menu.findItem(R.id.menu_done);
        this.f65056i1 = menu.findItem(R.id.menu_new_message);
        this.f65057v1 = menu.findItem(R.id.menu_select_message);
        this.f65058x1 = menu.findItem(R.id.menu_delete_all);
        SpannableString spannableString = new SpannableString(getString(R.string.message_all_delete));
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, nk.b.e(this))), 0, spannableString.length(), 33);
        this.f65058x1.setTitle(spannableString);
        U2(!this.Q.u());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            if (this.X) {
                Q2(false);
                return true;
            }
        } else if (itemId == R.id.menu_edit || itemId == R.id.menu_select_message) {
            if (this.X) {
                D2(!this.Y);
            } else {
                Q2(true);
            }
            return true;
        } else if (itemId == R.id.menu_done) {
            this.S.B();
            Q2(false);
            return true;
        } else if (itemId == R.id.menu_new_message) {
            I2();
            return true;
        } else if (itemId == R.id.menu_delete_all) {
            this.S.z();
            this.Q.F(new SmsDeleteParams(this.W, this.S.q()));
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        g6 c10 = g6.c(getLayoutInflater());
        this.V1 = c10;
        setContentView((View) c10.getRoot());
    }
}
