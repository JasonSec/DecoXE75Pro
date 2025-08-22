package a9;

import android.content.Context;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.extensions.spannable.TPSpannableStringBuilder;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageResetTipViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.a;
import java.util.ArrayList;
import java.util.List;

public class b extends a {

    /* renamed from: f  reason: collision with root package name */
    private final IoTOnboardingDeviceModel f35517f;

    /* renamed from: g  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f35518g;

    public b(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f35517f = ioTOnboardingDeviceModel;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g(Context context) {
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_svg_template;
        DefaultPagerPageViewModel.b j10 = bVar.g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().Z(c.f.mp_svg_nav_arrow_start).p0(new TPSpannableStringBuilder(context.getString(this.f35517f.getBeginTitleTextRes(), new Object[]{context.getString(this.f35517f.getSpannableDeviceModelName())}))).T(this.f35517f.getBeginContentTextRes()).l0(this.f35517f.getBeginTipsTextRes()).P(this.f35517f.getBeginContentViewId()).L(this.f35517f.getBeginImageRes()).d0(this.f35517f.getBeginPrimaryButtonTextRes()).V(this.f35517f.getBeginLinkTextRes()).I());
        a.b g10 = new a.b().g(new PageNavigationAction(PageAction.EXIT));
        PageAction pageAction = PageAction.FINISH;
        arrayList.add(j10.i(g10.i(new PageNavigationAction(pageAction)).h(new PageNavigationAction(PageAction.NAVIGATE_FORWARD)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(this.f35517f.getResetTitleTextRes()).n0(c.f.mp_iot_layout_iot_onboarding_reset_tips).d0(this.f35517f.getResetPrimaryButtonTextRes()).g0(new IoTPageResetTipViewModel.b().j(this.f35517f.getOtherDeviceResetContentImageRes()).k(this.f35517f.getOtherDeviceResetDescriptionTextRes()).l(this.f35517f.getOtherDeviceResetFirstTipTextRes()).p(this.f35517f.getOtherDeviceResetSecondTipTextRes()).q(this.f35517f.getOtherDeviceResetThirdTextRes()).m(this.f35517f.getOtherDeviceResetForthTipTextRes()).o(this.f35517f.getOtherDeviceResetNoteTextRes()).i()).I()).i(new a.b().i(new PageNavigationAction(pageAction)).f().c()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g(context);
        this.f35518g = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f35518g;
    }
}
