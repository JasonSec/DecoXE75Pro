package com.tplink.tpm5.component.more.sms.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.telephony.SmsMessage;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.sms.adapter.h;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsSendResult;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2Bean;
import com.tplink.tpm5.component.more.sms.viewmodel.s0;
import gk.h6;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import z3.f;

public class SmsV2DetailActivity extends BaseActivity<h6> implements View.OnClickListener {
    public static final String V1 = "phone_num";
    private MenuItem Q = null;
    private MenuItem S = null;
    private MenuItem W = null;
    private MenuItem X = null;
    /* access modifiers changed from: private */
    public boolean Y = false;
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f65065b1 = false;
    /* access modifiers changed from: private */

    /* renamed from: i1  reason: collision with root package name */
    public h f65066i1;
    /* access modifiers changed from: private */

    /* renamed from: v1  reason: collision with root package name */
    public LinearLayoutManager f65067v1;

    /* renamed from: x1  reason: collision with root package name */
    private s0 f65068x1;

    /* renamed from: y1  reason: collision with root package name */
    private c f65069y1;

    class a implements h.c {
        a() {
        }

        public void a() {
            SmsV2DetailActivity smsV2DetailActivity = SmsV2DetailActivity.this;
            smsV2DetailActivity.d3(smsV2DetailActivity.Y);
        }

        public void b(int i10) {
            SmsV2DetailActivity.this.e0();
        }

        public void c() {
            ((h6) SmsV2DetailActivity.this.J).f82346m.smoothScrollToPosition(0);
        }

        public void d(SmsV2Bean smsV2Bean) {
            SmsV2DetailActivity.this.i3(smsV2Bean);
        }

        public void e() {
            if (SmsV2DetailActivity.this.f65067v1 != null && SmsV2DetailActivity.this.f65066i1 != null && SmsV2DetailActivity.this.f65066i1.getItemCount() != 0) {
                SmsV2DetailActivity.this.f65067v1.scrollToPositionWithOffset(0, 0);
            }
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            try {
                if (SmsMessage.calculateLength(editable, false)[3] == 3) {
                    ((h6) SmsV2DetailActivity.this.J).f82340g.setCounterMaxLength(335);
                } else {
                    ((h6) SmsV2DetailActivity.this.J).f82340g.setCounterMaxLength(765);
                }
            } catch (SecurityException e10) {
                td.a.e("smsContentEdit", e10.toString());
                ((h6) SmsV2DetailActivity.this.J).f82340g.setCounterMaxLength(335);
            }
            if (editable.length() > ((h6) SmsV2DetailActivity.this.J).f82340g.getCounterMaxLength()) {
                ((h6) SmsV2DetailActivity.this.J).f82340g.setError((CharSequence) SmsV2DetailActivity.this.getString(R.string.sms_content_count_limit_exceeded));
            } else {
                ((h6) SmsV2DetailActivity.this.J).f82340g.setError((CharSequence) null);
                ((h6) SmsV2DetailActivity.this.J).f82340g.setErrorEnabled(false);
            }
            SmsV2DetailActivity.this.M2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public void M2() {
        boolean z10 = true;
        o3(!TextUtils.isEmpty(((h6) this.J).f82340g.getText()) && ((h6) this.J).f82340g.getText().length() <= ((h6) this.J).f82340g.getCounterMaxLength());
        T t10 = this.J;
        TPTextField tPTextField = ((h6) t10).f82340g;
        if (((h6) t10).f82340g.getText().length() <= ((h6) this.J).f82340g.getCounterMaxLength()) {
            z10 = false;
        }
        tPTextField.setCounterEnabled(z10);
    }

    private void N2(boolean z10, List<Integer> list) {
        this.f65068x1.Z(z10, list);
    }

    /* access modifiers changed from: private */
    public void P2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
            return;
        }
        com.tplink.design.dialog.b.d();
        if (bool.booleanValue()) {
            e3(false);
            if (this.f65068x1.F() && !this.f65068x1.G()) {
                finish();
            }
        } else {
            nk.b.D(getString(R.string.common_failed), ((h6) this.J).getRoot());
        }
        if (this.f65065b1) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public void Q2(Boolean bool) {
        if (bool == null) {
            g3(!this.f65068x1.F());
            ((h6) this.J).f82345l.setLoading(true);
            ((h6) this.J).f82345l.setBlankActionTextVisibility(false);
        } else if (Boolean.TRUE.equals(bool)) {
            ((h6) this.J).f82345l.setLoading(false);
            ((h6) this.J).f82345l.setBlankActionTextVisibility(false);
            g3(!this.f65068x1.F());
        } else {
            ((h6) this.J).f82345l.setBlankLabel((int) R.string.sms_load_failed);
            ((h6) this.J).f82345l.setLoading(false);
            g3(false);
            ((h6) this.J).f82345l.setBlankActionTextVisibility(true);
        }
    }

