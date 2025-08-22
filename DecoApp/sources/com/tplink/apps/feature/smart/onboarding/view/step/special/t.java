package com.tplink.apps.feature.smart.onboarding.view.step.special;

import android.content.Context;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.design.view.flow.template.navigation.data.PageNavigationData;
import com.tplink.apps.extensions.spannable.TPSpannableStringBuilder;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.a;
import java.util.ArrayList;
import java.util.List;

public class t extends a {

    /* renamed from: g  reason: collision with root package name */
    private static final int f41624g = c.C0348c.mp_iot_svg_devicesetting_second_switch_setup;

    /* renamed from: h  reason: collision with root package name */
    private static final String f41625h = "lottie/installguide/switchs/wifi_led_blinking.json";

    /* renamed from: i  reason: collision with root package name */
    private static final String f41626i = "lottie/installguide/switchs/reset_smart_switch.json";

    /* renamed from: j  reason: collision with root package name */
    private static final String f41627j = "lottie/softap/pair_your_switches.json";

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f41628f;

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_svg_template)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_switch_three_way_tws_one_down_one_to_go_title).T(c.i.mp_iot_quicksetup_switch_three_way_tws_one_down_one_to_go_detail).J(f41624g).K(c.b.iot_onboarding_bg_image_mask_color).d0(c.i.mp_iot_family_care_family_time_start).I()).i(new a.b().g(new PageNavigationAction(PageAction.EXIT)).f().c()).e());
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_animation_template;
        arrayList.add(bVar.g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_plug_hs220_qig_check_wifi_light).S(new TPSpannableStringBuilder(context.getString(c.i.mp_iot_quicksetup_smart_plug_device_qig_wifi_light_blinking, new Object[]{context.getString(c.i.mp_iot_quicksetup_smart_switch_spannable_device_name)}))).X(f41625h).d0(c.i.mp_iot_quicksetup_smart_plug_button_orange_and_green).V(c.i.mp_iot_quicksetup_first_introduce_btn_bottom_content).I()).i(new a.b().i(new PageNavigationAction(PageAction.NAVIGATE_JUMP, new PageNavigationData(3))).h(new PageNavigationAction(PageAction.NAVIGATE_FORWARD)).f().c()).e());
        DefaultPagerPageViewModel.b g10 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b X = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_qig_reset_smart_switch_title).T(c.i.mp_iot_quicksetup_smart_switch_qig_reset_smart_switch_msg).X(f41626i);
        int i11 = c.k.common_next;
        arrayList.add(g10.j(X.d0(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_switch_three_way_smart_tws_pair_your_switch_title).T(c.i.mp_iot_quicksetup_switch_three_way_smart_tws_pair_your_switch_detail).X(f41627j).d0(i11).I()).i(new a.b().f().c()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g(context);
        this.f41628f = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f41628f;
    }
}
