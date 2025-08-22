package com.tplink.apps.design.media;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import b.b;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u001bB\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0003J\b\u0010\u0007\u001a\u00020\u0006H\u0003R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0016\u0010\u000f\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0016\u0010\u0011\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0016\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/design/media/g;", "Lcom/tplink/apps/design/media/MediaManager;", "Lkotlin/d1;", "K", "O", "L", "", "N", "", "j", "Ljava/lang/String;", "titleText", "k", "messageText", "l", "positiveText", "m", "negativeText", "n", "Z", "isFirstRequest", "Landroidx/fragment/app/FragmentActivity;", "activityContext", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "o", "a", "b", "design_release"}, k = 1, mv = {1, 7, 1})
public final class g extends MediaManager {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final b f29576o = new b((u) null);
    /* access modifiers changed from: private */
    @RequiresApi(31)
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final String f29577p = "android.permission.BLUETOOTH_SCAN";
    /* access modifiers changed from: private */
    @RequiresApi(31)
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final String f29578q = "android.permission.BLUETOOTH_CONNECT";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public String f29579j = "";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public String f29580k = "";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public String f29581l = "";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public String f29582m = "";
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public boolean f29583n;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/design/media/g$a;", "", "Lkotlin/d1;", "a", "", "text", "i", "f", "h", "g", "", "isFirstRequest", "b", "Lcom/tplink/apps/design/media/s;", "listener", "c", "Lcom/tplink/apps/design/media/w;", "e", "Lcom/tplink/apps/design/media/v;", "d", "Lcom/tplink/apps/design/media/g;", "Lcom/tplink/apps/design/media/g;", "bluetoothPermissionManager", "Landroidx/fragment/app/FragmentActivity;", "activityContext", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "design_release"}, k = 1, mv = {1, 7, 1})
    public static class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final g f29584a;

        public a(@NotNull FragmentActivity fragmentActivity) {
            f0.p(fragmentActivity, "activityContext");
            this.f29584a = new g(fragmentActivity);
        }

        public final void a() {
            this.f29584a.K();
        }

        @NotNull
        public final a b(boolean z10) {
            this.f29584a.f29583n = z10;
            return this;
        }

        @NotNull
        public final a c(@Nullable s sVar) {
            this.f29584a.n(sVar);
            return this;
        }

        @NotNull
        public final a d(@NotNull v vVar) {
            f0.p(vVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.f29584a.p(vVar);
            return this;
        }

        @NotNull
        public final a e(@Nullable w wVar) {
            this.f29584a.q(wVar);
            return this;
        }

        @NotNull
        public final a f(@NotNull String str) {
            f0.p(str, e.f16351i);
            this.f29584a.f29580k = str;
            return this;
        }

        @NotNull
        public final a g(@NotNull String str) {
            f0.p(str, e.f16351i);
            this.f29584a.f29582m = str;
            return this;
        }

        @NotNull
        public final a h(@NotNull String str) {
            f0.p(str, e.f16351i);
            this.f29584a.f29581l = str;
            return this;
        }

        @NotNull
        public final a i(@NotNull String str) {
            f0.p(str, e.f16351i);
            this.f29584a.f29579j = str;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R \u0010\u0007\u001a\u00020\u00068\u0006XD¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR \u0010\r\u001a\u00020\u00068\u0006XD¢\u0006\u0012\n\u0004\b\r\u0010\b\u0012\u0004\b\u000f\u0010\f\u001a\u0004\b\u000e\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/tplink/apps/design/media/g$b;", "", "Landroid/content/Context;", "context", "", "e", "", "BLUETOOTH_SCAN", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getBLUETOOTH_SCAN$annotations", "()V", "BLUETOOTH_CONNECT", "a", "getBLUETOOTH_CONNECT$annotations", "<init>", "design_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(u uVar) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void b() {
        }

        @JvmStatic
        public static /* synthetic */ void d() {
        }

        @NotNull
        public final String a() {
            return g.f29578q;
        }

        @NotNull
        public final String c() {
            return g.f29577p;
        }

        @JvmStatic
        public final boolean e(@NotNull Context context) {
            f0.p(context, "context");
            if (Build.VERSION.SDK_INT >= 31) {
                return ContextCompat.checkSelfPermission(context, c()) == 0 && ContextCompat.checkSelfPermission(context, a()) == 0;
            }
            return true;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(@NotNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        f0.p(fragmentActivity, "activityContext");
    }

    @NotNull
    public static final String H() {
        return f29576o.a();
    }

    @NotNull
    public static final String I() {
        return f29576o.c();
    }

    @JvmStatic
    public static final boolean J(@NotNull Context context) {
        return f29576o.e(context);
    }

    /* access modifiers changed from: private */
    public final void K() {
        if (Build.VERSION.SDK_INT >= 31) {
            L();
            return;
        }
        w j10 = j();
        if (j10 != null) {
            j10.a();
        }
    }

    @RequiresApi(api = 31)
    private final void L() {
        if (this.f29583n || N()) {
            ArrayList arrayList = new ArrayList();
            FragmentActivity e10 = e();
            String str = f29577p;
            if (ContextCompat.checkSelfPermission(e10, str) != 0) {
                arrayList.add(str);
            }
            FragmentActivity e11 = e();
            String str2 = f29578q;
            if (ContextCompat.checkSelfPermission(e11, str2) != 0) {
                arrayList.add(str2);
            }
            b.l lVar = new b.l();
            Object[] array = arrayList.toArray(new String[0]);
            f0.n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            u(lVar, array, new f(this));
            return;
        }
        O();
    }

    /* access modifiers changed from: private */
    public static final void M(g gVar, Map map) {
        f0.p(gVar, "this$0");
        v i10 = gVar.i();
        if (i10 != null) {
            i10.a();
        }
        boolean z10 = true;
        boolean z11 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (f0.g(entry.getKey(), f29577p) && !((Boolean) entry.getValue()).booleanValue()) {
                z10 = false;
            }
            if (f0.g(entry.getKey(), f29578q) && !((Boolean) entry.getValue()).booleanValue()) {
                z11 = false;
            }
        }
        if (!z10 || !z11) {
            gVar.l();
            return;
        }
        w j10 = gVar.j();
        if (j10 != null) {
            j10.a();
        }
    }

    @RequiresApi(api = 31)
    private final boolean N() {
        return e().shouldShowRequestPermissionRationale("android.permission.BLUETOOTH_SCAN") && e().shouldShowRequestPermissionRationale("android.permission.BLUETOOTH_CONNECT");
    }

    private final void O() {
        new x2.b(e()).d(false).K(this.f29579j).n(this.f29580k).C(this.f29581l, new d(this)).s(this.f29582m, new e(this)).O();
    }

    /* access modifiers changed from: private */
    public static final void P(g gVar, DialogInterface dialogInterface, int i10) {
        f0.p(gVar, "this$0");
        gVar.k();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void Q(g gVar, DialogInterface dialogInterface, int i10) {
        f0.p(gVar, "this$0");
        gVar.l();
        dialogInterface.dismiss();
    }
}
