package a9;

import android.content.Context;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.extensions.spannable.TPSpannableStringBuilder;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageResetTipViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import java.util.ArrayList;
import java.util.List;

public class a extends com.tplink.apps.feature.smart.onboarding.view.template.pager.a {

    /* renamed from: f  reason: collision with root package name */
    private final IoTOnboardingDeviceModel f35515f;

    /* renamed from: g  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f35516g;

    public a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f35515f = ioTOnboardingDeviceModel;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g(Context context) {
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_svg_template;
        arrayList.add(bVar.g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(this.f35515f.getBeginTitleTextRes()).p0(new TPSpannableStringBuilder(context.getString(this.f35515f.getBeginTitleTextRes(), new Object[]{context.getString(this.f35515f.getSpannableDeviceModelName())}))).T(this.f35515f.getBeginContentTextRes()).l0(this.f35515f.getBeginTipsTextRes()).L(this.f35515f.getBeginImageRes()).d0(this.f35515f.getBeginPrimaryButtonTextRes()).I()).i(new a.b().g(new PageNavigationAction(PageAction.EXIT)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().p0(new TPSpannableStringBuilder(context.getString(this.f35515f.getCheckStatusTitleTextRes(), new Object[]{context.getString(this.f35515f.getSpannableDeviceModelName())}))).T(this.f35515f.getCheckStatusTipsTextRes()).L(this.f35515f.getCheckStatusOtherImageRes()).d0(this.f35515f.getCheckStatusPrimaryButtonTextRes()).V(this.f35515f.getCheckStatusLinkTextRes()).I()).i(new a.b().i(new PageNavigationAction(PageAction.FINISH)).h(new PageNavigationAction(PageAction.NAVIGATE_FORWARD)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(this.f35515f.getResetTitleTextRes()).n0(c.f.mp_iot_layout_iot_onboarding_reset_tips).g0(new IoTPageResetTipViewModel.b().j(this.f35515f.getResetTapoBackgroundImageRes()).k(this.f35515f.getOtherDeviceResetDescriptionTextRes()).l(this.f35515f.getOtherDeviceResetFirstTipTextRes()).p(this.f35515f.getOtherDeviceResetSecondTipTextRes()).q(this.f35515f.getOtherDeviceResetThirdTextRes()).m(this.f35515f.getOtherDeviceResetForthTipTextRes()).o(this.f35515f.getOtherDeviceResetNoteTextRes()).i()).I()).i(new a.b().f().c()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g(context);
        this.f35516g = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f35516g;
    }
}
