package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.j;
import com.google.android.datatransport.runtime.r;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;

public final /* synthetic */ class m0 implements n0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f21373a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j f21374b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ r f21375c;

    public /* synthetic */ m0(n0 n0Var, j jVar, r rVar) {
        this.f21373a = n0Var;
        this.f21374b = jVar;
        this.f21375c = rVar;
    }

    public final Object apply(Object obj) {
        return this.f21373a.F3(this.f21374b, this.f21375c, (SQLiteDatabase) obj);
    }
}
