package com.tplink.tpm5.component.more.alert.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import cg.c0;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.nbu.bean.notification.NotificationInfoResult;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import gk.q4;
import nk.b;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class NewDeviceAlertsActivity extends BaseActivity {
    public static final String Y = "new_device_alerts";
    private c0 Q;
    private NotificationInfoResult S;
    private q4 W;
    private c X;

    /* access modifiers changed from: private */
    public void r2(Boolean bool) {
        if (bool != null) {
            boolean z10 = false;
            if (this.W.f84633f.getActionSwitch().r()) {
                this.W.f84633f.getActionSwitch().setStateLoading(false);
                this.W.f84633f.getActionSwitch().setClickable(false);
            }
            this.W.f84635h.getActionRadio().setStateLoading(false);
            this.W.f84635h.getActionRadio().setClickable(false);
            this.W.f84631d.getActionRadio().setStateLoading(false);
            this.W.f84631d.getActionRadio().setClickable(false);
            int i10 = 2;
            if (bool.booleanValue()) {
                if (this.W.f84633f.I()) {
                    this.S.setNotificationStatus(1);
                    NotificationInfoResult notificationInfoResult = this.S;
                    if (this.W.f84635h.I()) {
                        i10 = 1;
                    }
                    notificationInfoResult.setAlertMethod(Integer.valueOf(i10));
                } else {
                    this.S.setNotificationStatus(0);
                }
                Intent intent = new Intent();
                intent.putExtra(Y, this.S);
                setResult(-1, intent);
                return;
            }
            b.D(getString(R.string.alert_item_update_failed_tip), this.W.getRoot());
            Integer alertMethod = this.S.getAlertMethod();
            boolean isNotificationEnable = this.S.isNotificationEnable();
            boolean z11 = alertMethod == null || alertMethod.intValue() == 1;
            if (alertMethod != null && alertMethod.intValue() == 2) {
                z10 = true;
            }
            v2(isNotificationEnable, z11, z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(CompoundButton compoundButton, boolean z10, boolean z11) {
        int i10 = 8;
        this.W.f84629b.setVisibility(z10 ? 0 : 8);
        TPConstraintCardView tPConstraintCardView = this.W.f84630c;
        if (z10) {
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
        if (z11) {
            this.Q.j(z10, Integer.valueOf(this.W.f84635h.I() ? 1 : 2));
            this.W.f84633f.getActionSwitch().setStateLoading(true);
            this.W.f84633f.getActionSwitch().setClickable(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/alert/view/NewDeviceAlertsActivity", "lambda$bindView$1", new Object[]{view})) && !this.W.f84635h.I()) {
            v2(true, true, false);
            this.Q.j(true, 1);
            this.W.f84631d.getActionRadio().setStateLoading(false);
            this.W.f84631d.getActionRadio().setClickable(false);
            this.W.f84635h.getActionRadio().setStateLoading(true);
            this.W.f84635h.getActionRadio().setClickable(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/alert/view/NewDeviceAlertsActivity", "lambda$bindView$2", new Object[]{view})) && !this.W.f84631d.I()) {
            v2(true, false, true);
            this.Q.j(true, 2);
            this.W.f84635h.getActionRadio().setStateLoading(false);
            this.W.f84635h.getActionRadio().setClickable(false);
            this.W.f84631d.getActionRadio().setStateLoading(true);
            this.W.f84631d.getActionRadio().setClickable(false);
        }
    }

    private void v2(boolean z10, boolean z11, boolean z12) {
        this.W.f84633f.setActionChecked(z10);
        this.W.f84635h.setActionChecked(z11);
        this.W.f84631d.setActionChecked(z12);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (c0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(c0.class);
        NotificationInfoResult notificationInfoResult = (NotificationInfoResult) getIntent().getParcelableExtra(Y);
        this.S = notificationInfoResult;
        Integer alertMethod = notificationInfoResult.getAlertMethod();
        boolean isNotificationEnable = this.S.isNotificationEnable();
        boolean z10 = false;
        boolean z11 = alertMethod == null || alertMethod.intValue() == 1;
        if (alertMethod != null && alertMethod.intValue() == 2) {
            z10 = true;
        }
        v2(isNotificationEnable, z11, z10);
        this.Q.f().j(this, new h0(this));
    }

    public void finish() {
        NotificationInfoResult notificationInfoResult = this.S;
        if (!(notificationInfoResult == null || notificationInfoResult.getAlertMethod() == null)) {
            p.t().p2(this.S.isNotificationEnable(), this.S.getAlertMethod().intValue());
        }
        super.finish();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        if (e7.c.o(this)) {
            this.W.f84635h.setContentText(getString(R.string.alert_action_push_notifications_notice));
        } else {
            this.W.f84635h.setContentText((CharSequence) Html.fromHtml(getString(R.string.advanced_notify_when_disable_tip)));
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        q4 c10 = q4.c(getLayoutInflater());
        this.W = c10;
        setContentView((View) c10.getRoot());
        l2(R.string.new_device_alerts_item_title);
        this.W.f84633f.setActionCheckedChangeListener(new e0(this));
        this.W.f84635h.getActionRadio().setClickable(false);
        this.W.f84635h.getContent().setSingleLine(false);
        this.W.f84631d.getActionRadio().setClickable(false);
        this.W.f84631d.getContent().setSingleLine(false);
        this.W.f84635h.setOnClickListener(new f0(this));
        this.W.f84631d.setOnClickListener(new g0(this));
    }
}
