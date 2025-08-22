package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import com.google.android.datatransport.runtime.firebase.transport.a;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;
import java.util.Map;

public final /* synthetic */ class i0 implements n0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f21364a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f21365b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a.C0242a f21366c;

    public /* synthetic */ i0(n0 n0Var, Map map, a.C0242a aVar) {
        this.f21364a = n0Var;
        this.f21365b = map;
        this.f21366c = aVar;
    }

    public final Object apply(Object obj) {
        return this.f21364a.r3(this.f21365b, this.f21366c, (Cursor) obj);
    }
}
