package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.r;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;

public final /* synthetic */ class z implements n0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f21432a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f21433b;

    public /* synthetic */ z(n0 n0Var, r rVar) {
        this.f21432a = n0Var;
        this.f21433b = rVar;
    }

    public final Object apply(Object obj) {
        return this.f21432a.p3(this.f21433b, (SQLiteDatabase) obj);
    }
}
