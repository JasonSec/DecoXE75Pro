package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;

public final /* synthetic */ class m implements n0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f21370a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LogEventDropped.Reason f21371b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f21372c;

    public /* synthetic */ m(String str, LogEventDropped.Reason reason, long j10) {
        this.f21370a = str;
        this.f21371b = reason;
        this.f21372c = j10;
    }

    public final Object apply(Object obj) {
        return n0.W3(this.f21370a, this.f21371b, this.f21372c, (SQLiteDatabase) obj);
    }
}
