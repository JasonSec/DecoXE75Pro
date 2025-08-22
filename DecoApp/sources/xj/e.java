package xj;

import android.content.Context;
import androidx.annotation.NonNull;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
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

public class e extends a {

    /* renamed from: f  reason: collision with root package name */
    private static final int f87534f = 2;

    /* renamed from: c  reason: collision with root package name */
    private final EnumOperationMode f87535c;

    /* renamed from: d  reason: collision with root package name */
    private final MeshOnboardingAttachmentBean f87536d;

    /* renamed from: e  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> f87537e;

    public e(EnumOperationMode enumOperationMode, MeshOnboardingAttachmentBean meshOnboardingAttachmentBean) {
        this.f87535c = enumOperationMode;
        this.f87536d = meshOnboardingAttachmentBean;
    }

    @NonNull
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g() {
        PageNavigationAction pageNavigationAction;
        a.b bVar;
        DefaultPagerPageViewModel.b bVar2;
        ArrayList arrayList = new ArrayList();
        EnumOperationMode enumOperationMode = EnumOperationMode.MODE_AP;
        EnumOperationMode enumOperationMode2 = this.f87535c;
        Integer valueOf = Integer.valueOf(R.layout.fragment_onboarding_mesh_guide_generic);
        if (enumOperationMode == enumOperationMode2) {
            bVar2 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_connect_router_via_ethernet_title).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76818o).c()).J(a.d.f59641z4).z());
            bVar = new a.b().h(new PageNavigationAction(PageAction.NAVIGATE_BACKWARD));
            pageNavigationAction = new PageNavigationAction(PageAction.FINISH);
        } else {
            bVar2 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_connect_modem_via_ethernet_title).K(R.string.quicksetup_create_new_network_no_modem).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76817n).c()).J(a.d.f59623w4).z());
            bVar = new a.b().h(new PageNavigationAction(PageAction.NAVIGATE_BACKWARD)).m(new PageNavigationAction(PageAction.NAVIGATE_JUMP, new PageNavigationData(2)));
            pageNavigationAction = h();
        }
        arrayList.add(bVar2.i(bVar.l(pageNavigationAction).g().e()).e());
        DefaultPagerPageViewModel.b j10 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_restart_your_modem_title).B(R.string.onboarding_optimize_restart_your_modem_content).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76806c).c()).I(R.string.onboarding_optimize_restart_your_modem_button).J(a.d.A4).z());
        a.b bVar3 = new a.b();
        PageAction pageAction = PageAction.NAVIGATE_BACKWARD;
        a.b h10 = bVar3.h(new PageNavigationAction(pageAction));
        PageAction pageAction2 = PageAction.FINISH;
        arrayList.add(j10.i(h10.k(new PageNavigationAction(pageAction2, new PageNavigationData((Object) MeshPageBaseFragment.f76786q))).g().e()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_connect_lan_port).B(R.string.onboarding_optimize_connect_lan_port_tip).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76819p).c()).J(a.d.f59635y4).z()).i(new a.b().h(new PageNavigationAction(pageAction)).l(new PageNavigationAction(pageAction2, new PageNavigationData((Object) MeshPageBaseFragment.f76788s))).g().e()).e());
        return arrayList;
    }

    private PageNavigationAction h() {
        return this.f87536d.isOnzDevice() ? new PageNavigationAction(PageAction.FINISH, new PageNavigationData((Object) MeshPageBaseFragment.f76786q)) : new PageNavigationAction(PageAction.NAVIGATE_FORWARD);
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g10 = g();
        this.f87537e = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> b() {
        return this.f87537e;
    }
}
