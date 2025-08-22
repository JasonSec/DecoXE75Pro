package com.tplink.tpm5.component.more.alert.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import cg.e;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.nbu.bean.notification.NotificationInfoResult;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import gk.u1;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;

public class ConnectionAlertsActivity extends BaseActivity {
    private e Q;
    private NotificationInfoResult S;
    private NotificationInfoResult W;
    private u1 X;
    private c Y;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/alert/view/ConnectionAlertsActivity", "lambda$initView$4", new Object[]{view}))) {
            this.Q.h();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(List list) {
        if (list == null) {
            F2();
        } else if (list.isEmpty()) {
            G2();
        } else {
            D2(list);
        }
    }

    private void C2(NotificationInfoResult notificationInfoResult, TPTwoLineItemView tPTwoLineItemView) {
        int i10;
        if (notificationInfoResult.isNotificationEnable()) {
            if (notificationInfoResult.getNotificationType() == 1) {
                if (notificationInfoResult.getAlertMethod().intValue() == 1) {
                    i10 = R.string.alert_action_push_notifications;
                } else if (notificationInfoResult.getAlertMethod().intValue() == 2) {
                    i10 = R.string.alert_action_email_alerts;
                }
            } else if (notificationInfoResult.getNotificationType() == 2) {
                i10 = R.string.common_on;
            } else {
                return;
            }
            tPTwoLineItemView.setContentText(i10);
            return;
        }
        tPTwoLineItemView.setContentText((int) R.string.common_off);
    }

    private void D2(List<NotificationInfoResult> list) {
        TPTwoLineItemView tPTwoLineItemView;
        this.X.f85605b.setLoading(false);
        this.X.f85606c.setVisibility(0);
        this.X.f85605b.setVisibility(8);
        for (NotificationInfoResult next : list) {
            int notificationType = next.getNotificationType();
            if (notificationType == 1) {
                this.S = next;
                tPTwoLineItemView = this.X.f85608e;
            } else if (notificationType == 2) {
                this.W = next;
                tPTwoLineItemView = this.X.f85607d;
            }
            C2(next, tPTwoLineItemView);
        }
        if (this.Q.i()) {
            E2();
        }
    }

    private void E2() {
        new b(this).n(getString(R.string.connection_alerts_notification_hint)).B(R.string.common_got_it_normal, (DialogInterface.OnClickListener) null).O();
    }

    private void F2() {
        this.X.f85605b.setLoading(true);
        this.X.f85605b.setVisibility(0);
        this.X.f85606c.setVisibility(8);
    }

    private void G2() {
        this.X.f85605b.setLoading(false);
        this.X.f85606c.setVisibility(8);
        this.X.f85605b.setVisibility(0);
        this.X.f85605b.setBlankLabel(this.Q.j() ? R.string.advanced_connection_alerts_not_supported_notice : R.string.connection_alert_load_failed_network_unstable);
        this.X.f85605b.setBlankActionTextVisibility(!this.Q.j());
    }

    private void H2() {
        this.Q.g().j(this, new m(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            NotificationInfoResult notificationInfoResult = (NotificationInfoResult) activityResult.b().getParcelableExtra(NewDeviceAlertsActivity.Y);
            this.S = notificationInfoResult;
            C2(notificationInfoResult, this.X.f85608e);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(g gVar, View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/alert/view/ConnectionAlertsActivity", "lambda$initView$1", new Object[]{view}))) {
            u2(gVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            NotificationInfoResult notificationInfoResult = (NotificationInfoResult) activityResult.b().getParcelableExtra(KnownDeviceAlertsActivity.f61132b1);
            this.W = notificationInfoResult;
            C2(notificationInfoResult, this.X.f85607d);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(g gVar, View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/alert/view/ConnectionAlertsActivity", "lambda$initView$3", new Object[]{view}))) {
            t2(gVar);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (e) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(e.class);
        H2();
        this.Q.h();
    }

    /* access modifiers changed from: package-private */
    public void t2(g<Intent> gVar) {
        Intent intent = new Intent(this, KnownDeviceAlertsActivity.class);
        intent.putExtra(KnownDeviceAlertsActivity.f61132b1, this.W);
        gVar.b(intent);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        u1 c10 = u1.c(getLayoutInflater());
        this.X = c10;
        setContentView((View) c10.getRoot());
        v2();
    }

    /* access modifiers changed from: package-private */
    public void u2(g<Intent> gVar) {
        Intent intent = new Intent(this, NewDeviceAlertsActivity.class);
        intent.putExtra(NewDeviceAlertsActivity.Y, this.S);
        gVar.b(intent);
    }

    public void v2() {
        l2(R.string.advanced_connection_alerts);
        this.X.f85608e.setOnClickListener(new o(this, registerForActivityResult(new b.n(), new n(this))));
        this.X.f85607d.setOnClickListener(new q(this, registerForActivityResult(new b.n(), new p(this))));
        this.X.f85605b.setBlankActionClickListener(new r(this));
    }
}
