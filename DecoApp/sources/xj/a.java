package xj;

import android.content.Context;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.navigation.PageNavigationAction;
import com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction;
import com.tplink.tpm5.component.onboarding.template.navigation.data.PageNavigationData;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.MeshPageBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePagViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;
import com.tplink.tpm5.component.quicksetup.view.common.a;
import java.util.ArrayList;
import java.util.List;

public class a extends com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a {

    /* renamed from: e  reason: collision with root package name */
    private static final int f87523e = 2;

    /* renamed from: f  reason: collision with root package name */
    private static final int f87524f = 3;

    /* renamed from: g  reason: collision with root package name */
    private static final int f87525g = 5;

    /* renamed from: c  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> f87526c;

    /* renamed from: d  reason: collision with root package name */
    private final MeshOnboardingAttachmentBean f87527d;

    public a(MeshOnboardingAttachmentBean meshOnboardingAttachmentBean) {
        this.f87527d = meshOnboardingAttachmentBean;
    }

    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g() {
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        Integer valueOf = Integer.valueOf(R.layout.fragment_onboarding_mesh_guide_generic);
        DefaultPagerPageViewModel.b j10 = bVar.g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_connect_modem_via_ethernet_title).K(R.string.quicksetup_create_new_network_no_modem).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76824u).c()).A(R.string.quicksetup_create_new_network_with_light_combo).J(a.d.f59545j4).z());
        a.b bVar2 = new a.b();
        PageAction pageAction = PageAction.NAVIGATE_BACKWARD;
        a.b h10 = bVar2.h(new PageNavigationAction(pageAction));
        PageAction pageAction2 = PageAction.NAVIGATE_JUMP;
        DefaultPagerPageViewModel.b<T> i10 = j10.i(h10.m(new PageNavigationAction(pageAction2, new PageNavigationData(2))).l(h(MeshPageBaseFragment.f76791v)).g().e());
        Integer valueOf2 = Integer.valueOf(R.id.bottom_link_text);
        arrayList.add(i10.h(valueOf2, new PageNavigationAction(pageAction2, new PageNavigationData(3))).e());
        DefaultPagerPageViewModel.b j11 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_restart_your_modem_title).B(R.string.onboarding_optimize_restart_your_modem_content).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76806c).c()).I(R.string.onboarding_optimize_restart_your_modem_button).J(a.d.f59563m4).z());
        a.b h11 = new a.b().h(new PageNavigationAction(pageAction));
        PageAction pageAction3 = PageAction.FINISH;
        arrayList.add(j11.i(h11.k(new PageNavigationAction(pageAction3, new PageNavigationData((Object) MeshPageBaseFragment.f76791v))).g().e()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_connect_lan_port).B(R.string.onboarding_optimize_connect_lan_port_tip).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76825v).c()).A(R.string.quicksetup_create_new_network_with_light_combo).J(a.d.f59557l4).z()).i(new a.b().h(new PageNavigationAction(pageAction)).l(new PageNavigationAction(pageAction3, new PageNavigationData((Object) MeshPageBaseFragment.f76792w))).g().e()).h(valueOf2, new PageNavigationAction(pageAction2, new PageNavigationData(5))).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_combo_port_title_1).B(R.string.onboarding_optimize_combo_port_tip_1).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76826w).c()).J(a.d.H4).z()).i(new a.b().h(new PageNavigationAction(pageAction)).l(h(MeshPageBaseFragment.f76789t)).g().e()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_restart_your_modem_title).B(R.string.onboarding_optimize_restart_your_modem_content).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76806c).c()).I(R.string.onboarding_optimize_restart_your_modem_button).J(a.d.f59563m4).z()).i(new a.b().h(new PageNavigationAction(pageAction)).k(new PageNavigationAction(pageAction3, new PageNavigationData((Object) MeshPageBaseFragment.f76789t))).g().e()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_combo_port_title_3).B(R.string.onboarding_optimize_combo_port_tip_3).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76827x).c()).J(a.d.J4).z()).i(new a.b().h(new PageNavigationAction(pageAction)).l(new PageNavigationAction(pageAction3, new PageNavigationData((Object) MeshPageBaseFragment.f76790u))).g().e()).e());
        return arrayList;
    }

    private PageNavigationAction h(String str) {
        return this.f87527d.isOnzDevice() ? new PageNavigationAction(PageAction.FINISH, new PageNavigationData((Object) str)) : new PageNavigationAction(PageAction.NAVIGATE_FORWARD);
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g10 = g();
        this.f87526c = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> b() {
        return this.f87526c;
    }
}
