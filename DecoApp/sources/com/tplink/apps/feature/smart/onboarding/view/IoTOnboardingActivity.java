package com.tplink.apps.feature.smart.onboarding.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.FlowControlState;
import com.tplink.apps.design.view.flow.b;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.content.a;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.bean.analysis.IotOnBoardingAnalysisBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.basic.switchs.NumberOfSmartSwitchDataModel;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
import java.util.List;
import y8.g;

@AndroidEntryPoint
public class IoTOnboardingActivity extends c<g> implements e<IoTOnboardingCriteria, OnboardingStep> {
    public static final int V1 = a.a();

    /* renamed from: b2  reason: collision with root package name */
    public static final int f40987b2 = a.a();

    /* renamed from: i1  reason: collision with root package name */
    private static final String f40988i1 = "IoTOnboardingActivity";

    /* renamed from: i2  reason: collision with root package name */
    public static final int f40989i2 = a.a();

    /* renamed from: v1  reason: collision with root package name */
    public static final String f40990v1 = "iot_onboarding_deivce_model";

    /* renamed from: v2  reason: collision with root package name */
    public static final int f40991v2 = a.a();

    /* renamed from: x1  reason: collision with root package name */
    public static final String f40992x1 = "iot_onboarding_is_other";

    /* renamed from: y1  reason: collision with root package name */
    private static final String f40993y1 = "iot_onboarding_tss_deivce";
    protected String S = null;
    protected IoTOnboardingDeviceModel W;
    protected List<DeviceIotTssBean> X = null;
    protected b<IoTOnboardingCriteria, OnboardingStep> Y;
    protected c<IoTOnboardingCriteria, OnboardingStep> Z;

    /* renamed from: b1  reason: collision with root package name */
    private long f40994b1 = System.currentTimeMillis();

    private void m2() {
        n2();
        this.Y = com.tplink.apps.feature.smart.onboarding.view.flow.e.a(this.W, this.X != null).b();
        c<IoTOnboardingCriteria, OnboardingStep> cVar = new c<>(new IoTOnboardingCriteria(this.W), this.Y.a());
        this.Z = cVar;
        cVar.b().setHueBridgeId(this.S);
        this.Z.b().setTssIotDeviceList(this.X);
    }

    private void n2() {
        if (getIntent() != null) {
            if (getIntent().hasExtra(f40990v1)) {
                this.W = (IoTOnboardingDeviceModel) getIntent().getSerializableExtra(f40990v1);
            }
            if (getIntent().hasExtra("hue_iot_bridge_id")) {
                this.S = getIntent().getStringExtra("hue_iot_bridge_id");
            }
            if (getIntent().hasExtra(f40993y1)) {
                this.X = (List) getIntent().getSerializableExtra(f40993y1);
            }
        }
    }

    private void o2() {
        m2();
        this.Z = this.Y.e(this, this.Z, (FlowControlState) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(DialogInterface dialogInterface, int i10) {
        com.tplink.apps.feature.smart.onboarding.util.b.a(this);
        setResult(f40987b2);
        finish();
    }

    public static void r2(Activity activity, androidx.activity.result.g<Intent> gVar, IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        Intent intent = new Intent(activity, IoTOnboardingActivity.class);
        intent.putExtra(f40990v1, ioTOnboardingDeviceModel);
        gVar.b(intent);
    }

    public static void s2(Activity activity, androidx.activity.result.g<Intent> gVar, IoTOnboardingDeviceModel ioTOnboardingDeviceModel, String str) {
        Intent intent = new Intent(activity, IoTOnboardingActivity.class);
        intent.putExtra(f40990v1, ioTOnboardingDeviceModel);
        intent.putExtra("hue_iot_bridge_id", str);
        gVar.b(intent);
    }

    public static void t2(Activity activity, androidx.activity.result.g<Intent> gVar, List<DeviceIotTssBean> list) {
        Intent intent = new Intent(activity, IoTOnboardingActivity.class);
        intent.putExtra(f40990v1, z8.a.c(list.get(0)));
        intent.putExtra(f40993y1, (Serializable) list);
        gVar.b(intent);
    }

    private void u2() {
        W1("CategorySmart", "ActionIoTOnboardingFlow", new IotOnBoardingAnalysisBean(System.currentTimeMillis() - this.f40994b1, this.W, this.X != null).toString());
    }

    public void V(c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        this.Z = new c.b(cVar).e(cVar.b()).d(cVar.a()).c();
    }

    public void d() {
    }

    public void e() {
        if (B0().B0() > 0) {
            B0().r1();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        o2();
    }

    public void g(Fragment fragment, String str) {
        f0 u10 = B0().u();
        FragmentManager B0 = B0();
        int i10 = c.d.fragment_content_view;
        Fragment r02 = B0.r0(i10);
        if (r02 != null && r02.isAdded() && r02.isVisible()) {
            u10.y(r02);
        }
        (fragment.isAdded() ? u10.T(fragment) : u10.g(i10, fragment, str).o(str)).r();
    }

    public void l() {
        com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> d10 = this.Y.d(this, this.Z, (FlowControlState) null);
        this.Z = d10;
        if (d10.a() == null) {
            td.a.e(f40988i1, "No more onboarding steps. Exit.");
            u2();
            if (this.Z.b().getTssIotDeviceList() == null) {
                setResult(f40987b2);
                NumberOfSmartSwitchDataModel.a().c();
            } else {
                setResult(f40989i2);
            }
            finish();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: l2 */
    public g t1(@Nullable Bundle bundle) {
        return g.c(getLayoutInflater());
    }

    public void m0(com.tplink.apps.design.view.flow.a<IoTOnboardingCriteria, OnboardingStep> aVar) {
        this.Y = aVar;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    /* access modifiers changed from: protected */
    public void q2() {
        new x2.b(this).m(c.i.mp_iot_quicksetup_exit_setup_tips).B(c.i.mp_iot_quicksetup_device_inherit_exit_setup, new d0(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    public void s() {
        q2();
    }

    public void t() {
        com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> c10 = this.Y.c(this, this.Z, (FlowControlState) null);
        this.Z = c10;
        if (c10.a() == null) {
            setResult(V1);
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        setContentView(c.f.mp_iot_activity_onboarding_base);
    }
}
