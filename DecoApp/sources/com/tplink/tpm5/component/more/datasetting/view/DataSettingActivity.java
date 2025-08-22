package com.tplink.tpm5.component.more.datasetting.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity;
import com.tplink.tpm5.component.more.datasetting.viewmodel.e;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.z1;
import java.util.Objects;
import nk.b;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class DataSettingActivity extends BaseActivity {
    private MenuItem Q;
    private String S = "monthly";
    private int W = 1;
    private double X = 0.0d;
    private double Y = 1048576.0d;
    private DataSettingBean.Alert Z;

    /* renamed from: b1  reason: collision with root package name */
    private e f62327b1;

    /* renamed from: i1  reason: collision with root package name */
    private DataSettingBean f62328i1;

    /* renamed from: v1  reason: collision with root package name */
    private z1 f62329v1;

    /* renamed from: x1  reason: collision with root package name */
    private c f62330x1;

    private void C2() {
        MenuItem menuItem = this.Q;
        if (menuItem != null) {
            menuItem.setEnabled(H2());
        }
    }

    private int D2(boolean z10, boolean z11) {
        return z10 ? z11 ? R.string.advanced_data_setting_usage_alert_push_sms_notifications : R.string.alert_action_push_notifications : z11 ? R.string.advanced_data_setting_usage_alert_sms_notifications : R.string.common_off;
    }

    /* access modifiers changed from: private */
    public void F2(Boolean bool) {
        if (bool == null) {
            ExtensionsKt.a0(this.Q, true);
        } else if (bool.booleanValue()) {
            ExtensionsKt.a0(this.Q, false);
            C2();
        } else {
            b.D(getString(R.string.common_save_failed), this.f62329v1.getRoot());
        }
    }

    private void G2() {
        l2(R.string.advanced_data_setting_title);
        g registerForActivityResult = registerForActivityResult(new b.n(), new k(this));
        g registerForActivityResult2 = registerForActivityResult(new b.n(), new l(this));
        g registerForActivityResult3 = registerForActivityResult(new b.n(), new m(this));
        this.f62329v1.f86797h.setOnClickListener(new n(this, registerForActivityResult));
        this.f62329v1.f86795f.setOnClickListener(new o(this, registerForActivityResult3));
        this.f62329v1.f86800k.setOnClickListener(new b(this));
        this.f62329v1.f86791b.setOnClickListener(new c(this));
        this.f62329v1.f86803n.setOnClickListener(new d(this, registerForActivityResult2));
        this.f62329v1.f86801l.getActionSwitch().setOnUserCheckedChangeListener(new e(this));
    }

    private boolean H2() {
        DataSettingBean dataSettingBean = this.f62328i1;
        if (dataSettingBean == null || dataSettingBean.getEnable() == null || this.f62328i1.getLimitMode() == null || this.f62328i1.getDateStart() == null || this.f62328i1.getDataUsage() == null || this.f62328i1.getDataAllowance() == null || this.f62328i1.getAlert() == null) {
            return true;
        }
        if (this.f62328i1.getEnable() != null && this.f62328i1.getEnable().booleanValue() != this.f62329v1.f86801l.getActionSwitch().isChecked()) {
            return true;
        }
        if (!TextUtils.isEmpty(this.f62328i1.getLimitMode()) && !this.f62328i1.getLimitMode().equals(this.S)) {
            return true;
        }
        if (this.f62328i1.getDateStart() != null && this.f62328i1.getDateStart().intValue() != this.W) {
            return true;
        }
        if (this.f62328i1.getDataUsage() != null && this.f62328i1.getDataUsage().doubleValue() != this.X) {
            return true;
        }
        if (this.f62328i1.getDataAllowance() != null && this.f62328i1.getDataAllowance().doubleValue() != this.Y) {
            return true;
        }
        if (this.f62328i1.getAlert() == null) {
            return false;
        }
        DataSettingBean.Alert alert = this.f62328i1.getAlert();
        if (alert.getNotification() != null && !Objects.equals(alert.getNotification(), this.Z.getNotification())) {
            return true;
        }
        if (alert.getSms() != null && !Objects.equals(alert.getSms(), this.Z.getSms())) {
            return true;
        }
        if (TextUtils.isEmpty(alert.getPhone()) || alert.getPhone().equals(this.Z.getPhone())) {
            return alert.getThreshold() != null && !alert.getThreshold().equals(this.Z.getThreshold());
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            String stringExtra = activityResult.b().getStringExtra(DataUsageTypeActivity.X);
            this.S = stringExtra;
            a3(stringExtra);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            String stringExtra = activityResult.b().getStringExtra(DataSettingAlertActivity.f62333v2);
            String stringExtra2 = activityResult.b().getStringExtra(DataSettingAlertActivity.f62334w2);
            boolean z10 = false;
            int intExtra = activityResult.b().getIntExtra(DataSettingAlertActivity.f62335x2, 0);
            this.Z.setNotification(Boolean.valueOf(DataSettingAlertActivity.NotificationWay.PUSH_NOTIFICATIONS.equals(stringExtra) || DataSettingAlertActivity.NotificationWay.PUSH_SMS_NOTIFICATIONS.equals(stringExtra)));
            DataSettingBean.Alert alert = this.Z;
            if (DataSettingAlertActivity.NotificationWay.SMS_NOTIFICATIONS.equals(stringExtra) || DataSettingAlertActivity.NotificationWay.PUSH_SMS_NOTIFICATIONS.equals(stringExtra)) {
                z10 = true;
            }
            alert.setSms(Boolean.valueOf(z10));
            this.Z.setPhone(stringExtra2);
            this.Z.setThreshold(Integer.valueOf(intExtra));
            this.f62329v1.f86803n.setContentText(D2(this.Z.getNotification().booleanValue(), this.Z.getSms().booleanValue()));
            C2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            String stringExtra = activityResult.b().getStringExtra(DataSettingStartDateActivity.W);
            this.f62329v1.f86795f.setContentText(stringExtra);
            DataSettingBean dataSettingBean = this.f62328i1;
            this.X = (dataSettingBean == null || !"monthly".equals(dataSettingBean.getLimitMode()) || this.f62328i1.getDateStart() == null || !this.f62328i1.getDateStart().equals(Integer.valueOf(Integer.parseInt(stringExtra)))) ? 0.0d : this.f62328i1.getDataUsage().doubleValue();
            this.f62329v1.f86793d.setContentText(FlowUnitUtils.i(this, Double.valueOf(this.X)));
            this.W = Integer.parseInt(stringExtra);
            C2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(g gVar, View view) {
        if (this.f62330x1 == null) {
            this.f62330x1 = new c();
        }
        if (!this.f62330x1.b(d.b("com/tplink/tpm5/component/more/datasetting/view/DataSettingActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.f62327b1.l()) {
                onPageReadOnly(this.f62329v1.getRoot());
                return;
            }
            Intent intent = new Intent(this, DataUsageTypeActivity.class);
            intent.putExtra(DataUsageTypeActivity.X, this.S);
            gVar.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(g gVar, View view) {
        if (this.f62330x1 == null) {
            this.f62330x1 = new c();
        }
        if (!this.f62330x1.b(d.b("com/tplink/tpm5/component/more/datasetting/view/DataSettingActivity", "lambda$initView$4", new Object[]{view}))) {
            if (this.f62327b1.l()) {
                onPageReadOnly(this.f62329v1.getRoot());
                return;
            }
            Intent intent = new Intent(this, DataSettingStartDateActivity.class);
            intent.putExtra(DataSettingStartDateActivity.W, String.valueOf(this.W));
            gVar.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        if (this.f62330x1 == null) {
            this.f62330x1 = new c();
        }
        if (!this.f62330x1.b(d.b("com/tplink/tpm5/component/more/datasetting/view/DataSettingActivity", "lambda$initView$5", new Object[]{view}))) {
            if (this.f62327b1.l()) {
                onPageReadOnly(this.f62329v1.getRoot());
            } else {
                Z2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(View view) {
        if (this.f62330x1 == null) {
            this.f62330x1 = new c();
        }
        if (!this.f62330x1.b(d.b("com/tplink/tpm5/component/more/datasetting/view/DataSettingActivity", "lambda$initView$6", new Object[]{view}))) {
            if (this.f62327b1.l()) {
                onPageReadOnly(this.f62329v1.getRoot());
            } else {
                Y2(this.Y);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(g gVar, View view) {
        if (this.f62330x1 == null) {
            this.f62330x1 = new c();
        }
        if (!this.f62330x1.b(d.b("com/tplink/tpm5/component/more/datasetting/view/DataSettingActivity", "lambda$initView$7", new Object[]{view}))) {
            if (this.f62327b1.l()) {
                onPageReadOnly(this.f62329v1.getRoot());
            } else if (this.Z != null) {
                Intent intent = new Intent(this, DataSettingAlertActivity.class);
                intent.putExtra(DataSettingAlertActivity.f62337y2, this.f62327b1.p());
                intent.putExtra("notification", this.Z.getNotification());
                intent.putExtra("sms", this.Z.getSms());
                intent.putExtra("phone", this.Z.getPhone());
                intent.putExtra(DataSettingAlertActivity.f62332i2, this.Z.getThreshold());
                gVar.b(intent);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.f62327b1.l()) {
                onPageReadOnly(this.f62329v1.getRoot());
                z10 = !z10;
                this.f62329v1.f86801l.setActionChecked(z10);
            } else {
                C2();
            }
        }
        this.f62329v1.f86801l.K(z10);
        int i10 = 0;
        this.f62329v1.f86791b.setVisibility(z10 ? 0 : 8);
        TPTwoLineItemView tPTwoLineItemView = this.f62329v1.f86803n;
        if (!z10) {
            i10 = 8;
        }
        tPTwoLineItemView.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(double d10) {
        this.f62329v1.f86791b.setContentText(FlowUnitUtils.i(this, Double.valueOf(d10)));
        this.Y = d10;
        C2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(double d10) {
        this.f62329v1.f86793d.setContentText(FlowUnitUtils.i(this, Double.valueOf(d10)));
        this.X = d10;
        C2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(Boolean bool) {
        c3(bool != null && bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        ExtensionsKt.w(this);
    }

    private void V2() {
        DataSettingBean.Alert alert = new DataSettingBean.Alert();
        this.Z = alert;
        Boolean bool = Boolean.FALSE;
        alert.setNotification(bool);
        this.Z.setSms(bool);
        this.Z.setPhone("");
        this.Z.setThreshold(90);
        this.f62329v1.f86803n.setContentText((int) R.string.common_off);
    }

    private void W2() {
        DataSettingBean dataSettingBean = new DataSettingBean();
        dataSettingBean.setEnable(Boolean.valueOf(this.f62329v1.f86801l.getActionSwitch().isChecked()));
        dataSettingBean.setLimitMode(this.S);
        dataSettingBean.setDateStart(Integer.valueOf(this.W));
        dataSettingBean.setDataUsage(Double.valueOf(this.X));
        dataSettingBean.setDataAllowance(Double.valueOf(this.Y));
        DataSettingBean.Alert alert = new DataSettingBean.Alert();
        alert.setNotification(this.Z.getNotification());
        alert.setPhone(this.Z.getPhone());
        alert.setSms(this.Z.getSms());
        alert.setThreshold(this.Z.getThreshold());
        dataSettingBean.setAlert(alert);
        this.f62327b1.u(dataSettingBean);
    }

    private void X2() {
        DataSettingBean dataSettingBean = this.f62328i1;
        if (dataSettingBean != null) {
            this.X = (!this.S.equals(dataSettingBean.getLimitMode()) || (!DataSettingBean.LimitMode.DATA_FLOW.equals(this.S) && (!"monthly".equals(this.S) || this.f62328i1.getDateStart() == null || this.W != this.f62328i1.getDateStart().intValue()))) ? 0.0d : this.f62328i1.getDataUsage().doubleValue();
            this.f62329v1.f86793d.setContentText(FlowUnitUtils.i(this, Double.valueOf(this.X)));
        }
    }

    private void Y2(double d10) {
        DataSettingInputFragment J3 = DataSettingInputFragment.J3(false, this.f62329v1.f86791b.getTitle().getText().toString(), d10);
        J3.show(B0(), DataSettingInputFragment.class.getName());
        J3.K3(new j(this));
    }

    private void Z2() {
        DataSettingInputFragment J3 = DataSettingInputFragment.J3(true, getString("monthly".equals(this.S) ? R.string.advanced_data_setting_data_usage_monthly : R.string.advanced_data_setting_data_usage_total), this.X);
        J3.show(B0(), DataSettingInputFragment.class.getName());
        J3.K3(new a(this));
    }

    private void a3(String str) {
        TextView textView;
        int i10;
        this.S = str;
        X2();
        if ("monthly".equals(str)) {
            this.f62329v1.f86797h.setContentText((int) R.string.advanced_data_setting_limit_mode_monthly);
            this.f62329v1.f86796g.setVisibility(0);
            this.f62329v1.f86793d.getTitle().setText(R.string.advanced_data_setting_data_usage_monthly);
            this.f62329v1.f86791b.getTitle().setText(R.string.advanced_data_setting_data_allowance_monthly);
            textView = this.f62329v1.f86801l.getTitle();
            i10 = R.string.advanced_data_setting_data_limit_monthly;
        } else {
            this.f62329v1.f86797h.setContentText((int) R.string.advanced_data_setting_limit_mode_total);
            this.f62329v1.f86796g.setVisibility(8);
            this.f62329v1.f86793d.getTitle().setText(R.string.advanced_data_setting_data_usage_total);
            this.f62329v1.f86791b.getTitle().setText(R.string.advanced_data_setting_data_allowance_total);
            textView = this.f62329v1.f86801l.getTitle();
            i10 = R.string.advanced_data_setting_data_limit_total;
        }
        textView.setText(i10);
        C2();
    }

    private void b3() {
        this.f62327b1.i().j(this, new g(this));
        this.f62327b1.h().j(this, new h(this));
        this.f62327b1.k().j(this, new i(this));
    }

    private void c3(boolean z10) {
        int i10;
        TextView textView;
        int i11 = 0;
        if (this.f62327b1.l()) {
            this.f62329v1.f86802m.getRoot().setVisibility(0);
            this.f62329v1.f86799j.setVisibility(8);
            return;
        }
        this.f62329v1.f86802m.getRoot().setVisibility(8);
        if (this.f62327b1.m()) {
            this.f62329v1.f86799j.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.advanced_feature_local_connection_un_support_tdp_ver_hint, getString(R.string.common_update_now), true, nk.b.r(this), nk.b.u(this), new f(this)));
            this.f62329v1.f86799j.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        } else {
            if (this.f62327b1.o()) {
                textView = this.f62329v1.f86799j;
                i10 = R.string.advanced_feature_disable_hint;
            } else {
                textView = this.f62329v1.f86799j;
                i10 = R.string.advanced_feature_manager_disable_hint;
            }
            textView.setText(i10);
        }
        TextView textView2 = this.f62329v1.f86799j;
        if (z10) {
            i11 = 8;
        }
        textView2.setVisibility(i11);
        MenuItem menuItem = this.Q;
        if (menuItem != null) {
            menuItem.setVisible(z10);
        }
        this.f62329v1.f86797h.setEnabled(z10);
        this.f62329v1.f86793d.setEnabled(z10);
        this.f62329v1.f86801l.setEnabled(z10);
        this.f62329v1.f86795f.setEnabled(z10);
        this.f62329v1.f86800k.setEnabled(z10);
        this.f62329v1.f86791b.setEnabled(z10);
        this.f62329v1.f86803n.setEnabled(z10);
    }

    /* access modifiers changed from: private */
    public void d3(k<DataSettingBean> kVar) {
        DataSettingBean c10 = kVar != null ? kVar.c() : null;
        int i10 = 1;
        int i11 = 0;
        this.f62329v1.f86801l.getActionSwitch().setChecked((c10 == null || c10.getEnable() == null || !c10.getEnable().booleanValue()) ? false : true);
        TPSingleLineItemView tPSingleLineItemView = this.f62329v1.f86801l;
        tPSingleLineItemView.K(tPSingleLineItemView.I());
        if (c10 != null) {
            this.f62328i1 = c10;
            this.S = c10.getLimitMode();
            if (c10.getDateStart() != null) {
                i10 = c10.getDateStart().intValue();
            }
            this.W = i10;
            this.X = c10.getDataUsage().doubleValue();
            this.Y = c10.getDataAllowance().doubleValue();
            e3("monthly".equals(c10.getLimitMode()));
            if (c10.getAlert() != null) {
                if (this.Z == null) {
                    this.Z = new DataSettingBean.Alert();
                }
                this.Z.setThreshold(c10.getAlert().getThreshold());
                this.Z.setPhone(c10.getAlert().getPhone());
                this.Z.setSms(c10.getAlert().getSms());
                this.Z.setNotification(c10.getAlert().getNotification());
                if (!(this.Z.getNotification() == null || this.Z.getSms() == null)) {
                    this.f62329v1.f86803n.setContentText(D2(this.Z.getNotification().booleanValue(), this.Z.getSms().booleanValue()));
                }
            } else {
                V2();
            }
        } else {
            V2();
            this.f62329v1.f86797h.setContentText((int) R.string.advanced_data_setting_limit_mode_monthly);
            this.f62329v1.f86793d.getTitle().setText(R.string.advanced_data_setting_data_usage_monthly);
            this.f62329v1.f86791b.getTitle().setText(R.string.advanced_data_setting_data_allowance_monthly);
            this.f62329v1.f86796g.setVisibility(8);
        }
        this.f62329v1.f86795f.setContentText(String.valueOf(this.W));
        this.f62329v1.f86793d.setContentText(FlowUnitUtils.i(this, Double.valueOf(this.X)));
        this.f62329v1.f86791b.setContentText(FlowUnitUtils.i(this, Double.valueOf(this.Y)));
        z1 z1Var = this.f62329v1;
        z1Var.f86791b.setVisibility(z1Var.f86801l.getActionSwitch().isChecked() ? 0 : 8);
        z1 z1Var2 = this.f62329v1;
        TPTwoLineItemView tPTwoLineItemView = z1Var2.f86803n;
        if (!z1Var2.f86801l.getActionSwitch().isChecked()) {
            i11 = 8;
        }
        tPTwoLineItemView.setVisibility(i11);
    }

    private void e3(boolean z10) {
        int i10;
        TextView textView;
        TPTwoLineItemView tPTwoLineItemView = this.f62329v1.f86797h;
        if (z10) {
            tPTwoLineItemView.setContentText((int) R.string.advanced_data_setting_limit_mode_monthly);
            this.f62329v1.f86793d.getTitle().setText(R.string.advanced_data_setting_data_usage_monthly);
            this.f62329v1.f86791b.getTitle().setText(R.string.advanced_data_setting_data_allowance_monthly);
            textView = this.f62329v1.f86801l.getTitle();
            i10 = R.string.advanced_data_setting_data_limit_monthly;
        } else {
            tPTwoLineItemView.setContentText((int) R.string.advanced_data_setting_limit_mode_total);
            this.f62329v1.f86793d.getTitle().setText(R.string.advanced_data_setting_data_usage_total);
            this.f62329v1.f86791b.getTitle().setText(R.string.advanced_data_setting_data_allowance_total);
            textView = this.f62329v1.f86801l.getTitle();
            i10 = R.string.advanced_data_setting_data_limit_total;
        }
        textView.setText(i10);
        this.f62329v1.f86796g.setVisibility(z10 ? 0 : 8);
    }

    /* access modifiers changed from: protected */
    public Class<? extends e> E2() {
        return e.class;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return H2();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f62327b1 = (e) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(E2());
        b3();
        G2();
        this.f62327b1.g();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.Q = findItem;
        findItem.setVisible(this.f62327b1.n());
        this.Q.setEnabled(this.f62328i1 != null && H2());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        W2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        z1 c10 = z1.c(getLayoutInflater());
        this.f62329v1 = c10;
        setContentView((View) c10.getRoot());
    }
}
