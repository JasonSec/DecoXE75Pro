package androidx.navigation;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.a1;
import androidx.lifecycle.m0;
import androidx.lifecycle.o0;
import androidx.lifecycle.q;
import androidx.lifecycle.u0;
import androidx.lifecycle.w0;
import androidx.lifecycle.x;
import androidx.lifecycle.z;
import androidx.lifecycle.z0;
import androidx.savedstate.d;
import androidx.savedstate.e;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000b2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0003\u001c 'BS\b\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010&\u001a\u00020\u001f\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010.\u001a\u00020,\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010/\u0012\b\b\u0002\u00107\u001a\u000203\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bS\u0010TB\u001d\b\u0017\u0012\u0006\u0010U\u001a\u00020\u0000\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bS\u0010VJ\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\b\u0010\u000b\u001a\u00020\tH\u0007J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007J\u0013\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0016R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0007X\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0019\u0010+\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010-R\u0016\u00102\u001a\u0004\u0018\u00010/8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0017\u00107\u001a\u0002038\u0006¢\u0006\f\n\u0004\b\"\u00104\u001a\u0004\b5\u00106R\u0016\u00108\u001a\u0004\u0018\u00010\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u0010(R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010AR\u001b\u0010F\u001a\u00020C8BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010D\u001a\u0004\b0\u0010ER\u001b\u0010I\u001a\u00020G8FX\u0002¢\u0006\f\n\u0004\b$\u0010D\u001a\u0004\b>\u0010HR*\u0010N\u001a\u00020,2\u0006\u0010J\u001a\u00020,8G@GX\u000e¢\u0006\u0012\n\u0004\bK\u0010-\u001a\u0004\b:\u0010L\"\u0004\bK\u0010MR\u0014\u0010R\u001a\u00020O8VX\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006W"}, d2 = {"Landroidx/navigation/NavBackStackEntry;", "Landroidx/lifecycle/x;", "Landroidx/lifecycle/a1;", "Landroidx/lifecycle/q;", "Landroidx/savedstate/e;", "Landroidx/lifecycle/Lifecycle;", "getLifecycle", "Landroidx/lifecycle/Lifecycle$Event;", "event", "Lkotlin/d1;", "j", "n", "Landroidx/lifecycle/z0;", "getViewModelStore", "Landroidx/lifecycle/w0$b;", "getDefaultViewModelProviderFactory", "Ly0/a;", "getDefaultViewModelCreationExtras", "Landroid/os/Bundle;", "outBundle", "k", "", "other", "", "equals", "", "hashCode", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Landroidx/navigation/NavDestination;", "b", "Landroidx/navigation/NavDestination;", "f", "()Landroidx/navigation/NavDestination;", "l", "(Landroidx/navigation/NavDestination;)V", "destination", "c", "Landroid/os/Bundle;", "d", "()Landroid/os/Bundle;", "arguments", "Landroidx/lifecycle/Lifecycle$State;", "Landroidx/lifecycle/Lifecycle$State;", "hostLifecycleState", "Landroidx/navigation/k0;", "e", "Landroidx/navigation/k0;", "viewModelStoreProvider", "", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "id", "savedState", "Landroidx/lifecycle/z;", "h", "Landroidx/lifecycle/z;", "lifecycle", "Landroidx/savedstate/d;", "i", "Landroidx/savedstate/d;", "savedStateRegistryController", "Z", "savedStateRegistryAttached", "Landroidx/lifecycle/o0;", "Lkotlin/p;", "()Landroidx/lifecycle/o0;", "defaultFactory", "Landroidx/lifecycle/m0;", "()Landroidx/lifecycle/m0;", "savedStateHandle", "maxState", "m", "()Landroidx/lifecycle/Lifecycle$State;", "(Landroidx/lifecycle/Lifecycle$State;)V", "maxLifecycle", "Landroidx/savedstate/c;", "getSavedStateRegistry", "()Landroidx/savedstate/c;", "savedStateRegistry", "<init>", "(Landroid/content/Context;Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/lifecycle/Lifecycle$State;Landroidx/navigation/k0;Ljava/lang/String;Landroid/os/Bundle;)V", "entry", "(Landroidx/navigation/NavBackStackEntry;Landroid/os/Bundle;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
public final class NavBackStackEntry implements x, a1, q, e {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final a f12473n = new a((u) null);
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final Context f12474a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private NavDestination f12475b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Bundle f12476c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private Lifecycle.State f12477d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final k0 f12478e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f12479f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private final Bundle f12480g;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public z f12481h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final d f12482i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f12483j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final p f12484k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final p f12485l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private Lifecycle.State f12486m;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012JR\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0013"}, d2 = {"Landroidx/navigation/NavBackStackEntry$a;", "", "Landroid/content/Context;", "context", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "Landroidx/lifecycle/Lifecycle$State;", "hostLifecycleState", "Landroidx/navigation/k0;", "viewModelStoreProvider", "", "id", "savedState", "Landroidx/navigation/NavBackStackEntry;", "a", "<init>", "()V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public static /* synthetic */ NavBackStackEntry b(a aVar, Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, k0 k0Var, String str, Bundle bundle2, int i10, Object obj) {
            String str2;
            Bundle bundle3 = (i10 & 4) != 0 ? null : bundle;
            Lifecycle.State state2 = (i10 & 8) != 0 ? Lifecycle.State.CREATED : state;
            k0 k0Var2 = (i10 & 16) != 0 ? null : k0Var;
            if ((i10 & 32) != 0) {
                String uuid = UUID.randomUUID().toString();
                f0.o(uuid, "randomUUID().toString()");
                str2 = uuid;
            } else {
                str2 = str;
            }
            return aVar.a(context, navDestination, bundle3, state2, k0Var2, str2, (i10 & 64) != 0 ? null : bundle2);
        }

