package com.tplink.lib.networktoolsbox.ui.monitor.view;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.y;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.f;
import com.airbnb.lottie.g;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.google.gson.Gson;
import com.tplink.base.module.q;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GATimeMSec;
import com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel;
import ec.a;
import ic.j;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b-\u0010.J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J \u0010\u000f\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0011H\u0002J\u0012\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\u0012\u0010\u001c\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001d\u001a\u00020\u0003H\u0014J\b\u0010\u001e\u001a\u00020\u0003H\u0016R\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0002¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/view/MonitorActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/j;", "Lkotlin/d1;", "g3", "e3", "d3", "", "position", "Landroid/view/View;", "Z2", "", "fileName", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieView", "i3", "k3", "", "connect", "b3", "a3", "c3", "W2", "l3", "h3", "Landroid/os/Bundle;", "savedInstanceState", "V2", "e2", "onResume", "onBackPressed", "Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/MonitorViewModel;", "W", "Lkotlin/p;", "Y2", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/MonitorViewModel;", "mViewModel", "X", "I", "selectedItem", "Lcom/tplink/lib/networktoolsbox/ui/monitor/view/a;", "Y", "X2", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/view/a;", "adapter", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Route(path = "/landing/Main")
public final class MonitorActivity extends BaseActivity<j> {
    @NotNull
    private final p W = r.a(new MonitorActivity$mViewModel$2(this));
    /* access modifiers changed from: private */
    public int X;
    @NotNull
    private final p Y = r.a(new MonitorActivity$adapter$2(this));

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/lib/networktoolsbox/ui/monitor/view/MonitorActivity$a", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lkotlin/d1;", "N", "C", "q", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TabLayout.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MonitorActivity f54413a;

