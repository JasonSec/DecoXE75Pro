package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.outdoor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.AbstractPagerContainerFragment;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;
import y8.k0;

public class OutdoorGuideFragment extends AbstractPagerContainerFragment<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> {

    /* renamed from: q  reason: collision with root package name */
    private k0 f41336q;

    /* renamed from: r  reason: collision with root package name */
    private c f41337r;

    /* access modifiers changed from: private */
    public /* synthetic */ void u1(View view) {
        e eVar;
        if (this.f41337r == null) {
            this.f41337r = new c();
        }
        if (!this.f41337r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/outdoor/OutdoorGuideFragment", "lambda$onViewCreated$0", new Object[]{view})) && (eVar = this.f29644k) != null) {
            eVar.e();
        }
    }

    public static OutdoorGuideFragment y1(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("deviceModel", ioTOnboardingDeviceModel);
        OutdoorGuideFragment outdoorGuideFragment = new OutdoorGuideFragment();
        outdoorGuideFragment.setArguments(bundle);
        return outdoorGuideFragment;
    }

    public boolean m() {
        i();
        return true;
    }

    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        k0 d10 = k0.d(layoutInflater, viewGroup, false);
        this.f41336q = d10;
        return d10.getRoot();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f41336q.f53003c.setOnClickListener(new b(this));
        this.f29645l.setUserInputEnabled(true);
        q();
        k0 k0Var = this.f41336q;
        k0Var.f53004d.setViewPager(k0Var.f53005e);
    }

    public com.tplink.apps.design.view.flow.template.d<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> r() {
        if (getArguments() == null) {
            return null;
        }
        return new a((IoTOnboardingDeviceModel) getArguments().getSerializable("deviceModel"));
    }

    /* access modifiers changed from: protected */
    public boolean t1() {
        return false;
    }
}
