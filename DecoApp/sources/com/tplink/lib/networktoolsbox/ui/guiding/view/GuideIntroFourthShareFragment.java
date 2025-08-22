package com.tplink.lib.networktoolsbox.ui.guiding.view;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.h;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.google.gson.Gson;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.adapter.GuidePlacesListAdapter;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.utils.e;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAGuideInfo;
import com.tplink.lib.networktoolsbox.ui.guiding.viewModel.GuideViewModel;
import ec.a;
import gm.l;
import ic.s0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J$\u0010\u0011\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0015H\u0016J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016R\u001b\u0010 \u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroFourthShareFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/s0;", "Lkotlin/d1;", "Q0", "S0", "U0", "P0", "N0", "O0", "R0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "L0", "G0", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Lcom/tplink/lib/networktoolsbox/ui/guiding/viewModel/GuideViewModel;", "f", "Lkotlin/p;", "M0", "()Lcom/tplink/lib/networktoolsbox/ui/guiding/viewModel/GuideViewModel;", "mViewModel", "Lcom/tplink/lib/networktoolsbox/common/adapter/GuidePlacesListAdapter;", "g", "Lcom/tplink/lib/networktoolsbox/common/adapter/GuidePlacesListAdapter;", "adapter", "<init>", "()V", "h", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class GuideIntroFourthShareFragment extends BaseFragment<s0> {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f54307h = new a((u) null);

    /* renamed from: i  reason: collision with root package name */
    private static c f54308i;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f54309f = r.a(new GuideIntroFourthShareFragment$mViewModel$2(this));
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private GuidePlacesListAdapter f54310g;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroFourthShareFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroFourthShareFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final GuideIntroFourthShareFragment a() {
            return new GuideIntroFourthShareFragment();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroFourthShareFragment$b", "Lcom/alibaba/android/arouter/facade/callback/NavigationCallback;", "Lcom/alibaba/android/arouter/facade/Postcard;", "postcard", "Lkotlin/d1;", "onLost", "onFound", "onInterrupt", "onArrival", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements NavigationCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GuideIntroFourthShareFragment f54311a;

        b(GuideIntroFourthShareFragment guideIntroFourthShareFragment) {
            this.f54311a = guideIntroFourthShareFragment;
        }

        public void onArrival(@Nullable Postcard postcard) {
            FragmentActivity activity = this.f54311a.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }

        public void onFound(@Nullable Postcard postcard) {
        }

        public void onInterrupt(@Nullable Postcard postcard) {
        }

        public void onLost(@Nullable Postcard postcard) {
        }
    }

    public static final /* synthetic */ s0 J0(GuideIntroFourthShareFragment guideIntroFourthShareFragment) {
        return (s0) guideIntroFourthShareFragment.u0();
    }

    /* access modifiers changed from: private */
    public final GuideViewModel M0() {
        return (GuideViewModel) this.f54309f.getValue();
    }

    private final void N0() {
        ((s0) u0()).f66749b.setImageResource(M0().getIndependent() ? c.h.tools_guide_3_next : c.h.tools_guide_4_ok);
        ((s0) u0()).f66749b.setContentDescription(getString(M0().getIndependent() ? c.r.tools_action_next : c.r.tools_action_done));
    }

    private final void O0() {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        GuidePlacesListAdapter guidePlacesListAdapter = new GuidePlacesListAdapter(requireContext, M0().getConcernsItemList(), new GuideIntroFourthShareFragment$initList$1(this));
        this.f54310g = guidePlacesListAdapter;
        guidePlacesListAdapter.setHasStableIds(true);
        ((s0) u0()).f66750c.setAdapter(this.f54310g);
        Resources resources = getResources();
        int i10 = c.g.tools_dp_10;
        int e10 = h.e(getResources(), c.f.tools_transparent, (Resources.Theme) null);
        ((s0) u0()).f66750c.addItemDecoration(new e.b().j((int) resources.getDimension(i10), e10, (int) getResources().getDimension(i10)).l((int) getResources().getDimension(i10)).i((int) getResources().getDimension(i10)).h());
        ((s0) u0()).f66750c.setLayoutManager(new LinearLayoutManager(getActivity()));
    }

    private final void P0() {
        setHasOptionsMenu(true);
        F0(((s0) u0()).f66751d);
        FragmentActivity activity = getActivity();
        ActionBar actionBar = null;
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            actionBar = appCompatActivity.W0();
        }
        if (actionBar != null) {
            actionBar.A0("");
        }
    }

    private final void Q0() {
        P0();
        O0();
        N0();
        g.x(((s0) u0()).f66751d, ((s0) u0()).f66752e);
        S0();
    }

    private final void R0() {
        M0().saveUserConfig();
        com.alibaba.android.arouter.launcher.a.j().d("/landing/Main").navigation((Context) getActivity(), (NavigationCallback) new b(this));
    }

    private final void S0() {
        ((s0) u0()).f66749b.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void T0(GuideIntroFourthShareFragment guideIntroFourthShareFragment, View view) {
        if (f54308i == null) {
            f54308i = new sb.c();
        }
        if (!f54308i.b(d.b("com/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroFourthShareFragment", "setOnClickListener$lambda$0", new Object[]{view}))) {
            f0.p(guideIntroFourthShareFragment, "this$0");
            if (NetworkToolsBox.Companion.d()) {
                ExtensionKt.L(guideIntroFourthShareFragment, c.i.action_guideIntroFourthShareFragment_to_guideIntroPermissionFragment);
            } else {
                guideIntroFourthShareFragment.R0();
            }
            sk.c.k().v(a.b.f65998d, a.C0487a.f65953e, new Gson().z(new GAGuideInfo(guideIntroFourthShareFragment.M0().getPlacesList(), guideIntroFourthShareFragment.M0().getConcernList())));
        }
    }

    private final void U0() {
        M0().getConcernsChecked().j(this, new c(new GuideIntroFourthShareFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void V0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        Q0();
        U0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: L0 */
    public s0 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        s0 d10 = s0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        menuInflater.inflate(c.m.tools_menu_guide_skip, menu);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != c.i.menu_guide_skip) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (NetworkToolsBox.Companion.d()) {
            ExtensionKt.L(this, c.i.action_guideIntroFourthShareFragment_to_guideIntroPermissionFragment);
            M0().initConcernsItemList();
        } else {
            M0().initConcernsItemList();
            R0();
        }
        GuidePlacesListAdapter guidePlacesListAdapter = this.f54310g;
        if (guidePlacesListAdapter != null) {
            guidePlacesListAdapter.j(M0().getConcernsItemList());
        }
        sk.c.k().v(a.b.f65998d, "ActionSkip", new Gson().z(new GAGuideInfo(M0().getPlacesList(), M0().getConcernList())));
        return true;
    }
}
