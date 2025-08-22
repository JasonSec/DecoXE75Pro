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

public class d extends a {

    /* renamed from: g  reason: collision with root package name */
    private static final int f48322g = c.C0348c.mp_iot_bitmap_wifi_switch_install_get_started_s500;

    /* renamed from: h  reason: collision with root package name */
    private static final int f48323h = c.h.mp_iot_ill_wifi_switch_install_check_wifi_strength;

    /* renamed from: i  reason: collision with root package name */
    private static final int f48324i = c.h.mp_iot_ill_wifi_switch_install_gather_tools;

    /* renamed from: j  reason: collision with root package name */
    private static final int f48325j = c.h.mp_iot_ill_wifi_switch_install_remove_the_wallplate;

    /* renamed from: k  reason: collision with root package name */
    private static final int f48326k = c.h.mp_iot_ill_wifi_switch_install_expose_switch_wiring;

    /* renamed from: l  reason: collision with root package name */
    private static final int f48327l = c.h.mp_iot_ill_wifi_switch_install_double_check_power;

    /* renamed from: m  reason: collision with root package name */
    private static final int f48328m = c.h.mp_iot_ill_wifi_switch_install_do_you_have_neutral_wires;

    /* renamed from: n  reason: collision with root package name */
    private static final int f48329n = c.h.mp_iot_ill_wifi_switch_install_neutral_required;

    /* renamed from: o  reason: collision with root package name */
    private static final int f48330o = c.h.mp_iot_ill_wifi_switch_install_label_the_neutral_wires;

    /* renamed from: p  reason: collision with root package name */
    private static final int f48331p = c.h.mp_iot_ill_wifi_switch_install_do_you_have_ground_wire;

    /* renamed from: q  reason: collision with root package name */
    private static final int f48332q = c.h.mp_iot_ill_wifi_switch_install_label_the_ground_wire;

    /* renamed from: r  reason: collision with root package name */
    private static final int f48333r = c.h.mp_iot_ill_wifi_switch_install_label_line_load_wires;

    /* renamed from: s  reason: collision with root package name */
    private static final int f48334s = c.h.mp_iot_ill_wifi_switch_install_disconnect_the_wires;

    /* renamed from: t  reason: collision with root package name */
    private static final int f48335t = c.h.mp_iot_ill_wifi_switch_install_connect_the_wires_s500;

    /* renamed from: u  reason: collision with root package name */
    private static final int f48336u = c.C0348c.mp_iot_bitmap_wifi_switch_install_double_check_wires;

    /* renamed from: v  reason: collision with root package name */
    private static final int f48337v = c.h.mp_iot_ill_wifi_switch_install_install_smart_switch_s500;

    /* renamed from: w  reason: collision with root package name */
    private static final int f48338w = c.h.mp_iot_ill_wifi_switch_install_attach_the_wallplate_s500;

    /* renamed from: x  reason: collision with root package name */
    private static final String f48339x = "pag/iotonboarding/wifi_switch_install_guide_turn_off_power.pag";

    /* renamed from: y  reason: collision with root package name */
    private static final String f48340y = "pag/iotonboarding/wifi_switch_install_guide_turn_on_power.pag";

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f48341f;

