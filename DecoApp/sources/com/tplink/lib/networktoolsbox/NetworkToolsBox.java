package com.tplink.lib.networktoolsbox;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.core.e;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.google.gson.Gson;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.repository.GuidingRepository;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
import com.tplink.lib.networktoolsbox.common.utils.b;
import com.tplink.lib.networktoolsbox.common.utils.h;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAStartUpInfo;
import ec.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.Koin;
import org.koin.core.a;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 %2\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b#\u0010$J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J&\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J&\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J&\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J&\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J,\u0010\u0019\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017J$\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nJ$\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0010R\u001b\u0010\"\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/tplink/lib/networktoolsbox/NetworkToolsBox;", "Lorg/koin/core/a;", "Landroid/content/Context;", "context", "Lkotlin/d1;", "trackPermission", "Landroid/app/Activity;", "activity", "", "requestCode", "Lcom/alibaba/android/arouter/facade/callback/NavigationCallback;", "navigationCallback", "rout2MainActivity", "Landroidx/fragment/app/Fragment;", "fragment", "rout2GuideActivity", "", "isFirstAccess", "Landroid/app/Application;", "application", "Lmb/d;", "accountContext", "debugARouter", "", "pingUrl", "init", "launch", "enable", "configShortCut", "Lcom/tplink/lib/networktoolsbox/common/repository/GuidingRepository;", "guideRepo$delegate", "Lkotlin/p;", "getGuideRepo", "()Lcom/tplink/lib/networktoolsbox/common/repository/GuidingRepository;", "guideRepo", "<init>", "()V", "Companion", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class NetworkToolsBox implements org.koin.core.a {
    @NotNull
    public static final a Companion = new a((u) null);
    public static final int DEFAULT_REQ_CODE = 1000;
    /* access modifiers changed from: private */
    public static boolean IS_INDEPENDENT_APP = true;
    /* access modifiers changed from: private */
    @NotNull
    public static final NetworkToolsBox instance = new NetworkToolsBox();
    /* access modifiers changed from: private */
    public static long startUpTime;
    @NotNull
    private final p guideRepo$delegate = r.a(NetworkToolsBox$guideRepo$2.f53813a);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0006XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/NetworkToolsBox$a;", "", "", "d", "Lcom/tplink/lib/networktoolsbox/NetworkToolsBox;", "instance", "Lcom/tplink/lib/networktoolsbox/NetworkToolsBox;", "b", "()Lcom/tplink/lib/networktoolsbox/NetworkToolsBox;", "IS_INDEPENDENT_APP", "Z", "a", "()Z", "e", "(Z)V", "", "startUpTime", "J", "c", "()J", "f", "(J)V", "", "DEFAULT_REQ_CODE", "I", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public final boolean a() {
            return NetworkToolsBox.IS_INDEPENDENT_APP;
        }

        @NotNull
        public final NetworkToolsBox b() {
            return NetworkToolsBox.instance;
        }

        public final long c() {
            return NetworkToolsBox.startUpTime;
        }

        public final boolean d() {
            return a();
        }

        public final void e(boolean z10) {
            NetworkToolsBox.IS_INDEPENDENT_APP = z10;
        }

        public final void f(long j10) {
            NetworkToolsBox.startUpTime = j10;
        }
    }

    private NetworkToolsBox() {
    }

    private final GuidingRepository getGuideRepo() {
        return (GuidingRepository) this.guideRepo$delegate.getValue();
    }

    public static /* synthetic */ void init$default(NetworkToolsBox networkToolsBox, Application application, d dVar, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str = null;
        }
        networkToolsBox.init(application, dVar, z10, str);
    }

    private final boolean isFirstAccess(Context context) {
        return !getGuideRepo().getGuidingFinish(context);
    }

    public static /* synthetic */ void launch$default(NetworkToolsBox networkToolsBox, Activity activity, int i10, NavigationCallback navigationCallback, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1000;
        }
        if ((i11 & 4) != 0) {
            navigationCallback = null;
        }
        networkToolsBox.launch(activity, i10, navigationCallback);
    }

    public static /* synthetic */ void launch$default(NetworkToolsBox networkToolsBox, Fragment fragment, int i10, NavigationCallback navigationCallback, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1000;
        }
        if ((i11 & 4) != 0) {
            navigationCallback = null;
        }
        networkToolsBox.launch(fragment, i10, navigationCallback);
    }

    private final void rout2GuideActivity(Activity activity, int i10, NavigationCallback navigationCallback) {
        com.alibaba.android.arouter.launcher.a.j().d("/guiding/Main").withTransition(c.a.tools_slide_in_right, c.a.tools_slide_out_left).navigation(activity, i10, navigationCallback);
    }

    private final void rout2GuideActivity(Fragment fragment, int i10, NavigationCallback navigationCallback) {
        Postcard d10 = com.alibaba.android.arouter.launcher.a.j().d("/guiding/Main");
        e.c(d10);
        fragment.startActivityForResult(new Intent(fragment.requireContext(), d10.getDestination()), i10);
    }

    static /* synthetic */ void rout2GuideActivity$default(NetworkToolsBox networkToolsBox, Activity activity, int i10, NavigationCallback navigationCallback, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1000;
        }
        if ((i11 & 4) != 0) {
            navigationCallback = null;
        }
        networkToolsBox.rout2GuideActivity(activity, i10, navigationCallback);
    }

    static /* synthetic */ void rout2GuideActivity$default(NetworkToolsBox networkToolsBox, Fragment fragment, int i10, NavigationCallback navigationCallback, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1000;
        }
        if ((i11 & 4) != 0) {
            navigationCallback = null;
        }
        networkToolsBox.rout2GuideActivity(fragment, i10, navigationCallback);
    }

    private final void rout2MainActivity(Activity activity, int i10, NavigationCallback navigationCallback) {
        com.alibaba.android.arouter.launcher.a.j().d("/landing/Main").withTransition(c.a.tools_slide_in_right, c.a.tools_slide_out_left).navigation(activity, i10, navigationCallback);
    }

    private final void rout2MainActivity(Fragment fragment, int i10, NavigationCallback navigationCallback) {
        Postcard d10 = com.alibaba.android.arouter.launcher.a.j().d("/landing/Main");
        e.c(d10);
        fragment.startActivityForResult(new Intent(fragment.requireContext(), d10.getDestination()), i10);
    }

    static /* synthetic */ void rout2MainActivity$default(NetworkToolsBox networkToolsBox, Activity activity, int i10, NavigationCallback navigationCallback, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1000;
        }
        if ((i11 & 4) != 0) {
            navigationCallback = null;
        }
        networkToolsBox.rout2MainActivity(activity, i10, navigationCallback);
    }

    static /* synthetic */ void rout2MainActivity$default(NetworkToolsBox networkToolsBox, Fragment fragment, int i10, NavigationCallback navigationCallback, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1000;
        }
        if ((i11 & 4) != 0) {
            navigationCallback = null;
        }
        networkToolsBox.rout2MainActivity(fragment, i10, navigationCallback);
    }

    private final void trackPermission(Context context) {
        sk.c.k().v(a.b.f65996b, a.C0487a.f65947b, new Gson().z(new GAStartUpInfo(ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0, b.f54049a.a(context))));
    }

    public final void configShortCut(boolean z10) {
        new h().b((Context) getKoin().y().t(n0.d(Context.class), (up.a) null, (gm.a<tp.a>) null), z10);
    }

    @NotNull
    public Koin getKoin() {
        return a.C0728a.a(this);
    }

    public final void init(@Nullable Application application, @NotNull d dVar, boolean z10, @Nullable String str) {
        f0.p(dVar, "accountContext");
        if (z10) {
            com.alibaba.android.arouter.launcher.a.r();
            com.alibaba.android.arouter.launcher.a.q();
        }
        com.alibaba.android.arouter.launcher.a.k(application);
        if (application != null) {
            qp.b.c(new NetworkToolsBox$init$1$1(application, this, dVar));
        }
        if (str != null) {
            ((WifiRepository) getKoin().y().t(n0.d(WifiRepository.class), (up.a) null, (gm.a<tp.a>) null)).setPingUrl(str);
        }
        IS_INDEPENDENT_APP = false;
    }

    public final void launch(@NotNull Activity activity, int i10, @Nullable NavigationCallback navigationCallback) {
        f0.p(activity, "activity");
        if (!IS_INDEPENDENT_APP) {
            startUpTime = System.currentTimeMillis();
            sk.c.k().u(a.b.f66012r, a.C0487a.f65966k0);
        }
        if (isFirstAccess(activity)) {
            rout2GuideActivity(activity, i10, navigationCallback);
            return;
        }
        rout2MainActivity(activity, i10, navigationCallback);
        trackPermission(activity);
    }

    public final void launch(@NotNull Fragment fragment, int i10, @Nullable NavigationCallback navigationCallback) {
        f0.p(fragment, "fragment");
        Context requireContext = fragment.requireContext();
        f0.o(requireContext, "fragment.requireContext()");
        if (isFirstAccess(requireContext)) {
            rout2GuideActivity(fragment, i10, navigationCallback);
        } else {
            rout2MainActivity(fragment, i10, navigationCallback);
        }
    }
}
