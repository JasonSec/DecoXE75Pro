package k9;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.design.view.flow.template.navigation.data.PageNavigationData;
import com.tplink.apps.design.view.flow.template.page.PagerPageFragment;
import com.tplink.apps.extensions.spannable.b;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CommonModalBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CommonWebViewFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.UnExpectedWiresDeadEndFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.HowManyNeutralWiresSelectionFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.LabelTravelerWiresBySwitchCountFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.SnapPictureBySwitchCountFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.ThreeWaySwitchCountSelectionFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.ThreeWaySwitchWireSelectionFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.PagerStaticPageFragment;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pb.b;

public class a extends com.tplink.apps.feature.smart.onboarding.view.template.pager.a {
    private static final int A = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_connect_the_wires;
    private static final int B = c.C0348c.mp_iot_svg_wireinguide_common_wsd_14;
    private static final int C = c.C0348c.mp_iot_svg_wireinguide_switchs_install_switch;
    private static final int D = c.C0348c.mp_iot_svg_wireinguide_common_wsd_16;
    private static final int E = c.C0348c.mp_iot_svg_wireinguide_switchs_attach_wall_plate;
    private static final String F = "##threewaywire";
    private static final String G = "##neutralwiresdeadend";
    private static final String H = "##neutralwire";
    private static final String I = "#Common Wires (Line and Load)";
    private static final String J = "##travelerwire";
    private static final String K = "##groundwire";
    private static final String L = "##unexpectedwires";
    private static final String M = ";";
    public static final int N = 15;
    public static final int O = 21;
    public static final int P = 25;
    public static final String Q = "MODAL_SCREEN_WEB_VIEW";
    public static final String R = "FIRST_SWITCH_PAGE";

    /* renamed from: g  reason: collision with root package name */
    private static final int f48626g = c.C0348c.mp_iot_svg_wireinguide_switchs_get_started;

    /* renamed from: h  reason: collision with root package name */
    private static final int f48627h = c.C0348c.mp_iot_svg_wireinguide_switchs_check_wifi_strength;

    /* renamed from: i  reason: collision with root package name */
    private static final int f48628i = c.C0348c.mp_iot_svg_wireinguide_common_wsd_01;

    /* renamed from: j  reason: collision with root package name */
    private static final int f48629j = c.C0348c.mp_iot_svg_wireinguide_common_wsd_02;

    /* renamed from: k  reason: collision with root package name */
    private static final int f48630k = c.C0348c.mp_iot_svg_wireinguide_common_wsd_03;

    /* renamed from: l  reason: collision with root package name */
    private static final int f48631l = c.C0348c.mp_iot_svg_wireinguide_common_wsd_04;

    /* renamed from: m  reason: collision with root package name */
    private static final int f48632m = c.C0348c.mp_iot_svg_wireinguide_common_wsd_05;

    /* renamed from: n  reason: collision with root package name */
    private static final int f48633n = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_three_way_wiring;

    /* renamed from: o  reason: collision with root package name */
    private static final int f48634o = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_not_a_three_way;

    /* renamed from: p  reason: collision with root package name */
    private static final int f48635p = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_too_many_wires;

    /* renamed from: q  reason: collision with root package name */
    private static final int f48636q = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_unusual_wiring;

    /* renamed from: r  reason: collision with root package name */
    private static final int f48637r = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_single_switch_setup;

    /* renamed from: s  reason: collision with root package name */
    private static final int f48638s = c.C0348c.mp_iot_svg_wireinguide_common_wsd_06_2;

    /* renamed from: t  reason: collision with root package name */
    private static final int f48639t = c.C0348c.mp_iot_svg_wireinguide_common_wsd_07;

    /* renamed from: u  reason: collision with root package name */
    private static final int f48640u = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_label_common_wire;

    /* renamed from: v  reason: collision with root package name */
    private static final int f48641v = c.C0348c.mp_iot_svg_wireinguide_common_wsd_09;

    /* renamed from: w  reason: collision with root package name */
    private static final int f48642w = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_disconnect_the_wires_a;

    /* renamed from: x  reason: collision with root package name */
    private static final int f48643x = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_disconnect_the_wires_bdisconnect_the_wires_b;

    /* renamed from: y  reason: collision with root package name */
    private static final int f48644y = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_connect_the_wires_with_screws;

    /* renamed from: z  reason: collision with root package name */
    private static final int f48645z = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_connect_the_wires_with_nuts;

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f48646f;

