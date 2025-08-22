package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.h;
import com.tplink.apps.design.view.flow.template.navigation.data.PageNavigationData;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.basic.switchs.NumberOfSmartSwitchDataModel;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.UnExpectedWiresDeadEndFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.PagerStaticPageFragment;
import l9.a;
import l9.b;
import sb.d;

public class HowManyNeutralWiresSelectionFragment extends PagerStaticPageFragment {

    /* renamed from: t  reason: collision with root package name */
    private static final int f41364t = c.C0348c.mp_iot_svg_wireinguide_common_wsd_06_1;

    /* renamed from: p  reason: collision with root package name */
    private final View.OnClickListener f41365p = new a(this);

    /* renamed from: q  reason: collision with root package name */
    private final View.OnClickListener f41366q = new b(this);

    /* renamed from: r  reason: collision with root package name */
    private final View.OnClickListener f41367r = new l9.c(this);

    /* renamed from: s  reason: collision with root package name */
    private sb.c f41368s;

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(View view) {
        if (this.f41368s == null) {
            this.f41368s = new sb.c();
        }
        if (!this.f41368s.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/buildinpage/HowManyNeutralWiresSelectionFragment", "lambda$new$0", new Object[]{view}))) {
            NumberOfSmartSwitchDataModel.a().d(NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.ONE);
            h hVar = this.f29659l;
            if (hVar != null) {
                hVar.f();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(View view) {
        if (this.f41368s == null) {
            this.f41368s = new sb.c();
        }
        if (this.f41368s.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/buildinpage/HowManyNeutralWiresSelectionFragment", "lambda$new$1", new Object[]{view})) || this.f29659l == null) {
            return;
        }
        if (NumberOfSmartSwitchDataModel.a().b() == NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.TWO) {
            this.f29659l.A(new PageNavigationData(13));
        } else {
            this.f29659l.f();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(View view) {
        h hVar;
        if (this.f41368s == null) {
            this.f41368s = new sb.c();
        }
        if (!this.f41368s.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/buildinpage/HowManyNeutralWiresSelectionFragment", "lambda$new$2", new Object[]{view})) && (hVar = this.f29659l) != null) {
            hVar.k(UnExpectedWiresDeadEndFragment.f41357s);
        }
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f29658k = new DefaultPagerPageViewModel.b().j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_switch_three_way_how_many_swtiches_with_neutral_title).T(c.i.mp_iot_quicksetup_switch_three_way_how_many_swtiches_with_neutral_detail).d0(c.i.mp_iot_quicksetup_switch_three_way_how_many_swtiches_with_neutral_button_one).i0(c.i.mp_iot_quicksetup_switch_three_way_how_many_swtiches_with_neutral_button_both).V(c.i.mp_iot_quicksetup_switcht_tws_neither_have_neutrals).b0(this.f41365p).h0(this.f41366q).W(this.f41367r).J(f41364t).K(c.b.iot_onboarding_bg_image_mask_color).I()).i(new a.b().f().c()).e();
        return layoutInflater.inflate(c.f.mp_iot_fragment_iot_onboarding_svg_template, viewGroup, false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }
}
