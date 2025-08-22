package androidx.room;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import gm.l;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 F2\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010H\u001a\u00020%\u0012\u0006\u0010J\u001a\u00020I\u0012\u0006\u0010K\u001a\u00020(¢\u0006\u0004\bL\u0010MJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J'\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\f\u001a\u00020\bJ\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u0004J\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\"\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\"\u00102\u001a\u00020,8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00108\u001a\u00020%8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b3\u0010&\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010=\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0014\u00109\u001a\u0004\b3\u0010:\"\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u0010?R\u0014\u0010A\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010B\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010\u001dR\u0011\u0010E\u001a\u00020>8F¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020,8AX\u0004¢\u0006\u0006\u001a\u0004\bF\u0010/¨\u0006N"}, d2 = {"Landroidx/room/c;", "", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "delegateOpenHelper", "Lkotlin/d1;", "o", "V", "Lkotlin/Function1;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "block", "g", "(Lgm/l;)Ljava/lang/Object;", "n", "e", "d", "Ljava/lang/Runnable;", "onAutoClose", "q", "a", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "i", "()Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "s", "(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)V", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "handler", "c", "Ljava/lang/Runnable;", "k", "()Ljava/lang/Runnable;", "u", "(Ljava/lang/Runnable;)V", "onAutoCloseCallback", "Ljava/lang/Object;", "lock", "", "J", "autoCloseTimeoutInMs", "Ljava/util/concurrent/Executor;", "f", "Ljava/util/concurrent/Executor;", "executor", "", "I", "l", "()I", "v", "(I)V", "refCount", "h", "j", "()J", "t", "(J)V", "lastDecrementRefCountTimeStamp", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "()Landroidx/sqlite/db/SupportSQLiteDatabase;", "r", "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", "delegateDatabase", "", "Z", "manuallyClosed", "executeAutoCloser", "autoCloser", "p", "()Z", "isActive", "m", "refCountForTest", "autoCloseTimeoutAmount", "Ljava/util/concurrent/TimeUnit;", "autoCloseTimeUnit", "autoCloseExecutor", "<init>", "(JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/Executor;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f13915m = new a((u) null);
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final String f13916n = "https://issuetracker.google.com/issues/new?component=413107&template=1096568";

    /* renamed from: a  reason: collision with root package name */
    public SupportSQLiteOpenHelper f13917a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Handler f13918b = new Handler(Looper.getMainLooper());
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Runnable f13919c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Object f13920d = new Object();

    /* renamed from: e  reason: collision with root package name */
    private long f13921e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Executor f13922f;
    @GuardedBy("lock")

    /* renamed from: g  reason: collision with root package name */
    private int f13923g;
    @GuardedBy("lock")

    /* renamed from: h  reason: collision with root package name */
    private long f13924h;
    @Nullable
    @GuardedBy("lock")

    /* renamed from: i  reason: collision with root package name */
    private SupportSQLiteDatabase f13925i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f13926j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final Runnable f13927k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final Runnable f13928l;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/room/c$a;", "", "", "autoCloseBug", "Ljava/lang/String;", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public c(long j10, @NotNull TimeUnit timeUnit, @NotNull Executor executor) {
        f0.p(timeUnit, "autoCloseTimeUnit");
        f0.p(executor, "autoCloseExecutor");
        this.f13921e = timeUnit.toMillis(j10);
        this.f13922f = executor;
        this.f13924h = SystemClock.uptimeMillis();
        this.f13927k = new a(this);
        this.f13928l = new b(this);
    }

    /* access modifiers changed from: private */
    public static final void c(c cVar) {
        d1 d1Var;
        f0.p(cVar, "this$0");
        synchronized (cVar.f13920d) {
            if (SystemClock.uptimeMillis() - cVar.f13924h >= cVar.f13921e) {
                if (cVar.f13923g == 0) {
                    Runnable runnable = cVar.f13919c;
                    if (runnable != null) {
                        runnable.run();
                        d1Var = d1.f92397a;
                    } else {
                        d1Var = null;
                    }
                    if (d1Var != null) {
                        SupportSQLiteDatabase supportSQLiteDatabase = cVar.f13925i;
                        if (supportSQLiteDatabase != null && supportSQLiteDatabase.isOpen()) {
                            supportSQLiteDatabase.close();
                        }
                        cVar.f13925i = null;
                        d1 d1Var2 = d1.f92397a;
                        return;
                    }
                    throw new IllegalStateException("onAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568".toString());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void f(c cVar) {
        f0.p(cVar, "this$0");
        cVar.f13922f.execute(cVar.f13928l);
    }

    public final void d() throws IOException {
        synchronized (this.f13920d) {
            this.f13926j = true;
            SupportSQLiteDatabase supportSQLiteDatabase = this.f13925i;
            if (supportSQLiteDatabase != null) {
                supportSQLiteDatabase.close();
            }
            this.f13925i = null;
            d1 d1Var = d1.f92397a;
        }
    }

    public final void e() {
        synchronized (this.f13920d) {
            int i10 = this.f13923g;
            if (i10 > 0) {
                int i11 = i10 - 1;
                this.f13923g = i11;
                if (i11 == 0) {
                    if (this.f13925i != null) {
                        this.f13918b.postDelayed(this.f13927k, this.f13921e);
                    } else {
                        return;
                    }
                }
                d1 d1Var = d1.f92397a;
                return;
            }
            throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement".toString());
        }
    }

    public final <V> V g(@NotNull l<? super SupportSQLiteDatabase, ? extends V> lVar) {
        f0.p(lVar, "block");
        try {
            return lVar.invoke(n());
        } finally {
            e();
        }
    }

    @Nullable
    public final SupportSQLiteDatabase h() {
        return this.f13925i;
    }

    @NotNull
    public final SupportSQLiteOpenHelper i() {
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.f13917a;
        if (supportSQLiteOpenHelper != null) {
            return supportSQLiteOpenHelper;
        }
        f0.S("delegateOpenHelper");
        return null;
    }

    public final long j() {
        return this.f13924h;
    }

    @Nullable
    public final Runnable k() {
        return this.f13919c;
    }

    public final int l() {
        return this.f13923g;
    }

    @VisibleForTesting
    public final int m() {
        int i10;
        synchronized (this.f13920d) {
            i10 = this.f13923g;
        }
        return i10;
    }

    @NotNull
    public final SupportSQLiteDatabase n() {
        synchronized (this.f13920d) {
            this.f13918b.removeCallbacks(this.f13927k);
            this.f13923g++;
            if (!this.f13926j) {
                SupportSQLiteDatabase supportSQLiteDatabase = this.f13925i;
                if (supportSQLiteDatabase != null && supportSQLiteDatabase.isOpen()) {
                    return supportSQLiteDatabase;
                }
                SupportSQLiteDatabase writableDatabase = i().getWritableDatabase();
                this.f13925i = writableDatabase;
                return writableDatabase;
            }
            throw new IllegalStateException("Attempting to open already closed database.".toString());
        }
    }

    public final void o(@NotNull SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        f0.p(supportSQLiteOpenHelper, "delegateOpenHelper");
        s(supportSQLiteOpenHelper);
    }

    public final boolean p() {
        return !this.f13926j;
    }

    public final void q(@NotNull Runnable runnable) {
        f0.p(runnable, "onAutoClose");
        this.f13919c = runnable;
    }

    public final void r(@Nullable SupportSQLiteDatabase supportSQLiteDatabase) {
        this.f13925i = supportSQLiteDatabase;
    }

    public final void s(@NotNull SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        f0.p(supportSQLiteOpenHelper, "<set-?>");
        this.f13917a = supportSQLiteOpenHelper;
    }

    public final void t(long j10) {
        this.f13924h = j10;
    }

    public final void u(@Nullable Runnable runnable) {
        this.f13919c = runnable;
    }

    public final void v(int i10) {
        this.f13923g = i10;
    }
}
