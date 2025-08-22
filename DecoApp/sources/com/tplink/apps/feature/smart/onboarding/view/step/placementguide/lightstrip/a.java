package com.tplink.apps.feature.smart.onboarding.view.step.placementguide.lightstrip;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.extensions.spannable.TPSpannableStringBuilder;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.placetutorial.PlacementTutorialFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import java.util.ArrayList;
import java.util.List;
import pb.b;

public class a extends com.tplink.apps.feature.smart.onboarding.view.template.pager.a {

    /* renamed from: i  reason: collision with root package name */
    private static final String f41446i = "MODAL_SCREEN_PLACEMENT_GUIDE";

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f41447f;

    /* renamed from: g  reason: collision with root package name */
    private final IoTOnboardingDeviceModel f41448g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f41449h;

    public a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f41449h = false;
        this.f41448g = ioTOnboardingDeviceModel;
    }

    public a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel, boolean z10) {
        this.f41448g = ioTOnboardingDeviceModel;
        this.f41449h = z10;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g(Context context) {
        ArrayList arrayList = new ArrayList();
        if (this.f41449h) {
            arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_svg_template)).j(new IoTPageViewModel.b().U(1).q0(c.i.mp_iot_mount_your_light_strip).T(c.i.mp_iot_mount_your_light_strip_messsage).J(c.C0348c.mp_iot_svg_light_strip_background_artwork).K(c.b.iot_onboarding_bg_image_mask_color).d0(c.k.quicksetup_smart_switch_kc_obd_install_start_btn_text_lower).V(c.i.mp_iot_button_I_will_do_it_later).I()).i(new a.b().i(new PageNavigationAction(PageAction.NAVIGATE_FORWARD)).h(new PageNavigationAction(PageAction.FINISH)).f().c()).e());
        }
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_svg_template;
        DefaultPagerPageViewModel.b g10 = bVar.g(Integer.valueOf(i10));
        IoTPageViewModel.b J = new IoTPageViewModel.b().q0(c.i.mp_iot_tools_you_might_need_title).T(c.i.mp_iot_kasa_light_strip_placement_guide_step1).J(c.C0348c.mp_iot_svg_tools_you_need);
        int i11 = c.b.iot_onboarding_bg_image_mask_color;
        IoTPageViewModel.b K = J.K(i11);
        int i12 = c.k.common_next;
        DefaultPagerPageViewModel.b j10 = g10.j(K.d0(i12).I());
        a.b bVar2 = new a.b();
        PageAction pageAction = PageAction.NAVIGATE_FORWARD;
        arrayList.add(j10.i(bVar2.i(new PageNavigationAction(pageAction)).f().c()).e());
        DefaultPagerPageViewModel.b g11 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q02 = new IoTPageViewModel.b().q0(c.i.mp_iot_shortening_light_strip_title);
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        int i13 = c.i.mp_iot_shortening_light_strip_messsage_custom;
        int i14 = i13;
        arrayList.add(g11.j(q02.S(new TPSpannableStringBuilder(H.h(context, i13, context.getString(c.i.mp_iot_kl430_unplug_light_stip_in_red), (String) null, 0, b.e.tpds_red))).T(i14).J(c.C0348c.mp_iot_svg_shortening_light_strip).K(i11).d0(i12).I()).i(new a.b().i(new PageNavigationAction(pageAction)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_peel_and_stick_title).T(c.i.mp_iot_kasa_light_strip_placement_guide_step3).J(c.C0348c.mp_iot_svg_peel_and_stick).K(i11).d0(i12).V(c.i.mp_iot_installation_tip).I()).i(new a.b().i(new PageNavigationAction(pageAction)).h(new PageNavigationAction(PageAction.NAVIGATE_MODAL_PAGE, f41446i)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_finish_up_title).T(c.i.mp_iot_kasa_light_strip_placement_guide_step6).K(i11).J(c.C0348c.mp_iot_svg_finish_up).d0(c.i.mp_iot_all_set).I()).i(new a.b().i(new PageNavigationAction(PageAction.FINISH)).f().c()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g(context);
        this.f41447f = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f41447f;
    }

    public Fragment c(Context context, String str) {
        if (str.equals(f41446i)) {
            return PlacementTutorialFragment.y1(this.f41448g);
        }
        return null;
    }
}
