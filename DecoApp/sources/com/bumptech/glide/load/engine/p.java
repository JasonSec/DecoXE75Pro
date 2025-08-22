package com.bumptech.glide.load.engine;

import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.c;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

final class p {

    /* renamed from: a  reason: collision with root package name */
    private final Map<c, j<?>> f19029a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<c, j<?>> f19030b = new HashMap();

    p() {
    }

    private Map<c, j<?>> c(boolean z10) {
        return z10 ? this.f19030b : this.f19029a;
    }

    /* access modifiers changed from: package-private */
    public j<?> a(c cVar, boolean z10) {
        return c(z10).get(cVar);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public Map<c, j<?>> b() {
        return Collections.unmodifiableMap(this.f19029a);
    }

    /* access modifiers changed from: package-private */
    public void d(c cVar, j<?> jVar) {
        c(jVar.q()).put(cVar, jVar);
    }

    /* access modifiers changed from: package-private */
    public void e(c cVar, j<?> jVar) {
        Map<c, j<?>> c10 = c(jVar.q());
        if (jVar.equals(c10.get(cVar))) {
            c10.remove(cVar);
        }
    }
}
