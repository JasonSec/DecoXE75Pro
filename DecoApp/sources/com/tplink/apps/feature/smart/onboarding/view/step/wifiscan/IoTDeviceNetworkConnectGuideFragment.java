package com.tplink.apps.feature.smart.onboarding.view.step.wifiscan;

import android.app.Application;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.spannable.TPSpannableStringBuilder;
import com.tplink.apps.extensions.spannable.b;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceWifiScanViewModel;
import com.tplink.design.util.accessibility.g;
import io.reactivex.android.schedulers.a;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import sb.c;
import sb.d;
import y8.v;

public class IoTDeviceNetworkConnectGuideFragment extends IoTBaseFragment<v, IoTDeviceWifiScanViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private Animation f41682n;

    /* renamed from: o  reason: collision with root package name */
    private b f41683o;

    /* renamed from: p  reason: collision with root package name */
    private v f41684p;

    /* renamed from: q  reason: collision with root package name */
    private c f41685q;

    private void A1() {
        int n10 = ((IoTDeviceWifiScanViewModel) this.f41092j).n((Application) requireContext().getApplicationContext());
        if (n10 != 0) {
            if (n10 == 1) {
                H1();
                B1();
            } else if (n10 == 2) {
                H1();
            }
        } else if (this.f41095m != null) {
            J1(((IoTDeviceWifiScanViewModel) this.f41092j).p());
            this.f41095m.V(this.f41094l);
            this.f41095m.l();
        }
    }

    private void B1() {
        b bVar = this.f41683o;
        if (bVar != null) {
            bVar.dispose();
        }
        this.f41683o = z.timer(2, TimeUnit.SECONDS).observeOn(a.c()).subscribe(new a(this));
    }

    private TPSpannableStringBuilder C1() {
        if (((IoTDeviceWifiScanViewModel) this.f41092j).g() == null) {
            return null;
        }
        return com.tplink.apps.extensions.spannable.a.H().d(getContext(), new b.a().f(Integer.valueOf(c.b.dark_gray)).g(1).a(), getString(c.i.mp_iot_quicksetup_connect_device_network_content_common, ((IoTDeviceWifiScanViewModel) this.f41092j).g().getIotDeviceSSID()), ((IoTDeviceWifiScanViewModel) this.f41092j).g().getIotDeviceSSID());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(Long l10) throws Exception {
        I1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(View view) {
        if (this.f41685q == null) {
            this.f41685q = new sb.c();
        }
        if (!this.f41685q.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/wifiscan/IoTDeviceNetworkConnectGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            A1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(Boolean bool) {
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            ((IoTDeviceWifiScanViewModel) this.f41092j).B((String) null);
            this.f41095m.l();
            return;
        }
        I1();
    }

    public static IoTDeviceNetworkConnectGuideFragment G1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
        IoTDeviceNetworkConnectGuideFragment ioTDeviceNetworkConnectGuideFragment = new IoTDeviceNetworkConnectGuideFragment();
        ioTDeviceNetworkConnectGuideFragment.setArguments(bundle);
        return ioTDeviceNetworkConnectGuideFragment;
    }

    private void H1() {
        this.f41684p.f53279f.setVisibility(0);
        this.f41684p.f53279f.startAnimation(this.f41682n);
        this.f41684p.f53280g.setVisibility(8);
    }

    private void I1() {
        this.f41684p.f53279f.clearAnimation();
        this.f41684p.f53279f.setVisibility(8);
        this.f41684p.f53280g.setVisibility(0);
    }

    public void J1(String str) {
        com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar = this.f41094l;
        if (cVar != null) {
            cVar.b().setIotDeviceSSid(str);
        }
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceWifiScanViewModel> p1() {
        return IoTDeviceWifiScanViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    public void r1() {
        g.g(((v) this.f28066b).f53281h).m(true);
        this.f41684p.f53280g.setOnClickListener(new c(this));
        this.f41684p.f53278e.setText(C1());
        this.f41684p.f53276c.setImageResource(((IoTDeviceWifiScanViewModel) this.f41092j).g().getSoftApSSIDConnectImage());
        this.f41682n = AnimationUtils.loadAnimation(getContext(), c.a.mp_anim_rotate_loading);
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceWifiScanViewModel) this.f41092j).s().j(getViewLifecycleOwner(), new b(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: z1 */
    public v q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        v d10 = v.d(layoutInflater, viewGroup, false);
        this.f41684p = d10;
        j1(d10.f53282i.f22378b);
        return this.f41684p;
    }
}
