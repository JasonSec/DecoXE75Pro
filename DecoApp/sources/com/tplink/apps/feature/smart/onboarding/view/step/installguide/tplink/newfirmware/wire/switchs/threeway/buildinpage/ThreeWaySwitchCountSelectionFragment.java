package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.design.view.flow.template.g;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.basic.switchs.NumberOfSmartSwitchDataModel;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.PagerStaticPageFragment;
import l9.h;
import l9.i;
import sb.d;

public class ThreeWaySwitchCountSelectionFragment extends PagerStaticPageFragment implements g {

    /* renamed from: u  reason: collision with root package name */
    public static final String f41378u = "ThreeWaySwitchCountSelectionFragment";

    /* renamed from: v  reason: collision with root package name */
    private static final int f41379v = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_how_many_switches;

    /* renamed from: p  reason: collision with root package name */
    private e f41380p;

    /* renamed from: q  reason: collision with root package name */
    private final View.OnClickListener f41381q = new l9.g(this);

    /* renamed from: r  reason: collision with root package name */
    private final View.OnClickListener f41382r = new h(this);

    /* renamed from: s  reason: collision with root package name */
    private final View.OnClickListener f41383s = new i(this);

    /* renamed from: t  reason: collision with root package name */
    private sb.c f41384t;

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(View view) {
        if (this.f41384t == null) {
            this.f41384t = new sb.c();
        }
        if (!this.f41384t.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/buildinpage/ThreeWaySwitchCountSelectionFragment", "lambda$new$0", new Object[]{view}))) {
            NumberOfSmartSwitchDataModel.a().d(NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.ONE);
            com.tplink.apps.design.view.flow.template.h hVar = this.f29659l;
            if (hVar != null) {
                hVar.f();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(View view) {
        if (this.f41384t == null) {
            this.f41384t = new sb.c();
        }
        if (!this.f41384t.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/buildinpage/ThreeWaySwitchCountSelectionFragment", "lambda$new$1", new Object[]{view})) && this.f29659l != null) {
            NumberOfSmartSwitchDataModel.a().d(NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.TWO);
            this.f29659l.f();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(View view) {
        if (this.f41384t == null) {
            this.f41384t = new sb.c();
        }
        if (!this.f41384t.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/buildinpage/ThreeWaySwitchCountSelectionFragment", "lambda$new$2", new Object[]{view}))) {
            com.tplink.apps.design.view.flow.template.h hVar = this.f29659l;
            if (hVar != null) {
                hVar.i();
                return;
            }
            e eVar = this.f41380p;
            if (eVar != null) {
                eVar.s();
            }
        }
    }

    public void F(e eVar) {
        this.f41380p = eVar;
    }

    public boolean m() {
        com.tplink.apps.design.view.flow.template.h hVar = this.f29659l;
        if (hVar != null) {
            hVar.i();
        } else {
            e eVar = this.f41380p;
            if (eVar != null) {
                eVar.s();
                return true;
            }
        }
        return super.m();
    }

    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f29658k = new DefaultPagerPageViewModel.b().j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_switch_three_way_how_many_switches_title).T(c.i.mp_iot_quicksetup_switch_three_way_how_many_switches_detail).d0(c.i.mp_iot_quicksetup_switch_three_way_how_many_switches_button_one).i0(c.i.mp_iot_quicksetup_switch_three_way_how_many_switches_button_two).b0(this.f41381q).h0(this.f41382r).Y(this.f41383s).J(f41379v).K(c.b.iot_onboarding_bg_image_mask_color).I()).i(new a.b().f().c()).e();
        return layoutInflater.inflate(c.f.mp_iot_fragment_iot_onboarding_svg_template, viewGroup, false);
    }
}
