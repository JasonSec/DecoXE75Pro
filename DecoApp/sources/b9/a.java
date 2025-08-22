package b9;

import android.content.Context;
import com.tplink.apps.design.c;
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
    private final IoTOnboardingDeviceModel f35571f;

    /* renamed from: g  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f35572g;

    public a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f35571f = ioTOnboardingDeviceModel;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(c.f.mp_iot_fragment_iot_onboarding_svg_template)).j(new IoTPageViewModel.b().Z(c.f.mp_svg_nav_arrow_start).q0(this.f35571f.getBeginTitleTextRes()).T(this.f35571f.getBeginContentTextRes()).L(this.f35571f.getBeginImageRes()).d0(this.f35571f.getBeginPrimaryButtonTextRes()).I()).i(new a.b().g(new PageNavigationAction(PageAction.EXIT)).i(new PageNavigationAction(PageAction.FINISH)).f().c()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g();
        this.f35572g = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f35572g;
    }
}