    /* access modifiers changed from: private */
    public void R2(Boolean bool) {
        if (bool == null) {
            ((h6) this.J).f82342i.setVisibility(0);
            ((h6) this.J).f82341h.setClickable(false);
            return;
        }
        ((h6) this.J).f82342i.setVisibility(8);
        o3(!bool.booleanValue());
        if (bool.booleanValue()) {
            ((h6) this.J).f82340g.setText((String) null);
        } else {
            j3(getString(R.string.sms_send_error_code_v2));
        }
    }

    /* access modifiers changed from: private */
    public void S2(SmsSendResult smsSendResult) {
        int intValue;
        Integer reasonCode = smsSendResult.getReasonCode();
        if (reasonCode != null && (intValue = reasonCode.intValue()) != 0) {
            j3(getString(intValue != 4 ? intValue != 6 ? intValue != 9 ? intValue != 12 ? intValue != 15 ? R.string.sms_send_error_code_unknown : R.string.sms_send_error_code_capacity : R.string.sms_send_timeout_tip : R.string.sms_send_error_code_network : R.string.sms_send_error_code_sim : R.string.sms_send_error_code_memory));
        }
    }

    private void T2() {
        ((h6) this.J).f82338e.setOnClickListener(this);
        ((h6) this.J).f82335b.setOnClickListener(this);
        ((h6) this.J).f82341h.setOnClickListener(this);
        ((h6) this.J).f82345l.setBlankActionClickListener(new c0(this));
        d3(false);
    }

    private void U2() {
        String stringExtra = getIntent().getStringExtra(V1);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f65068x1.c0(stringExtra);
        m2(stringExtra);
    }

    private void V2() {
        ((h6) this.J).f82340g.getEditText().setMaxLines(6);
        ((h6) this.J).f82340g.addTextChangedListener(new b());
    }

    private void W2() {
        ((h6) this.J).f82347n.P(new y(this));
        h hVar = new h(this);
        this.f65066i1 = hVar;
        hVar.C(new a());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 1, true);
        this.f65067v1 = linearLayoutManager;
        linearLayoutManager.setStackFromEnd(true);
        ((h6) this.J).f82346m.setAdapter(this.f65066i1);
        ((h6) this.J).f82346m.setLayoutManager(this.f65067v1);
    }

