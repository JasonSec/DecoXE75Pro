package com.tplink.apps.feature.smart.onboarding.view.step.tss.guide;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTOnboardingFlowBaseViewModel;
import com.tplink.design.util.accessibility.g;
import sb.c;
import sb.d;
import y8.e0;

public class IoTDeviceTssTapoGuideFragment extends IoTBaseFragment<e0, IoTOnboardingFlowBaseViewModel> {

    /* renamed from: o  reason: collision with root package name */
    private static final String f41665o = "https://download-app.tp-link.com/tapo";

    /* renamed from: n  reason: collision with root package name */
    private c f41666n;

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(View view) {
        if (this.f41666n == null) {
            this.f41666n = new c();
        }
        if (!this.f41666n.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/tss/guide/IoTDeviceTssTapoGuideFragment", "lambda$initView$0", new Object[]{view}))) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(f41665o));
            intent.setFlags(268435456);
            startActivity(intent);
            if (getActivity() != null) {
                getActivity().finish();
            }
        }
    }

    /* access modifiers changed from: protected */
    public Class<IoTOnboardingFlowBaseViewModel> p1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    public void r1() {
        g.g(((e0) this.f28066b).f52836c).m(true);
        j1(((e0) this.f28066b).f52837d.f22378b);
        ((e0) this.f28066b).f52837d.f22378b.setNavigationIcon(c.f.mp_svg_nav_cross);
        ((e0) this.f28066b).f52837d.f22378b.setNavigationContentDescription(c.i.mp_iot_talkback_close);
        ((e0) this.f28066b).f52835b.setText(getString(c.i.mp_iot_tss_v2_download_app, getString(c.i.mp_iot_tss_v2_tapo_app_name)));
        ((e0) this.f28066b).f52835b.setOnClickListener(new a(this));
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: x1 */
    public e0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return e0.d(layoutInflater, viewGroup, false);
    }
}
