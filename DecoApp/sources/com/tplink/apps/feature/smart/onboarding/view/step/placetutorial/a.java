package com.tplink.apps.feature.smart.onboarding.view.step.placetutorial;

import android.content.Context;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import java.util.ArrayList;
import java.util.List;

public class a extends com.tplink.apps.feature.smart.onboarding.view.template.pager.a {

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f41456f;

    /* renamed from: g  reason: collision with root package name */
    private final IoTOnboardingDeviceModel f41457g;

    public a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f41457g = ioTOnboardingDeviceModel;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g(Context context) {
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_svg_template;
        DefaultPagerPageViewModel.b g10 = bVar.g(Integer.valueOf(i10));
        IoTPageViewModel.b U = new IoTPageViewModel.b().U(1);
        int i11 = c.i.mp_iot_sharp_turns_clover_title;
        IoTPageViewModel.b q02 = U.q0(i11);
        int i12 = c.b.iot_onboarding_bg_image_mask_color;
        arrayList.add(g10.j(q02.K(i12).T(c.i.mp_iot_sharp_turns_clover_messsage).J(c.C0348c.mp_iot_svg_sharp_turns_clover).I()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().U(1).q0(i11).K(i12).T(c.i.mp_iot_sharp_turns_hill_messsage).J(c.C0348c.mp_iot_svg_sharp_turns_hill).I()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().U(1).q0(c.i.mp_iot_sharp_corners_title).K(i12).T(c.i.mp_iot_sharp_corners_messsage).J(c.C0348c.mp_iot_svg_sharp_corner).I()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g(context);
        this.f41456f = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f41456f;
    }
}
