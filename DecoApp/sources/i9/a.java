package i9;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.design.view.flow.template.navigation.data.PageNavigationData;
import com.tplink.apps.extensions.spannable.b;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CommonModalBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.WireInGuideDeadEndFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import java.util.ArrayList;
import java.util.List;
import pb.b;

public class a extends com.tplink.apps.feature.smart.onboarding.view.template.pager.a {
    private static final int A = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_11_2;
    private static final int B = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_12_2;
    private static final int C = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_13_2;
    private static final int D = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_14_2;
    private static final int E = c.C0348c.mp_iot_svg_wireinguide_common_wsd_16;
    private static final int F = c.C0348c.mp_iot_svg_wireinguide_outlet_wsd_19_k_1;
    private static final int G = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_13;

    /* renamed from: g  reason: collision with root package name */
    private static final String f48207g = "MODAL_SCREEN_DEAD_END";

    /* renamed from: h  reason: collision with root package name */
    private static final String f48208h = "MODAL_SCREEN_DEAD_END_V3";

    /* renamed from: i  reason: collision with root package name */
    private static final int f48209i = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_1;

    /* renamed from: j  reason: collision with root package name */
    private static final int f48210j = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_2;

    /* renamed from: k  reason: collision with root package name */
    private static final int f48211k = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_3;

    /* renamed from: l  reason: collision with root package name */
    private static final int f48212l = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_4;

    /* renamed from: m  reason: collision with root package name */
    private static final int f48213m = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_5;

    /* renamed from: n  reason: collision with root package name */
    private static final int f48214n = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_6;

    /* renamed from: o  reason: collision with root package name */
    private static final int f48215o = c.C0348c.mp_iot_svg_wireinguide_outlet_wsd_07;

    /* renamed from: p  reason: collision with root package name */
    private static final int f48216p = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_8;

    /* renamed from: q  reason: collision with root package name */
    private static final int f48217q = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_9_1;

    /* renamed from: r  reason: collision with root package name */
    private static final int f48218r = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_9_1_1;

    /* renamed from: s  reason: collision with root package name */
    private static final int f48219s = c.C0348c.mp_iot_svg_wireinguide_common_wsd_09;

    /* renamed from: t  reason: collision with root package name */
    private static final int f48220t = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_11_1;

    /* renamed from: u  reason: collision with root package name */
    private static final int f48221u = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_12_1;

    /* renamed from: v  reason: collision with root package name */
    private static final int f48222v = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_13_1;

    /* renamed from: w  reason: collision with root package name */
    private static final int f48223w = c.C0348c.mp_iot_svg_wireinguide_common_wsd_14;

    /* renamed from: x  reason: collision with root package name */
    private static final int f48224x = c.C0348c.mp_iot_svg_wireinguide_outlet_wsd_17_k_1;

    /* renamed from: y  reason: collision with root package name */
    private static final int f48225y = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_9_2;

    /* renamed from: z  reason: collision with root package name */
    private static final int f48226z = c.C0348c.mp_iot_svg_wireinguide_outlet_wso_10_2;

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f48227f;

    private Fragment g() {
        return WireInGuideDeadEndFragment.u1(new IoTPageViewModel.b().U(1).q0(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_ground_wire_required).T(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_ground_wire_required_msg).d0(c.i.mp_iot_quicksetup_smart_switch_button_exit_setup).i0(c.i.mp_iot_common_check_again).J(f48218r).K(c.b.iot_onboarding_bg_image_mask_color).I());
    }

    private Fragment h() {
        return WireInGuideDeadEndFragment.u1(new IoTPageViewModel.b().U(1).q0(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_ground_wire_required).T(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_ground_wire_required_msg).d0(c.i.mp_iot_quicksetup_smart_switch_button_exit_setup).i0(c.i.mp_iot_common_check_again).J(f48225y).K(c.b.iot_onboarding_bg_image_mask_color).I());
    }

