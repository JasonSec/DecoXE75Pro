package com.tplink.apps.feature.smart.onboarding.view.step.placementguide.lightstrip;

import android.content.Context;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.a;
import java.util.ArrayList;
import java.util.List;

public class b extends a {

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f41450f;

    /* renamed from: g  reason: collision with root package name */
    private final IoTOnboardingDeviceModel f41451g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f41452h;

    public b(IoTOnboardingDeviceModel ioTOnboardingDeviceModel, boolean z10) {
        this.f41451g = ioTOnboardingDeviceModel;
        this.f41452h = z10;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_svg_template)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_smart_iot_placement_guide).K(c.b.iot_onboarding_bg_image_mask_color).P(c.f.mp_iot_layout_tapo_light_strip_placement_guide).d0(this.f41452h ? c.k.common_next : -1).I()).i(new a.b().g(new PageNavigationAction(PageAction.NAVIGATE_BACKWARD)).i(new PageNavigationAction(PageAction.NAVIGATE_FORWARD)).f().c()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g(context);
        this.f41450f = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f41450f;
    }
}
