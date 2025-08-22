package d9;

import android.content.Context;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import java.util.ArrayList;
import java.util.List;

public class a extends com.tplink.apps.feature.smart.onboarding.view.template.pager.a {

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f47053f;

    /* renamed from: g  reason: collision with root package name */
    private final IoTOnboardingDeviceModel f47054g;

    public a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f47054g = ioTOnboardingDeviceModel;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_svg_template)).j(new IoTPageViewModel.b().q0(this.f47054g.getBeginTitleTextRes()).T(this.f47054g.getBeginContentTextRes()).J(this.f47054g.getBeginBackgroundImage()).K(c.b.iot_onboarding_bg_image_mask_color).d0(this.f47054g.getBeginPrimaryButtonTextRes()).I()).i(new a.b().g(new PageNavigationAction(PageAction.EXIT)).f().c()).e());
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_animation_template;
        DefaultPagerPageViewModel.b j10 = bVar.g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(this.f47054g.getCheckStatusTitleTextRes()).T(this.f47054g.getCheckStatusTipsTextRes()).f0(this.f47054g.getCheckStatusPrimaryButtonTextRes()).V(this.f47054g.getCheckStatusLinkTextRes()).X(this.f47054g.getCheckStatusAnimationFilePath()).I());
        a.b bVar2 = new a.b();
        PageAction pageAction = PageAction.FINISH;
        arrayList.add(j10.i(bVar2.j(new PageNavigationAction(pageAction)).h(new PageNavigationAction(PageAction.NAVIGATE_FORWARD)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(this.f47054g.getResetTitleTextRes()).T(this.f47054g.getResetTipsTextRes()).f0(this.f47054g.getResetPrimaryButtonTextRes()).X(this.f47054g.getResetAnimationFilePath()).I()).i(new a.b().j(new PageNavigationAction(pageAction)).f().c()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g(context);
        this.f47053f = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f47053f;
    }
}
