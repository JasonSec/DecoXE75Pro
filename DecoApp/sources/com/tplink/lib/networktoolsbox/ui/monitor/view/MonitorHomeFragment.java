package com.tplink.lib.networktoolsbox.ui.monitor.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.res.h;
import androidx.core.view.d0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.Gson;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.base.t;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GATimeMSec;
import com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel;
import ec.a;
import gm.l;
import ic.k;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlinx.coroutines.channels.Channel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\bB\u0010CJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J8\u0010\u0014\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\tH\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\tH\u0002J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\tH\u0002J\b\u0010\u001a\u001a\u00020\u0003H\u0002J$\u0010!\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014J\u0012\u0010\"\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014J\u0016\u0010'\u001a\u00020\u00032\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%R\u0016\u0010*\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u001b\u00102\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R!\u00108\u001a\b\u0012\u0004\u0012\u000204038BX\u0002¢\u0006\f\n\u0004\b5\u0010/\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0002¢\u0006\f\n\u0004\b:\u0010/\u001a\u0004\b;\u0010<R\u001b\u0010$\u001a\u00020>8BX\u0002¢\u0006\f\n\u0004\b?\u0010/\u001a\u0004\b@\u0010A¨\u0006F"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/view/MonitorHomeFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/k;", "Lkotlin/d1;", "h1", "e1", "l1", "q1", "n1", "", "boolean", "u1", "Landroid/view/View;", "view", "", "startX", "endX", "startAlpha", "endAlpha", "onlyAlpha", "W0", "f1", "c1", "k1", "connect", "d1", "g1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "X0", "G0", "Landroidx/fragment/app/Fragment;", "fragment", "", "tag", "V0", "f", "F", "lastScrollEndX", "g", "lastAlpha", "Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/MonitorViewModel;", "h", "Lkotlin/p;", "b1", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/MonitorViewModel;", "mViewModel", "Lkotlinx/coroutines/channels/Channel;", "", "i", "Z0", "()Lkotlinx/coroutines/channels/Channel;", "channel", "Lcom/tplink/lib/networktoolsbox/ui/monitor/c;", "j", "Y0", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/c;", "adapter", "Lcom/tplink/lib/networktoolsbox/ui/monitor/view/MonitorShareFragment;", "k", "a1", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/view/MonitorShareFragment;", "<init>", "()V", "l", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class MonitorHomeFragment extends BaseFragment<k> {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final a f54416l = new a((u) null);

    /* renamed from: m  reason: collision with root package name */
    private static final float f54417m = 20.0f;

    /* renamed from: n  reason: collision with root package name */
    private static final float f54418n = 50.0f;

    /* renamed from: o  reason: collision with root package name */
    private static c f54419o;

    /* renamed from: f  reason: collision with root package name */
    private float f54420f;

    /* renamed from: g  reason: collision with root package name */
    private float f54421g = 1.0f;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f54422h = r.a(new MonitorHomeFragment$mViewModel$2(this));
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final p f54423i = r.a(MonitorHomeFragment$channel$2.f54427a);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final p f54424j = r.a(MonitorHomeFragment$adapter$2.f54426a);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final p f54425k = r.a(MonitorHomeFragment$fragment$2.f54428a);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0002XD¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0002XD¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u0012\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/view/MonitorHomeFragment$a;", "", "", "MAX_OVERLAY_TOP", "F", "getMAX_OVERLAY_TOP$annotations", "()V", "MIN_OVERLAY_TOP", "getMIN_OVERLAY_TOP$annotations", "<init>", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        private static /* synthetic */ void a() {
        }

        @JvmStatic
        private static /* synthetic */ void b() {
        }
    }

    public static final /* synthetic */ k R0(MonitorHomeFragment monitorHomeFragment) {
        return (k) monitorHomeFragment.u0();
    }

    private final void W0(View view, float f10, float f11, float f12, float f13, boolean z10) {
        ObjectAnimator objectAnimator;
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat("translationX", new float[]{f10, f11});
        PropertyValuesHolder ofFloat2 = PropertyValuesHolder.ofFloat("alpha", new float[]{f12, f13});
        if (z10) {
            objectAnimator = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{ofFloat2});
        } else {
            objectAnimator = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{ofFloat, ofFloat2});
        }
        f0.o(objectAnimator, "if (onlyAlpha) {\n       …alphaAnimation)\n        }");
        ValueAnimator ofArgb = ValueAnimator.ofArgb(new int[]{h.e(getResources(), c.f.tools_black_deep, (Resources.Theme) null), h.e(getResources(), c.f.tools_gray, (Resources.Theme) null)});
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimator).with(ofArgb);
        animatorSet.start();
    }

    /* access modifiers changed from: private */
    public final com.tplink.lib.networktoolsbox.ui.monitor.c Y0() {
        return (com.tplink.lib.networktoolsbox.ui.monitor.c) this.f54424j.getValue();
    }

    /* access modifiers changed from: private */
    public final Channel<Integer> Z0() {
        return (Channel) this.f54423i.getValue();
    }

    private final MonitorShareFragment a1() {
        return (MonitorShareFragment) this.f54425k.getValue();
    }

    /* access modifiers changed from: private */
    public final MonitorViewModel b1() {
        return (MonitorViewModel) this.f54422h.getValue();
    }

    /* access modifiers changed from: private */
    public final void c1() {
        if (k1()) {
            b1().checkWifiAvailable(new MonitorHomeFragment$getWifiInfo$1(this), new MonitorHomeFragment$getWifiInfo$2(this));
        }
    }

    /* access modifiers changed from: private */
    public final void d1(boolean z10) {
        if (Build.VERSION.SDK_INT >= 27) {
            FragmentActivity activity = getActivity();
            f0.n(activity, "null cannot be cast to non-null type com.tplink.lib.networktoolsbox.common.base.BaseActivity<*>");
            ((BaseActivity) activity).o2(b1(), new MonitorHomeFragment$getWifiInfoMain$1(this, z10), new MonitorHomeFragment$getWifiInfoMain$2(this, z10));
            return;
        }
        b1().getWifiNetworkInfo(z10);
    }

    private final void e1() {
        y.a(this).c(new MonitorHomeFragment$initData$1(this, (kotlin.coroutines.c<? super MonitorHomeFragment$initData$1>) null));
    }

    private final void f1() {
        ((k) u0()).f66490m.setAdapter(Y0());
        ((k) u0()).f66490m.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        ((k) u0()).f66490m.addItemDecoration(new t(2, (int) getResources().getDimension(c.g.tools_dp_10), false));
    }

    private final void g1() {
        ViewGroup.LayoutParams layoutParams = ((k) u0()).f66486i.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.e eVar = (CoordinatorLayout.e) layoutParams;
        CoordinatorLayout.c f10 = eVar.f();
        f0.n(f10, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior");
        AppBarLayout.ScrollingViewBehavior scrollingViewBehavior = (AppBarLayout.ScrollingViewBehavior) f10;
        Context context = getContext();
        boolean z10 = false;
        if (context != null && g.G(context, 0.0f, 1, (Object) null)) {
            z10 = true;
        }
        scrollingViewBehavior.Z(com.tplink.libtputility.platform.a.b(getContext(), z10 ? f54417m : f54418n));
        ((k) u0()).f66486i.setLayoutParams(eVar);
    }

    private final void h1() {
        n1();
        f1();
        g1();
        View view = ((k) u0()).f66487j;
        f0.o(view, "mViewBinding.space");
        g.g(view).g().r(new MonitorHomeFragment$initView$1(this)).h(new MonitorHomeFragment$initView$2(this));
        ((k) u0()).f66487j.setOnClickListener(new h(this));
        V0(a1(), "monitor_fragment");
        TextView textView = ((k) u0()).f66489l;
        f0.o(textView, "mViewBinding.tvWifiInfo");
        g.g(textView).g().r(new MonitorHomeFragment$initView$4(this)).h(new MonitorHomeFragment$initView$5(this));
        ((k) u0()).f66489l.setOnClickListener(new i(this));
    }

    /* access modifiers changed from: private */
    public static final void i1(MonitorHomeFragment monitorHomeFragment, View view) {
        if (f54419o == null) {
            f54419o = new sb.c();
        }
        if (!f54419o.b(d.b("com/tplink/lib/networktoolsbox/ui/monitor/view/MonitorHomeFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(monitorHomeFragment, "this$0");
            ((k) monitorHomeFragment.u0()).f66479b.setExpanded(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void j1(MonitorHomeFragment monitorHomeFragment, View view) {
        if (f54419o == null) {
            f54419o = new sb.c();
        }
        if (!f54419o.b(d.b("com/tplink/lib/networktoolsbox/ui/monitor/view/MonitorHomeFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(monitorHomeFragment, "this$0");
            Context context = view.getContext();
            f0.o(context, "it.context");
            if (g.q(context)) {
                ((k) monitorHomeFragment.u0()).f66479b.setExpanded(false);
            }
        }
    }

    private final boolean k1() {
        if (!NetworkToolsBox.Companion.d()) {
            return true;
        }
        return b1().isPPDialogShowed();
    }

    private final void l1() {
        ((k) u0()).f66481d.setOnClickListener(new g(this));
    }

    /* access modifiers changed from: private */
    public static final void m1(MonitorHomeFragment monitorHomeFragment, View view) {
        if (f54419o == null) {
            f54419o = new sb.c();
        }
        if (!f54419o.b(d.b("com/tplink/lib/networktoolsbox/ui/monitor/view/MonitorHomeFragment", "setOnClickListener$lambda$2", new Object[]{view}))) {
            f0.p(monitorHomeFragment, "this$0");
            sk.c.k().v(a.b.f65999e, "ActionClose", a.c.f66045v);
            monitorHomeFragment.requireActivity().finish();
            monitorHomeFragment.requireActivity().setResult(-1);
            NetworkToolsBox.a aVar = NetworkToolsBox.Companion;
            if (!aVar.d()) {
                sk.c.k().v(a.b.f66012r, a.C0487a.f65968l0, new Gson().z(new GATimeMSec((System.currentTimeMillis() - aVar.c()) / ((long) 1000))));
            }
        }
    }

    private final void n1() {
        ((k) u0()).f66488k.setNavigationOnClickListener(new j());
        ((k) u0()).f66479b.setExpanded(false);
        if (com.tplink.libtputility.platform.a.o(requireContext())) {
            ((k) u0()).f66482e.setCollapsedTitleGravity(d0.f9815c);
            ((k) u0()).f66482e.setExpandedTitleGravity(8388659);
        }
        if (isAdded()) {
            ((k) u0()).f66479b.e(new k(this));
            ((k) u0()).f66488k.setTitle(getString(NetworkToolsBox.Companion.a() ? c.r.tools_app_name : c.r.tools_box_app_name));
            TPMaterialToolBar tPMaterialToolBar = ((k) u0()).f66488k;
            f0.o(tPMaterialToolBar, "mViewBinding.toolbar");
            g.g(tPMaterialToolBar).t();
            y.a(this).c(new MonitorHomeFragment$setupToolbar$3(this, (kotlin.coroutines.c<? super MonitorHomeFragment$setupToolbar$3>) null));
        }
    }

    /* access modifiers changed from: private */
    public static final void o1(View view) {
        if (f54419o == null) {
            f54419o = new sb.c();
        }
        f54419o.b(d.b("com/tplink/lib/networktoolsbox/ui/monitor/view/MonitorHomeFragment", "setupToolbar$lambda$6", new Object[]{view}));
    }

    /* access modifiers changed from: private */
    public static final void p1(MonitorHomeFragment monitorHomeFragment, AppBarLayout appBarLayout, int i10) {
        f0.p(monitorHomeFragment, "this$0");
        TextView textView = ((k) monitorHomeFragment.u0()).f66492o;
        f0.o(textView, "mViewBinding.wifiInfoTv");
        int abs = Math.abs(i10);
        int totalScrollRange = appBarLayout.getTotalScrollRange();
        int e10 = ((com.tplink.base.util.g.e() - textView.getWidth()) / 2) - com.tplink.base.util.g.a(20.0f);
        float f10 = ((float) abs) / ((float) totalScrollRange);
        float f11 = ((float) e10) * f10;
        boolean z10 = true;
        float f12 = ((float) 1) - f10;
        if (f12 == 0.0f) {
            ((k) monitorHomeFragment.u0()).f66487j.setVisibility(0);
        } else {
            ((k) monitorHomeFragment.u0()).f66487j.setVisibility(8);
        }
        if (monitorHomeFragment.isAdded()) {
            RecyclerView recyclerView = ((k) monitorHomeFragment.u0()).f66490m;
            f0.o(recyclerView, "mViewBinding.wifiInfoGrid");
            monitorHomeFragment.W0(recyclerView, monitorHomeFragment.f54420f, f11, monitorHomeFragment.f54421g, f12, true);
            if (abs >= totalScrollRange) {
                z10 = false;
            }
            monitorHomeFragment.u1(z10);
        }
        y.a(monitorHomeFragment).c(new MonitorHomeFragment$setupToolbar$2$1(monitorHomeFragment, abs, (kotlin.coroutines.c<? super MonitorHomeFragment$setupToolbar$2$1>) null));
        ((k) monitorHomeFragment.u0()).f66484g.b(f12);
        monitorHomeFragment.f54420f = f11;
        monitorHomeFragment.f54421g = f12;
    }

    private final void q1() {
        b1().getWifiInfoList().j(this, new d(new MonitorHomeFragment$subscribeToViewModel$1(this)));
        b1().getWifiConnectAndIsDiagnosed().j(this, new e(new MonitorHomeFragment$subscribeToViewModel$2(this)));
        b1().getShowCloseBtn().j(this, new f(new MonitorHomeFragment$subscribeToViewModel$3(this)));
    }

    /* access modifiers changed from: private */
    public static final void r1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void s1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void u1(boolean z10) {
        TPCollapsingToolbarLayout tPCollapsingToolbarLayout;
        int i10;
        if (z10) {
            tPCollapsingToolbarLayout = ((k) u0()).f66482e;
            i10 = c.r.tools_wifi_info;
        } else {
            tPCollapsingToolbarLayout = ((k) u0()).f66482e;
            i10 = NetworkToolsBox.Companion.a() ? c.r.tools_app_name : c.r.tools_box_app_name;
        }
        tPCollapsingToolbarLayout.setTitle(getString(i10));
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        h1();
        l1();
        e1();
        q1();
    }

    public final void V0(@NotNull Fragment fragment, @NotNull String str) {
        f0.p(fragment, "fragment");
        f0.p(str, "tag");
        getChildFragmentManager().u().D(c.i.fragment_ly, fragment, str).r();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: X0 */
    public k o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        k d10 = k.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }
}
