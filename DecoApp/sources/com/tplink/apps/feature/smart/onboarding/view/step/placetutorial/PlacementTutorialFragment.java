package com.tplink.apps.feature.smart.onboarding.view.step.placetutorial;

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
import y8.r0;

public class PlacementTutorialFragment extends AbstractPagerContainerFragment<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> {

    /* renamed from: q  reason: collision with root package name */
    private r0 f41454q;

    /* renamed from: r  reason: collision with root package name */
    private c f41455r;

    /* access modifiers changed from: private */
    public /* synthetic */ void u1(View view) {
        e eVar;
        if (this.f41455r == null) {
            this.f41455r = new c();
        }
        if (!this.f41455r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/placetutorial/PlacementTutorialFragment", "lambda$onViewCreated$0", new Object[]{view})) && (eVar = this.f29644k) != null) {
            eVar.e();
        }
    }

    public static PlacementTutorialFragment y1(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("deviceModel", ioTOnboardingDeviceModel);
        PlacementTutorialFragment placementTutorialFragment = new PlacementTutorialFragment();
        placementTutorialFragment.setArguments(bundle);
        return placementTutorialFragment;
    }

    public boolean m() {
        i();
        return true;
    }

    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        r0 d10 = r0.d(layoutInflater, viewGroup, false);
        this.f41454q = d10;
        return d10.getRoot();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f41454q.f53195c.setOnClickListener(new b(this));
        this.f29645l.setUserInputEnabled(true);
        q();
        r0 r0Var = this.f41454q;
        r0Var.f53196d.setViewPager(r0Var.f53197e);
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
