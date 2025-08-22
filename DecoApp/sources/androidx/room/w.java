package androidx.room;

import androidx.sqlite.db.SupportSQLiteQuery;

public final /* synthetic */ class w implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f14138a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SupportSQLiteQuery f14139b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ i0 f14140c;

    public /* synthetic */ w(f0 f0Var, SupportSQLiteQuery supportSQLiteQuery, i0 i0Var) {
        this.f14138a = f0Var;
        this.f14139b = supportSQLiteQuery;
        this.f14140c = i0Var;
    }

    public final void run() {
        f0.P(this.f14138a, this.f14139b, this.f14140c);
    }
}
