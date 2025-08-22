package org.greenrobot.greendao;

import android.database.Cursor;
import java.util.List;
import org.greenrobot.greendao.internal.e;

public final class f<T> {

    /* renamed from: a  reason: collision with root package name */
    private final a<T, ?> f102686a;

    public f(a<T, ?> aVar) {
        this.f102686a = aVar;
    }

    public static <T2> e b(a<T2, ?> aVar) {
        return aVar.getStatements();
    }

    public e a() {
        return this.f102686a.getStatements();
    }

    public List<T> c(Cursor cursor) {
        return this.f102686a.loadAllAndCloseCursor(cursor);
    }

    public T d(Cursor cursor, int i10, boolean z10) {
        return this.f102686a.loadCurrent(cursor, i10, z10);
    }

    public T e(Cursor cursor) {
        return this.f102686a.loadUniqueAndCloseCursor(cursor);
    }
}
