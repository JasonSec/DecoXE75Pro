package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;

public final /* synthetic */ class b0 implements n0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f21345a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f21346b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f21347c;

    public /* synthetic */ b0(n0 n0Var, String str, String str2) {
        this.f21345a = n0Var;
        this.f21346b = str;
        this.f21347c = str2;
    }

    public final Object apply(Object obj) {
        return this.f21345a.R3(this.f21346b, this.f21347c, (SQLiteDatabase) obj);
    }
}
