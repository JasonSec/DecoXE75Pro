package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.e;
import sl.a;

public final class l implements e<k> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f21116a;

    /* renamed from: b  reason: collision with root package name */
    private final a<i> f21117b;

    public l(a<Context> aVar, a<i> aVar2) {
        this.f21116a = aVar;
        this.f21117b = aVar2;
    }

    public static l a(a<Context> aVar, a<i> aVar2) {
        return new l(aVar, aVar2);
    }

    public static k c(Context context, Object obj) {
        return new k(context, (i) obj);
    }

    /* renamed from: b */
    public k get() {
        return c(this.f21116a.get(), this.f21117b.get());
    }
}
