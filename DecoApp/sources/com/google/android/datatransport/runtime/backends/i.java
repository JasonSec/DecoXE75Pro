package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import com.google.android.datatransport.runtime.time.a;
import javax.inject.Inject;

class i {

    /* renamed from: a  reason: collision with root package name */
    private final Context f21103a;

    /* renamed from: b  reason: collision with root package name */
    private final a f21104b;

    /* renamed from: c  reason: collision with root package name */
    private final a f21105c;

    @Inject
    i(Context context, @WallTime a aVar, @Monotonic a aVar2) {
        this.f21103a = context;
        this.f21104b = aVar;
        this.f21105c = aVar2;
    }

    /* access modifiers changed from: package-private */
    public h a(String str) {
        return h.b(this.f21103a, this.f21104b, this.f21105c, str);
    }
}
