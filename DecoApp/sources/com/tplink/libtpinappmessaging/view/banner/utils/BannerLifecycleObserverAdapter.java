package com.tplink.libtpinappmessaging.view.banner.utils;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\b\u0010\u0004\u001a\u00020\u0002H\u0007J\b\u0010\u0005\u001a\u00020\u0002H\u0007R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/utils/BannerLifecycleObserverAdapter;", "Landroidx/lifecycle/w;", "Lkotlin/d1;", "onStart", "onStop", "onDestroy", "Lcom/tplink/libtpinappmessaging/view/banner/utils/a;", "a", "Lcom/tplink/libtpinappmessaging/view/banner/utils/a;", "mObserver", "Landroidx/lifecycle/x;", "b", "Landroidx/lifecycle/x;", "mLifecycleOwner", "lifecycleOwner", "observer", "<init>", "(Landroidx/lifecycle/x;Lcom/tplink/libtpinappmessaging/view/banner/utils/a;)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class BannerLifecycleObserverAdapter implements w {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a f55874a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final x f55875b;

    public BannerLifecycleObserverAdapter(@NotNull x xVar, @NotNull a aVar) {
        f0.p(xVar, "lifecycleOwner");
        f0.p(aVar, "observer");
        this.f55874a = aVar;
        this.f55875b = xVar;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.f55874a.onDestroy(this.f55875b);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        this.f55874a.onStart(this.f55875b);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        this.f55874a.onStop(this.f55875b);
    }
}
