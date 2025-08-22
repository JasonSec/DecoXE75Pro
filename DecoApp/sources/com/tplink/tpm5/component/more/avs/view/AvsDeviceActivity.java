package com.tplink.tpm5.component.more.avs.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductBluetoothBean;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductSoundBean;
import com.tplink.tpm5.component.more.avs.viewmodel.h;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import eg.a;
import gk.b0;
import java.util.Locale;
import sb.c;
import sb.d;

public class AvsDeviceActivity extends BaseActivity {

    /* renamed from: i1  reason: collision with root package name */
    public static final String f61239i1 = "device_id";

    /* renamed from: v1  reason: collision with root package name */
    public static final String f61240v1 = "select_lang";

    /* renamed from: x1  reason: collision with root package name */
    public static final String f61241x1 = "is_apply_to_all";
    private String Q;
    private String S;
    private String W;
    private boolean X = false;
    private b0 Y;
    private h Z;

    /* renamed from: b1  reason: collision with root package name */
    private c f61242b1;

    /* access modifiers changed from: private */
    public void A2(Boolean bool) {
        if (bool == null || bool.booleanValue()) {
            this.Y.f80618e.setVisibility(0);
            this.Y.f80622i.setVisibility(8);
            return;
        }
        this.Y.f80618e.setVisibility(8);
        this.Y.f80622i.setVisibility(0);
        this.Y.f80619f.getActionRadio().setVisibility(8);
    }

