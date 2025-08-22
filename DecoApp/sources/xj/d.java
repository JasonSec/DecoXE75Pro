package xj;

import android.content.Context;
import androidx.annotation.NonNull;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.navigation.PageNavigationAction;
import com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction;
import com.tplink.tpm5.component.onboarding.template.navigation.data.PageNavigationData;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.MeshPageBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePagViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;
import com.tplink.tpm5.component.quicksetup.view.common.a;
import java.util.ArrayList;
import java.util.List;

public class d extends a {

    /* renamed from: c  reason: collision with root package name */
    private final MeshOnboardingAttachmentBean f87532c;

    /* renamed from: d  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> f87533d;

    public d(MeshOnboardingAttachmentBean meshOnboardingAttachmentBean) {
        this.f87532c = meshOnboardingAttachmentBean;
    }

    @NonNull
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g() {
        a.b bVar;
        DefaultPagerPageViewModel.b bVar2;
        ArrayList arrayList = new ArrayList();
        boolean isPoEMode = this.f87532c.isPoEMode();
        Integer valueOf = Integer.valueOf(R.layout.fragment_onboarding_mesh_guide_generic);
        if (isPoEMode) {
            DefaultPagerPageViewModel.b j10 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.quicksetup_add_new_device_power_next_title).B(R.string.quicksetup_create_new_network_connect_your_poe_switch_ap).K(R.string.quicksetup_create_new_network_poe_switch_connect_modem).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76823t).c()).J(a.d.C4).z());
            a.b bVar3 = new a.b();
            PageAction pageAction = PageAction.NAVIGATE_BACKWARD;
            a.b m10 = bVar3.h(new PageNavigationAction(pageAction)).m(new PageNavigationAction(PageAction.NAVIGATE_FORWARD));
            PageAction pageAction2 = PageAction.FINISH;
            arrayList.add(j10.i(m10.l(new PageNavigationAction(pageAction2, new PageNavigationData((Object) MeshPageBaseFragment.f76787r))).g().e()).e());
            bVar2 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.quicksetup_create_new_network_connect_your_modem_outdoor_title).B(R.string.quicksetup_create_new_network_connect_your_modem_outdoor_tip).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76822s).c()).J(a.d.E4).z());
            bVar = new a.b().h(new PageNavigationAction(pageAction)).l(new PageNavigationAction(pageAction2, new PageNavigationData((Object) MeshPageBaseFragment.f76786q)));
        } else {
            DefaultPagerPageViewModel.b j11 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_connect_router_via_ethernet_title).K(R.string.quicksetup_create_new_network_deco_connect_modem).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76821r).c()).J(a.d.D4).z());
            a.b bVar4 = new a.b();
            PageAction pageAction3 = PageAction.NAVIGATE_BACKWARD;
            a.b m11 = bVar4.h(new PageNavigationAction(pageAction3)).m(new PageNavigationAction(PageAction.NAVIGATE_FORWARD));
            PageAction pageAction4 = PageAction.FINISH;
            arrayList.add(j11.i(m11.l(new PageNavigationAction(pageAction4, new PageNavigationData((Object) MeshPageBaseFragment.f76787r))).g().e()).e());
            arrayList.add(new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_connect_modem_via_ethernet_title).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76820q).c()).J(a.d.F4).z()).i(new a.b().h(new PageNavigationAction(pageAction3)).l(h()).g().e()).e());
            bVar2 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_restart_your_modem_title).B(R.string.onboarding_optimize_restart_your_modem_content).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76806c).c()).I(R.string.onboarding_optimize_restart_your_modem_button).J(a.d.G4).z());
            bVar = new a.b().h(new PageNavigationAction(pageAction3)).k(new PageNavigationAction(pageAction4, new PageNavigationData((Object) MeshPageBaseFragment.f76786q)));
        }
        arrayList.add(bVar2.i(bVar.g().e()).e());
        return arrayList;
    }

    private PageNavigationAction h() {
        return this.f87532c.isOnzDevice() ? new PageNavigationAction(PageAction.FINISH, new PageNavigationData((Object) MeshPageBaseFragment.f76786q)) : new PageNavigationAction(PageAction.NAVIGATE_FORWARD);
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g10 = g();
        this.f87533d = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> b() {
        return this.f87533d;
    }
}
