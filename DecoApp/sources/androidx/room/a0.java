package androidx.room;

import androidx.sqlite.db.SupportSQLiteQuery;

public final /* synthetic */ class a0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f13904a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SupportSQLiteQuery f13905b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ i0 f13906c;

    public /* synthetic */ a0(f0 f0Var, SupportSQLiteQuery supportSQLiteQuery, i0 i0Var) {
        this.f13904a = f0Var;
        this.f13905b = supportSQLiteQuery;
        this.f13906c = i0Var;
    }

    public final void run() {
        f0.O(this.f13904a, this.f13905b, this.f13906c);
    }
}
