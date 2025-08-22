package f9;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.design.view.flow.template.page.PagerPageFragment;
import com.tplink.apps.extensions.spannable.TPSpannableStringBuilder;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CommonModalBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CustomAnimationViewPagerFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.PagerStaticPageFragment;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class a extends com.tplink.apps.feature.smart.onboarding.view.template.pager.a {

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f47091f;

    /* renamed from: g  reason: collision with root package name */
    private final IoTOnboardingDeviceModel f47092g;

    public a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f47092g = ioTOnboardingDeviceModel;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g(Context context) {
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b j10 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_svg_template)).j(new IoTPageViewModel.b().q0(this.f47092g.getBeginTitleTextRes()).T(this.f47092g.getBeginContentTextRes()).J(this.f47092g.getBeginBackgroundImage()).K(this.f47092g.getBeginBackgroundImageTintRes()).d0(this.f47092g.getBeginPrimaryButtonTextRes()).V(this.f47092g.getBeginLinkTextRes()).I());
        a.b g10 = new a.b().g(new PageNavigationAction(PageAction.EXIT));
        PageAction pageAction = PageAction.NAVIGATE_MODAL_PAGE;
        arrayList.add(j10.i(g10.i(new PageNavigationAction(pageAction, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41834a)).h(new PageNavigationAction(PageAction.NAVIGATE_FORWARD)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_animation_template)).f(CustomAnimationViewPagerFragment.class.getName()).j(new IoTPageViewModel.b().q0(this.f47092g.getCheckStatusTitleTextRes()).T(this.f47092g.getCheckStatusTipsTextRes()).S(new TPSpannableStringBuilder(context.getString(this.f47092g.getCheckStatusTipsTextRes(), new Object[]{context.getString(this.f47092g.getSpannableDeviceModelName())}))).X(this.f47092g.getCheckStatusAnimationFilePath()).f0(this.f47092g.getCheckStatusPrimaryButtonTextRes()).V(this.f47092g.getCheckStatusLinkTextRes()).I()).i(new a.b().j(new PageNavigationAction(PageAction.FINISH)).h(new PageNavigationAction(pageAction, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41838e)).f().c()).e());
        return arrayList;
    }

    private Fragment h() {
        return CommonModalBaseFragment.v1(new IoTPageViewModel.b().q0(this.f47092g.getResetTitleTextRes()).T(this.f47092g.getResetTipsTextRes()).X(this.f47092g.getResetAnimationFilePath()).f0(this.f47092g.getResetPrimaryButtonTextRes()).I(), c.f.mp_iot_fragment_iot_onboarding_animation_template);
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g(context);
        this.f47091f = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f47091f;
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
        return (defaultPagerPageViewModel.h() == null || !defaultPagerPageViewModel.h().contains(CustomAnimationViewPagerFragment.class.getName())) ? PagerStaticPageFragment.v1(defaultPagerPageViewModel) : CustomAnimationViewPagerFragment.D1(defaultPagerPageViewModel, this.f47092g.getCheckStatusAnimationFilePath(), this.f47092g.getCheckStatusBlinkingAnimationFilePath());
    }
}
