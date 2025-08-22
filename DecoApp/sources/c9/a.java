package c9;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CommonModalBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import java.util.ArrayList;
import java.util.List;

public class a extends com.tplink.apps.feature.smart.onboarding.view.template.pager.a {

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f35587f;

    /* renamed from: g  reason: collision with root package name */
    private final IoTOnboardingDeviceModel f35588g;

    public a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f35588g = ioTOnboardingDeviceModel;
    }

    private Fragment g() {
        return CommonModalBaseFragment.v1(new IoTPageViewModel.b().q0(this.f35588g.getBeginHelpTitleTextRes()).P(this.f35588g.getBeginHelpContentViewId()).I(), c.f.mp_iot_fragment_iot_onboarding_svg_template);
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> h() {
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b j10 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_svg_template)).j(new IoTPageViewModel.b().q0(this.f35588g.getBeginTitleTextRes()).T(this.f35588g.getBeginContentTextRes()).J(this.f35588g.getBeginBackgroundImage()).K(this.f35588g.getBeginBackgroundImageTintRes()).d0(this.f35588g.getBeginPrimaryButtonTextRes()).V(this.f35588g.getBeginLinkTextRes()).I());
        a.b g10 = new a.b().g(new PageNavigationAction(PageAction.EXIT));
        PageAction pageAction = PageAction.NAVIGATE_MODAL_PAGE;
        arrayList.add(j10.i(g10.h(new PageNavigationAction(pageAction, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41837d)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_animation_template)).j(new IoTPageViewModel.b().q0(this.f35588g.getCheckStatusTitleTextRes()).T(this.f35588g.getCheckStatusTipsTextRes()).X(this.f35588g.getCheckStatusAnimationFilePath()).f0(this.f35588g.getCheckStatusPrimaryButtonTextRes()).V(this.f35588g.getCheckStatusLinkTextRes()).I()).i(new a.b().j(new PageNavigationAction(PageAction.FINISH)).h(new PageNavigationAction(pageAction, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41838e)).f().c()).e());
        return arrayList;
    }

    private Fragment i() {
        return CommonModalBaseFragment.u1(this.f35588g, new IoTPageViewModel.b().q0(this.f35588g.getResetTitleTextRes()).T(this.f35588g.getResetTipsTextRes()).X(this.f35588g.getResetAnimationFilePath()).f0(this.f35588g.getResetPrimaryButtonTextRes()).I(), c.f.mp_iot_fragment_iot_onboarding_animation_template);
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> h10 = h();
        this.f35587f = h10;
        return h10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f35587f;
    }

    public Fragment c(Context context, String str) {
        if (com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41837d.equals(str)) {
            return g();
        }
        if (com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41838e.equals(str)) {
            return i();
        }
        return null;
    }
}
