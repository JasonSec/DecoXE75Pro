package com.tplink.apps.feature.smart.onboarding.view.step.placementguide;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.design.view.flow.a;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import y8.h;

public class SmartPlacementGuideActivity extends BaseMvvmActivity<h> implements e<IoTOnboardingCriteria, OnboardingStep> {
    private static final String P = "SmartPlacementGuideActivity";
    protected c<IoTOnboardingCriteria, OnboardingStep> M;

    private void h2() {
        Intent intent = getIntent();
        IotClientBean iotClientBean = intent != null ? (IotClientBean) intent.getSerializableExtra("iot_device") : null;
        if (iotClientBean != null) {
            this.M = new c<>(new IoTOnboardingCriteria(IoTOnboardingDeviceModel.fromDeviceModel(iotClientBean.getType_name())), null);
        }
    }

    public static void i2(Activity activity, IotClientBean iotClientBean) {
        Intent intent = new Intent(activity, SmartPlacementGuideActivity.class);
        intent.putExtra("iot_device", iotClientBean);
        activity.startActivity(intent);
    }

    public void V(c<IoTOnboardingCriteria, OnboardingStep> cVar) {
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
        h2();
        g(PlacementGuideFragment.y1(this.M, false), PlacementGuideFragment.class.getSimpleName());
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

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: g2 */
    public h t1(@Nullable Bundle bundle) {
        return h.c(getLayoutInflater());
    }

    public void l() {
        finish();
    }

    public void m0(a<IoTOnboardingCriteria, OnboardingStep> aVar) {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    public void s() {
        finish();
    }

    public void t() {
        finish();
    }
}