        a(MonitorActivity monitorActivity) {
            this.f54413a = monitorActivity;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
            r2 = r2.g();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void C(@org.jetbrains.annotations.Nullable com.google.android.material.tabs.TabLayout.g r2) {
            /*
                r1 = this;
                if (r2 == 0) goto L_0x000d
                android.view.View r2 = r2.g()
                if (r2 == 0) goto L_0x000d
                java.lang.Object r2 = r2.getTag()
                goto L_0x000e
            L_0x000d:
                r2 = 0
            L_0x000e:
                java.lang.String r0 = "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView"
                kotlin.jvm.internal.f0.n(r2, r0)
                com.airbnb.lottie.LottieAnimationView r2 = (com.airbnb.lottie.LottieAnimationView) r2
                r2.z()
                r0 = 0
                r2.setProgress(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.view.MonitorActivity.a.C(com.google.android.material.tabs.TabLayout$g):void");
        }

        public void N(@Nullable TabLayout.g gVar) {
        }

        public void q(@Nullable TabLayout.g gVar) {
            boolean z10;
            MonitorActivity monitorActivity;
            View g10;
            if (gVar != null) {
                this.f54413a.X = gVar.k();
            }
            Object obj = null;
            Integer valueOf = gVar != null ? Integer.valueOf(gVar.k()) : null;
            if ((valueOf != null && valueOf.intValue() == 1) || (valueOf != null && valueOf.intValue() == 2)) {
                monitorActivity = this.f54413a;
                z10 = true ^ q.m(monitorActivity);
            } else {
                monitorActivity = this.f54413a;
                z10 = false;
            }
            monitorActivity.E2(z10);
            if (!(gVar == null || (g10 = gVar.g()) == null)) {
                obj = g10.getTag();
            }
            f0.n(obj, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
            ((LottieAnimationView) obj).A();
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/lib/networktoolsbox/ui/monitor/view/MonitorActivity$b", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ViewPager2.OnPageChangeCallback {
        b() {
        }
    }

    private final void W2() {
        if (!h3() && NetworkToolsBox.Companion.d()) {
            l3();
        }
    }

    private final a X2() {
        return (a) this.Y.getValue();
    }

    /* access modifiers changed from: private */
    public final MonitorViewModel Y2() {
        return (MonitorViewModel) this.W.getValue();
    }

    private final View Z2(int i10) {
        String str;
        View inflate = LayoutInflater.from(this).inflate(c.l.tools_home_tab_item, (ViewGroup) null);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) inflate.findViewById(c.i.lottie_anim_view);
        TextView textView = (TextView) inflate.findViewById(c.i.text);
        if (i10 == 0) {
            textView.setText(getString(c.r.tools_monitor_home));
            f0.o(lottieAnimationView, "lottieAnimView");
            str = "lottie_files/tab/home.json";
        } else if (i10 != 1) {
            if (i10 == 2) {
                textView.setText(getString(c.r.tools_monitor_settings));
                f0.o(lottieAnimationView, "lottieAnimView");
                str = "lottie_files/tab/setting.json";
            }
            inflate.setTag(lottieAnimationView);
            f0.o(inflate, "view");
            return inflate;
        } else {
            textView.setText(getString(c.r.tools_monitor_discover));
            f0.o(lottieAnimationView, "lottieAnimView");
            str = "lottie_files/tab/discover.json";
        }
        i3(str, lottieAnimationView, i10);
        inflate.setTag(lottieAnimationView);
        f0.o(inflate, "view");
        return inflate;
    }

    /* access modifiers changed from: private */
    public final void a3() {
        Y2().checkWifiAvailable(new MonitorActivity$getWifiInfo$1(this), new MonitorActivity$getWifiInfo$2(this));
    }

    /* access modifiers changed from: private */
    public final void b3(boolean z10) {
        c3(z10);
    }

    /* access modifiers changed from: private */
    public final void c3(boolean z10) {
        if (!h3()) {
            W2();
        } else if (Build.VERSION.SDK_INT >= 27) {
            o2(Y2(), new MonitorActivity$getWifiInfoMain$1(this, z10), new MonitorActivity$getWifiInfoMain$2(this, z10));
        } else {
            Y2().getWifiNetworkInfo(z10);
        }
    }

    private final void d3() {
        y.a(this).c(new MonitorActivity$initData$1(this, (kotlin.coroutines.c<? super MonitorActivity$initData$1>) null));
    }

    private final void e3() {
        if (!NetworkToolsBox.Companion.d()) {
            ViewGroup.LayoutParams layoutParams = ((j) J1()).f66467b.getLayoutParams();
            layoutParams.height = 1;
            ((j) J1()).f66467b.setLayoutParams(layoutParams);
            return;
        }
        new d(((j) J1()).f66467b, ((j) J1()).f66468c, true, false, new b(this)).a();
        ((j) J1()).f66467b.h(new a(this));
        ((j) J1()).f66467b.L();
        for (int i10 = 0; i10 < 3; i10++) {
            TabLayout.g I = ((j) J1()).f66467b.I();
            f0.o(I, "viewBinding.tabLayout.newTab()");
            I.v(Z2(i10));
            ((j) J1()).f66467b.i(I);
        }
    }

    /* access modifiers changed from: private */
    public static final void f3(MonitorActivity monitorActivity, TabLayout.g gVar, int i10) {
        f0.p(monitorActivity, "this$0");
        f0.p(gVar, "tab");
        gVar.D(monitorActivity.getString(i10 != 0 ? i10 != 1 ? c.r.tools_monitor_settings : c.r.tools_monitor_discover : c.r.tools_monitor_home));
    }

    private final void g3() {
        ((j) J1()).f66468c.setAdapter(X2());
        ((j) J1()).f66468c.registerOnPageChangeCallback(new b());
        ((j) J1()).f66468c.setOffscreenPageLimit(3);
        ((j) J1()).f66468c.setUserInputEnabled(false);
        e3();
    }

    private final boolean h3() {
        if (!NetworkToolsBox.Companion.d()) {
            return true;
        }
        return Y2().isPPDialogShowed();
    }

    private final void i3(String str, LottieAnimationView lottieAnimationView, int i10) {
        g.e(this, str).f(new c(lottieAnimationView, i10, this));
    }

    /* access modifiers changed from: private */
    public static final void j3(LottieAnimationView lottieAnimationView, int i10, MonitorActivity monitorActivity, f fVar) {
        f0.p(lottieAnimationView, "$lottieView");
        f0.p(monitorActivity, "this$0");
        if (fVar != null) {
            lottieAnimationView.setComposition(fVar);
            lottieAnimationView.setProgress(i10 == monitorActivity.X ? 1.0f : 0.0f);
        }
    }

    private final void k3() {
        super.y2(MonitorActivity$observeWifiChange$1.f54414a, new MonitorActivity$observeWifiChange$2(this), new MonitorActivity$observeWifiChange$3(this), MonitorActivity$observeWifiChange$4.f54415a);
    }

    private final void l3() {
        if (B0().s0("javaClass") == null) {
            PPBottomDialogFragment pPBottomDialogFragment = new PPBottomDialogFragment();
            pPBottomDialogFragment.M2(new MonitorActivity$showPPDialog$1(this));
            FragmentManager B0 = B0();
            f0.o(B0, "supportFragmentManager");
            pPBottomDialogFragment.show(B0, "javaClass");
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: V2 */
    public j t1(@Nullable Bundle bundle) {
        j c10 = j.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        g3();
        d3();
        K2(Y2());
        k3();
        sk.c.k().u(a.b.f65999e, a.C0487a.f65993y);
    }

    public void onBackPressed() {
        NetworkToolsBox.a aVar = NetworkToolsBox.Companion;
        if (aVar.d()) {
            moveTaskToBack(true);
            return;
        }
        sk.c.k().v(a.b.f66012r, a.C0487a.f65968l0, new Gson().z(new GATimeMSec((System.currentTimeMillis() - aVar.c()) / ((long) 1000))));
        finish();
        setResult(-1);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        Y2().checkWifiAvailable(new MonitorActivity$onResume$1(this), new MonitorActivity$onResume$2(this));
    }
}
