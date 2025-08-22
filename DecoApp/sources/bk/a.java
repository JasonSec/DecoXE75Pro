package bk;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.navigation.PageNavigationAction;
import com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuideContentViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuideTipViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.tip.LedGuideTipFragment;
import com.tplink.tpm5.component.quicksetup.view.common.a;
import com.tplink.tpm5.component.quicksetup.view.re.step.installguide.tip.MeshReOnboardingWifiInterferFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class a extends com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a {

    /* renamed from: f  reason: collision with root package name */
    public static final String f68500f = "MODAL_WIFI_INTERFERE";

    /* renamed from: g  reason: collision with root package name */
    private static final String f68501g = "pag/onboarding/installguide/mesh_onboarding_away_from_large_electrical_appliances_first.pag";

    /* renamed from: h  reason: collision with root package name */
    private static final String f68502h = "pag/onboarding/installguide/mesh_onboarding_away_from_large_electrical_appliances_second.pag";

    /* renamed from: i  reason: collision with root package name */
    private static final String f68503i = "pag/onboarding/installguide/mesh_onboarding_open_area_first.pag";

    /* renamed from: j  reason: collision with root package name */
    private static final String f68504j = "pag/onboarding/installguide/mesh_onboarding_open_area_second.pag";

    /* renamed from: k  reason: collision with root package name */
    private static final String f68505k = "pag/onboarding/installguide/mesh_onboarding_first_floor.pag";

    /* renamed from: l  reason: collision with root package name */
    private static final String f68506l = "pag/onboarding/installguide/mesh_onboarding_second_floor.pag";

    /* renamed from: m  reason: collision with root package name */
    private static final String f68507m = "pag/onboarding/installguide/mesh_onboarding_third_floor.pag";

    /* renamed from: c  reason: collision with root package name */
    private boolean f68508c;

    /* renamed from: d  reason: collision with root package name */
    private final OnboardingDeviceModel f68509d;

    /* renamed from: e  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> f68510e;

    public a(OnboardingDeviceModel onboardingDeviceModel) {
        this.f68508c = false;
        this.f68509d = onboardingDeviceModel;
    }

    public a(OnboardingDeviceModel onboardingDeviceModel, boolean z10) {
        this.f68509d = onboardingDeviceModel;
        this.f68508c = z10;
    }

    @NonNull
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g() {
        ArrayList arrayList = new ArrayList();
        boolean z10 = this.f68508c;
        Integer valueOf = Integer.valueOf(R.layout.fragment_onboarding_mesh_guide_generic);
        if (!z10) {
            arrayList.add(new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().U(R.drawable.mp_svg_nav_cross).T(R.string.talkback_close).S(R.string.quicksetup_add_new_device_find_position_title).B(R.string.quicksetup_find_suitable_spot_comment).E(R.layout.view_stub_onboarding_guide_floor).O(new MeshGuideTipViewModel.b().d(this.f68509d.getCategoryImageResource()).e(i()).c()).I(R.string.common_next).z()).i(new a.b().h(new PageNavigationAction(PageAction.FINISH)).k(new PageNavigationAction(PageAction.NAVIGATE_FORWARD)).g().e()).e());
        }
        int i10 = 8;
        DefaultPagerPageViewModel.b j10 = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().Y(this.f68508c ? 8 : 0).X(this.f68508c ? 0 : 8).S(R.string.mesh_onboarding_device_palce_out_in_open).B(R.string.mesh_onboarding_device_palce_in_open_space).D(R.layout.view_stub_onboarding_guide_content).C(new MeshGuideContentViewModel.b().k(h()).j(this.f68509d.getCategoryImageResource()).f()).I(R.string.common_next).z());
        a.b bVar = new a.b();
        PageAction pageAction = PageAction.NAVIGATE_BACKWARD;
        PageNavigationAction pageNavigationAction = null;
        arrayList.add(j10.i(bVar.h(new PageNavigationAction(pageAction)).i(this.f68508c ? new PageNavigationAction(PageAction.EXIT) : null).k(new PageNavigationAction(PageAction.NAVIGATE_FORWARD)).g().e()).e());
        DefaultPagerPageViewModel.b g10 = new DefaultPagerPageViewModel.b().g(valueOf);
        MeshGuidePageViewModel.b bVar2 = new MeshGuidePageViewModel.b();
        if (this.f68508c) {
            i10 = 0;
        }
        DefaultPagerPageViewModel.b j11 = g10.j(bVar2.X(i10).S(R.string.mesh_onboarding_device_away_from_large_electrical_appliances).B(R.string.quicksetup_find_suitable_spot_tip_away_ele_apl).G(R.string.mesh_onboarding_wifi_interfere).D(R.layout.view_stub_onboarding_guide_content).C(new MeshGuideContentViewModel.b().k(j()).j(this.f68509d.getCategoryImageResource()).f()).I(this.f68508c ? -1 : R.string.common_done).z());
        a.b h10 = new a.b().h(new PageNavigationAction(pageAction));
        if (this.f68508c) {
            pageNavigationAction = new PageNavigationAction(PageAction.EXIT);
        }
        arrayList.add(j11.i(h10.i(pageNavigationAction).k(new PageNavigationAction(PageAction.FINISH)).j(new PageNavigationAction(PageAction.NAVIGATE_MODAL_PAGE, "MODAL_WIFI_INTERFERE")).g().e()).e());
        return arrayList;
    }

    @NonNull
    private List<String> h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(f68504j);
        arrayList.add(f68503i);
        return arrayList;
    }

    @NonNull
    private List<String> i() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(f68505k);
        arrayList.add(f68506l);
        arrayList.add(f68507m);
        return arrayList;
    }

    @NonNull
    private List<String> j() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(f68502h);
        arrayList.add(f68501g);
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g10 = g();
        this.f68510e = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> b() {
        return this.f68510e;
    }

    public Fragment c(Context context, String str) {
        return Objects.equals(str, com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a.f76794a) ? new LedGuideTipFragment() : Objects.equals(str, "MODAL_WIFI_INTERFERE") ? new MeshReOnboardingWifiInterferFragment() : super.c(context, str);
    }
}
