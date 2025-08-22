package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;

public final /* synthetic */ class v implements n0.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SQLiteDatabase f21427a;

    public /* synthetic */ v(SQLiteDatabase sQLiteDatabase) {
        this.f21427a = sQLiteDatabase;
    }

    public final Object a() {
        return this.f21427a.beginTransaction();
    }
}
