package com.tplink.apps.feature.smart.onboarding.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.data.iot.client.model.EnumIotInetStatus;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.adapter.h0;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.viewmodel.SetupHueDeviceViewModel;
import com.tplink.design.dialog.b;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import sb.c;
import sb.d;
import y8.a;

@AndroidEntryPoint
public class IoTHueBridgeListActivity extends a<a> {
    private SetupHueDeviceViewModel S;
    private h0 W;
    private final List<HueBridgeBean> X = new ArrayList();
    private final g<Intent> Y = w2();
    private final g<Intent> Z = v2();

    /* renamed from: b1  reason: collision with root package name */
    private final g<Intent> f40979b1 = u2();

    /* renamed from: i1  reason: collision with root package name */
    private c f40980i1;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        int i10 = IoTOnboardingActivity.f40987b2;
        if (c10 == i10) {
            setResult(i10);
        } else if (c10 != IoTOnboardingActivity.V1) {
            return;
        }
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            J2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        int i10 = IoTOnboardingActivity.f40987b2;
        if (c10 == i10) {
            setResult(i10);
        } else if (c10 == IoTOnboardingActivity.V1) {
            t2();
            this.W.notifyDataSetChanged();
            if (!this.X.isEmpty()) {
                return;
            }
        } else {
            return;
        }
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f40980i1 == null) {
            this.f40980i1 = new c();
        }
        if (!this.f40980i1.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTHueBridgeListActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.X.size() >= this.S.n()) {
                I2();
            } else {
                IoTOnboardingActivity.r2(this, this.Y, IoTOnboardingDeviceModel.PHILIPS_BRIDGE);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        HueBridgeBean hueBridgeBean;
        if (this.f40980i1 == null) {
            this.f40980i1 = new c();
        }
        if (this.f40980i1.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTHueBridgeListActivity", "lambda$initView$1", new Object[]{view})) || (hueBridgeBean = (HueBridgeBean) view.getTag()) == null) {
            return;
        }
        if (hueBridgeBean.getInet_status() == EnumIotInetStatus.ONLINE) {
            IoTOnboardingActivity.s2(this, this.Y, IoTOnboardingDeviceModel.PHILIPS_LIGHT, hueBridgeBean.getIot_client_id());
        } else {
            x2(hueBridgeBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean F2(View view) {
        HueBridgeBean hueBridgeBean = (HueBridgeBean) view.getTag();
        if (hueBridgeBean == null) {
            return true;
        }
        H2(view, hueBridgeBean);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(HueBridgeBean hueBridgeBean, AdapterView adapterView, View view, int i10, long j10) {
        b.l(this);
        this.S.t(hueBridgeBean);
    }

    private void H2(View view, HueBridgeBean hueBridgeBean) {
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, Collections.singletonList(new TPSimplePopupMenuItem(c.k.common_delete, 0)))).o(new r(this, hueBridgeBean)).l(d0.f9815c).f().a();
    }

    private void I2() {
        new x2.b(this).B(c.k.common_remove, (DialogInterface.OnClickListener) null).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).n(getString(c.i.mp_iot_iot_philips_hue_bridge_max_error, new Object[]{Integer.valueOf(this.S.n())})).O();
    }

    private void J2() {
        List<HueBridgeBean> l10 = this.S.l();
        this.X.clear();
        this.X.addAll(l10);
        this.W.notifyDataSetChanged();
        if (this.X.isEmpty()) {
            IoTOnboardingActivity.r2(this, this.f40979b1, IoTOnboardingDeviceModel.PHILIPS_BRIDGE);
        }
    }

    private void t2() {
        List<HueBridgeBean> l10 = this.S.l();
        this.X.clear();
        this.X.addAll(l10);
        if (this.X.isEmpty()) {
            IoTOnboardingActivity.r2(this, this.f40979b1, IoTOnboardingDeviceModel.PHILIPS_BRIDGE);
        }
    }

    private g<Intent> u2() {
        return registerForActivityResult(new b.n(), new p(this));
    }

    private g<Intent> v2() {
        return registerForActivityResult(new b.n(), new t(this));
    }

    private g<Intent> w2() {
        return registerForActivityResult(new b.n(), new s(this));
    }

    private void x2(HueBridgeBean hueBridgeBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("hue_iot_bridge_bean", hueBridgeBean);
        Intent intent = new Intent(this, IoTHueBridgeOfflineActivity.class);
        intent.putExtras(bundle);
        this.Z.b(intent);
    }

    /* access modifiers changed from: private */
    public void y2(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (Boolean.TRUE.equals(bool)) {
            J2();
        } else {
            TPSnackBar.u(getString(c.k.common_failed), ((a) this.J).getRoot());
        }
    }

    private void z2() {
        com.tplink.design.util.accessibility.g.g(((a) this.J).f52697d).m(true);
        ((a) this.J).f52695b.setOnClickListener(new m(this));
        h0 h0Var = new h0(this.X);
        this.W = h0Var;
        h0Var.setHasStableIds(true);
        ((a) this.J).f52699f.setAdapter(this.W);
        this.W.g(new n(this));
        this.W.h(new o(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (SetupHueDeviceViewModel) new w0(this).a(SetupHueDeviceViewModel.class);
        t2();
        z2();
        this.S.o().j(this, new q(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: s2 */
    public a t1(@Nullable Bundle bundle) {
        return a.c(getLayoutInflater());
    }
}
