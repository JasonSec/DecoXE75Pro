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
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.MeshPageBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuideContentViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePagViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;
import com.tplink.tpm5.component.quicksetup.view.common.a;
import java.util.ArrayList;
import java.util.List;

public class f extends a {

    /* renamed from: f  reason: collision with root package name */
    private static final int f87538f = 2;

    /* renamed from: g  reason: collision with root package name */
    private static final int f87539g = 3;

    /* renamed from: c  reason: collision with root package name */
    private final OnboardingDeviceModel f87540c;

    /* renamed from: d  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> f87541d;

    /* renamed from: e  reason: collision with root package name */
    private final MeshOnboardingAttachmentBean f87542e;

    public f(OnboardingDeviceModel onboardingDeviceModel, MeshOnboardingAttachmentBean meshOnboardingAttachmentBean) {
        this.f87540c = onboardingDeviceModel;
        this.f87542e = meshOnboardingAttachmentBean;
    }

    @NonNull
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g() {
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        Integer valueOf = Integer.valueOf(R.layout.fragment_onboarding_mesh_guide_generic);
        DefaultPagerPageViewModel.b j10 = bVar.g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_connect_modem_via_ethernet_title).K(R.string.quicksetup_create_new_network_no_modem).H(new MeshGuidePagViewModel.b().e(i()).c()).J(a.d.f59545j4).z());
        a.b bVar2 = new a.b();
        PageAction pageAction = PageAction.NAVIGATE_BACKWARD;
        a.b h10 = bVar2.h(new PageNavigationAction(pageAction));
        PageAction pageAction2 = PageAction.NAVIGATE_JUMP;
        arrayList.add(j10.i(h10.m(new PageNavigationAction(pageAction2, new PageNavigationData(2))).l(j()).g().e()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_restart_your_modem_title).B(R.string.onboarding_optimize_restart_your_modem_content).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76806c).c()).I(R.string.onboarding_optimize_restart_your_modem_button).J(a.d.f59563m4).z()).i(new a.b().h(new PageNavigationAction(pageAction)).k(this.f87540c.isTelephonySupport() ? new PageNavigationAction(pageAction2, new PageNavigationData(3, (Object) MeshPageBaseFragment.f76786q)) : new PageNavigationAction(PageAction.FINISH, new PageNavigationData((Object) MeshPageBaseFragment.f76786q))).g().e()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.onboarding_optimize_connect_lan_port).B(R.string.onboarding_optimize_connect_lan_port_tip).H(new MeshGuidePagViewModel.b().e(h()).c()).J(a.d.f59551k4).z()).i(new a.b().h(new PageNavigationAction(pageAction)).l(this.f87540c.isTelephonySupport() ? new PageNavigationAction(pageAction2, new PageNavigationData(3, (Object) MeshPageBaseFragment.f76788s)) : new PageNavigationAction(PageAction.FINISH, new PageNavigationData((Object) MeshPageBaseFragment.f76788s))).g().e()).e());
        if (this.f87540c.isTelephonySupport()) {
            arrayList.add(new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.quicksetup_create_new_network_connect_analog_phone_title).B(R.string.onboarding_optimize_dsl_telephony_content).D(R.layout.view_stub_onboarding_guide_content).C(new MeshGuideContentViewModel.b().g(R.drawable.svg_deco_telephony_guide).f()).J(a.d.f59605t4).z()).i(new a.b().h(new PageNavigationAction(pageAction)).l(new PageNavigationAction(PageAction.FINISH)).g().e()).e());
        }
        return arrayList;
    }

    private String h() {
        return this.f87540c.isCakeShapedDevice() ? MeshGuidePagViewModel.f76813j : this.f87540c.isFlatShapedDevice() ? MeshGuidePagViewModel.f76816m : this.f87540c.isCylindricalShapedDevice() ? MeshGuidePagViewModel.f76815l : this.f87540c.getRecommendOperationMode() == EnumOperationMode.MODE_DSL_MODEM ? MeshGuidePagViewModel.f76814k : MeshGuidePagViewModel.f76812i;
    }

    private String i() {
        return this.f87540c.isCakeShapedDevice() ? MeshGuidePagViewModel.f76808e : this.f87540c.isFlatShapedDevice() ? MeshGuidePagViewModel.f76811h : this.f87540c.isCylindricalShapedDevice() ? MeshGuidePagViewModel.f76810g : this.f87540c.getRecommendOperationMode() == EnumOperationMode.MODE_DSL_MODEM ? MeshGuidePagViewModel.f76809f : MeshGuidePagViewModel.f76807d;
    }

    private PageNavigationAction j() {
        return this.f87542e.isOnzDevice() ? this.f87540c.isTelephonySupport() ? new PageNavigationAction(PageAction.NAVIGATE_JUMP, new PageNavigationData(3, (Object) MeshPageBaseFragment.f76786q)) : new PageNavigationAction(PageAction.FINISH, new PageNavigationData((Object) MeshPageBaseFragment.f76786q)) : new PageNavigationAction(PageAction.NAVIGATE_FORWARD);
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g10 = g();
        this.f87541d = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> b() {
        return this.f87541d;
    }
}
