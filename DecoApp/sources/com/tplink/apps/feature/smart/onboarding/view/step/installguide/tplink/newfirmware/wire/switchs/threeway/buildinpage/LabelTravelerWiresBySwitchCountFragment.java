package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.design.view.flow.template.g;
import com.tplink.apps.design.view.flow.template.h;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CommonWebViewFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.basic.switchs.NumberOfSmartSwitchDataModel;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.PagerStaticPageFragment;
import l9.d;

public class LabelTravelerWiresBySwitchCountFragment extends PagerStaticPageFragment implements g {

    /* renamed from: t  reason: collision with root package name */
    private static final int f41369t = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_label_traveler_wire;

    /* renamed from: u  reason: collision with root package name */
    private static final String f41370u = "##travelerwire";

    /* renamed from: p  reason: collision with root package name */
    private e f41371p;

    /* renamed from: q  reason: collision with root package name */
    private final View.OnClickListener f41372q = new d(this);

    /* renamed from: r  reason: collision with root package name */
    private final View.OnClickListener f41373r = new l9.e(this);

    /* renamed from: s  reason: collision with root package name */
    private sb.c f41374s;

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(View view) {
        h hVar;
        if (this.f41374s == null) {
            this.f41374s = new sb.c();
        }
        if (!this.f41374s.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/buildinpage/LabelTravelerWiresBySwitchCountFragment", "lambda$new$0", new Object[]{view})) && (hVar = this.f29659l) != null) {
            hVar.f();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(View view) {
        if (this.f41374s == null) {
            this.f41374s = new sb.c();
        }
        if (!this.f41374s.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/buildinpage/LabelTravelerWiresBySwitchCountFragment", "lambda$new$1", new Object[]{view})) && this.f41371p != null) {
            Bundle bundle = new Bundle();
            bundle.putString(CommonWebViewFragment.f41302l, "https://www.tp-link.com/en/support/faq/2009/?app=deco##travelerwire");
            CommonWebViewFragment r12 = CommonWebViewFragment.r1(bundle);
            r12.F(this.f41371p);
            this.f41371p.g(r12, CommonWebViewFragment.class.getName());
        }
    }

    private int z1() {
        return NumberOfSmartSwitchDataModel.a().b() == NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.TWO ? c.i.mp_iot_quicksetup_smart_switch_tws_label_traveler_wire_desc : c.i.mp_iot_quicksetup_smart_switch_tws_label_traveler_wire_desc_single;
    }

    public void F(e eVar) {
        this.f41371p = eVar;
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f29658k = new DefaultPagerPageViewModel.b().j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_tws_label_traveler_wire_title).T(z1()).d0(c.k.common_next).V(c.i.mp_iot_quicksetup_first_introduce_btn_bottom_content).b0(this.f41372q).W(this.f41373r).J(f41369t).K(c.b.iot_onboarding_bg_image_mask_color).I()).i(new a.b().f().c()).e();
        return layoutInflater.inflate(c.f.mp_iot_fragment_iot_onboarding_svg_template, viewGroup, false);
    }
}
