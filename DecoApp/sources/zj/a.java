package zj;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.navigation.PageNavigationAction;
import com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.tip.LedGuideTipFragment;
import com.tplink.tpm5.component.quicksetup.view.common.a;
import com.tplink.tpm5.component.quicksetup.view.fastswitch.step.switchguide.tip.DiffModeTipFragment;
import com.tplink.tpm5.util.spannable.d;
import java.util.ArrayList;
import java.util.List;

public class a extends com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a {

    /* renamed from: f  reason: collision with root package name */
    private static final int f87552f = 16;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f87553c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f87554d;

    /* renamed from: e  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> f87555e;

    public a(boolean z10, boolean z11) {
        this.f87553c = z10;
        this.f87554d = z11;
    }

    @NonNull
    private List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g(Context context) {
        DefaultPagerPageViewModel.b bVar;
        PageNavigationAction pageNavigationAction;
        a.b bVar2;
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar3 = new DefaultPagerPageViewModel.b();
        Integer valueOf = Integer.valueOf(R.layout.fragment_onboarding_mesh_guide_generic);
        DefaultPagerPageViewModel.b j10 = bVar3.g(valueOf).j(new MeshGuidePageViewModel.b().U(R.drawable.mp_svg_nav_cross).T(R.string.talkback_close).S(R.string.fast_switch_replace_main_deco).B(R.string.fast_switch_replace_main_deco_tip).P(d.H().z(context, context.getString(R.string.fast_switch_replace_main_deco_note), R.drawable.mp_ad_svg_help_highlight_clickable, false, 16, 16, (d.s) null)).D(R.layout.view_stub_fast_switch_guide_content).z());
        a.b bVar4 = new a.b();
        PageAction pageAction = PageAction.NAVIGATE_FORWARD;
        DefaultPagerPageViewModel.b<T> i10 = j10.i(bVar4.l(new PageNavigationAction(pageAction)).g().e());
        Integer valueOf2 = Integer.valueOf(R.id.tv_guide_tip);
        PageAction pageAction2 = PageAction.NAVIGATE_MODAL_PAGE;
        arrayList.add(i10.h(valueOf2, new PageNavigationAction(pageAction2, com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a.f76795b)).e());
        if (this.f87554d) {
            return arrayList;
        }
        if (this.f87553c) {
            bVar = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.quicksetup_create_new_network_take_out_title).L(R.string.fast_switch_need_tip_1).N(R.string.fast_switch_need_tip_2).M(R.string.fast_switch_need_tip_3).G(R.string.quicksetup_create_new_network_led_meet).D(R.layout.view_stub_fast_switch_need).z());
            bVar2 = new a.b().l(new PageNavigationAction(pageAction));
            pageNavigationAction = new PageNavigationAction(pageAction2, com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a.f76794a);
        } else {
            bVar = new DefaultPagerPageViewModel.b().g(valueOf).j(new MeshGuidePageViewModel.b().S(R.string.quicksetup_create_new_network_take_out_title).L(R.string.fast_switch_need_tip_1).N(R.string.fast_switch_need_tip_2).G(R.string.quicksetup_create_new_network_led_meet).D(R.layout.view_stub_fast_switch_need_no_internet).z());
            bVar2 = new a.b().l(new PageNavigationAction(pageAction));
            pageNavigationAction = new PageNavigationAction(pageAction2, com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a.f76794a);
        }
        arrayList.add(bVar.i(bVar2.j(pageNavigationAction).g().e()).e());
        return arrayList;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> g10 = g(context);
        this.f87555e = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> b() {
        return this.f87555e;
    }

    public Fragment c(Context context, String str) {
        return com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a.f76794a.equals(str) ? new LedGuideTipFragment() : com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base.a.f76795b.equals(str) ? new DiffModeTipFragment() : super.c(context, str);
    }
}
