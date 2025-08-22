package g9;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CommonModalBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageTipViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import java.util.ArrayList;
import java.util.List;

public class a extends com.tplink.apps.feature.smart.onboarding.view.template.pager.a {

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f47765f;

    /* renamed from: g  reason: collision with root package name */
    private final IoTOnboardingDeviceModel f47766g;

    public a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f47766g = ioTOnboardingDeviceModel;
    }

    private Fragment g() {
        return CommonModalBaseFragment.v1(new IoTPageViewModel.b().q0(this.f47766g.getBeginHelpTitleTextRes()).P(this.f47766g.getBeginHelpContentViewId()).I(), c.f.mp_iot_fragment_iot_onboarding_svg_template);
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> h(Context context) {
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_svg_template;
        arrayList.add(bVar.g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(this.f47766g.getBeginTitleTextRes()).T(this.f47766g.getBeginContentTextRes()).L(this.f47766g.getBeginImageRes()).d0(this.f47766g.getBeginPrimaryButtonTextRes()).V(this.f47766g.getBeginLinkTextRes()).I()).i(new a.b().g(new PageNavigationAction(PageAction.EXIT)).h(new PageNavigationAction(PageAction.NAVIGATE_MODAL_PAGE, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41837d)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(this.f47766g.getCheckStatusTitleTextRes()).T(this.f47766g.getCheckStatusTipsTextRes()).L(this.f47766g.getCheckStatusTapoBackgroundImageRes()).M(this.f47766g.getCheckStatusTapoForegroundImageRes()).f0(this.f47766g.getCheckStatusPrimaryButtonTextRes()).V(this.f47766g.getCheckStatusLinkTextRes()).I()).i(new a.b().j(new PageNavigationAction(PageAction.FINISH)).h(new PageNavigationAction(PageAction.NAVIGATE_FORWARD)).f().c()).e());
        DefaultPagerPageViewModel.b g10 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10));
        IoTPageViewModel.b n02 = new IoTPageViewModel.b().q0(this.f47766g.getResetTitleTextRes()).n0(this.f47766g.getResetTipContentViewId());
        IoTPageTipViewModel.b o10 = new IoTPageTipViewModel.b().o(c.i.mp_iot_trouble_shooting_do_the_following);
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        String string = context.getString(c.i.mp_iot_tapo_bulb_reset_first_tips_v2);
        int i11 = c.f.mp_shape_circle_color_text_primary_dp_6;
        arrayList.add(g10.j(n02.o0(o10.i(H.G(context, string, i11, true)).l(com.tplink.apps.extensions.spannable.a.H().G(context, String.format(context.getString(c.i.mp_iot_tapo_bulb_reset_second_tip_v2), new Object[]{4}), i11, true)).h()).L(this.f47766g.getResetTapoBackgroundImageRes()).M(this.f47766g.getResetTapoForegroundImageRes()).I()).i(new a.b().f().c()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> h10 = h(context);
        this.f47765f = h10;
        return h10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f47765f;
    }

    public Fragment c(Context context, String str) {
        if (str.equals(com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41837d)) {
            return g();
        }
        return null;
    }
}