    private void X2() {
        W2();
        T2();
        V2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        if (this.f65069y1 == null) {
            this.f65069y1 = new c();
        }
        if (!this.f65069y1.b(d.b("com/tplink/tpm5/component/more/sms/view/SmsV2DetailActivity", "lambda$initClickable$2", new Object[]{view}))) {
            this.f65068x1.B();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(f fVar) {
        if (!this.f65068x1.G()) {
            this.M.postDelayed(new b0(fVar), 1000);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(boolean z10, DialogInterface dialogInterface, int i10) {
        List list;
        boolean z11;
        if (z10) {
            z11 = this.f65065b1;
            list = new ArrayList();
        } else {
            z11 = this.f65065b1;
            list = this.f65066i1.o();
        }
        N2(z11, list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(SmsV2Bean smsV2Bean, DialogInterface dialogInterface, int i10) {
        this.f65068x1.a0(smsV2Bean);
    }

    /* access modifiers changed from: private */
    public void d3(boolean z10) {
        TextView textView;
        float f10;
        if (z10) {
            ((h6) this.J).f82337d.setVisibility(0);
            ((h6) this.J).f82336c.setVisibility(8);
        } else {
            ((h6) this.J).f82337d.setVisibility(8);
            ((h6) this.J).f82336c.setVisibility(0);
        }
        if (this.f65066i1.o().isEmpty()) {
            ((h6) this.J).f82335b.setClickable(false);
            textView = ((h6) this.J).f82335b;
            f10 = 0.3f;
        } else {
            ((h6) this.J).f82335b.setClickable(true);
            textView = ((h6) this.J).f82335b;
            f10 = 1.0f;
        }
        textView.setAlpha(f10);
        if (this.f65066i1.o().size() < this.f65066i1.getItemCount()) {
            ((h6) this.J).f82338e.setText(R.string.m6_automation_add_new_task_trigger_select_all);
            this.Z = false;
            return;
        }
        ((h6) this.J).f82338e.setText(R.string.m6_automation_add_new_task_trigger_deselect_all);
        this.Z = true;
    }

    private void e3(boolean z10) {
        this.Y = z10;
        if (z10) {
            l3();
        } else {
            k3();
        }
        this.f65066i1.w(z10);
        this.Z = false;
        n3(z10);
        d3(z10);
    }

    private void f3() {
        this.f65068x1.b0(((h6) this.J).f82340g.getText());
    }

    private void g3(boolean z10) {
        if (z10) {
            ((h6) this.J).f82345l.setVisibility(8);
            ((h6) this.J).f82347n.setVisibility(0);
            if (!this.Y) {
                ((h6) this.J).f82336c.setVisibility(0);
            }
            n3(this.Y);
            return;
        }
        ((h6) this.J).f82345l.setVisibility(0);
        ((h6) this.J).f82347n.setVisibility(8);
        if (!this.Y) {
            ((h6) this.J).f82336c.setVisibility(8);
        }
        n3(false);
    }

    private void h3(boolean z10, boolean z11) {
        this.f65065b1 = z10;
        new x2.b(this, 2132017987).B(R.string.common_delete, new a0(this, z10)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).m(z11 ? R.string.sms_delete_all_selected_messages_confirm : R.string.sms_delete_selected_message_confirm).O();
    }

    /* access modifiers changed from: private */
    public void i3(SmsV2Bean smsV2Bean) {
        new x2.b(this, 2132017986).B(R.string.sms_send_again, new z(this, smsV2Bean)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).m(R.string.sms_resend_tip).O();
    }

    private void j3(String str) {
        nk.b.D(str, ((h6) this.J).getRoot());
    }

    private void k3() {
        this.f65068x1.Y();
        this.f65068x1.d0();
    }

    private void l3() {
        this.f65068x1.e0();
    }

    private void m3() {
        this.f65068x1.E().j(this, new t(this));
        this.f65068x1.D().j(this, new u(this));
        this.f65068x1.w().j(this, new v(this));
        this.f65068x1.C().j(this, new w(this));
        this.f65068x1.x().j(this, new x(this));
        this.f65068x1.B();
    }

    private void n3(boolean z10) {
        androidx.paging.h f10 = this.f65068x1.E().f();
        boolean z11 = false;
        int size = f10 != null ? f10.size() : 0;
        MenuItem menuItem = this.X;
        if (menuItem != null) {
            menuItem.setVisible(z10);
        }
        MenuItem menuItem2 = this.W;
        if (menuItem2 != null) {
            if (z10) {
                menuItem2.setVisible(false);
            } else {
                menuItem2.setVisible(size == 1);
            }
        }
        MenuItem menuItem3 = this.Q;
        if (menuItem3 != null) {
            if (z10) {
                menuItem3.setVisible(false);
            } else {
                menuItem3.setVisible(size > 1);
            }
        }
        MenuItem menuItem4 = this.S;
        if (menuItem4 != null) {
            if (!z10 && size > 1) {
                z11 = true;
            }
            menuItem4.setVisible(z11);
        }
    }

    private void o3(boolean z10) {
        Button button;
        int i10;
        if (z10) {
            ((h6) this.J).f82341h.setClickable(true);
            button = ((h6) this.J).f82341h;
            i10 = R.drawable.svg_message_send;
        } else {
            ((h6) this.J).f82341h.setClickable(false);
            button = ((h6) this.J).f82341h;
            i10 = R.drawable.svg_message_send_off;
        }
        button.setBackgroundResource(i10);
    }

    /* access modifiers changed from: private */
    public void p3(androidx.paging.h<SmsV2Bean> hVar) {
        this.f65066i1.i(hVar);
        g3(!this.f65068x1.F());
        ((h6) this.J).f82347n.w();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: L2 */
    public h6 t1(@Nullable Bundle bundle) {
        return h6.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public Class<? extends s0> O2() {
        return s0.class;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.f65068x1 = (s0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(O2());
        U2();
        X2();
        m3();
        g.g(((h6) this.J).f82338e).g();
        g.g(((h6) this.J).f82335b).g();
    }

    public void onClick(View view) {
        if (this.f65069y1 == null) {
            this.f65069y1 = new c();
        }
        boolean z10 = true;
        if (!this.f65069y1.b(d.b("com/tplink/tpm5/component/more/sms/view/SmsV2DetailActivity", "onClick", new Object[]{view}))) {
            if (view.getId() == R.id.bottom_delete_right_tv) {
                if (this.f65066i1.o().size() <= 1) {
                    z10 = false;
                }
                h3(false, z10);
            } else if (view.getId() == R.id.bottom_select_all_tv) {
                if (this.Z) {
                    this.f65066i1.D();
                } else {
                    this.f65066i1.y();
                }
                d3(this.Y);
            } else if (view.getId() == R.id.message_send_button) {
                f3();
                ((h6) this.J).f82341h.setClickable(false);
            }
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_sms, menu);
        this.Q = menu.findItem(R.id.menu_select_message);
        this.S = menu.findItem(R.id.menu_delete_all);
        this.W = menu.findItem(R.id.menu_delete_message);
        this.X = menu.findItem(R.id.menu_done);
        n3(this.Y);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.menu_select_message) {
            e3(true);
            return true;
        } else if (itemId == R.id.menu_done) {
            this.f65066i1.D();
            e3(false);
            return true;
        } else if (itemId == R.id.menu_delete_all) {
            h3(true, true);
            return true;
        } else if (itemId != R.id.menu_delete_message) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            h3(false, false);
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        l3();
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        k3();
        super.onResume();
    }
}
