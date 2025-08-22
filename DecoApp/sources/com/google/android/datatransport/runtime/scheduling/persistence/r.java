package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;

public final /* synthetic */ class r implements n0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f21394a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.google.android.datatransport.runtime.r f21395b;

    public /* synthetic */ r(long j10, com.google.android.datatransport.runtime.r rVar) {
        this.f21394a = j10;
        this.f21395b = rVar;
    }

    public final Object apply(Object obj) {
        return n0.X3(this.f21394a, this.f21395b, (SQLiteDatabase) obj);
    }
}
