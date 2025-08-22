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
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.adapter.GuidePlacesListAdapter;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.utils.e;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.guiding.viewModel.GuideViewModel;
import gm.l;
import ic.w0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J$\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0013H\u0016J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroThirdShareFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/w0;", "Lkotlin/d1;", "P0", "Q0", "S0", "O0", "N0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "L0", "G0", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Lcom/tplink/lib/networktoolsbox/ui/guiding/viewModel/GuideViewModel;", "f", "Lkotlin/p;", "M0", "()Lcom/tplink/lib/networktoolsbox/ui/guiding/viewModel/GuideViewModel;", "mViewModel", "Lcom/tplink/lib/networktoolsbox/common/adapter/GuidePlacesListAdapter;", "g", "Lcom/tplink/lib/networktoolsbox/common/adapter/GuidePlacesListAdapter;", "adapter", "<init>", "()V", "h", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class GuideIntroThirdShareFragment extends BaseFragment<w0> {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f54327h = new a((u) null);

    /* renamed from: i  reason: collision with root package name */
    private static c f54328i;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f54329f = r.a(new GuideIntroThirdShareFragment$mViewModel$2(this));
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private GuidePlacesListAdapter f54330g;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroThirdShareFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroThirdShareFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final GuideIntroThirdShareFragment a() {
            return new GuideIntroThirdShareFragment();
        }
    }

    public static final /* synthetic */ w0 J0(GuideIntroThirdShareFragment guideIntroThirdShareFragment) {
        return (w0) guideIntroThirdShareFragment.u0();
    }

    /* access modifiers changed from: private */
    public final GuideViewModel M0() {
        return (GuideViewModel) this.f54329f.getValue();
    }

    private final void N0() {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        GuidePlacesListAdapter guidePlacesListAdapter = new GuidePlacesListAdapter(requireContext, M0().getPlacesItemList(), new GuideIntroThirdShareFragment$initList$1(this));
        this.f54330g = guidePlacesListAdapter;
        guidePlacesListAdapter.setHasStableIds(true);
        ((w0) u0()).f66887c.setAdapter(this.f54330g);
        Resources resources = getResources();
        int i10 = c.g.tools_dp_10;
        int e10 = h.e(getResources(), c.f.tools_transparent, (Resources.Theme) null);
        ((w0) u0()).f66887c.addItemDecoration(new e.b().j((int) resources.getDimension(i10), e10, (int) getResources().getDimension(i10)).l((int) getResources().getDimension(i10)).i((int) getResources().getDimension(i10)).h());
        ((w0) u0()).f66887c.setLayoutManager(new LinearLayoutManager(getActivity()));
    }

    private final void O0() {
        if (getActivity() instanceof AppCompatActivity) {
            setHasOptionsMenu(true);
            F0(((w0) u0()).f66888d);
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
    }

    private final void P0() {
        O0();
        N0();
        g.x(((w0) u0()).f66888d, ((w0) u0()).f66889e);
        Q0();
    }

    private final void Q0() {
        ((w0) u0()).f66886b.setOnClickListener(new l(this));
    }

    /* access modifiers changed from: private */
    public static final void R0(GuideIntroThirdShareFragment guideIntroThirdShareFragment, View view) {
        if (f54328i == null) {
            f54328i = new sb.c();
        }
        if (!f54328i.b(d.b("com/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroThirdShareFragment", "setOnClickListener$lambda$0", new Object[]{view}))) {
            f0.p(guideIntroThirdShareFragment, "this$0");
            ExtensionKt.L(guideIntroThirdShareFragment, c.i.action_guideIntroThirdShareFragment_to_guideIntroFourthShareFragment);
        }
    }

    private final void S0() {
        M0().getPlacesChecked().j(this, new m(new GuideIntroThirdShareFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void T0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        P0();
        S0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: L0 */
    public w0 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        w0 d10 = w0.d(layoutInflater, viewGroup, false);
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
        ExtensionKt.L(this, c.i.action_guideIntroThirdShareFragment_to_guideIntroFourthShareFragment);
        M0().initPlacesItemList();
        GuidePlacesListAdapter guidePlacesListAdapter = this.f54330g;
        if (guidePlacesListAdapter != null) {
            guidePlacesListAdapter.j(M0().getPlacesItemList());
        }
        return true;
    }
}
