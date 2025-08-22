package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import com.google.android.datatransport.runtime.r;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;
import java.util.List;

public final /* synthetic */ class t implements n0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f21397a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f21398b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ r f21399c;

    public /* synthetic */ t(n0 n0Var, List list, r rVar) {
        this.f21397a = n0Var;
        this.f21398b = list;
        this.f21399c = rVar;
    }

    public final Object apply(Object obj) {
        return this.f21397a.z3(this.f21398b, this.f21399c, (Cursor) obj);
    }
}
