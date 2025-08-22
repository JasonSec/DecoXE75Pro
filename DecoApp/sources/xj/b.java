package xj;

import android.content.Context;
import androidx.annotation.NonNull;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.navigation.PageNavigationAction;
import com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction;
import com.tplink.tpm5.component.onboarding.template.navigation.data.PageNavigationData;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.MeshPageBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePagViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;
import com.tplink.tpm5.component.quicksetup.view.common.a;
import java.util.ArrayList;
import java.util.List;

public class b extends a {

    /* renamed from: c  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> f87528c;

    @NonNull
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(R.layout.fragment_onboarding_mesh_guide_generic)).j(new MeshGuidePageViewModel.b().S(R.string.quicksetup_create_new_network_connect_your_cpe_title).B(R.string.quicksetup_create_new_network_connect_your_cpe).Q(R.string.quicksetup_create_new_network_not_connect_ethernet).R(R.string.quicksetup_create_new_network_sim_already_inserted).H(new MeshGuidePagViewModel.b().e(MeshGuidePagViewModel.f76828y).c()).J(a.d.f59575o4).z()).i(new a.b().h(new PageNavigationAction(PageAction.NAVIGATE_BACKWARD)).l(new PageNavigationAction(PageAction.NAVIGATE_FORWARD, new PageNavigationData((Object) MeshPageBaseFragment.f76788s))).g().e()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g10 = g();
        this.f87528c = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> b() {
        return this.f87528c;
    }
}
