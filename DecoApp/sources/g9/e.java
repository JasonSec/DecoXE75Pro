package g9;

import android.content.Context;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.extensions.spannable.TPSpannableStringBuilder;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageTipViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.a;
import java.util.ArrayList;
import java.util.List;
import pb.b;

public class e extends a {

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f47773f;

    /* renamed from: g  reason: collision with root package name */
    private IoTOnboardingDeviceModel f47774g;

    public e(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f47774g = ioTOnboardingDeviceModel;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g(Context context) {
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_svg_template;
        DefaultPagerPageViewModel.b g10 = bVar.g(Integer.valueOf(i10));
        IoTPageViewModel.b L = new IoTPageViewModel.b().q0(this.f47774g.getBeginTitleTextRes()).T(this.f47774g.getBeginContentTextRes()).L(this.f47774g.getBeginBackgroundImage());
        int i11 = c.b.iot_onboarding_bg_image_mask_color;
        DefaultPagerPageViewModel.b j10 = g10.j(L.N(i11).d0(this.f47774g.getBeginPrimaryButtonTextRes()).V(this.f47774g.getBeginLinkTextRes()).I());
        a.b i12 = new a.b().g(new PageNavigationAction(PageAction.EXIT)).i(new PageNavigationAction(PageAction.NAVIGATE_MODAL_PAGE, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41834a));
        PageAction pageAction = PageAction.NAVIGATE_FORWARD;
        arrayList.add(j10.i(i12.h(new PageNavigationAction(pageAction)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(this.f47774g.getCheckStatusTitleTextRes()).T(this.f47774g.getCheckStatusTipsTextRes()).S(new TPSpannableStringBuilder(context.getString(this.f47774g.getCheckStatusTipsTextRes(), new Object[]{context.getString(this.f47774g.getSpannableDeviceModelName())}))).M(this.f47774g.getCheckStatusTapoForegroundImageRes()).L(this.f47774g.getCheckStatusTapoBackgroundImageRes()).N(i11).f0(this.f47774g.getCheckStatusPrimaryButtonTextRes()).V(this.f47774g.getCheckStatusLinkTextRes()).I()).i(new a.b().g(new PageNavigationAction(PageAction.NAVIGATE_BACKWARD)).j(new PageNavigationAction(PageAction.FINISH)).h(new PageNavigationAction(pageAction)).f().c()).e());
        DefaultPagerPageViewModel.b g11 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b n02 = new IoTPageViewModel.b().q0(this.f47774g.getResetTitleTextRes()).n0(this.f47774g.getResetTipContentViewId());
        IoTPageTipViewModel.b bVar2 = new IoTPageTipViewModel.b();
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        String string = context.getString(c.i.mp_iot_tapo_plug_reset_first_tip_title);
        int i13 = c.f.mp_shape_circle_color_text_primary_dp_6;
        arrayList.add(g11.j(n02.o0(bVar2.k(H.G(context, string, i13, true)).i(new TPSpannableStringBuilder(context.getString(c.i.mp_iot_common_wrap_placeholder_new_line, new Object[]{context.getString(c.i.mp_iot_tapo_switch_reset_first_tip), context.getString(c.i.mp_iot_tapo_plug_reset_first_tip)}))).n(com.tplink.apps.extensions.spannable.a.H().G(context, context.getString(c.i.mp_iot_tapo_plug_reset_second_tip_title), i13, true)).l(new TPSpannableStringBuilder(com.tplink.apps.extensions.spannable.a.H().h(context, c.i.mp_iot_tapo_switch_reset_second_tip, context.getString(c.i.mp_iot_tapo_switch_reset), (String) null, 0, b.e.tpds_red))).h()).L(this.f47774g.getResetTapoBackgroundImageRes()).N(i11).I()).i(new a.b().f().c()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g(context);
        this.f47773f = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f47773f;
    }
}
