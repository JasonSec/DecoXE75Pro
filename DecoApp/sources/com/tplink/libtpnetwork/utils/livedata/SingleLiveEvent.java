package com.tplink.libtpnetwork.utils.livedata;

import android.util.Log;
import androidx.annotation.MainThread;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.x;
import gm.l;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0012*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0005H\u0017J\u001b\u0010\n\u001a\u00020\u00072\n\b\u0001\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\t\u001a\u00020\u0007H\u0007R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtpnetwork/utils/livedata/SingleLiveEvent;", "T", "Landroidx/lifecycle/f0;", "Landroidx/lifecycle/x;", "owner", "Landroidx/lifecycle/g0;", "observer", "Lkotlin/d1;", "j", "t", "q", "(Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "m", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mPending", "<init>", "()V", "n", "a", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class SingleLiveEvent<T> extends f0<T> {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final a f57001n = new a((u) null);
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private static final String f57002o = "SingleLiveEvent";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final AtomicBoolean f57003m = new AtomicBoolean(false);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/utils/livedata/SingleLiveEvent$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* access modifiers changed from: private */
    public static final void u(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @MainThread
    public void j(@NotNull x xVar, @NotNull g0<? super T> g0Var) {
        kotlin.jvm.internal.f0.p(xVar, "owner");
        kotlin.jvm.internal.f0.p(g0Var, "observer");
        if (h()) {
            Log.w(f57002o, "Multiple observers registered but only one will be notified of changes.");
        }
        super.j(xVar, new c(new SingleLiveEvent$observe$1(this, g0Var)));
    }

    @MainThread
    public void q(@Nullable @androidx.annotation.Nullable T t10) {
        this.f57003m.set(true);
        super.q(t10);
    }

    @MainThread
    public final void t() {
        q((Object) null);
    }
}
