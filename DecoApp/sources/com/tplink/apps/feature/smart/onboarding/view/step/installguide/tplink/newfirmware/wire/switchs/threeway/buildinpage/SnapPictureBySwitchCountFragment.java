package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.h;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.basic.switchs.NumberOfSmartSwitchDataModel;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.PagerStaticPageFragment;
import l9.f;
import sb.d;

public class SnapPictureBySwitchCountFragment extends PagerStaticPageFragment {

    /* renamed from: r  reason: collision with root package name */
    private static final int f41375r = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_snap_a_picture;

    /* renamed from: p  reason: collision with root package name */
    private final View.OnClickListener f41376p = new f(this);

    /* renamed from: q  reason: collision with root package name */
    private sb.c f41377q;

    private int y1() {
        return NumberOfSmartSwitchDataModel.a().b() == NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.TWO ? c.i.mp_iot_quicksetup_smart_switch_tws_snap_a_pic_desc : c.i.mp_iot_quicksetup_smart_switch_tws_snap_a_pic_desc_single;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(View view) {
        h hVar;
        if (this.f41377q == null) {
            this.f41377q = new sb.c();
        }
        if (!this.f41377q.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/buildinpage/SnapPictureBySwitchCountFragment", "lambda$new$0", new Object[]{view})) && (hVar = this.f29659l) != null) {
            hVar.f();
        }
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f29658k = new DefaultPagerPageViewModel.b().j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_tws_snap_a_pic_title).T(y1()).d0(c.k.common_next).b0(this.f41376p).J(f41375r).K(c.b.iot_onboarding_bg_image_mask_color).I()).i(new a.b().f().c()).e();
        return layoutInflater.inflate(c.f.mp_iot_fragment_iot_onboarding_svg_template, viewGroup, false);
    }
}
