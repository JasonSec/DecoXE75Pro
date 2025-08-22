package h9;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.extensions.spannable.b;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CommonModalBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CommonWebViewFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.WireInGuideDeadEndFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.a;
import java.util.ArrayList;
import java.util.List;
import pb.b;

public class c extends a {
    private static final int A = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_label_traveler_wire;
    private static final int B = c.C0348c.mp_iot_svg_wireinguide_common_wsd_09;
    private static final int C = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_connect_wires;
    private static final int D = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_connect_wires_2;
    private static final int E = c.C0348c.mp_iot_svg_wireinguide_common_wsd_14;
    private static final int F = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_install_dimmer;
    private static final int G = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_attach_wall_plate;

    /* renamed from: g  reason: collision with root package name */
    private static final String f47887g = "SHOW_SAFETY_INFORMATION";

    /* renamed from: h  reason: collision with root package name */
    private static final String f47888h = "MODAL_SCREEN_WEB_VIEW";

    /* renamed from: i  reason: collision with root package name */
    private static final int f47889i = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_get_started;

    /* renamed from: j  reason: collision with root package name */
    private static final int f47890j = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_check_wifi_strength;

    /* renamed from: k  reason: collision with root package name */
    private static final int f47891k = c.C0348c.mp_iot_svg_wireinguide_common_wsd_01;

    /* renamed from: l  reason: collision with root package name */
    private static final int f47892l = c.C0348c.mp_iot_svg_wireinguide_common_wsd_02;

    /* renamed from: m  reason: collision with root package name */
    private static final int f47893m = c.C0348c.mp_iot_svg_wireinguide_common_wsd_03;

    /* renamed from: n  reason: collision with root package name */
    private static final int f47894n = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_expose_wiring;

    /* renamed from: o  reason: collision with root package name */
    private static final int f47895o = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_snap_a_picture;

    /* renamed from: p  reason: collision with root package name */
    private static final int f47896p = c.C0348c.mp_iot_svg_wireinguide_common_wsd_05;

    /* renamed from: q  reason: collision with root package name */
    private static final int f47897q = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_three_way_wiring;

    /* renamed from: r  reason: collision with root package name */
    private static final int f47898r = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_disconnect_wires;

    /* renamed from: s  reason: collision with root package name */
    private static final int f47899s = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_turn_off_power;

    /* renamed from: t  reason: collision with root package name */
    private static final int f47900t = c.C0348c.mp_iot_svg_wireinguide_common_wsd_16;

    /* renamed from: u  reason: collision with root package name */
    private static final int f47901u = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_identify_line_wire;

    /* renamed from: v  reason: collision with root package name */
    private static final int f47902v = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_label_line_wire;

    /* renamed from: w  reason: collision with root package name */
    private static final int f47903w = c.C0348c.mp_iot_svg_wireinguide_common_wsd_06_1;

    /* renamed from: x  reason: collision with root package name */
    private static final int f47904x = c.C0348c.mp_iot_svg_wireinguide_common_wsd_06_2;

    /* renamed from: y  reason: collision with root package name */
    private static final int f47905y = c.C0348c.mp_iot_svg_wireinguide_common_wsd_07;

    /* renamed from: z  reason: collision with root package name */
    private static final int f47906z = c.C0348c.mp_iot_svg_wireinguide_dimmer_threeway_label_load_wire;

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f47907f;

    private Fragment g() {
        return WireInGuideDeadEndFragment.u1(new IoTPageViewModel.b().U(1).q0(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_neutral_wire_required).T(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_neutral_wire_required_msg).d0(c.i.mp_iot_quicksetup_smart_switch_button_exit_setup).i0(c.i.mp_iot_common_check_again).J(f47904x).K(c.b.iot_onboarding_bg_image_mask_color).I());
    }