    private Fragment g() {
        return CommonModalBaseFragment.v1(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_safety_info_title).P(c.f.mp_iot_layout_iot_wire_in_guide_safety_info_plug).I(), c.f.mp_iot_fragment_iot_onboarding_svg_template);
    }

    private Fragment h(String str) {
        StringBuilder sb2;
        IoTPageViewModel.b V = new IoTPageViewModel.b().d0(c.i.mp_iot_quicksetup_first_introduce_btn_bottom_content).i0(c.i.mp_iot_common_check_again).V(c.i.mp_iot_quicksetup_device_inherit_exit_setup);
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -2058147144:
                if (str.equals(UnExpectedWiresDeadEndFragment.f41354p)) {
                    c10 = 0;
                    break;
                }
                break;
            case -1567155896:
                if (str.equals(UnExpectedWiresDeadEndFragment.f41352n)) {
                    c10 = 1;
                    break;
                }
                break;
            case -255348092:
                if (str.equals(UnExpectedWiresDeadEndFragment.f41355q)) {
                    c10 = 2;
                    break;
                }
                break;
            case 463048503:
                if (str.equals(UnExpectedWiresDeadEndFragment.f41357s)) {
                    c10 = 3;
                    break;
                }
                break;
            case 688639609:
                if (str.equals(UnExpectedWiresDeadEndFragment.f41356r)) {
                    c10 = 4;
                    break;
                }
                break;
            case 1365150744:
                if (str.equals(UnExpectedWiresDeadEndFragment.f41353o)) {
                    c10 = 5;
                    break;
                }
                break;
        }
        String str2 = CommonWebViewFragment.f41303m;
        switch (c10) {
            case 0:
                V.q0(c.i.mp_iot_quicksetup_switch_three_way_incompatible_voltage_title).T(c.i.mp_iot_quicksetup_switch_three_way_incompatible_voltage_detail).K(c.b.iot_onboarding_bg_image_mask_color).J(f48636q);
                sb2 = new StringBuilder();
                break;
            case 1:
                V.q0(c.i.mp_iot_quicksetup_switch_three_way_unexpected_wires_title).T(c.i.mp_iot_quicksetup_switch_three_way_unexpected_wires_detail_3).K(c.b.iot_onboarding_bg_image_mask_color).J(f48636q);
                sb2 = new StringBuilder();
                break;
            case 2:
                V.q0(c.i.mp_iot_quicksetup_switch_three_way_not_a_three_way_title).T(c.i.mp_iot_quicksetup_switch_three_way_not_a_three_way_detail).K(c.b.iot_onboarding_bg_image_mask_color).J(f48634o);
                sb2 = new StringBuilder();
                break;
            case 3:
                V.q0(c.i.mp_iot_quicksetup_smart_switch_hs200_hs220_qig_neutral_required).T(c.i.mp_iot_quicksetup_smart_switch_tws_deadend_desc).K(c.b.iot_onboarding_bg_image_mask_color).J(f48638s);
                str2 = str2 + G;
                break;
            case 4:
                V.q0(c.i.mp_iot_quicksetup_switch_three_way_unexpected_wires_title).T(c.i.mp_iot_quicksetup_switch_three_way_unexpected_wires_detail_1).K(c.b.iot_onboarding_bg_image_mask_color).J(f48635p);
                sb2 = new StringBuilder();
                break;
            case 5:
                V.q0(c.i.mp_iot_quicksetup_switch_three_way_unexpected_wires_title).T(c.i.mp_iot_quicksetup_switch_three_way_unexpected_wires_detail_2).K(c.b.iot_onboarding_bg_image_mask_color).J(f48636q);
                sb2 = new StringBuilder();
                break;
        }
        sb2.append(str2);
        sb2.append(L);
        str2 = sb2.toString();
        return UnExpectedWiresDeadEndFragment.w1(V.I(), str2);
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> i(Context context) {
        Context context2 = context;
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_svg_template;
        DefaultPagerPageViewModel.b g10 = bVar.g(Integer.valueOf(i10));
        IoTPageViewModel.b J2 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_get_started).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_get_started_detail).J(f48626g);
        int i11 = c.b.iot_onboarding_bg_image_mask_color;
        DefaultPagerPageViewModel.b j10 = g10.j(J2.K(i11).d0(c.k.quicksetup_smart_switch_kc_obd_install_start_btn_text_lower).V(c.i.mp_iot_quicksetup_smart_switch_tws_lets_start_subtext).I());
        a.b bVar2 = new a.b();
        PageAction pageAction = PageAction.NAVIGATE_MODAL_PAGE;
        arrayList.add(j10.i(bVar2.h(new PageNavigationAction(pageAction, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41837d)).f().c()).e());
        DefaultPagerPageViewModel.b g11 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b K2 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_wire_instructions_title_2).T(c.i.mp_iot_quicksetup_smart_switch_wire_instructions_desc_2_1).J(f48627h).K(i11);
        int i12 = c.k.common_next;
        arrayList.add(g11.j(K2.d0(i12).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_gather_your_tool).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_gather_your_tool_detail).J(f48628i).K(i11).d0(c.k.common_ready).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g12 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q02 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_off_power);
        com.tplink.apps.extensions.spannable.a H2 = com.tplink.apps.extensions.spannable.a.H();
        b.a aVar = new b.a();
        int i13 = b.e.tpds_red;
        com.tplink.apps.extensions.spannable.b a10 = aVar.f(Integer.valueOf(i13)).g(1).a();
        int i14 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_off_power_detail;
        int i15 = c.i.mp_iot_quicksetup_wire_in_guide_turn_it_off;
        arrayList.add(g12.j(q02.S(H2.d(context2, a10, context2.getString(i14, new Object[]{context2.getString(i15)}), context2.getString(i15))).J(f48629j).K(i11).d0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_my_power_is_off).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_remove_wallplate).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_remove_wallplate_detail).J(f48630k).K(i11).d0(i12).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_expose_your_switch_wiring).T(c.i.mp_iot_quicksetup_switch_three_way_remove_your_switches_detail).J(f48631l).K(i11).d0(i12).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_power).T(c.i.mp_iot_quicksetup_smart_switch_three_way_switch_double_check_power_detail).J(f48632m).K(i11).d0(i12).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g13 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b d02 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_switch_three_way_wiring_title).T(c.i.mp_iot_quicksetup_switch_tws_wiring_detail).J(f48633n).K(i11).d0(i12);
        int i16 = c.i.mp_iot_quicksetup_first_introduce_btn_bottom_content;
        arrayList.add(g13.j(d02.V(i16).I()).i(new a.b().h(new PageNavigationAction(pageAction, "MODAL_SCREEN_WEB_VIEW;##threewaywire")).f().c()).e());
        DefaultPagerPageViewModel.b bVar3 = new DefaultPagerPageViewModel.b();
        StringBuilder sb2 = new StringBuilder();
        Class<ThreeWaySwitchWireSelectionFragment> cls = ThreeWaySwitchWireSelectionFragment.class;
        sb2.append(cls.getName());
        sb2.append(R);
        arrayList.add(bVar3.f(sb2.toString()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().f(cls.getName()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().f(ThreeWaySwitchCountSelectionFragment.class.getName()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().f(HowManyNeutralWiresSelectionFragment.class.getName()).e());
        DefaultPagerPageViewModel.b g14 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q03 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_switch_three_way_single_switch_title);
        com.tplink.apps.extensions.spannable.a H3 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a11 = new b.a().f(Integer.valueOf(c.b.dark_gray)).g(1).a();
        int i17 = c.i.mp_iot_quicksetup_tws_single_switch_setup_detail;
        int i18 = c.i.mp_iot_quicksetup_tws_single_switch_setup_detail_1;
        int i19 = c.i.mp_iot_quicksetup_tws_single_switch_setup_detail_2;
        arrayList.add(g14.j(q03.S(H3.d(context2, a11, context2.getString(i17, new Object[]{context2.getString(i18), context2.getString(i19)}), context2.getString(i18), context2.getString(i19))).J(f48637r).K(i11).d0(i12).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_neutral_wires).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_neutral_wires_detail).J(f48639t).K(i11).d0(i12).V(i16).I()).i(new a.b().h(new PageNavigationAction(pageAction, "MODAL_SCREEN_WEB_VIEW;##neutralwire")).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_switch_tws_label_common_wire_title).T(c.i.mp_iot_quicksetup_switch_tws_label_common_wire_desc).J(f48640u).K(i11).d0(i12).V(i16).I()).i(new a.b().h(new PageNavigationAction(pageAction, "MODAL_SCREEN_WEB_VIEW;#Common Wires (Line and Load)")).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().f(LabelTravelerWiresBySwitchCountFragment.class.getName()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_label_ground_wire).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_ground_wire_detail).J(f48641v).K(i11).d0(i12).V(i16).I()).i(new a.b().h(new PageNavigationAction(pageAction, "MODAL_SCREEN_WEB_VIEW;##groundwire")).f().c()).e());
        Class<SnapPictureBySwitchCountFragment> cls2 = SnapPictureBySwitchCountFragment.class;
        arrayList.add(new DefaultPagerPageViewModel.b().f(cls2.getName()).e());
        DefaultPagerPageViewModel.b g15 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar4 = new IoTPageViewModel.b();
        int i20 = c.i.mp_iot_quicksetup_smart_switch_tws_disconnect_wire_title;
        IoTPageViewModel.b q04 = bVar4.q0(i20);
        int i21 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_disconnect_wires_detail;
        arrayList.add(g15.j(q04.T(i21).J(f48642w).K(i11).d0(i12).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g16 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar5 = new IoTPageViewModel.b();
        int i22 = c.i.mp_iot_quicksetup_smart_switch_tws_connect_wires_title;
        IoTPageViewModel.b q05 = bVar5.q0(i22);
        int i23 = c.i.mp_iot_quicksetup_smart_switch_tws_connect_wires_with_screws;
        IoTPageViewModel.b T = q05.T(i23);
        int i24 = f48644y;
        arrayList.add(g16.j(T.J(i24).K(i11).d0(i12).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i22).T(c.i.mp_iot_quicksetup_smart_switch_tws_connect_wires_with_nuts).J(A).K(i11).d0(i12).I()).i(new a.b().i(new PageNavigationAction(PageAction.NAVIGATE_JUMP, new PageNavigationData(25))).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().f(cls2.getName()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i20).T(i21).J(f48643x).K(i11).d0(i12).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i22).T(i23).J(i24).K(i11).d0(i12).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i22).T(c.i.mp_iot_quicksetup_smart_switch_tws_connect_neutral_wire_with_nuts).J(f48645z).K(i11).d0(i12).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_wires).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_wires_detail).J(B).K(i11).d0(i12).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs200_qig_install_smart_switch).T(c.i.mp_iot_quicksetup_smart_switch_hs200_qig_install_smart_switch_detail).J(C).K(i11).d0(i12).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g17 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q06 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_on_power);
        com.tplink.apps.extensions.spannable.a H4 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a12 = new b.a().f(Integer.valueOf(i13)).g(1).a();
        int i25 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_on_power_detail;
        int i26 = c.i.mp_iot_quicksetup_smart_switch_turn_on_circuit_breaker;
        Context context3 = context;
        arrayList.add(g17.j(q06.S(H4.e(context3, a12, context3.getString(i25, new Object[]{context3.getString(i26)}), context3.getString(i26))).J(D).K(i11).d0(i12).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_attach_wallplate).T(c.i.mp_iot_quicksetup_smart_switch_tws_attach_wallplates_desc).J(E).K(i11).d0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_connect_to_wifi).i0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_connect_later).I()).i(new a.b().k(new PageNavigationAction(PageAction.EXIT)).f().c()).e());
        return arrayList;
    }

    private String j(String str) {
        if (str == null) {
            return "";
        }
        String[] split = str.split(M);
        return split.length == 2 ? split[1] : "";
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> i10 = i(context);
        this.f48646f = i10;
        return i10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f48646f;
    }

    public Fragment c(Context context, String str) {
        if (com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41837d.equals(str)) {
            return g();
        }
        if (!str.contains(Q)) {
            return h(str);
        }
        Bundle bundle = new Bundle();
        bundle.putString(CommonWebViewFragment.f41302l, CommonWebViewFragment.f41303m + j(str));
        return CommonWebViewFragment.r1(bundle);
    }

    @NotNull
    /* renamed from: f */
    public PagerPageFragment<IoTPageViewModel> e(FragmentManager fragmentManager, DefaultPagerPageViewModel<IoTPageViewModel> defaultPagerPageViewModel) {
        String h10 = defaultPagerPageViewModel.h();
        if (h10 != null) {
            if (h10.contains(ThreeWaySwitchWireSelectionFragment.class.getName())) {
                return ThreeWaySwitchWireSelectionFragment.P1(h10.contains(R));
            }
            if (h10.contains(ThreeWaySwitchCountSelectionFragment.class.getName())) {
                return new ThreeWaySwitchCountSelectionFragment();
            }
            if (h10.contains(HowManyNeutralWiresSelectionFragment.class.getName())) {
                return new HowManyNeutralWiresSelectionFragment();
            }
            if (h10.contains(LabelTravelerWiresBySwitchCountFragment.class.getName())) {
                return new LabelTravelerWiresBySwitchCountFragment();
            }
            if (h10.contains(SnapPictureBySwitchCountFragment.class.getName())) {
                return new SnapPictureBySwitchCountFragment();
            }
        }
        return PagerStaticPageFragment.v1(defaultPagerPageViewModel);
    }
}
