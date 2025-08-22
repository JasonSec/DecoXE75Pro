package h9;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.design.view.flow.template.navigation.data.PageNavigationData;
import com.tplink.apps.extensions.spannable.b;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.WireInGuideDeadEndFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.a;
import java.util.ArrayList;
import java.util.List;
import pb.b;

public class d extends a {

    /* renamed from: g  reason: collision with root package name */
    private static final int f47908g = c.C0348c.mp_iot_svg_wireinguide_dimmer_wsd_00;

    /* renamed from: h  reason: collision with root package name */
    private static final int f47909h = c.C0348c.mp_iot_svg_wireinguide_common_wsd_01;

    /* renamed from: i  reason: collision with root package name */
    private static final int f47910i = c.C0348c.mp_iot_svg_wireinguide_common_wsd_02;

    /* renamed from: j  reason: collision with root package name */
    private static final int f47911j = c.C0348c.mp_iot_svg_wireinguide_common_wsd_03;

    /* renamed from: k  reason: collision with root package name */
    private static final int f47912k = c.C0348c.mp_iot_svg_wireinguide_common_wsd_04;

    /* renamed from: l  reason: collision with root package name */
    private static final int f47913l = c.C0348c.mp_iot_svg_wireinguide_common_wsd_05;

    /* renamed from: m  reason: collision with root package name */
    private static final int f47914m = c.C0348c.mp_iot_svg_wireinguide_common_wsd_06_1;

    /* renamed from: n  reason: collision with root package name */
    private static final int f47915n = c.C0348c.mp_iot_svg_wireinguide_common_wsd_06_2;

    /* renamed from: o  reason: collision with root package name */
    private static final int f47916o = c.C0348c.mp_iot_svg_wireinguide_common_wsd_07;

    /* renamed from: p  reason: collision with root package name */
    private static final int f47917p = c.C0348c.mp_iot_svg_wireinguide_common_wsd_08;

    /* renamed from: q  reason: collision with root package name */
    private static final int f47918q = c.C0348c.mp_iot_svg_wireinguide_common_wsd_09;

    /* renamed from: r  reason: collision with root package name */
    private static final int f47919r = c.C0348c.mp_iot_svg_wireinguide_dimmer_wsd_10_1;

    /* renamed from: s  reason: collision with root package name */
    private static final int f47920s = c.C0348c.mp_iot_svg_wireinguide_dimmer_wsd_10_2;

    /* renamed from: t  reason: collision with root package name */
    private static final int f47921t = c.C0348c.mp_iot_svg_wireinguide_dimmer_wsd_11;

    /* renamed from: u  reason: collision with root package name */
    private static final int f47922u = c.C0348c.mp_iot_svg_wireinguide_dimmer_wsd_12;

    /* renamed from: v  reason: collision with root package name */
    private static final int f47923v = c.C0348c.mp_iot_svg_wireinguide_common_wsd_14;

    /* renamed from: w  reason: collision with root package name */
    private static final int f47924w = c.C0348c.mp_iot_svg_wireinguide_dimmer_wsd_15;

    /* renamed from: x  reason: collision with root package name */
    private static final int f47925x = c.C0348c.mp_iot_svg_wireinguide_common_wsd_16;

    /* renamed from: y  reason: collision with root package name */
    private static final int f47926y = c.C0348c.mp_iot_svg_wireinguide_dimmer_wsd_17;

    /* renamed from: z  reason: collision with root package name */
    private static final int f47927z = c.C0348c.mp_iot_svg_wireinguide_dimmer_wsd_15_k1;

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f47928f;