    private Fragment h() {
        return CommonModalBaseFragment.v1(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_safety_info_title).P(c.f.mp_iot_layout_iot_wire_in_guide_safety_info_switch).I(), c.f.mp_iot_fragment_iot_onboarding_svg_template);
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> i(Context context) {
        Context context2 = context;
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_svg_template;
        DefaultPagerPageViewModel.b g10 = bVar.g(Integer.valueOf(i10));
        IoTPageViewModel.b J = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_get_started).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_get_started_detail).d0(c.k.quicksetup_smart_switch_kc_obd_install_start_btn_text_lower).V(c.i.mp_iot_quicksetup_smart_switch_tws_lets_start_subtext).J(f47889i);
        int i11 = c.b.iot_onboarding_bg_image_mask_color;
        DefaultPagerPageViewModel.b j10 = g10.j(J.K(i11).I());
        a.b bVar2 = new a.b();
        PageAction pageAction = PageAction.NAVIGATE_MODAL_PAGE;
        arrayList.add(j10.i(bVar2.h(new PageNavigationAction(pageAction, f47887g)).f().c()).e());
        DefaultPagerPageViewModel.b g11 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b T = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_wire_instructions_title_2).T(c.i.mp_iot_quicksetup_smart_switch_wire_instructions_desc_2_1);
        int i12 = c.k.common_next;
        arrayList.add(g11.j(T.d0(i12).J(f47890j).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_gather_your_tool).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_gather_your_tool_detail).d0(c.k.common_ready).J(f47891k).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g12 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar3 = new IoTPageViewModel.b();
        int i13 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_off_power;
        IoTPageViewModel.b q02 = bVar3.q0(i13);
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        b.a aVar = new b.a();
        int i14 = b.e.tpds_red;
        com.tplink.apps.extensions.spannable.b a10 = aVar.f(Integer.valueOf(i14)).g(1).a();
        int i15 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_off_power_detail;
        int i16 = c.i.mp_iot_quicksetup_wire_in_guide_turn_it_off;
        int i17 = i13;
        IoTPageViewModel.b S = q02.S(H.d(context2, a10, context2.getString(i15, new Object[]{context2.getString(i16)}), context2.getString(i16)));
        int i18 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_my_power_is_off;
        IoTPageViewModel.b d02 = S.d0(i18);
        int i19 = f47892l;
        arrayList.add(g12.j(d02.J(i19).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_remove_wallplate).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_remove_wallplate_detail).d0(i12).J(f47893m).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_expose_your_switch_wiring).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_expose_your_switch_wiring_detail).d0(i12).J(f47894n).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_kd_wire_guide_take_a_picture_title).T(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_snap_a_picture_msg).d0(i12).J(f47895o).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_power).T(c.i.mp_iot_quicksetup_smart_switch_three_way_switch_double_check_power_detail).d0(i12).J(f47896p).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_three_way_wiring).T(c.i.mp_iot_quicksetup_smart_switch_ks230_ks230_qig_three_way_wiring_msg).d0(i12).V(c.i.mp_iot_quicksetup_first_introduce_btn_bottom_content).J(f47897q).K(i11).I()).i(new a.b().h(new PageNavigationAction(pageAction, "MODAL_SCREEN_WEB_VIEW")).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_tws_disconnect_wire_title).T(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_disconnect_wires_msg).d0(i12).J(f47898r).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g13 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar4 = new IoTPageViewModel.b();
        int i20 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_on_power;
        IoTPageViewModel.b q03 = bVar4.q0(i20);
        com.tplink.apps.extensions.spannable.a H2 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a11 = new b.a().f(Integer.valueOf(i14)).g(1).a();
        int i21 = c.i.mp_iot_quicksetup_smart_switch_qig_turn_on_power_msg;
        PageAction pageAction2 = pageAction;
        int i22 = i20;
        int i23 = c.i.mp_iot_quicksetup_smart_switch_turn_on_the_circuit_highlighted;
        int i24 = i12;
        IoTPageViewModel.b d03 = q03.S(H2.e(context2, a11, context2.getString(i21, new Object[]{context2.getString(i23)}), context2.getString(i23))).d0(c.i.mp_iot_quicksetup_smart_switch_button_my_power_is_on);
        int i25 = f47900t;
        arrayList.add(g13.j(d03.J(i25).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g14 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q04 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_identify_line_wire);
        com.tplink.apps.extensions.spannable.a H3 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a12 = new b.a().f(Integer.valueOf(i14)).g(1).a();
        int i26 = c.i.mp_iot_quicksetup_smart_switch_ks230_qig_identify_line_wire_msg;
        int i27 = c.i.mp_iot_quicksetup_smart_switch_kp200_qig_line_wires_highlighted;
        int i28 = i25;
        arrayList.add(g14.j(q04.S(H3.e(context2, a12, context2.getString(i26, new Object[]{context2.getString(i27)}), context2.getString(i27))).d0(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_line_wires_identified).J(f47901u).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i17).T(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_turn_off_power_2_msg).d0(i18).J(i19).K(i11).I()).i(new a.b().f().c()).e());
        int i29 = i24;
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_label_line_wire).T(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_label_line_wire_msg).d0(i29).J(f47902v).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_do_you_have_neutral_wires).T(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_do_you_have_neutral_wires_detail).d0(c.k.common_yes).i0(c.k.common_no).J(f47903w).K(i11).I()).i(new a.b().k(new PageNavigationAction(pageAction2, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41836c)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_neutral_wires).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_neutral_wires_detail).d0(i29).J(f47905y).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g15 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q05 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_tws_label_traveler_wire_title);
        com.tplink.apps.extensions.spannable.a H4 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a13 = new b.a().f(Integer.valueOf(i14)).g(1).a();
        int i30 = c.i.mp_iot_quicksetup_smart_switch_ks230_qig_label_traveler_wire_msg;
        int i31 = c.i.mp_iot_quicksetup_smart_switch_ks230_qig_dont_cross_wires_highlight;
        arrayList.add(g15.j(q05.S(H4.e(context2, a13, context2.getString(i30, new Object[]{context2.getString(i31)}), context2.getString(i31))).d0(i29).J(A).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_label_load_wire).T(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_label_load_wire_msg).d0(i29).J(f47906z).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_label_ground_wire).T(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_label_ground_wire_msg).d0(i29).J(B).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g16 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar5 = new IoTPageViewModel.b();
        int i32 = c.i.mp_iot_quicksetup_smart_switch_tws_connect_wires_title;
        arrayList.add(g16.j(bVar5.q0(i32).T(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_connect_wires_msg).d0(i29).J(C).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i32).T(c.i.mp_iot_quicksetup_smart_switch_tws_connect_wires_with_nuts).d0(i29).J(D).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_wires).T(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_double_check_wires_msg).d0(i29).J(E).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_install_smart_dimmer).T(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_install_msg).d0(i29).J(F).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g17 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q06 = new IoTPageViewModel.b().q0(i22);
        com.tplink.apps.extensions.spannable.a H5 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a14 = new b.a().f(Integer.valueOf(i14)).g(1).a();
        int i33 = c.i.mp_iot_quicksetup_smart_switch_qig_turn_on_power_detail;
        int i34 = c.i.mp_iot_quicksetup_smart_switch_turn_on_circuit_breaker;
        arrayList.add(g17.j(q06.S(H5.e(context2, a14, context2.getString(i33, new Object[]{context2.getString(i34)}), context2.getString(i34))).d0(i29).J(i28).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_attach_wallplate).T(c.i.mp_iot_quicksetup_smart_switch_ks230_qig_attach_wall_plate).d0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_connect_to_wifi).i0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_connect_later).J(G).K(i11).I()).i(new a.b().k(new PageNavigationAction(PageAction.EXIT)).f().c()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> i10 = i(context);
        this.f47907f = i10;
        return i10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f47907f;
    }

    public Fragment c(Context context, String str) {
        if (f47887g.equals(str)) {
            return h();
        }
        if ("MODAL_SCREEN_WEB_VIEW".equals(str)) {
            Bundle bundle = new Bundle();
            bundle.putString(CommonWebViewFragment.f41302l, CommonWebViewFragment.f41304n);
            return CommonWebViewFragment.r1(bundle);
        } else if (com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41836c.equals(str)) {
            return g();
        } else {
            return null;
        }
    }
}