        @NotNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final NavBackStackEntry a(@Nullable Context context, @NotNull NavDestination navDestination, @Nullable Bundle bundle, @NotNull Lifecycle.State state, @Nullable k0 k0Var, @NotNull String str, @Nullable Bundle bundle2) {
            f0.p(navDestination, RtspHeaders.Values.DESTINATION);
            f0.p(state, "hostLifecycleState");
            String str2 = str;
            f0.p(str2, "id");
            return new NavBackStackEntry(context, navDestination, bundle, state, k0Var, str2, bundle2, (u) null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Landroidx/navigation/NavBackStackEntry$b;", "Landroidx/lifecycle/a;", "Landroidx/lifecycle/u0;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/m0;", "handle", "f", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/m0;)Landroidx/lifecycle/u0;", "Landroidx/savedstate/e;", "owner", "<init>", "(Landroidx/savedstate/e;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    private static final class b extends androidx.lifecycle.a {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull e eVar) {
            super(eVar, (Bundle) null);
            f0.p(eVar, "owner");
        }

        /* access modifiers changed from: protected */
        @NotNull
        public <T extends u0> T f(@NotNull String str, @NotNull Class<T> cls, @NotNull m0 m0Var) {
            f0.p(str, "key");
            f0.p(cls, "modelClass");
            f0.p(m0Var, "handle");
            return new c(m0Var);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Landroidx/navigation/NavBackStackEntry$c;", "Landroidx/lifecycle/u0;", "Landroidx/lifecycle/m0;", "a", "Landroidx/lifecycle/m0;", "b", "()Landroidx/lifecycle/m0;", "handle", "<init>", "(Landroidx/lifecycle/m0;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    private static final class c extends u0 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final m0 f12487a;

        public c(@NotNull m0 m0Var) {
            f0.p(m0Var, "handle");
            this.f12487a = m0Var;
        }

        @NotNull
        public final m0 b() {
            return this.f12487a;
        }
    }

    private NavBackStackEntry(Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, k0 k0Var, String str, Bundle bundle2) {
        this.f12474a = context;
        this.f12475b = navDestination;
        this.f12476c = bundle;
        this.f12477d = state;
        this.f12478e = k0Var;
        this.f12479f = str;
        this.f12480g = bundle2;
        this.f12481h = new z(this);
        this.f12482i = d.f14210d.a(this);
        this.f12484k = r.a(new NavBackStackEntry$defaultFactory$2(this));
        this.f12485l = r.a(new NavBackStackEntry$savedStateHandle$2(this));
        this.f12486m = Lifecycle.State.INITIALIZED;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    /* synthetic */ NavBackStackEntry(android.content.Context r11, androidx.navigation.NavDestination r12, android.os.Bundle r13, androidx.lifecycle.Lifecycle.State r14, androidx.navigation.k0 r15, java.lang.String r16, android.os.Bundle r17, int r18, kotlin.jvm.internal.u r19) {
        /*
            r10 = this;
            r0 = r18 & 4
            r1 = 0
            if (r0 == 0) goto L_0x0007
            r5 = r1
            goto L_0x0008
        L_0x0007:
            r5 = r13
        L_0x0008:
            r0 = r18 & 8
            if (r0 == 0) goto L_0x0010
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.CREATED
            r6 = r0
            goto L_0x0011
        L_0x0010:
            r6 = r14
        L_0x0011:
            r0 = r18 & 16
            if (r0 == 0) goto L_0x0017
            r7 = r1
            goto L_0x0018
        L_0x0017:
            r7 = r15
        L_0x0018:
            r0 = r18 & 32
            if (r0 == 0) goto L_0x002b
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "randomUUID().toString()"
            kotlin.jvm.internal.f0.o(r0, r2)
            r8 = r0
            goto L_0x002d
        L_0x002b:
            r8 = r16
        L_0x002d:
            r0 = r18 & 64
            if (r0 == 0) goto L_0x0033
            r9 = r1
            goto L_0x0035
        L_0x0033:
            r9 = r17
        L_0x0035:
            r2 = r10
            r3 = r11
            r4 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavBackStackEntry.<init>(android.content.Context, androidx.navigation.NavDestination, android.os.Bundle, androidx.lifecycle.Lifecycle$State, androidx.navigation.k0, java.lang.String, android.os.Bundle, int, kotlin.jvm.internal.u):void");
    }

    public /* synthetic */ NavBackStackEntry(Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, k0 k0Var, String str, Bundle bundle2, u uVar) {
        this(context, navDestination, bundle, state, k0Var, str, bundle2);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public NavBackStackEntry(@NotNull NavBackStackEntry navBackStackEntry, @Nullable Bundle bundle) {
        this(navBackStackEntry.f12474a, navBackStackEntry.f12475b, bundle, navBackStackEntry.f12477d, navBackStackEntry.f12478e, navBackStackEntry.f12479f, navBackStackEntry.f12480g);
        f0.p(navBackStackEntry, "entry");
        this.f12477d = navBackStackEntry.f12477d;
        m(navBackStackEntry.f12486m);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NavBackStackEntry(NavBackStackEntry navBackStackEntry, Bundle bundle, int i10, u uVar) {
        this(navBackStackEntry, (i10 & 2) != 0 ? navBackStackEntry.f12476c : bundle);
    }

    private final o0 e() {
        return (o0) this.f12484k.getValue();
    }

    @Nullable
    public final Bundle d() {
        return this.f12476c;
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(@org.jetbrains.annotations.Nullable java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L_0x0083
            boolean r1 = r7 instanceof androidx.navigation.NavBackStackEntry
            if (r1 != 0) goto L_0x0009
            goto L_0x0083
        L_0x0009:
            java.lang.String r1 = r6.f12479f
            androidx.navigation.NavBackStackEntry r7 = (androidx.navigation.NavBackStackEntry) r7
            java.lang.String r2 = r7.f12479f
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            if (r1 == 0) goto L_0x0083
            androidx.navigation.NavDestination r1 = r6.f12475b
            androidx.navigation.NavDestination r2 = r7.f12475b
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            if (r1 == 0) goto L_0x0083
            androidx.lifecycle.z r1 = r6.f12481h
            androidx.lifecycle.z r2 = r7.f12481h
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            if (r1 == 0) goto L_0x0083
            androidx.savedstate.c r1 = r6.getSavedStateRegistry()
            androidx.savedstate.c r2 = r7.getSavedStateRegistry()
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            if (r1 == 0) goto L_0x0083
            android.os.Bundle r1 = r6.f12476c
            android.os.Bundle r2 = r7.f12476c
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            r2 = 1
            if (r1 != 0) goto L_0x0082
            android.os.Bundle r1 = r6.f12476c
            if (r1 == 0) goto L_0x007f
            java.util.Set r1 = r1.keySet()
            if (r1 == 0) goto L_0x007f
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L_0x0054
        L_0x0052:
            r7 = r2
            goto L_0x007b
        L_0x0054:
            java.util.Iterator r1 = r1.iterator()
        L_0x0058:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0052
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            android.os.Bundle r4 = r6.f12476c
            java.lang.Object r4 = r4.get(r3)
            android.os.Bundle r5 = r7.f12476c
            if (r5 == 0) goto L_0x0073
            java.lang.Object r3 = r5.get(r3)
            goto L_0x0074
        L_0x0073:
            r3 = 0
        L_0x0074:
            boolean r3 = kotlin.jvm.internal.f0.g(r4, r3)
            if (r3 != 0) goto L_0x0058
            r7 = r0
        L_0x007b:
            if (r7 != r2) goto L_0x007f
            r7 = r2
            goto L_0x0080
        L_0x007f:
            r7 = r0
        L_0x0080:
            if (r7 == 0) goto L_0x0083
        L_0x0082:
            r0 = r2
        L_0x0083:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavBackStackEntry.equals(java.lang.Object):boolean");
    }

    @NotNull
    public final NavDestination f() {
        return this.f12475b;
    }

    @NotNull
    public final String g() {
        return this.f12479f;
    }

    @NotNull
    public y0.a getDefaultViewModelCreationExtras() {
        Application application = null;
        y0.e eVar = new y0.e((y0.a) null, 1, (u) null);
        Context context = this.f12474a;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        if (applicationContext instanceof Application) {
            application = (Application) applicationContext;
        }
        if (application != null) {
            eVar.c(w0.a.f12059i, application);
        }
        eVar.c(SavedStateHandleSupport.f11932c, this);
        eVar.c(SavedStateHandleSupport.f11933d, this);
        Bundle bundle = this.f12476c;
        if (bundle != null) {
            eVar.c(SavedStateHandleSupport.f11934e, bundle);
        }
        return eVar;
    }

    @NotNull
    public w0.b getDefaultViewModelProviderFactory() {
        return e();
    }

    @NotNull
    public Lifecycle getLifecycle() {
        return this.f12481h;
    }

    @NotNull
    public androidx.savedstate.c getSavedStateRegistry() {
        return this.f12482i.b();
    }

    @NotNull
    public z0 getViewModelStore() {
        if (this.f12483j) {
            if (this.f12481h.b() != Lifecycle.State.DESTROYED) {
                k0 k0Var = this.f12478e;
                if (k0Var != null) {
                    return k0Var.a(this.f12479f);
                }
                throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.".toString());
            }
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.".toString());
        }
        throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
    }

    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final Lifecycle.State h() {
        return this.f12486m;
    }

    public int hashCode() {
        Set<String> keySet;
        int hashCode = (this.f12479f.hashCode() * 31) + this.f12475b.hashCode();
        Bundle bundle = this.f12476c;
        if (!(bundle == null || (keySet = bundle.keySet()) == null)) {
            for (String str : keySet) {
                int i10 = hashCode * 31;
                Object obj = this.f12476c.get(str);
                hashCode = i10 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return (((hashCode * 31) + this.f12481h.hashCode()) * 31) + getSavedStateRegistry().hashCode();
    }

    @NotNull
    public final m0 i() {
        return (m0) this.f12485l.getValue();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void j(@NotNull Lifecycle.Event event) {
        f0.p(event, NotificationCompat.f8192u0);
        Lifecycle.State targetState = event.getTargetState();
        f0.o(targetState, "event.targetState");
        this.f12477d = targetState;
        n();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void k(@NotNull Bundle bundle) {
        f0.p(bundle, "outBundle");
        this.f12482i.e(bundle);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void l(@NotNull NavDestination navDestination) {
        f0.p(navDestination, "<set-?>");
        this.f12475b = navDestination;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void m(@NotNull Lifecycle.State state) {
        f0.p(state, "maxState");
        this.f12486m = state;
        n();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void n() {
        Lifecycle.State state;
        z zVar;
        if (!this.f12483j) {
            this.f12482i.c();
            this.f12483j = true;
            if (this.f12478e != null) {
                SavedStateHandleSupport.c(this);
            }
            this.f12482i.d(this.f12480g);
        }
        if (this.f12477d.ordinal() < this.f12486m.ordinal()) {
            zVar = this.f12481h;
            state = this.f12477d;
        } else {
            zVar = this.f12481h;
            state = this.f12486m;
        }
        zVar.q(state);
    }
}