    private Fragment g() {
        return WireInGuideDeadEndFragment.u1(new IoTPageViewModel.b().U(1).q0(c.i.mp_iot_quicksetup_smart_switch_hs200_hs220_qig_neutral_required).T(c.i.mp_iot_quicksetup_smart_switch_tws_deadend_desc).d0(c.i.mp_iot_quicksetup_smart_switch_button_exit_setup).i0(c.i.mp_iot_common_check_again).J(f47915n).K(c.b.iot_onboarding_bg_image_mask_color).I());
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> h(Context context) {
        Context context2 = context;
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_svg_template;
        DefaultPagerPageViewModel.b g10 = bVar.g(Integer.valueOf(i10));
        IoTPageViewModel.b J = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_get_started).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_get_started_detail).d0(c.k.quicksetup_smart_switch_kc_obd_install_start_btn_text_lower).J(f47908g);
        int i11 = c.b.iot_onboarding_bg_image_mask_color;
        arrayList.add(g10.j(J.K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_gather_your_tool).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_gather_your_tool_detail).d0(c.k.common_ready).J(f47909h).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g11 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q02 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_off_power);
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        b.a aVar = new b.a();
        int i12 = b.e.tpds_red;
        com.tplink.apps.extensions.spannable.b a10 = aVar.f(Integer.valueOf(i12)).g(1).a();
        int i13 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_off_power_detail;
        int i14 = c.i.mp_iot_quicksetup_wire_in_guide_turn_it_off;
        arrayList.add(g11.j(q02.S(H.d(context2, a10, context2.getString(i13, new Object[]{context2.getString(i14)}), context2.getString(i14))).d0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_my_power_is_off).J(f47910i).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g12 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b T = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_remove_wallplate).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_remove_wallplate_detail);
        int i15 = c.k.common_next;
        arrayList.add(g12.j(T.d0(i15).J(f47911j).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_expose_your_switch_wiring).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_expose_your_switch_wiring_detail).d0(i15).J(f47912k).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_power).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_power_detail).d0(i15).J(f47913l).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g13 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b T2 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_do_you_have_neutral_wires).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_do_you_have_neutral_wires_detail);
        int i16 = c.k.common_yes;
        IoTPageViewModel.b d02 = T2.d0(i16);
        int i17 = c.k.common_no;
        arrayList.add(g13.j(d02.i0(i17).J(f47914m).K(i11).I()).i(new a.b().k(new PageNavigationAction(PageAction.NAVIGATE_MODAL_PAGE, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41836c)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_neutral_wires).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_neutral_wires_detail).d0(i15).J(f47916o).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_do_you_have_ground_wire).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_do_you_have_ground_wire_detail).d0(i16).i0(i17).J(f47917p).K(i11).I()).i(new a.b().k(new PageNavigationAction(PageAction.NAVIGATE_JUMP, new PageNavigationData(10))).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_ground_wire).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_ground_wire_detail).d0(i15).J(f47918q).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g14 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar2 = new IoTPageViewModel.b();
        int i18 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_on_power;
        IoTPageViewModel.b q03 = bVar2.q0(i18);
        com.tplink.apps.extensions.spannable.a H2 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a11 = new b.a().f(Integer.valueOf(i12)).g(1).a();
        int i19 = c.i.mp_iot_quicksetup_smart_switch_qig_turn_power_off_details;
        int i20 = c.i.mp_iot_quicksetup_smart_switch_turn_on_the_circuit_highlighted;
        int i21 = i18;
        arrayList.add(g14.j(q03.S(H2.e(context2, a11, context2.getString(i19, new Object[]{context2.getString(i20)}), context2.getString(i20))).d0(c.i.mp_iot_quicksetup_smart_switch_button_my_power_is_on).J(f47919r).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g15 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q04 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_identity_line_load);
        com.tplink.apps.extensions.spannable.a H3 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a12 = new b.a().f(Integer.valueOf(c.b.dark_gray)).g(1).a();
        int i22 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_identity_line_load_detail;
        int i23 = c.i.mp_iot_quicksetup_smart_switch_kp200_qig_line_wires_highlighted;
        int i24 = c.i.mp_iot_quicksetup_smart_switch_kp200_qig_load_wires_highlighted;
        arrayList.add(g15.j(q04.S(H3.d(context2, a12, context2.getString(i22, new Object[]{context2.getString(i23), context2.getString(i24)}), context2.getString(i23), context2.getString(i24))).d0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_wires_identified).J(f47920s).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g16 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q05 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_wires);
        com.tplink.apps.extensions.spannable.a H4 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a13 = new b.a().f(Integer.valueOf(i12)).g(1).a();
        int i25 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_wires_detail;
        int i26 = c.i.mp_iot_quicksetup_smart_dimmer_hs220_qig_turn_power_off_highlighted;
        arrayList.add(g16.j(q05.S(H4.d(context2, a13, context2.getString(i25, new Object[]{context2.getString(i26)}), context2.getString(i26))).d0(i15).J(f47921t).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_tws_disconnect_wire_title).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_disconnect_wires_detail).d0(i15).J(f47922u).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_tws_connect_wires_title).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_connect_wires_detail).d0(i15).J(f47927z).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_wires).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_wires_detail).d0(i15).J(f47923v).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_install_smart_dimmer).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_install_smart_dimmer_detail).d0(i15).J(f47924w).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g17 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q06 = new IoTPageViewModel.b().q0(i21);
        com.tplink.apps.extensions.spannable.a H5 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a14 = new b.a().f(Integer.valueOf(i12)).g(1).a();
        int i27 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_on_power_detail;
        int i28 = c.i.mp_iot_quicksetup_smart_switch_turn_on_circuit_breaker;
        arrayList.add(g17.j(q06.S(H5.e(context2, a14, context2.getString(i27, new Object[]{context2.getString(i28)}), context2.getString(i28))).d0(i15).J(f47925x).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_attach_wallplate).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_attach_wall_plate).d0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_connect_to_wifi).i0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_connect_later).J(f47926y).K(i11).I()).i(new a.b().k(new PageNavigationAction(PageAction.EXIT)).f().c()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> h10 = h(context);
        this.f47928f = h10;
        return h10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f47928f;
    }

    public Fragment c(Context context, String str) {
        if (com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41836c.equals(str)) {
            return g();
        }
        return null;
    }
}
