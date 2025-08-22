package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;

public final /* synthetic */ class u implements n0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f21400a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f21401b;

    public /* synthetic */ u(n0 n0Var, long j10) {
        this.f21400a = n0Var;
        this.f21401b = j10;
    }

    public final Object apply(Object obj) {
        return this.f21400a.w2(this.f21401b, (SQLiteDatabase) obj);
    }
}
