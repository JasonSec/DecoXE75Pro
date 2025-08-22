package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.outdoor;

import android.content.Context;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.extensions.spannable.TPSpannableStringBuilder;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import java.util.ArrayList;
import java.util.List;

public class a extends com.tplink.apps.feature.smart.onboarding.view.template.pager.a {

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f41338f;

    /* renamed from: g  reason: collision with root package name */
    private final IoTOnboardingDeviceModel f41339g;

    public a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f41339g = ioTOnboardingDeviceModel;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g(Context context) {
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_svg_template;
        arrayList.add(bVar.g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().U(1).q0(c.i.mp_iot_quicksetup_smart_plug_outdoor_avoid_direct_sunlight_title).S(new TPSpannableStringBuilder(context.getString(c.i.mp_iot_quicksetup_smart_plug_outdoor_avoid_direct_sunlight_msg, new Object[]{context.getString(this.f41339g.getSpannableDeviceModelName()), context.getString(this.f41339g.getSpannableDeviceModelName())}))).J(this.f41339g.getAddDeviceType().getFirstTutorialImage()).K(this.f41339g.getBeginBackgroundImageTintRes()).I()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().U(1).q0(c.i.mp_iot_quicksetup_smart_plug_wall_mount_be_mindful_wifi_strength_title).S(new TPSpannableStringBuilder(context.getString(c.i.mp_iot_quicksetup_smart_plug_wall_mount_be_mindful_of_Wi_Fi_strength_msg, new Object[]{context.getString(this.f41339g.getSpannableDeviceModelName())}))).J(this.f41339g.getAddDeviceType().getSecondTutorialImage()).K(this.f41339g.getBeginBackgroundImageTintRes()).I()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_animation_template)).j(new IoTPageViewModel.b().U(1).q0(c.i.mp_iot_quicksetup_smart_plug_outdoor_rain_snow_and_ice_title).S(new TPSpannableStringBuilder(context.getString(c.i.mp_iot_quicksetup_smart_plug_outdoor_rain_snow_and_ice_msg, new Object[]{context.getString(this.f41339g.getSpannableDeviceModelName())}))).X(this.f41339g.getAddDeviceType().getThirdAnimationFilePath()).I()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().U(1).q0(c.i.mp_iot_quicksetup_smart_plug_outdoor_weatherproof_your_power_title).S(new TPSpannableStringBuilder(context.getString(c.i.mp_iot_quicksetup_smart_plug_outdoor_weatherproof_your_power_msg, new Object[]{context.getString(this.f41339g.getSpannableDeviceModelName())}))).J(this.f41339g.getAddDeviceType().getFourthTutorialImage()).K(this.f41339g.getBeginBackgroundImageTintRes()).I()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().U(1).q0(c.i.mp_iot_quicksetup_smart_plug_outdoor_physical_security_title).S(new TPSpannableStringBuilder(context.getString(c.i.mp_iot_quicksetup_smart_plug_outdoor_physical_security_msg, new Object[]{context.getString(this.f41339g.getSpannableDeviceModelName())}))).J(this.f41339g.getAddDeviceType().getFifthTutorialImage()).K(this.f41339g.getBeginBackgroundImageTintRes()).I()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g(context);
        this.f41338f = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f41338f;
    }
}
