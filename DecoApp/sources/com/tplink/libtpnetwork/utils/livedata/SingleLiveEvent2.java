package com.tplink.libtpnetwork.utils.livedata;

import androidx.annotation.MainThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.x;
import gm.l;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0005H\u0017J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000H\u0017¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtpnetwork/utils/livedata/SingleLiveEvent2;", "T", "Landroidx/lifecycle/f0;", "Landroidx/lifecycle/x;", "owner", "Landroidx/lifecycle/g0;", "observer", "Lkotlin/d1;", "j", "value", "q", "(Ljava/lang/Object;)V", "Landroidx/lifecycle/LiveData;", "m", "Landroidx/lifecycle/LiveData;", "liveDataToObserve", "", "", "", "n", "Ljava/util/Map;", "pendingMap", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class SingleLiveEvent2<T> extends f0<T> {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final LiveData<T> f57004m;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public final Map<Integer, Boolean> f57005n = new HashMap();

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "t", "Lkotlin/d1;", "a", "(Ljava/lang/Object;)V", "androidx/lifecycle/b0$a"}, k = 3, mv = {1, 7, 1})
    public static final class a<T> implements g0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SingleLiveEvent2 f57006a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g0 f57007b;

        public a(SingleLiveEvent2 singleLiveEvent2, g0 g0Var) {
            this.f57006a = singleLiveEvent2;
            this.f57007b = g0Var;
        }

        public final void a(T t10) {
            if (this.f57006a.f57005n.get(Integer.valueOf(this.f57007b.hashCode())) == Boolean.TRUE) {
                this.f57007b.a(t10);
                this.f57006a.f57005n.put(Integer.valueOf(this.f57007b.hashCode()), Boolean.FALSE);
            }
        }
    }

    public SingleLiveEvent2() {
        final d0 d0Var = new d0();
        d0Var.r(this, new d(new l<T, d1>() {
            public final void a(T t10) {
                d0Var.q(t10);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(obj);
                return d1.f92397a;
            }
        }));
        this.f57004m = d0Var;
    }

    /* access modifiers changed from: private */
    public static final void s(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @MainThread
    public void j(@NotNull x xVar, @NotNull g0<? super T> g0Var) {
        kotlin.jvm.internal.f0.p(xVar, "owner");
        kotlin.jvm.internal.f0.p(g0Var, "observer");
        this.f57005n.put(Integer.valueOf(g0Var.hashCode()), Boolean.FALSE);
        this.f57004m.j(xVar, new a(this, g0Var));
    }

    @MainThread
    public void q(T t10) {
        for (Integer intValue : this.f57005n.keySet()) {
            this.f57005n.put(Integer.valueOf(intValue.intValue()), Boolean.TRUE);
        }
        super.q(t10);
    }
}
