package g9;

import android.content.Context;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageTipViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.a;
import java.util.ArrayList;
import java.util.List;

public class b extends a {

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f47767f;

    /* renamed from: g  reason: collision with root package name */
    private final IoTOnboardingDeviceModel f47768g;

    public b(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f47768g = ioTOnboardingDeviceModel;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_svg_template)).j(new IoTPageViewModel.b().q0(this.f47768g.getBeginTitleTextRes()).T(this.f47768g.getBeginContentTextRes()).L(this.f47768g.getBeginImageRes()).d0(this.f47768g.getBeginPrimaryButtonTextRes()).I()).i(new a.b().g(new PageNavigationAction(PageAction.EXIT)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(h(this.f47768g))).j(new IoTPageViewModel.b().q0(this.f47768g.getCheckStatusTitleTextRes()).T(this.f47768g.getCheckStatusTipsTextRes()).l0(this.f47768g.getCheckStatusSecondTipsTextRes()).L(this.f47768g.getCheckStatusTapoBackgroundImageRes()).M(this.f47768g.getCheckStatusTapoForegroundImageRes()).f0(this.f47768g.getCheckStatusPrimaryButtonTextRes()).V(this.f47768g.getCheckStatusLinkTextRes()).O(this.f47768g.getCheckStatusAnimationFilePath()).I()).i(new a.b().j(new PageNavigationAction(PageAction.FINISH)).h(new PageNavigationAction(PageAction.NAVIGATE_FORWARD)).f().c()).e());
        DefaultPagerPageViewModel.b g10 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(k(this.f47768g)));
        IoTPageViewModel.b n02 = new IoTPageViewModel.b().q0(this.f47768g.getResetTitleTextRes()).n0(this.f47768g.getResetTipContentViewId());
        IoTPageTipViewModel.b bVar = new IoTPageTipViewModel.b();
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        String string = context.getString(j());
        int i10 = c.f.mp_shape_circle_color_text_primary_dp_6;
        arrayList.add(g10.j(n02.o0(bVar.k(H.G(context, string, i10, true)).j(i()).n(com.tplink.apps.extensions.spannable.a.H().G(context, context.getString(m()), i10, true)).m(l(this.f47768g)).h()).O(this.f47768g.getResetAnimationFilePath()).L(this.f47768g.getResetTapoBackgroundImageRes()).Q(this.f47768g.getRestDotTapoBackgroundImageRes()).R(this.f47768g.getResetDotTapoForegroundImageRes()).I()).i(new a.b().f().c()).e());
        return arrayList;
    }

    private int h(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        return IoTOnboardingDeviceModel.L900.equals(ioTOnboardingDeviceModel) ? c.f.mp_iot_fragment_iot_onboarding_svg_template : c.f.mp_iot_fragment_iot_onboarding_animation_template;
    }

    private int i() {
        return c.i.mp_iot_iot_light_strip_reset_first_tip;
    }

    private int j() {
        return c.i.mp_iot_iot_if_lights_are_off;
    }

    private int k(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        return IoTOnboardingDeviceModel.L900.equals(ioTOnboardingDeviceModel) ? c.f.mp_iot_fragment_iot_onboarding_svg_template : c.f.mp_iot_fragment_iot_onboarding_animation_template;
    }

    private int l(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        return IoTOnboardingDeviceModel.L900.equals(ioTOnboardingDeviceModel) ? c.i.mp_iot_iot_light_strip_obd_reset_hint_l900 : (IoTOnboardingDeviceModel.L920.equals(ioTOnboardingDeviceModel) || IoTOnboardingDeviceModel.L930.equals(ioTOnboardingDeviceModel)) ? c.i.mp_iot_iot_light_strip_obd_reset_hint_l920 : c.i.mp_iot_iot_light_strip_obd_reset_hint_l900;
    }

    private int m() {
        return c.i.mp_iot_iot_light_strip_reset_second_tip_title;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g(context);
        this.f47767f = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f47767f;
    }
}
