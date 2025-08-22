package com.tplink.libtpnetwork.utils.livedata;

import androidx.lifecycle.g0;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u001b\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/libtpnetwork/utils/livedata/b;", "T", "Landroidx/lifecycle/g0;", "Lcom/tplink/libtpnetwork/utils/livedata/a;", "event", "Lkotlin/d1;", "b", "Lkotlin/Function1;", "a", "Lgm/l;", "onEventUnhandledContent", "<init>", "(Lgm/l;)V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class b<T> implements g0<a<? extends T>> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final l<T, d1> f57013a;

    public b(@NotNull l<? super T, d1> lVar) {
        f0.p(lVar, "onEventUnhandledContent");
        this.f57013a = lVar;
    }

    /* renamed from: b */
    public void a(@Nullable a<? extends T> aVar) {
        Object a10;
        if (aVar != null && (a10 = aVar.a()) != null) {
            this.f57013a.invoke(a10);
        }
    }
}
