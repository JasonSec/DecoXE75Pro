package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.a;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;
import java.util.Map;

public final /* synthetic */ class g0 implements n0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f21357a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f21358b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f21359c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a.C0242a f21360d;

    public /* synthetic */ g0(n0 n0Var, String str, Map map, a.C0242a aVar) {
        this.f21357a = n0Var;
        this.f21358b = str;
        this.f21359c = map;
        this.f21360d = aVar;
    }

    public final Object apply(Object obj) {
        return this.f21357a.w3(this.f21358b, this.f21359c, this.f21360d, (SQLiteDatabase) obj);
    }
}
