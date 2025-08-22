package e9;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.design.view.flow.template.page.PagerPageFragment;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CommonModalBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CustomAnimationViewPagerFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.PagerStaticPageFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.a;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class d extends a {

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f47073f;

    /* renamed from: g  reason: collision with root package name */
    private final IoTOnboardingDeviceModel f47074g;

    public d(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f47074g = ioTOnboardingDeviceModel;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_animation_template)).f(CustomAnimationViewPagerFragment.class.getName()).j(new IoTPageViewModel.b().q0(this.f47074g.getCheckStatusTitleTextRes()).T(this.f47074g.getCheckStatusTipsTextRes()).X(this.f47074g.getCheckStatusAnimationFilePath()).f0(this.f47074g.getCheckStatusPrimaryButtonTextRes()).V(this.f47074g.getCheckStatusLinkTextRes()).I()).i(new a.b().g(new PageNavigationAction(PageAction.EXIT)).j(new PageNavigationAction(PageAction.FINISH)).h(new PageNavigationAction(PageAction.NAVIGATE_MODAL_PAGE, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41838e)).f().c()).e());
        return arrayList;
    }

    private Fragment h() {
        return CommonModalBaseFragment.v1(new IoTPageViewModel.b().q0(this.f47074g.getResetTitleTextRes()).T(this.f47074g.getResetTipsTextRes()).X(this.f47074g.getResetAnimationFilePath()).f0(this.f47074g.getResetPrimaryButtonTextRes()).I(), c.f.mp_iot_fragment_iot_onboarding_animation_template);
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g();
        this.f47073f = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f47073f;
    }

    public Fragment c(Context context, String str) {
        if (com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41838e.equals(str)) {
            return h();
        }
        return null;
    }

    @NotNull
    /* renamed from: f */
    public PagerPageFragment<IoTPageViewModel> e(FragmentManager fragmentManager, DefaultPagerPageViewModel<IoTPageViewModel> defaultPagerPageViewModel) {
        return (defaultPagerPageViewModel.h() == null || !defaultPagerPageViewModel.h().contains(CustomAnimationViewPagerFragment.class.getName())) ? PagerStaticPageFragment.v1(defaultPagerPageViewModel) : CustomAnimationViewPagerFragment.D1(defaultPagerPageViewModel, this.f47074g.getCheckStatusAnimationFilePath(), this.f47074g.getCheckStatusBlinkingAnimationFilePath());
    }
}