    private Fragment g() {
        return WireInGuideDeadEndFragment.u1(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs200_hs220_qig_neutral_required).T(c.i.mp_iot_quicksetup_smart_switch_tws_deadend_desc).d0(c.i.mp_iot_quicksetup_smart_switch_button_exit_setup).i0(c.i.mp_iot_common_check_again).L(f48329n).N(c.b.iot_onboarding_bg_image_mask_color).I());
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> h(Context context) {
        Context context2 = context;
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_svg_template;
        DefaultPagerPageViewModel.b g10 = bVar.g(Integer.valueOf(i10));
        IoTPageViewModel.b L = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_get_started).T(c.i.mp_iot_quicksetup_smart_switch_get_started_detail).d0(c.k.quicksetup_smart_switch_kc_obd_install_start_btn_text_lower).L(f48322g);
        int i11 = c.b.iot_onboarding_bg_image_mask_color;
        arrayList.add(g10.j(L.N(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g11 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b T = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_wire_instructions_title_2).T(c.i.mp_iot_quicksetup_smart_switch_wire_instructions_desc_2_1);
        int i12 = c.k.common_next;
        arrayList.add(g11.j(T.d0(i12).L(f48323h).N(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_gather_your_tool).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_gather_your_tool_detail).d0(c.k.common_ready).L(f48324i).N(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b bVar2 = new DefaultPagerPageViewModel.b();
        int i13 = c.f.mp_iot_fragment_iot_onboarding_animation_template;
        DefaultPagerPageViewModel.b g12 = bVar2.g(Integer.valueOf(i13));
        IoTPageViewModel.b bVar3 = new IoTPageViewModel.b();
        int i14 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_off_power;
        IoTPageViewModel.b q02 = bVar3.q0(i14);
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        b.a aVar = new b.a();
        int i15 = b.e.tpds_red;
        com.tplink.apps.extensions.spannable.b a10 = aVar.f(Integer.valueOf(i15)).g(1).a();
        int i16 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_off_power_detail;
        int i17 = c.i.mp_iot_quicksetup_wire_in_guide_turn_it_off;
        int i18 = i14;
        IoTPageViewModel.b S = q02.S(H.d(context2, a10, context2.getString(i16, new Object[]{context2.getString(i17)}), context2.getString(i17)));
        int i19 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_my_power_is_off;
        arrayList.add(g12.j(S.d0(i19).a0(f48339x).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_remove_wallplate).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_remove_wallplate_detail).d0(i12).L(f48325j).N(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_expose_your_switch_wiring).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_expose_your_switch_wiring_detail).d0(i12).L(f48326k).N(i11).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_power).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_power_detail).d0(i12).L(f48327l).N(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g13 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b T2 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_do_you_have_neutral_wires).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_do_you_have_neutral_wires_detail);
        int i20 = c.k.common_yes;
        IoTPageViewModel.b d02 = T2.d0(i20);
        int i21 = c.k.common_no;
        DefaultPagerPageViewModel.b j10 = g13.j(d02.i0(i21).L(f48328m).N(i11).I());
        a.b bVar4 = new a.b();
        PageAction pageAction = PageAction.NAVIGATE_MODAL_PAGE;
        String str = f48339x;
        arrayList.add(j10.i(bVar4.k(new PageNavigationAction(pageAction, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41836c)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_neutral_wires).T(c.i.mp_iot_quicksetup_smart_switch_label_neutral_wires_detail).d0(i12).L(f48330o).N(i11).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b j11 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_do_you_have_ground_wire).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_do_you_have_ground_wire_detail).d0(i20).i0(i21).L(f48331p).N(i11).I());
        a.b bVar5 = new a.b();
        PageAction pageAction2 = PageAction.NAVIGATE_JUMP;
        arrayList.add(j11.i(bVar5.k(new PageNavigationAction(pageAction2, new PageNavigationData(11))).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_ground_wire).T(c.i.mp_iot_quicksetup_smart_switch_label_ground_wire).d0(i12).L(f48332q).N(i11).I()).i(new a.b().i(new PageNavigationAction(pageAction2, new PageNavigationData(13))).f().c()).e());
        DefaultPagerPageViewModel.b g14 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i13));
        IoTPageViewModel.b bVar6 = new IoTPageViewModel.b();
        int i22 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_turn_on_power;
        IoTPageViewModel.b q03 = bVar6.q0(i22);
        com.tplink.apps.extensions.spannable.a H2 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a11 = new b.a().f(Integer.valueOf(i15)).g(1).a();
        int i23 = c.i.mp_iot_quicksetup_smart_switch_qig_turn_power_off_details;
        int i24 = i22;
        int i25 = c.i.mp_iot_quicksetup_smart_switch_turn_on_the_circuit_highlighted;
        int i26 = i11;
        arrayList.add(g14.j(q03.S(H2.e(context2, a11, context2.getString(i23, new Object[]{context2.getString(i25)}), context2.getString(i25))).d0(c.i.mp_iot_quicksetup_smart_switch_button_my_power_is_on).a0(f48340y).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g15 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i13));
        IoTPageViewModel.b q04 = new IoTPageViewModel.b().q0(i18);
        com.tplink.apps.extensions.spannable.a H3 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a12 = new b.a().f(Integer.valueOf(i15)).g(1).a();
        int i27 = c.i.mp_iot_quicksetup_smart_switch_turn_off_power_detail;
        int i28 = c.i.mp_iot_quicksetup_smart_switch_turn_off_power_highlight;
        String string = context2.getString(i27, new Object[]{context2.getString(i28)});
        String str2 = f48340y;
        arrayList.add(g15.j(q04.S(H3.d(context2, a12, string, context2.getString(i28))).d0(i19).a0(str).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g16 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b q05 = new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_wires);
        com.tplink.apps.extensions.spannable.a H4 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a13 = new b.a().f(Integer.valueOf(i15)).g(1).a();
        int i29 = c.i.mp_iot_quicksetup_smart_switch_hs220_qig_label_wires_detail;
        int i30 = c.i.mp_iot_quicksetup_smart_dimmer_hs220_qig_turn_power_off_highlighted;
        IoTPageViewModel.b L2 = q05.S(H4.d(context2, a13, context2.getString(i29, new Object[]{context2.getString(i30)}), context2.getString(i30))).d0(i12).L(f48333r);
        int i31 = i26;
        arrayList.add(g16.j(L2.N(i31).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_tws_disconnect_wire_title).T(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_disconnect_wires_detail).d0(i12).L(f48334s).N(i31).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_tws_connect_wires_title).T(c.i.mp_iot_quicksetup_smart_switch_disconnect_wires_detail).d0(i12).L(f48335t).N(i31).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_double_check_wires).T(c.i.mp_iot_quicksetup_smart_switch_kp200_qig_double_check_wires_detail).d0(i12).L(f48336u).N(i31).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs200_qig_install_smart_switch).T(c.i.mp_iot_quicksetup_smart_switch_install_smart_switch_detail).d0(i12).L(f48337v).N(i31).I()).i(new a.b().f().c()).e());
        DefaultPagerPageViewModel.b g17 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i13));
        IoTPageViewModel.b q06 = new IoTPageViewModel.b().q0(i24);
        com.tplink.apps.extensions.spannable.a H5 = com.tplink.apps.extensions.spannable.a.H();
        com.tplink.apps.extensions.spannable.b a14 = new b.a().f(Integer.valueOf(i15)).g(1).a();
        int i32 = c.i.mp_iot_quicksetup_smart_switch_turn_on_power_detail;
        int i33 = c.i.mp_iot_quicksetup_smart_switch_turn_on_circuit_breaker;
        arrayList.add(g17.j(q06.S(H5.e(context2, a14, context2.getString(i32, new Object[]{context2.getString(i33)}), context2.getString(i33))).d0(i12).a0(str2).I()).i(new a.b().f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_attach_wallplate).T(c.i.mp_iot_quicksetup_smart_switch_hs200_qig_attach_wallplate_detail).d0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_connect_to_wifi).i0(c.i.mp_iot_quicksetup_smart_switch_hs220_qig_connect_later).L(f48338w).N(i31).I()).i(new a.b().k(new PageNavigationAction(PageAction.EXIT)).f().c()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> h10 = h(context);
        this.f48341f = h10;
        return h10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f48341f;
    }

    public Fragment c(Context context, String str) {
        if (com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41836c.equals(str)) {
            return g();
        }
        return null;
    }
}
