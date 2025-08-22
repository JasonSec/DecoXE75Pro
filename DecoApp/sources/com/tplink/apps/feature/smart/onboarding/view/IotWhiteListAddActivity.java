package com.tplink.apps.feature.smart.onboarding.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.inputmethod.b;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IotWhiteListAddViewModel;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import sb.c;
import sb.d;
import y8.f;

@AndroidEntryPoint
public class IotWhiteListAddActivity extends l<f> {
    private IotWhiteListAddViewModel S;
    private IoTOnboardingDeviceModel W;
    private boolean X;
    private final g<Intent> Y = w2();
    private final g<Intent> Z = w2();

    /* renamed from: b1  reason: collision with root package name */
    private c f41021b1;

    private class a extends b {
        a(EditText editText) {
            super(editText);
        }

        public void afterTextChanged(Editable editable) {
            super.afterTextChanged(editable);
            IotWhiteListAddActivity.this.t2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        int i10 = IoTOnboardingActivity.f40987b2;
        if (c10 == i10) {
            setResult(i10);
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.f41021b1 == null) {
            this.f41021b1 = new c();
        }
        if (!this.f41021b1.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IotWhiteListAddActivity", "lambda$initView$1", new Object[]{view}))) {
            if (z2()) {
                ((f) this.J).f52856f.setInProgress(false);
                x2();
                return;
            }
            r2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.f41021b1 == null) {
            this.f41021b1 = new c();
        }
        if (!this.f41021b1.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IotWhiteListAddActivity", "lambda$initView$2", new Object[]{view}))) {
            x2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(Boolean bool) {
        if (bool == null) {
            ((f) this.J).f52856f.setInProgress(true);
            return;
        }
        ((f) this.J).f52856f.setInProgress(false);
        if (bool.booleanValue()) {
            TPSnackBar.u(getString(c.i.mp_iot_client_approved_to_join_this_network, new Object[]{((f) this.J).f52854d.getText()}), ((f) this.J).getRoot());
            z1().postDelayed(new b2(this), 1500);
            return;
        }
        TPSnackBar.u(getString(c.i.mp_iot_failed_to_add_to_allow_list), ((f) this.J).getRoot());
    }

    private void F2(int i10) {
        View findViewById = findViewById(c.d.toolbar);
        if (findViewById instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) findViewById;
            toolbar.setTitle(i10);
            toolbar.setNavigationContentDescription(c.k.talkback_back);
        }
    }

    private void G2(String str) {
        new x2.b(this).n(str).B(c.k.common_ok, new c2()).O();
    }

    private void r2() {
        if (this.S.q(1)) {
            G2(getString(c.i.mp_iot_allowlist_limit_reached, new Object[]{Integer.valueOf(this.S.o())}));
            return;
        }
        Map<String, IotClientBean> l10 = this.S.l();
        ArrayList arrayList = new ArrayList();
        arrayList.add(v2((Map<String, SimpleClientBean>) null, l10, new SimpleClientBean(((f) this.J).f52854d.getText(), "", "")));
        this.S.j(arrayList);
    }

    /* access modifiers changed from: private */
    public void t2() {
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        TextView textView;
        boolean z10 = false;
        String str = "";
        if (!vd.b.o(((f) this.J).f52854d.getText())) {
            textView = ((f) this.J).f52855e;
        } else if (vd.b.n(((f) this.J).f52854d.getText())) {
            ((f) this.J).f52855e.setText(str);
            tPIndeterminateProgressButton = ((f) this.J).f52856f;
            z10 = true;
            tPIndeterminateProgressButton.setEnabled(z10);
        } else {
            textView = ((f) this.J).f52855e;
            str = getString(c.k.quicksetup_ip_setting_mac_invalid);
        }
        textView.setText(str);
        tPIndeterminateProgressButton = ((f) this.J).f52856f;
        tPIndeterminateProgressButton.setEnabled(z10);
    }

    private void u2() {
        if (getIntent() != null && getIntent().hasExtra(IoTOnboardingActivity.f40990v1)) {
            this.W = (IoTOnboardingDeviceModel) getIntent().getSerializableExtra(IoTOnboardingActivity.f40990v1);
            this.X = getIntent().getBooleanExtra(IoTOnboardingActivity.f40992x1, false);
        }
    }

    private SimpleClientBean v2(Map<String, SimpleClientBean> map, Map<String, IotClientBean> map2, SimpleClientBean simpleClientBean) {
        if (simpleClientBean.getMac() == null) {
            return simpleClientBean;
        }
        if (map != null && !map.isEmpty() && map.containsKey(simpleClientBean.getMac())) {
            SimpleClientBean simpleClientBean2 = new SimpleClientBean();
            simpleClientBean2.setMac(simpleClientBean.getMac());
            SimpleClientBean simpleClientBean3 = map.get(simpleClientBean.getMac());
            if (simpleClientBean3 != null) {
                simpleClientBean2.setName(simpleClientBean3.getName());
                simpleClientBean2.setClientType(simpleClientBean3.getClientType());
            }
            return simpleClientBean2;
        } else if (map2 == null || map2.isEmpty() || !map2.containsKey(simpleClientBean.getMac())) {
            return simpleClientBean;
        } else {
            SimpleClientBean simpleClientBean4 = new SimpleClientBean();
            simpleClientBean4.setMac(simpleClientBean.getMac());
            IotClientBean iotClientBean = map2.get(simpleClientBean.getMac());
            if (iotClientBean != null) {
                simpleClientBean4.setName(iotClientBean.getName());
                simpleClientBean4.setClientType(iotClientBean.getCategory().getName());
            }
            return simpleClientBean4;
        }
    }

    private g<Intent> w2() {
        return registerForActivityResult(new b.n(), new x1(this));
    }

    /* access modifiers changed from: private */
    public void x2() {
        if (!this.X) {
            IoTOnboardingDeviceModel ioTOnboardingDeviceModel = IoTOnboardingDeviceModel.MATTER;
            IoTOnboardingDeviceModel ioTOnboardingDeviceModel2 = this.W;
            if (ioTOnboardingDeviceModel == ioTOnboardingDeviceModel2) {
                setResult(IoTOnboardingActivity.f40991v2);
                finish();
                return;
            } else if (ioTOnboardingDeviceModel2 != null && ioTOnboardingDeviceModel2.isNeedPSECertification() && this.S.p()) {
                IoTPSECertificationJPActivity.x2(this, this.Z, this.W);
                return;
            }
        }
        IoTOnboardingActivity.r2(this, this.Y, this.W);
    }

    private void y2() {
        ((f) this.J).f52856f.setEnabled(false);
        F2(c.i.mp_iot_add_to_allow_list);
        ((f) this.J).f52854d.addTextChangedListener(new a(((f) this.J).f52854d.getEditText()));
        ((f) this.J).f52856f.setOnClickListener(new z1(this));
        ((f) this.J).f52857g.setOnClickListener(new a2(this));
    }

    private boolean z2() {
        List<SimpleClientBean> n10 = this.S.n();
        if (n10 != null && !n10.isEmpty()) {
            String text = ((f) this.J).f52854d.getText();
            for (SimpleClientBean mac : n10) {
                if (text.equals(mac.getMac())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        IotWhiteListAddViewModel iotWhiteListAddViewModel = (IotWhiteListAddViewModel) new w0(this).a(IotWhiteListAddViewModel.class);
        this.S = iotWhiteListAddViewModel;
        iotWhiteListAddViewModel.k().j(this, new y1(this));
        u2();
        y2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: s2 */
    public f t1(@Nullable Bundle bundle) {
        return f.c(getLayoutInflater());
    }
}