    private void B2() {
        g registerForActivityResult = registerForActivityResult(new b.n(), new g(this));
        this.Y.f80619f.setOnClickListener(new k(this));
        this.Y.f80617d.setOnClickListener(new l(this));
        this.Y.f80630q.setOnClickListener(new m(this, registerForActivityResult));
        this.Y.f80623j.getActionSwitch().setOnUserCheckedChangeListener(new n(this));
        this.Y.f80632s.getActionSwitch().setOnUserCheckedChangeListener(new o(this));
        this.Y.f80635v.getActionSwitch().setOnUserCheckedChangeListener(new p(this));
        this.Y.f80631r.setOnScrollChangeListener(new q(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            String stringExtra = activityResult.b().getStringExtra(f61240v1);
            this.S = stringExtra;
            String[] split = stringExtra.split("_");
            if (split.length >= 2) {
                this.Y.f80630q.setContentText(new Locale(split[0], split[1]).getDisplayName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f61242b1 == null) {
            this.f61242b1 = new c();
        }
        if (!this.f61242b1.b(d.b("com/tplink/tpm5/component/more/avs/view/AvsDeviceActivity", "lambda$initView$1", new Object[]{view}))) {
            this.X = true;
            this.Z.f1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.f61242b1 == null) {
            this.f61242b1 = new c();
        }
        if (!this.f61242b1.b(d.b("com/tplink/tpm5/component/more/avs/view/AvsDeviceActivity", "lambda$initView$2", new Object[]{view}))) {
            this.X = false;
            M2(this.Q);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(g gVar, View view) {
        if (this.f61242b1 == null) {
            this.f61242b1 = new c();
        }
        if (!this.f61242b1.b(d.b("com/tplink/tpm5/component/more/avs/view/AvsDeviceActivity", "lambda$initView$3", new Object[]{view}))) {
            Intent intent = new Intent(this, AvsLangActivity.class);
            intent.putExtra(f61240v1, this.S);
            intent.putExtra("device_id", this.Q);
            gVar.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (compoundButton.isPressed()) {
            this.Z.c1(new ProductBluetoothBean(this.Q, this.Y.f80623j.getActionSwitch().isChecked()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (compoundButton.isPressed()) {
            this.Z.d1(new ProductSoundBean(this.Q, this.Y.f80632s.getActionSwitch().isChecked(), this.Y.f80635v.getActionSwitch().isChecked()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (compoundButton.isPressed()) {
            this.Z.d1(new ProductSoundBean(this.Q, this.Y.f80632s.getActionSwitch().isChecked(), this.Y.f80635v.getActionSwitch().isChecked()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
        Rect rect = new Rect();
        nestedScrollView.getHitRect(rect);
        m2(this.Y.f80615b.getLocalVisibleRect(rect) ? null : this.W);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(String str, DialogInterface dialogInterface, int i10) {
        this.Z.Z(str);
    }

    private void L2() {
        this.Z.T0(this.Q);
        this.Z.R0(this.Q);
    }

    private void M2(String str) {
        new x2.b(this).K(getString(R.string.avs_disable_dialog_title, new Object[]{this.W})).m(R.string.avs_disable_dialog_tip).d(false).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.advanced_notify_disable, new j(this, str)).O();
    }

    private void N2() {
        h hVar = (h) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(h.class);
        this.Z = hVar;
        hVar.U0().j(this, new r(this));
        this.Z.A().j(this, new s(this));
        this.Z.Q0().j(this, new h(this));
        this.Z.S0().j(this, new i(this));
    }

    /* access modifiers changed from: private */
    public void O2(a aVar) {
        Q2(aVar.a());
        R2(aVar.c());
    }

    /* access modifiers changed from: private */
    public void P2(ProductBluetoothBean productBluetoothBean) {
        if (productBluetoothBean != null) {
            this.Y.f80623j.setContentText(productBluetoothBean.getName());
            this.Y.f80623j.getActionSwitch().setChecked(productBluetoothBean.isBluetooth());
            return;
        }
        this.Y.f80623j.getActionSwitch().setChecked(false);
    }

    private void Q2(GenericDevice genericDevice) {
        TextView textView;
        int i10 = 0;
        if (genericDevice != null) {
            this.Y.f80616c.setCompoundDrawablesRelativeWithIntrinsicBounds(0, OnboardingDeviceModel.fromCloudModelOrDefault(genericDevice.getDeviceModel()).getDeviceLargeImageResource(), 0, 0);
            this.Y.f80616c.setText(genericDevice.getDeviceNickname());
            this.Y.f80615b.setText(genericDevice.getDeviceMac());
            this.W = genericDevice.getDeviceNickname();
        }
        if (genericDevice == null || !genericDevice.isMasterDevice()) {
            textView = this.Y.f80627n;
            i10 = 8;
        } else {
            textView = this.Y.f80627n;
        }
        textView.setVisibility(i10);
    }

    private void R2(ProductInfoBean productInfoBean) {
        if (ProductInfoBean.AvsStatus.LOGGED.equals(productInfoBean.getStatus())) {
            A2(Boolean.TRUE);
            this.X = false;
            String[] split = productInfoBean.getLang().split("_");
            if (split.length >= 2) {
                this.Y.f80630q.setContentText(new Locale(split[0], split[1]).getDisplayName());
            }
            this.S = productInfoBean.getLang();
            return;
        }
        A2(Boolean.FALSE);
        if (this.Z.I(this.Q)) {
            if (this.Y.f80619f.getActionRadio().getVisibility() == 8) {
                this.Y.f80619f.getActionRadio().setVisibility(0);
                this.Y.f80619f.getActionRadio().setStateLoading(true);
                this.Y.f80619f.getTitle().setText(R.string.avs_enabling_note);
            }
        } else if (!this.X) {
            this.Y.f80619f.getTitle().setText(R.string.avs_enable_action);
            this.Y.f80619f.getActionRadio().setVisibility(8);
        }
    }

    private void S2() {
        if (this.Y.f80619f.getVisibility() != 0) {
            return;
        }
        if (!this.Z.I(this.Q)) {
            this.Y.f80619f.getActionRadio().setVisibility(8);
        } else if (this.Y.f80619f.getActionRadio().getVisibility() == 8) {
            this.Y.f80619f.getActionRadio().setVisibility(0);
            this.Y.f80619f.getActionRadio().setStateLoading(true);
            this.Y.f80619f.getTitle().setText(R.string.avs_enabling_note);
        }
    }

    /* access modifiers changed from: private */
    public void T2(ProductSoundBean productSoundBean) {
        if (productSoundBean != null) {
            this.Y.f80632s.getActionSwitch().setChecked(productSoundBean.isDing());
            this.Y.f80635v.getActionSwitch().setChecked(productSoundBean.isDong());
            return;
        }
        this.Y.f80632s.getActionSwitch().setChecked(false);
        this.Y.f80635v.getActionSwitch().setChecked(false);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        N2();
        this.Z.e1(this.Q);
        L2();
        S2();
    }

    public void finish() {
        setResult(-1);
        super.finish();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        if (getIntent().getStringExtra("device_id") != null) {
            this.Q = getIntent().getStringExtra("device_id");
        }
        b0 c10 = b0.c(getLayoutInflater());
        this.Y = c10;
        setContentView((View) c10.getRoot());
        B2();
    }
}
