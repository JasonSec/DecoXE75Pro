package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.AbstractPagerContainerFragment;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.design.view.flow.template.g;
import com.tplink.apps.design.view.flow.template.navigation.data.PageNavigationData;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.d;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.a;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.b;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import org.jetbrains.annotations.NotNull;

public class ThreeWaySwitchWireInGuideFragment extends AbstractPagerContainerFragment<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> implements d, b, g {

    /* renamed from: q  reason: collision with root package name */
    private d.a f41349q;

    /* renamed from: r  reason: collision with root package name */
    private a f41350r;

    private boolean x1() {
        a aVar = this.f41350r;
        return aVar != null && (aVar.a() || this.f41350r.b());
    }

    public void F(e eVar) {
        this.f29644k = eVar;
    }

    public void M(d.a aVar) {
        this.f41349q = aVar;
    }

    public void f() {
        if (this.f29645l.getCurrentItem() != 15 || x1()) {
            super.f();
        } else {
            A(new PageNavigationData(21, true));
        }
    }

    public a getData() {
        return this.f41350r;
    }

    public void j(View view) {
        d.a aVar = this.f41349q;
        if (aVar == null || this.f29644k == null) {
            super.j(view);
        } else {
            aVar.R();
        }
    }

    public void l0(a aVar) {
        this.f41350r = aVar;
    }

    public boolean m() {
        i();
        return true;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    public com.tplink.apps.design.view.flow.template.d<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> r() {
        return new k9.a();
    }

    /* access modifiers changed from: protected */
    public boolean t1() {
        return false;
    }
}
