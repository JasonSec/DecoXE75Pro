package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;

public final /* synthetic */ class h0 implements n0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f21362a;

    public /* synthetic */ h0(long j10) {
        this.f21362a = j10;
    }

    public final Object apply(Object obj) {
        return n0.P2(this.f21362a, (SQLiteDatabase) obj);
    }
}
