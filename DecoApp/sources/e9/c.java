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
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.outdoor.OutdoorGuideFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.PagerStaticPageFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.a;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class c extends a {

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f47071f;

    /* renamed from: g  reason: collision with root package name */
    private final IoTOnboardingDeviceModel f47072g;

    public c(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f47072g = ioTOnboardingDeviceModel;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g(Context context) {
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b j10 = new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_svg_template)).j(new IoTPageViewModel.b().p0(new TPSpannableStringBuilder(context.getString(this.f47072g.getBeginTitleTextRes(), new Object[]{context.getString(this.f47072g.getSpannableDeviceModelName())}))).S(new TPSpannableStringBuilder(context.getString(this.f47072g.getBeginContentTextRes(), new Object[]{context.getString(this.f47072g.getSpannableDeviceModelName())}))).J(this.f47072g.getBeginBackgroundImage()).K(this.f47072g.getBeginBackgroundImageTintRes()).d0(this.f47072g.getBeginPrimaryButtonTextRes()).V(this.f47072g.getBeginLinkTextRes()).I());
        a.b g10 = new a.b().g(new PageNavigationAction(PageAction.EXIT));
        PageAction pageAction = PageAction.NAVIGATE_MODAL_PAGE;
        arrayList.add(j10.i(g10.h(new PageNavigationAction(pageAction, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41835b)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_animation_template)).f(CustomAnimationViewPagerFragment.class.getName()).j(new IoTPageViewModel.b().q0(this.f47072g.getCheckStatusTitleTextRes()).S(new TPSpannableStringBuilder(context.getString(this.f47072g.getCheckStatusTipsTextRes(), new Object[]{context.getString(this.f47072g.getSpannableDeviceModelName())}))).X(this.f47072g.getCheckStatusAnimationFilePath()).f0(this.f47072g.getCheckStatusPrimaryButtonTextRes()).V(this.f47072g.getCheckStatusLinkTextRes()).I()).i(new a.b().j(new PageNavigationAction(PageAction.FINISH)).h(new PageNavigationAction(pageAction, com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41838e)).f().c()).e());
        return arrayList;
    }

    private Fragment h() {
        return OutdoorGuideFragment.y1(this.f47072g);
    }

    private Fragment i() {
        return CustomAnimationModalPagerFragment.D1(new IoTPageViewModel.b().q0(this.f47072g.getResetTitleTextRes()).T(this.f47072g.getResetTipsTextRes()).f0(this.f47072g.getResetPrimaryButtonTextRes()).I(), this.f47072g.getResetAnimationFilePath(), this.f47072g.getResetBlinkingAnimationFilePath());
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g(context);
        this.f47071f = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f47071f;
    }

    public Fragment c(Context context, String str) {
        if (com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41835b.equals(str)) {
            return h();
        }
        if (com.tplink.apps.feature.smart.onboarding.view.template.pager.a.f41838e.equals(str)) {
            return i();
        }
        return null;
    }

    @NotNull
    /* renamed from: f */
    public PagerPageFragment<IoTPageViewModel> e(FragmentManager fragmentManager, DefaultPagerPageViewModel<IoTPageViewModel> defaultPagerPageViewModel) {
        return (defaultPagerPageViewModel.h() == null || !defaultPagerPageViewModel.h().contains(CustomAnimationViewPagerFragment.class.getName())) ? PagerStaticPageFragment.v1(defaultPagerPageViewModel) : CustomAnimationViewPagerFragment.D1(defaultPagerPageViewModel, this.f47072g.getCheckStatusAnimationFilePath(), this.f47072g.getCheckStatusBlinkingAnimationFilePath());
    }
}
