package com.tplink.tpm5.component.more.rebootschedule.view;

import ai.d;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.dialog.b;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import gk.q5;
import zh.c;

public class RebootDeviceSelectActivity extends BaseActivity {
    private static final String Y = "is_working_mode_reboot";
    private static final String Z = "working_mode_reboot_time";

    /* renamed from: b1  reason: collision with root package name */
    private static final int f64412b1 = 100;
    private q5 Q;
    private d S;
    private c W;
    private sb.c X;

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(DialogInterface dialogInterface, int i10) {
        sk.c.k().u(a.b.f59274e, a.C0470a.D);
        this.S.m(this.W.h(), this.W.k());
    }

    /* access modifiers changed from: private */
    public void C2(Integer num) {
        if (num == null) {
            b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        b.d();
        if (num.intValue() != 1) {
            u2(num);
        } else {
            nk.b.D(getString(R.string.device_aria_reboot_fail), this.Q.getRoot());
        }
    }

    private void D2() {
        new x2.b(this).J(R.string.reboot_selected_devices_title).m(R.string.reboot_selected_devices_message).r(R.string.common_cancel, new o()).B(R.string.common_reboot, new p(this)).O();
    }

    private void E2(int i10) {
        m2("");
        this.Q.f84640e.getProgressView().setProgressAnimatorDuration(i10);
        this.Q.f84640e.getProgressView().setProgress(100.0f);
        this.Q.f84638c.setVisibility(0);
        this.Q.f84637b.setVisibility(8);
    }

    private void F2() {
        this.S.g().j(this, new n(this));
    }

    private void G2(int i10) {
        this.Q.f84642g.setText(getString(R.string.reboot_deco_count, new Object[]{Integer.valueOf(i10)}));
        Button button = this.Q.f84642g;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getString(R.string.common_reboot));
        sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb2.append(getString(i10 > 1 ? R.string.qos_devices_connt_unit : R.string.qos_device_connt_unit, new Object[]{Integer.valueOf(i10)}));
        button.setContentDescription(sb2.toString());
    }

    private void u2(Integer num) {
        if (this.W.k()) {
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra(Y, true);
            intent.putExtra(Z, num);
            intent.addFlags(67108864);
            startActivity(intent);
            finish();
            return;
        }
        int intValue = num.intValue() * 1000;
        E2(intValue);
        this.S.o((long) intValue);
        this.S.p(System.currentTimeMillis());
    }

    private void v2() {
        l2(R.string.address_select_title);
        c cVar = new c(this.S.f());
        this.W = cVar;
        cVar.s(new j(this));
        this.W.setHasStableIds(true);
        this.Q.f84644i.setAdapter(this.W);
        this.Q.f84644i.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.Q.f84645j.setOnClickListener(new k(this));
        G2(this.W.getItemCount());
        this.Q.f84642g.setOnClickListener(new l(this));
        this.Q.f84640e.getProgressView().setMaxProgress(100);
        this.Q.f84640e.setOnProgressListener(new m(this));
        if (this.S.h() != 0) {
            int h10 = (int) ((this.S.h() + this.S.i()) - System.currentTimeMillis());
            if (h10 > 0) {
                this.Q.f84640e.getProgressView().setProgressAnimatorDuration(0);
                this.Q.f84640e.getProgressView().setProgress((float) ((int) (((this.S.h() - ((long) h10)) * 100) / this.S.h())));
                E2(h10);
            } else {
                this.S.n();
            }
        }
        g.g(this.Q.f84645j).g();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2() {
        int i10;
        TPUnderlineButton tPUnderlineButton;
        if (this.W.i() == this.W.getItemCount()) {
            tPUnderlineButton = this.Q.f84645j;
            i10 = R.string.m6_automation_add_new_task_trigger_deselect_all;
        } else {
            tPUnderlineButton = this.Q.f84645j;
            i10 = R.string.m6_automation_add_new_task_trigger_select_all;
        }
        tPUnderlineButton.setText(i10);
        this.Q.f84642g.setEnabled(this.W.i() != 0);
        G2(this.W.i());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view) {
        if (this.X == null) {
            this.X = new sb.c();
        }
        if (!this.X.b(sb.d.b("com/tplink/tpm5/component/more/rebootschedule/view/RebootDeviceSelectActivity", "lambda$initView$1", new Object[]{view}))) {
            if (getString(R.string.m6_automation_add_new_task_trigger_deselect_all).equals(this.Q.f84645j.getText().toString())) {
                this.W.g();
                this.Q.f84642g.setEnabled(false);
                this.Q.f84645j.setText(R.string.m6_automation_add_new_task_trigger_select_all);
            } else {
                this.W.p();
                this.Q.f84642g.setEnabled(true);
                this.Q.f84645j.setText(R.string.m6_automation_add_new_task_trigger_deselect_all);
            }
            G2(this.W.i());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.X == null) {
            this.X = new sb.c();
        }
        if (!this.X.b(sb.d.b("com/tplink/tpm5/component/more/rebootschedule/view/RebootDeviceSelectActivity", "lambda$initView$2", new Object[]{view}))) {
            D2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(float f10) {
        if (f10 == ((float) this.Q.f84640e.getProgressView().getMaxProgress())) {
            l2(R.string.address_select_title);
            this.W.r(this.S.f());
            this.Q.f84645j.setText(R.string.m6_automation_add_new_task_trigger_deselect_all);
            G2(this.W.getItemCount());
            this.Q.f84638c.setVisibility(8);
            this.Q.f84637b.setVisibility(0);
            this.Q.f84640e.getProgressView().setProgressAnimatorDuration(0);
            this.Q.f84640e.getProgressView().setProgress(0.0f);
            this.S.n();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (d) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(d.class);
        v2();
        F2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        q5 c10 = q5.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
