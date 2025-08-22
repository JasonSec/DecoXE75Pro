package e9;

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
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CustomAnimationModalPagerFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CustomAnimationViewPagerFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.PagerStaticPageFragment;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class a extends com.tplink.apps.feature.smart.onboarding.view.template.pager.a {

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f47067f;

    /* renamed from: g  reason: collision with root package name */
    private final IoTOnboardingDeviceModel f47068g;

    public a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f47068g = ioTOnboardingDeviceModel;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g(Context context) {
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b j10 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_svg_template)).j(new IoTPageViewModel.b().p0(new TPSpannableStringBuilder(context.getString(this.f47068g.getBeginTitleTextRes(), new Object[]{context.getString(this.f47068g.getSpannableDeviceModelName())}))).T(this.f47068g.getBeginContentTextRes()).J(this.f47068g.getBeginBackgroundImage()).K(this.f47068g.getBeginBackgroundImageTintRes()).d0(this.f47068g.getBeginPrimaryButtonTextRes()).V(this.f47068g.getBeginLinkTextRes()).I());
        a.b g10 = new a.b().g(new PageNavigationAction(PageAction.EXIT));
        PageAction pageAction = PageAction.NAVIGATE_MODAL_PAGE;
        arrayList.add(j10.i(g10.i(new PageNavigationAction(pageAction, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41834a)).h(new PageNavigationAction(PageAction.NAVIGATE_FORWARD)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_animation_template)).f(CustomAnimationViewPagerFragment.class.getName()).j(new IoTPageViewModel.b().q0(this.f47068g.getCheckStatusTitleTextRes()).T(this.f47068g.getCheckStatusTipsTextRes()).S(new TPSpannableStringBuilder(context.getString(this.f47068g.getCheckStatusTipsTextRes(), new Object[]{context.getString(this.f47068g.getSpannableDeviceModelName())}))).X(this.f47068g.getCheckStatusAnimationFilePath()).f0(this.f47068g.getCheckStatusPrimaryButtonTextRes()).V(this.f47068g.getCheckStatusLinkTextRes()).I()).i(new a.b().j(new PageNavigationAction(PageAction.FINISH)).h(new PageNavigationAction(pageAction, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41838e)).f().c()).e());
        return arrayList;
    }

    private Fragment h() {
        return CustomAnimationModalPagerFragment.D1(new IoTPageViewModel.b().q0(this.f47068g.getResetTitleTextRes()).T(this.f47068g.getResetTipsTextRes()).f0(this.f47068g.getResetPrimaryButtonTextRes()).I(), this.f47068g.getResetAnimationFilePath(), this.f47068g.getResetBlinkingAnimationFilePath());
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g(context);
        this.f47067f = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f47067f;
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
        return (defaultPagerPageViewModel.h() == null || !defaultPagerPageViewModel.h().contains(CustomAnimationViewPagerFragment.class.getName())) ? PagerStaticPageFragment.v1(defaultPagerPageViewModel) : CustomAnimationViewPagerFragment.D1(defaultPagerPageViewModel, this.f47068g.getCheckStatusAnimationFilePath(), this.f47068g.getCheckStatusBlinkingAnimationFilePath());
    }
}
