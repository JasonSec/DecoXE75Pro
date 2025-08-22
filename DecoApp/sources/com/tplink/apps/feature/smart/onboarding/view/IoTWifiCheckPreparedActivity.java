package com.tplink.apps.feature.smart.onboarding.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTProductBrandSelectViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import sb.c;
import sb.d;
import y8.l;

@AndroidEntryPoint
public class IoTWifiCheckPreparedActivity extends j<l> {
    public static final String Z = "wifi_content_type";

    /* renamed from: b1  reason: collision with root package name */
    public static final String f41015b1 = "check_get_wifi_info";

    /* renamed from: i1  reason: collision with root package name */
    public static final String f41016i1 = "check_wifi_setting";
    private String S;
    private IoTProductBrandSelectViewModel W;
    private g<Intent> X;
    private c Y;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTWifiCheckPreparedActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.W.S()) {
                Q1("tplink://modular.platform/feature/more/wireless_home");
            } else {
                finish();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTWifiCheckPreparedActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.W.S()) {
                Q1("tplink://modular.platform/feature/more/wireless_home");
            } else {
                finish();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTWifiCheckPreparedActivity", "lambda$initView$4", new Object[]{view}))) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTWifiCheckPreparedActivity", "lambda$initView$5", new Object[]{view}))) {
            setResult(-1);
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTWifiCheckPreparedActivity", "lambda$initView$6", new Object[]{view}))) {
            if (this.W.S()) {
                Q1("tplink://modular.platform/feature/more/wireless_home");
            } else {
                finish();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTWifiCheckPreparedActivity", "lambda$initView$7", new Object[]{view}))) {
            setResult(-1);
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTWifiCheckPreparedActivity", "lambda$initView$8", new Object[]{view}))) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(Boolean bool) {
        if (bool.booleanValue()) {
            this.S = f41016i1;
            ((l) this.J).f53021f.O();
            x2();
            return;
        }
        TPSnackBar.u(getString(c.k.common_failed), ((l) this.J).getRoot());
    }

    private void I2() {
        this.W.w().j(this, new k1(this));
    }

    private void v2() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.S = extras.getString(Z);
        }
    }

    private void w2() {
        this.X = registerForActivityResult(new b.n(), new t1(this));
    }

    private void x2() {
        View.OnClickListener onClickListener;
        View view;
        com.tplink.design.util.accessibility.g.g(((l) this.J).f53025j).m(true);
        if (f41015b1.equals(this.S)) {
            ((l) this.J).f53025j.setText(c.i.mp_iot_check_wifi_connection_title);
            ((l) this.J).f53020e.setText(c.i.mp_iot_check_wifi_connection_content);
            ((l) this.J).f53022g.setText(c.i.mp_iot_check_wifi_note);
            ((l) this.J).f53022g.setVisibility(0);
            ((l) this.J).f53019d.setText(c.i.mp_iot_check_wifi_wifi_describe_2_4G);
            ((l) this.J).f53018c.setVisibility(0);
            ((l) this.J).f53023h.setVisibility(8);
            ((l) this.J).f53021f.setVisibility(0);
            ((l) this.J).f53021f.setDefaultText((CharSequence) getString(c.i.mp_iot_common_try_again));
            ((l) this.J).f53021f.setOnClickListener(new l1(this));
            return;
        }
        if (this.W.T()) {
            ((l) this.J).f53025j.setText(c.i.mp_iot_check_wifi_turn_on_2_4G_title);
            ((l) this.J).f53020e.setText(c.i.mp_iot_check_wifi_turn_on_2_4G_content);
            ((l) this.J).f53022g.setText(c.i.mp_iot_check_wifi_note);
            ((l) this.J).f53022g.setVisibility(0);
            ((l) this.J).f53023h.setVisibility(0);
            ((l) this.J).f53021f.setVisibility(8);
            ((l) this.J).f53019d.setText(c.i.mp_iot_check_wifi_wifi_describe_2_4G);
            ((l) this.J).f53018c.setVisibility(0);
            ((l) this.J).f53023h.setText(getString(this.W.S() ? c.i.mp_iot_check_wifi_turn_on_2_4G_button_text : c.i.mp_iot_quicksetup_device_inherit_exit_setup));
            view = ((l) this.J).f53023h;
            onClickListener = new m1(this);
        } else if (this.W.U()) {
            ((l) this.J).f53025j.setText(c.i.mp_iot_check_wifi_change_wifi_security_title);
            ((l) this.J).f53020e.setText(c.i.mp_iot_check_wifi_change_wifi_security_content);
            ((l) this.J).f53019d.setText(c.i.mp_iot_check_wifi_wifi_describe_security);
            ((l) this.J).f53018c.setVisibility(0);
            ((l) this.J).f53023h.setVisibility(0);
            ((l) this.J).f53021f.setVisibility(8);
            ((l) this.J).f53022g.setVisibility(8);
            ((l) this.J).f53023h.setText(getString(this.W.S() ? c.i.mp_iot_check_wifi_change_wifi_security_button_text : c.i.mp_iot_quicksetup_device_inherit_exit_setup));
            view = ((l) this.J).f53023h;
            onClickListener = new n1(this);
        } else if (this.W.K()) {
            ((l) this.J).f53025j.setText(c.i.mp_iot_check_wifi_no_password_title);
            ((l) this.J).f53020e.setText(c.i.mp_iot_check_wifi_no_password_content);
            ((l) this.J).f53019d.setText(c.i.mp_iot_check_wifi_wifi_describe_security);
            ((l) this.J).f53018c.setVisibility(0);
            ((l) this.J).f53022g.setVisibility(8);
            ((l) this.J).f53023h.setText(getString(c.i.mp_iot_quicksetup_device_inherit_exit_setup));
            ((l) this.J).f53023h.setOnClickListener(new o1(this));
            ((l) this.J).f53023h.setVisibility(0);
            ((l) this.J).f53021f.setVisibility(8);
            ((l) this.J).f53024i.setVisibility(0);
            view = ((l) this.J).f53024i;
            onClickListener = new p1(this);
        } else if (this.W.V()) {
            ((l) this.J).f53025j.setText(c.i.mp_iot_check_wifi_no_password_title);
            ((l) this.J).f53020e.setText(c.i.mp_iot_check_wifi_no_password_content);
            ((l) this.J).f53019d.setText(c.i.mp_iot_check_wifi_wifi_describe_security);
            ((l) this.J).f53018c.setVisibility(0);
            ((l) this.J).f53022g.setVisibility(8);
            ((l) this.J).f53023h.setText(getString(this.W.S() ? c.i.mp_iot_check_wifi_change_wifi_security_button_text : c.i.mp_iot_quicksetup_device_inherit_exit_setup));
            ((l) this.J).f53023h.setOnClickListener(new q1(this));
            ((l) this.J).f53023h.setVisibility(0);
            ((l) this.J).f53021f.setVisibility(8);
            ((l) this.J).f53024i.setVisibility(0);
            view = ((l) this.J).f53024i;
            onClickListener = new r1(this);
        } else if (!this.W.J()) {
            ((l) this.J).f53025j.setText(c.i.mp_iot_check_wifi_connection_title);
            ((l) this.J).f53020e.setText(getString(c.i.mp_iot_wifi_check_multiple_error));
            ((l) this.J).f53023h.setVisibility(0);
            ((l) this.J).f53021f.setVisibility(8);
            ((l) this.J).f53019d.setText("");
            ((l) this.J).f53018c.setVisibility(4);
            ((l) this.J).f53022g.setVisibility(8);
            ((l) this.J).f53023h.setText(getString(this.W.S() ? c.i.mp_iot_check_wifi_change_wifi_security_button_text : c.i.mp_iot_quicksetup_device_inherit_exit_setup));
            view = ((l) this.J).f53023h;
            onClickListener = new s1(this);
        } else {
            setResult(-1);
            finish();
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(ActivityResult activityResult) {
        if (activityResult.c() != -1) {
            return;
        }
        if (!this.W.J()) {
            x2();
            return;
        }
        setResult(-1);
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.Y == null) {
            this.Y = new sb.c();
        }
        if (!this.Y.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTWifiCheckPreparedActivity", "lambda$initView$1", new Object[]{view}))) {
            ((l) this.J).f53021f.setInProgress(true);
            this.W.v();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.W = (IoTProductBrandSelectViewModel) new w0(this).a(IoTProductBrandSelectViewModel.class);
        v2();
        w2();
        x2();
        I2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: u2 */
    public l t1(@Nullable Bundle bundle) {
        return l.c(getLayoutInflater());
    }
}