    private Fragment i() {
        return CommonModalBaseFragment.v1(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_safety_info_title).P(c.f.mp_iot_layout_iot_wire_in_guide_safety_info_plug).I(), c.f.mp_iot_fragment_iot_onboarding_svg_template);
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> j(Context context) {
        Context context2 = context;
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_svg_template;
        DefaultPagerPageViewModel.b g10 = bVar.g(Integer.valueOf(i10));
        IoTPageViewModel.b J = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_get_started).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_get_started_detail).d0(c.k.quicksetup_smart_switch_kc_obd_install_start_btn_text_lower).V(c.i.mp_iot_quicksetup_smart_switch_tws_lets_start_subtext).J(f48209i);
        int i11 = c.b.iot_onboarding_bg_image_mask_color;
        DefaultPagerPageViewModel.b j10 = g10.j(J.K(i11).I());
        a.b bVar2 = new a.b();
        PageAction pageAction = PageAction.NAVIGATE_MODAL_PAGE;
        arrayList.add(j10.i(bVar2.h(new PageNavigationAction(pageAction, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41837d)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_switched_outlets).T(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_switched_outlets_msg).d0(c.i.mp_iot_quicksetup_smart_switch_button_understand).J(f48210j).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_gather_your_tool).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_gather_your_tool_detail).d0(c.k.common_ready).J(f48211k).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g11 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q02 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_off_power);
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        b.a aVar = new b.a();
        int i12 = b.e.tpds_red;
        com.tplink.apps.extensions.spannable.b a10 = aVar.f(Integer.valueOf(i12)).g(1).a();
        int i13 = c.i.mp_iot_quicksetup_smart_switch_kp200_qig_turn_off_power_msg;
        int i14 = c.i.mp_iot_quicksetup_wire_in_guide_turn_it_off;
        arrayList.add(g11.j(q02.S(H.d(context2, a10, context2.getString(i13, new Object[]{context2.getString(i14)}), context2.getString(i14))).d0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_my_power_is_off).J(f48212l).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g12 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b T = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_remove_wallplate).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_remove_wallplate_detail);
        int i15 = c.k.common_next;
        arrayList.add(g12.j(T.d0(i15).J(f48213m).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_expose_your_outlet_wiring).T(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_expose_your_outlet_wiring_msg).d0(i15).J(f48214n).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_power).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_power_detail).d0(i15).J(f48215o).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b j11 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_choose_smart_outlet_type).T(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_choose_smart_outlet_type_msg).d0(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_outlet_type_one).i0(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_outlet_type_two).J(f48216p).K(i11).I());
        a.b bVar3 = new a.b();
        PageAction pageAction2 = PageAction.NAVIGATE_JUMP;
        arrayList.add(j11.i(bVar3.k(new PageNavigationAction(pageAction2, new PageNavigationData(14))).f().c()).e());
        DefaultPagerPageViewModel.b g13 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar4 = new IoTPageViewModel.b();
        int i16 = c.i.mp_iot_quicksetup_smart_switch_kp200_qig_do_you_have_a_ground_wire;
        IoTPageViewModel.b q03 = bVar4.q0(i16);
        int i17 = c.i.mp_iot_quicksetup_smart_switch_kp200_qig_do_you_have_a_ground_wire_msg;
        IoTPageViewModel.b T2 = q03.T(i17);
        int i18 = c.k.common_yes;
        IoTPageViewModel.b d02 = T2.d0(i18);
        int i19 = c.k.common_no;
        int i20 = i12;
        arrayList.add(g13.j(d02.i0(i19).J(f48225y).K(i11).I()).i(new a.b().k(new PageNavigationAction(pageAction, f48208h)).f().c()).e());
        DefaultPagerPageViewModel.b g14 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar5 = new IoTPageViewModel.b();
        int i21 = c.i.mp_iot_quicksetup_smart_switch_kp200_qig_identify_line_and_neutral_wires;
        IoTPageViewModel.b q04 = bVar5.q0(i21);
        int i22 = c.i.mp_iot_quicksetup_smart_switch_kp200_qig_identify_line_and_neutral_wires_msg;
        arrayList.add(g14.j(q04.T(i22).d0(i15).J(f48226z).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g15 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar6 = new IoTPageViewModel.b();
        int i23 = c.i.mp_iot_quicksetup_smart_switch_tws_disconnect_wire_title;
        int i24 = i23;
        arrayList.add(g15.j(bVar6.q0(i23).T(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_disconnect_wires_detail).d0(i15).J(A).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g16 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar7 = new IoTPageViewModel.b();
        int i25 = c.i.mp_iot_quicksetup_smart_switch_tws_connect_wires_title;
        int i26 = i25;
        arrayList.add(g16.j(bVar7.q0(i25).T(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_connect_the_wires_type_two_msg).d0(i15).J(B).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g17 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar8 = new IoTPageViewModel.b();
        int i27 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_wires;
        int i28 = i27;
        arrayList.add(g17.j(bVar8.q0(i27).T(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_double_check_wires_detail).d0(i15).J(C).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g18 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar9 = new IoTPageViewModel.b();
        int i29 = c.i.mp_iot_quicksetup_smart_switch_kp200_qig_install_smart_outlet;
        IoTPageViewModel.b q05 = bVar9.q0(i29);
        int i30 = i29;
        int i31 = c.i.mp_iot_quicksetup_smart_switch_kp200_qig_install_smart_outlet_msg;
        int i32 = i31;
        arrayList.add(g18.j(q05.T(i31).d0(i15).J(D).K(i11).I()).i(new a.b().i(new PageNavigationAction(pageAction2, new PageNavigationData(22))).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i16).T(i17).d0(i18).i0(i19).J(f48217q).K(i11).I()).i(new a.b().k(new PageNavigationAction(pageAction, "MODAL_SCREEN_DEAD_END")).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_ground_wire).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_ground_wire_detail).d0(i15).J(f48219s).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i21).T(i22).d0(i15).J(f48220t).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g19 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q06 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_wires);
        com.tplink.apps.extensions.spannable.a H2 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a11 = new b.a().f(Integer.valueOf(c.b.dark_gray)).g(1).a();
        int i33 = c.i.mp_iot_quicksetup_smart_switch_kp200_qig_label_the_wires_msg;
        int i34 = c.i.mp_iot_quicksetup_smart_switch_kp200_qig_line_wires_highlighted;
        Context context3 = context;
        int i35 = c.i.mp_iot_quicksetup_smart_switch_kp200_qig_neutral_wires_highlighted;
        arrayList.add(g19.j(q06.S(H2.d(context3, a11, context3.getString(i33, new Object[]{context3.getString(i34), context3.getString(i35)}), context3.getString(i34), context3.getString(i35))).d0(i15).J(f48221u).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i24).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_disconnect_wires_detail).d0(i15).J(f48222v).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i26).T(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_connect_the_wires_msg).d0(i15).J(G).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i28).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_wires_detail).d0(i15).J(f48223w).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i30).T(i32).d0(i15).J(f48224x).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g20 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q07 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_on_power);
        com.tplink.apps.extensions.spannable.a H3 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a12 = new b.a().f(Integer.valueOf(i20)).g(1).a();
        int i36 = c.i.mp_iot_quicksetup_smart_switch_kp200_qig_turn_on_power_msg;
        int i37 = c.i.mp_iot_quicksetup_smart_switch_turn_on_circuit_breaker;
        arrayList.add(g20.j(q07.S(H3.e(context3, a12, context3.getString(i36, new Object[]{context3.getString(i37)}), context3.getString(i37))).d0(c.i.mp_iot_quicksetup_smart_switch_button_my_power_is_on).J(E).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_attach_wallplate).T(c.i.mp_iot_quicksetup_smart_plug_kp200_qig_attach_the_wallplate).d0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_connect_to_wifi).i0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_connect_later).J(F).K(i11).I()).i(new a.b().k(new PageNavigationAction(PageAction.EXIT)).f().c()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> j10 = j(context);
        this.f48227f = j10;
        return j10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f48227f;
    }

    public Fragment c(Context context, String str) {
        if (com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41837d.equals(str)) {
            return i();
        }
        if (f48208h.equals(str)) {
            return h();
        }
        if ("MODAL_SCREEN_DEAD_END".equals(str)) {
            return g();
        }
        return null;
    }
}
