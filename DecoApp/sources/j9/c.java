package j9;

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

public class c extends a {
    private static final int A = c.C0348c.mp_iot_svg_wireinguide_common_connect_the_wires_b_ks200m;

    /* renamed from: g  reason: collision with root package name */
    private static final int f48301g = c.C0348c.mp_iot_svg_wireinguide_switchs_motion_get_started;

    /* renamed from: h  reason: collision with root package name */
    private static final int f48302h = c.C0348c.mp_iot_svg_wireinguide_switchs_check_wifi_strength;

    /* renamed from: i  reason: collision with root package name */
    private static final int f48303i = c.C0348c.mp_iot_svg_wireinguide_common_wsd_01;

    /* renamed from: j  reason: collision with root package name */
    private static final int f48304j = c.C0348c.mp_iot_svg_wireinguide_common_wsd_02;

    /* renamed from: k  reason: collision with root package name */
    private static final int f48305k = c.C0348c.mp_iot_svg_wireinguide_common_wsd_03;

    /* renamed from: l  reason: collision with root package name */
    private static final int f48306l = c.C0348c.mp_iot_svg_wireinguide_common_wsd_04;

    /* renamed from: m  reason: collision with root package name */
    private static final int f48307m = c.C0348c.mp_iot_svg_wireinguide_common_wsd_05;

    /* renamed from: n  reason: collision with root package name */
    private static final int f48308n = c.C0348c.mp_iot_svg_wireinguide_common_wsd_06_1;

    /* renamed from: o  reason: collision with root package name */
    private static final int f48309o = c.C0348c.mp_iot_svg_wireinguide_common_wsd_06_2;

    /* renamed from: p  reason: collision with root package name */
    private static final int f48310p = c.C0348c.mp_iot_svg_wireinguide_common_wsd_07;

    /* renamed from: q  reason: collision with root package name */
    private static final int f48311q = c.C0348c.mp_iot_svg_wireinguide_common_wsd_08;

    /* renamed from: r  reason: collision with root package name */
    private static final int f48312r = c.C0348c.mp_iot_svg_wireinguide_common_wsd_09;

    /* renamed from: s  reason: collision with root package name */
    private static final int f48313s = c.C0348c.mp_iot_svg_wireinguide_switchs_label_line_load;

    /* renamed from: t  reason: collision with root package name */
    private static final int f48314t = c.C0348c.mp_iot_svg_wireinguide_switchs_disconnect_wires_a;

    /* renamed from: u  reason: collision with root package name */
    private static final int f48315u = c.C0348c.mp_iot_svg_wireinguide_switchs_disconnect_wires_b;

    /* renamed from: v  reason: collision with root package name */
    private static final int f48316v = c.C0348c.mp_iot_svg_wireinguide_common_wsd_14;

    /* renamed from: w  reason: collision with root package name */
    private static final int f48317w = c.C0348c.mp_iot_svg_wireinguide_switchs_motion_install_switch;

    /* renamed from: x  reason: collision with root package name */
    private static final int f48318x = c.C0348c.mp_iot_svg_wireinguide_common_wsd_16;

    /* renamed from: y  reason: collision with root package name */
    private static final int f48319y = c.C0348c.mp_iot_svg_wireinguide_switchs_motion_attach_wall_plate;

    /* renamed from: z  reason: collision with root package name */
    private static final int f48320z = c.C0348c.mp_iot_svg_wireinguide_switchs_motion_connect_the_wires_a;

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f48321f;

