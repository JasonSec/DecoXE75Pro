package xj;

import android.content.Context;
import androidx.annotation.NonNull;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.navigation.PageNavigationAction;
import com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction;
import com.tplink.tpm5.component.onboarding.template.navigation.data.PageNavigationData;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuideContentViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePagViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;
import com.tplink.tpm5.component.quicksetup.view.common.a;
import java.util.ArrayList;
import java.util.List;

public class c extends a {

    /* renamed from: e  reason: collision with root package name */
    private static final int f87529e = 2;

    /* renamed from: c  reason: collision with root package name */
    private final OnboardingDeviceModel f87530c;

    /* renamed from: d  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> f87531d;

    public c(OnboardingDeviceModel onboardingDeviceModel) {
        this.f87530c = onboardingDeviceModel;
    }

    @NonNull
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g() {
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        Integer valueOf = Integer.valueOf(R.layout.fragment_onboarding_mesh_guide_generic);
        DefaultPagerPageViewModel.b j10 = bVar.g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.quicksetup_create_new_network_connect_your_deco_title).B(R.string.onboarding_optimize_connect_dsl_install_guide_content_1).Q(R.string.onboarding_optimize_dsl_connect_splitter_tip).K(this.f87530c.isDslOnzGuide() ? R.string.onboarding_optimize_connect_dsl_install_guide_link_text : 0).H(new MeshGuidePagViewModel.b().e(this.f87530c.isDslOnzGuide() ? MeshGuidePagViewModel.f76829z : MeshGuidePagViewModel.A).c()).J(this.f87530c.isDslOnzGuide() ? a.d.f59599s4 : a.d.f59593r4).z());
        a.b bVar2 = new a.b();
        PageAction pageAction = PageAction.NAVIGATE_BACKWARD;
        a.b h10 = bVar2.h(new PageNavigationAction(pageAction));
        PageAction pageAction2 = PageAction.NAVIGATE_FORWARD;
        arrayList.add(j10.i(h10.m(new PageNavigationAction(pageAction2)).l(this.f87530c.isTelephonySupport() ? new PageNavigationAction(PageAction.NAVIGATE_JUMP, new PageNavigationData(2)) : new PageNavigationAction(PageAction.FINISH)).g().e()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.quicksetup_create_new_network_connect_your_deco_title).B(R.string.onboarding_optimize_connect_dsl_install_guide_content_2).Q(R.string.onboarding_optimize_connect_dsl_install_guide_tip_2).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.A).c()).J(a.d.f59593r4).z()).i(new a.b().h(new PageNavigationAction(pageAction)).l(new PageNavigationAction(pageAction2)).g().e()).e());
        if (this.f87530c.isTelephonySupport()) {
            arrayList.add(new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.quicksetup_create_new_network_connect_analog_phone_title).B(R.string.onboarding_optimize_dsl_telephony_content).D(R.layout.view_stub_onboarding_guide_content).C(new MeshGuideContentViewModel.b().g(R.drawable.svg_deco_telephony_guide).f()).J(a.d.f59605t4).z()).i(new a.b().h(new PageNavigationAction(pageAction)).l(new PageNavigationAction(PageAction.FINISH)).g().e()).e());
        }
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g10 = g();
        this.f87531d = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> b() {
        return this.f87531d;
    }
}
