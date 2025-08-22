package yj;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.navigation.PageNavigationAction;
import com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuideContentViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.tip.LedGuideTipFragment;
import com.tplink.tpm5.component.quicksetup.view.common.a;
import java.util.ArrayList;
import java.util.List;

public class a extends com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a {

    /* renamed from: c  reason: collision with root package name */
    private final OnboardingDeviceModel f87543c;

    /* renamed from: d  reason: collision with root package name */
    private final EnumOperationMode f87544d;

    /* renamed from: e  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> f87545e;

    public a(OnboardingDeviceModel onboardingDeviceModel, EnumOperationMode enumOperationMode) {
        this.f87543c = onboardingDeviceModel;
        this.f87544d = enumOperationMode;
    }

    @NonNull
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g() {
        DefaultPagerPageViewModel.b j10;
        a.b h10;
        PageNavigationAction pageNavigationAction;
        a.b j11;
        ArrayList arrayList = new ArrayList();
        EnumOperationMode enumOperationMode = this.f87544d;
        EnumOperationMode enumOperationMode2 = EnumOperationMode.MODE_AP;
        Integer valueOf = Integer.valueOf(R.layout.fragment_onboarding_mesh_guide_generic);
        if (enumOperationMode == enumOperationMode2) {
            j10 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().U(R.drawable.mp_svg_nav_cross).T(R.string.talkback_close).S(R.string.fast_switch_dsl_connect_title).B(R.string.fast_switch_connect_new_main_deco_description).D(R.layout.view_stub_onboarding_guide_content).C(new MeshGuideContentViewModel.b().g(this.f87543c.getDeviceWanAssistImageResource(enumOperationMode2, false)).f()).z());
            h10 = new a.b().h(new PageNavigationAction(PageAction.EXIT));
            pageNavigationAction = new PageNavigationAction(PageAction.NAVIGATE_FORWARD);
        } else if (enumOperationMode == EnumOperationMode.MODE_DSL_MODEM) {
            j10 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().U(R.drawable.mp_svg_nav_cross).T(R.string.talkback_close).S(R.string.fast_switch_dsl_connect_title).B(R.string.fast_switch_dsl_connect_content).D(R.layout.view_stub_onboarding_guide_content).C(new MeshGuideContentViewModel.b().g(this.f87543c.getDeviceWanAssistImageResource(this.f87544d, false)).f()).z());
            h10 = new a.b().h(new PageNavigationAction(PageAction.EXIT));
            pageNavigationAction = new PageNavigationAction(PageAction.NAVIGATE_FORWARD);
        } else if (enumOperationMode == EnumOperationMode.MODE_MOBILE_5G || enumOperationMode == EnumOperationMode.MODE_LTE) {
            j10 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().U(R.drawable.mp_svg_nav_cross).T(R.string.talkback_close).S(R.string.fast_switch_insert_sim_to_new).B(R.string.quicksetup_create_new_network_connect_your_cpe).Q(R.string.quicksetup_create_new_network_not_connect_ethernet).R(R.string.quicksetup_create_new_network_sim_already_inserted).D(R.layout.view_stub_onboarding_guide_content).C(new MeshGuideContentViewModel.b().g(this.f87543c.getDeviceWanAssistImageResource(this.f87544d, false)).f()).z());
            h10 = new a.b().h(new PageNavigationAction(PageAction.EXIT));
            pageNavigationAction = new PageNavigationAction(PageAction.NAVIGATE_FORWARD);
        } else {
            j10 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().U(R.drawable.mp_svg_nav_cross).T(R.string.talkback_close).S(R.string.fast_switch_connect_to_modem).B(R.string.fast_switch_connect_to_modem_content).G(R.string.fast_switch_led_green_tip).D(R.layout.view_stub_onboarding_guide_content).C(new MeshGuideContentViewModel.b().g(this.f87543c.getDeviceWanAssistImageResource(EnumOperationMode.MODE_ROUTER, true)).f()).z());
            j11 = new a.b().h(new PageNavigationAction(PageAction.EXIT)).l(new PageNavigationAction(PageAction.NAVIGATE_FORWARD)).j(new PageNavigationAction(PageAction.NAVIGATE_MODAL_PAGE, com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a.f76794a));
            arrayList.add(j10.i(j11.g().e()).e());
            return arrayList;
        }
        j11 = h10.l(pageNavigationAction);
        arrayList.add(j10.i(j11.g().e()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g10 = g();
        this.f87545e = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> b() {
        return this.f87545e;
    }

    public Fragment c(Context context, String str) {
        return com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a.f76794a.equals(str) ? new LedGuideTipFragment() : super.c(context, str);
    }
}