    private Fragment g() {
        return WireInGuideDeadEndFragment.u1(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs200_hs220_qig_neutral_required).T(c.i.mp_iot_quicksetup_smart_switch_tws_deadend_desc).d0(c.i.mp_iot_quicksetup_smart_switch_button_exit_setup).i0(c.i.mp_iot_common_check_again).J(f48309o).K(c.b.iot_onboarding_bg_image_mask_color).I());
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> h(Context context) {
        Context context2 = context;
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_svg_template;
        DefaultPagerPageViewModel.b g10 = bVar.g(Integer.valueOf(i10));
        IoTPageViewModel.b J = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_get_started).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_get_started_detail).d0(c.k.quicksetup_smart_switch_kc_obd_install_start_btn_text_lower).J(f48301g);
        int i11 = c.b.iot_onboarding_bg_image_mask_color;
        arrayList.add(g10.j(J.K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g11 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b T = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_wire_instructions_title_2).T(c.i.mp_iot_quicksetup_smart_switch_wire_instructions_desc_2_1);
        int i12 = c.k.common_next;
        arrayList.add(g11.j(T.d0(i12).J(f48302h).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_gather_your_tool).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_gather_your_tool_detail).d0(c.k.common_ready).J(f48303i).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g12 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q02 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_off_power);
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        b.a aVar = new b.a();
        int i13 = b.e.tpds_red;
        com.tplink.apps.extensions.spannable.b a10 = aVar.f(Integer.valueOf(i13)).g(1).a();
        int i14 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_off_power_detail;
        int i15 = c.i.mp_iot_quicksetup_wire_in_guide_turn_it_off;
        arrayList.add(g12.j(q02.S(H.d(context2, a10, context2.getString(i14, new Object[]{context2.getString(i15)}), context2.getString(i15))).d0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_my_power_is_off).J(f48304j).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_remove_wallplate).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_remove_wallplate_detail).d0(i12).J(f48305k).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_expose_your_switch_wiring).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_expose_your_switch_wiring_detail).d0(i12).J(f48306l).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_power).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_power_detail).d0(i12).J(f48307m).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g13 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b T2 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_do_you_have_neutral_wires).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_do_you_have_neutral_wires_detail);
        int i16 = c.k.common_yes;
        IoTPageViewModel.b d02 = T2.d0(i16);
        int i17 = c.k.common_no;
        arrayList.add(g13.j(d02.i0(i17).J(f48308n).K(i11).I()).i(new a.b().k(new PageNavigationAction(PageAction.NAVIGATE_MODAL_PAGE, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41836c)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_neutral_wires).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_neutral_wires_detail).d0(i12).J(f48310p).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b j10 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_do_you_have_ground_wire).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_do_you_have_ground_wire_detail).d0(i16).i0(i17).J(f48311q).K(i11).I());
        a.b bVar2 = new a.b();
        PageAction pageAction = PageAction.NAVIGATE_JUMP;
        arrayList.add(j10.i(bVar2.k(new PageNavigationAction(pageAction, new PageNavigationData(14))).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_ground_wire).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_ground_wire_detail).d0(i12).J(f48312r).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g14 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar3 = new IoTPageViewModel.b();
        int i18 = c.i.mp_iot_quicksetup_smart_switch_identity_and_label_the_live_load_wires_title;
        IoTPageViewModel.b q03 = bVar3.q0(i18);
        int i19 = c.i.mp_iot_quicksetup_smart_switch_identity_and_label_the_live_load_wires_detail;
        IoTPageViewModel.b d03 = q03.T(i19).d0(i12);
        int i20 = f48313s;
        arrayList.add(g14.j(d03.J(i20).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g15 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar4 = new IoTPageViewModel.b();
        int i21 = c.i.mp_iot_quicksetup_smart_switch_tws_disconnect_wire_title;
        IoTPageViewModel.b q04 = bVar4.q0(i21);
        int i22 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_disconnect_wires_detail;
        int i23 = i16;
        arrayList.add(g15.j(q04.T(i22).d0(i12).J(f48314t).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g16 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b bVar5 = new IoTPageViewModel.b();
        int i24 = c.i.mp_iot_quicksetup_smart_switch_tws_connect_wires_title;
        IoTPageViewModel.b q05 = bVar5.q0(i24);
        int i25 = c.i.mp_iot_quicksetup_smart_switch_hs200_qig_disconnect_wires_detail;
        arrayList.add(g16.j(q05.T(i25).d0(i12).J(f48320z).K(i11).I()).i(new a.b().i(new PageNavigationAction(pageAction, new PageNavigationData(17))).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i18).T(i19).d0(i12).J(i20).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i21).T(i22).d0(i12).J(f48315u).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(i24).T(i25).d0(i12).J(A).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_wires).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_wires_detail).d0(i12).J(f48316v).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs200_qig_install_smart_switch).T(c.i.mp_iot_quicksetup_smart_switch_hs200_qig_install_smart_switch_detail).d0(i12).J(f48317w).K(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g17 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q06 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_on_power);
        com.tplink.apps.extensions.spannable.a H2 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a11 = new b.a().f(Integer.valueOf(i13)).g(1).a();
        int i26 = c.i.mp_iot_quicksetup_smart_switch_hs200_qig_turn_on_power_detail;
        int i27 = c.i.mp_iot_quicksetup_smart_switch_turn_on_circuit_breaker;
        Context context3 = context;
        arrayList.add(g17.j(q06.S(H2.e(context3, a11, context3.getString(i26, new Object[]{context3.getString(i27)}), context3.getString(i27))).d0(i23).J(f48318x).K(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_attach_wallplate).T(c.i.mp_iot_quicksetup_smart_switch_hs200_qig_attach_wallplate_detail).d0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_connect_to_wifi).i0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_connect_later).J(f48319y).K(i11).I()).i(new a.b().k(new PageNavigationAction(PageAction.EXIT)).f().c()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> h10 = h(context);
        this.f48321f = h10;
        return h10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f48321f;
    }

    public Fragment c(Context context, String str) {
        if (com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41836c.equals(str)) {
            return g();
        }
        return null;
    }
}
