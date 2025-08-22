package bk;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.navigation.PageNavigationAction;
import com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuideContentViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.tip.LedGuideTipFragment;
import com.tplink.tpm5.component.quicksetup.view.common.a;
import com.tplink.tpm5.component.quicksetup.view.re.step.installguide.tip.MeshReOnboardingWifiInterferFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class b extends a {

    /* renamed from: f  reason: collision with root package name */
    public static final String f68511f = "MODAL_WIFI_INTERFERE";

    /* renamed from: g  reason: collision with root package name */
    private static final String f68512g = "pag/onboarding/installguide/mesh_onboarding_away_from_large_electrical_appliances_first.pag";

    /* renamed from: h  reason: collision with root package name */
    private static final String f68513h = "pag/onboarding/installguide/mesh_onboarding_away_from_large_electrical_appliances_second.pag";

    /* renamed from: i  reason: collision with root package name */
    private static final String f68514i = "pag/onboarding/installguide/mesh_onboarding_open_area_first.pag";

    /* renamed from: j  reason: collision with root package name */
    private static final String f68515j = "pag/onboarding/installguide/mesh_onboarding_open_area_second.pag";

    /* renamed from: c  reason: collision with root package name */
    private final OnboardingDeviceModel f68516c;

    /* renamed from: d  reason: collision with root package name */
    private final MeshOnboardingAttachmentBean f68517d;

    /* renamed from: e  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> f68518e;

    public b(OnboardingDeviceModel onboardingDeviceModel, MeshOnboardingAttachmentBean meshOnboardingAttachmentBean) {
        this.f68516c = onboardingDeviceModel;
        this.f68517d = meshOnboardingAttachmentBean;
    }

    @NonNull
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g() {
        ArrayList arrayList = new ArrayList();
        boolean isReAddNewDevice = this.f68517d.isReAddNewDevice();
        Integer valueOf = Integer.valueOf(R.layout.fragment_onboarding_mesh_guide_generic);
        if (!isReAddNewDevice) {
            DefaultPagerPageViewModel.b j10 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.mesh_onboarding_device_palce_out_in_open).B(R.string.mesh_onboarding_device_palce_in_open_space).D(R.layout.view_stub_onboarding_guide_content).C(new MeshGuideContentViewModel.b().k(j()).j(h()).f()).z());
            a.b bVar = new a.b();
            PageAction pageAction = PageAction.NAVIGATE_FORWARD;
            arrayList.add(j10.i(bVar.l(new PageNavigationAction(pageAction)).g().e()).e());
            DefaultPagerPageViewModel.b j11 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.mesh_onboarding_device_away_from_large_electrical_appliances).B(R.string.quick_setup_place_away_from_appliance_tip).G(R.string.mesh_onboarding_wifi_interfere).D(R.layout.view_stub_onboarding_guide_content).C(new MeshGuideContentViewModel.b().k(k()).j(h()).f()).z());
            a.b bVar2 = new a.b();
            if (this.f68517d.isEasyMeshSetup()) {
                pageAction = PageAction.FINISH;
            }
            arrayList.add(j11.i(bVar2.l(new PageNavigationAction(pageAction)).j(new PageNavigationAction(PageAction.NAVIGATE_MODAL_PAGE, "MODAL_WIFI_INTERFERE")).g().e()).e());
        }
        arrayList.add(new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().U(this.f68517d.isReAddNewDevice() ? R.drawable.mp_svg_nav_cross : R.drawable.mp_svg_nav_arrow_start).S(R.string.mesh_onboarding_plug_in_device).G(R.string.quicksetup_create_new_network_led_meet).D(R.layout.view_stub_onboarding_guide_content).F(R.layout.view_stub_onboarding_guide_led).C(new MeshGuideContentViewModel.b().g(i()).i(this.f68516c.getDeviceLedDotResource()).h(R.anim.alpha_from_zero_to_one).f()).z()).i(new a.b().l(new PageNavigationAction(PageAction.FINISH)).j(new PageNavigationAction(PageAction.NAVIGATE_MODAL_PAGE, com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a.f76794a)).g().e()).e());
        return arrayList;
    }

    private int h() {
        return this.f68517d.isEasyMeshSetup() ? R.mipmap.ic_device_router : this.f68516c.getCategoryImageResource(this.f68517d.getMasterDeviceColor());
    }

    private int i() {
        return this.f68516c.getDeviceLedOffResource(this.f68517d.getMasterDeviceColor());
    }

    @NonNull
    private List<String> j() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(f68515j);
        arrayList.add(f68514i);
        return arrayList;
    }

    @NonNull
    private List<String> k() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(f68513h);
        arrayList.add(f68512g);
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g10 = g();
        this.f68518e = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> b() {
        return this.f68518e;
    }

    public Fragment c(Context context, String str) {
        return Objects.equals(str, com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a.f76794a) ? new LedGuideTipFragment() : Objects.equals(str, "MODAL_WIFI_INTERFERE") ? new MeshReOnboardingWifiInterferFragment() : super.c(context, str);
    }
}
