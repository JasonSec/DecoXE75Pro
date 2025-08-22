package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.room.k;
import androidx.room.l;
import androidx.room.o;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010D\u001a\u00020\u0016\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010F\u001a\u00020E\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\bG\u0010HJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u001a\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010 \u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010'\u001a\u00020!8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\r\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010.\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0017\u00102\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b#\u00100\u001a\u0004\b\u0011\u00101R\u0017\u00108\u001a\u0002038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010=\u001a\u0002098\u0006¢\u0006\f\n\u0004\b*\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010B\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b;\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010C\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b@\u0010?\u001a\u0004\b4\u0010A¨\u0006I"}, d2 = {"Landroidx/room/r;", "", "Lkotlin/d1;", "s", "", "a", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "name", "Landroidx/room/o;", "b", "Landroidx/room/o;", "f", "()Landroidx/room/o;", "invalidationTracker", "Ljava/util/concurrent/Executor;", "c", "Ljava/util/concurrent/Executor;", "e", "()Ljava/util/concurrent/Executor;", "executor", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "d", "Landroid/content/Context;", "appContext", "", "I", "()I", "o", "(I)V", "clientId", "Landroidx/room/o$c;", "Landroidx/room/o$c;", "h", "()Landroidx/room/o$c;", "p", "(Landroidx/room/o$c;)V", "observer", "Landroidx/room/l;", "Landroidx/room/l;", "j", "()Landroidx/room/l;", "q", "(Landroidx/room/l;)V", "service", "Landroidx/room/k;", "Landroidx/room/k;", "()Landroidx/room/k;", "callback", "Ljava/util/concurrent/atomic/AtomicBoolean;", "i", "Ljava/util/concurrent/atomic/AtomicBoolean;", "m", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "stopped", "Landroid/content/ServiceConnection;", "Landroid/content/ServiceConnection;", "k", "()Landroid/content/ServiceConnection;", "serviceConnection", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "l", "()Ljava/lang/Runnable;", "setUpRunnable", "removeObserverRunnable", "context", "Landroid/content/Intent;", "serviceIntent", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroidx/room/o;Ljava/util/concurrent/Executor;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class r {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f14046a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final o f14047b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Executor f14048c;

    /* renamed from: d  reason: collision with root package name */
    private final Context f14049d;

    /* renamed from: e  reason: collision with root package name */
    private int f14050e;

    /* renamed from: f  reason: collision with root package name */
    public o.c f14051f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private l f14052g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final k f14053h = new b(this);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final AtomicBoolean f14054i = new AtomicBoolean(false);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final ServiceConnection f14055j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final Runnable f14056k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final Runnable f14057l;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u0014\u0010\n\u001a\u00020\u00078PX\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"androidx/room/r$a", "Landroidx/room/o$c;", "", "", "tables", "Lkotlin/d1;", "c", "", "b", "()Z", "isRemote", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends o.c {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ r f14058b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(r rVar, String[] strArr) {
            super(strArr);
            this.f14058b = rVar;
        }

        public boolean b() {
            return true;
        }

        public void c(@NotNull Set<String> set) {
            f0.p(set, "tables");
            if (!this.f14058b.m().get()) {
                try {
                    l j10 = this.f14058b.j();
                    if (j10 != null) {
                        int d10 = this.f14058b.d();
                        Object[] array = set.toArray(new String[0]);
                        f0.n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        j10.L(d10, (String[]) array);
                    }
                } catch (RemoteException e10) {
                    Log.w(q0.f14043b, "Cannot broadcast invalidation", e10);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/room/r$b", "Landroidx/room/k$b;", "", "", "tables", "Lkotlin/d1;", "i", "([Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends k.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ r f14059b;

        b(r rVar) {
            this.f14059b = rVar;
        }

        /* access modifiers changed from: private */
        public static final void g(r rVar, String[] strArr) {
            f0.p(rVar, "this$0");
            f0.p(strArr, "$tables");
            rVar.f().o((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public void i(@NotNull String[] strArr) {
            f0.p(strArr, "tables");
            this.f14059b.e().execute(new s(this.f14059b, strArr));
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"androidx/room/r$c", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "name", "Landroid/os/IBinder;", "service", "Lkotlin/d1;", "onServiceConnected", "onServiceDisconnected", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f14060a;

        c(r rVar) {
            this.f14060a = rVar;
        }

        public void onServiceConnected(@NotNull ComponentName componentName, @NotNull IBinder iBinder) {
            f0.p(componentName, "name");
            f0.p(iBinder, NotificationCompat.C0);
            this.f14060a.q(l.b.a(iBinder));
            this.f14060a.e().execute(this.f14060a.l());
        }

        public void onServiceDisconnected(@NotNull ComponentName componentName) {
            f0.p(componentName, "name");
            this.f14060a.e().execute(this.f14060a.i());
            this.f14060a.q((l) null);
        }
    }

    public r(@NotNull Context context, @NotNull String str, @NotNull Intent intent, @NotNull o oVar, @NotNull Executor executor) {
        f0.p(context, "context");
        f0.p(str, "name");
        f0.p(intent, "serviceIntent");
        f0.p(oVar, "invalidationTracker");
        f0.p(executor, "executor");
        this.f14046a = str;
        this.f14047b = oVar;
        this.f14048c = executor;
        Context applicationContext = context.getApplicationContext();
        this.f14049d = applicationContext;
        c cVar = new c(this);
        this.f14055j = cVar;
        this.f14056k = new p(this);
        this.f14057l = new q(this);
        Object[] array = oVar.l().keySet().toArray(new String[0]);
        f0.n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        p(new a(this, (String[]) array));
        applicationContext.bindService(intent, cVar, 1);
    }

    /* access modifiers changed from: private */
    public static final void n(r rVar) {
        f0.p(rVar, "this$0");
        rVar.f14047b.s(rVar.h());
    }

    /* access modifiers changed from: private */
    public static final void r(r rVar) {
        f0.p(rVar, "this$0");
        try {
            l lVar = rVar.f14052g;
            if (lVar != null) {
                rVar.f14050e = lVar.W(rVar.f14053h, rVar.f14046a);
                rVar.f14047b.b(rVar.h());
            }
        } catch (RemoteException e10) {
            Log.w(q0.f14043b, "Cannot register multi-instance invalidation callback", e10);
        }
    }

    @NotNull
    public final k c() {
        return this.f14053h;
    }

    public final int d() {
        return this.f14050e;
    }

    @NotNull
    public final Executor e() {
        return this.f14048c;
    }

    @NotNull
    public final o f() {
        return this.f14047b;
    }

    @NotNull
    public final String g() {
        return this.f14046a;
    }

    @NotNull
    public final o.c h() {
        o.c cVar = this.f14051f;
        if (cVar != null) {
            return cVar;
        }
        f0.S("observer");
        return null;
    }

    @NotNull
    public final Runnable i() {
        return this.f14057l;
    }

    @Nullable
    public final l j() {
        return this.f14052g;
    }

    @NotNull
    public final ServiceConnection k() {
        return this.f14055j;
    }

    @NotNull
    public final Runnable l() {
        return this.f14056k;
    }

    @NotNull
    public final AtomicBoolean m() {
        return this.f14054i;
    }

    public final void o(int i10) {
        this.f14050e = i10;
    }

    public final void p(@NotNull o.c cVar) {
        f0.p(cVar, "<set-?>");
        this.f14051f = cVar;
    }

    public final void q(@Nullable l lVar) {
        this.f14052g = lVar;
    }

    public final void s() {
        if (this.f14054i.compareAndSet(false, true)) {
            this.f14047b.s(h());
            try {
                l lVar = this.f14052g;
                if (lVar != null) {
                    lVar.n0(this.f14053h, this.f14050e);
                }
            } catch (RemoteException e10) {
                Log.w(q0.f14043b, "Cannot unregister multi-instance invalidation callback", e10);
            }
            this.f14049d.unbindService(this.f14055j);
        }
    }
}
