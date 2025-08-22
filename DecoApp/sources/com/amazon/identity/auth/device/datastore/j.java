package com.amazon.identity.auth.device.datastore;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.amazon.identity.auth.device.dataobject.RequestedScope;
import com.amazon.identity.auth.device.utils.MAPUtils;
import com.amazon.identity.auth.map.device.utils.a;
import java.util.List;

public final class j extends c<RequestedScope> {

    /* renamed from: g  reason: collision with root package name */
    private static final String f17775g = "com.amazon.identity.auth.device.datastore.j";

    /* renamed from: h  reason: collision with root package name */
    private static final String[] f17776h = RequestedScope.f17675j;

    /* renamed from: i  reason: collision with root package name */
    private static j f17777i;

    private j(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    public static synchronized j D(Context context) {
        j jVar;
        synchronized (j.class) {
            if (f17777i == null) {
                f17777i = new j(MAPUtils.i(context));
            }
            jVar = f17777i;
        }
        return jVar;
    }

    public static void E() {
        f17777i = null;
        MAPUtils.m();
    }

    public List<RequestedScope> A(String str) {
        return h(f17776h[RequestedScope.COL_INDEX.DIRECTED_ID.colId], str);
    }

    public RequestedScope B(String str, String str2, String str3) {
        String[] strArr = f17776h;
        return (RequestedScope) j(new String[]{strArr[RequestedScope.COL_INDEX.SCOPE.colId], strArr[RequestedScope.COL_INDEX.APP_FAMILY_ID.colId], strArr[RequestedScope.COL_INDEX.DIRECTED_ID.colId]}, new String[]{str, str2, str3});
    }

    public List<RequestedScope> C(String str) {
        return h(f17776h[RequestedScope.COL_INDEX.SCOPE.colId], str);
    }

    public String[] l() {
        return f17776h;
    }

    public String n() {
        return f17775g;
    }

    public String o() {
        return h.f17762w;
    }

    /* renamed from: t */
    public RequestedScope a(Cursor cursor) {
        if (!(cursor == null || cursor.getCount() == 0)) {
            try {
                RequestedScope requestedScope = new RequestedScope();
                requestedScope.n(cursor.getLong(m(cursor, RequestedScope.COL_INDEX.ROW_ID.colId)));
                requestedScope.S(cursor.getString(m(cursor, RequestedScope.COL_INDEX.SCOPE.colId)));
                requestedScope.H(cursor.getString(m(cursor, RequestedScope.COL_INDEX.APP_FAMILY_ID.colId)));
                requestedScope.L(cursor.getString(m(cursor, RequestedScope.COL_INDEX.DIRECTED_ID.colId)));
                requestedScope.J(cursor.getLong(m(cursor, RequestedScope.COL_INDEX.AUTHORIZATION_ACCESS_TOKEN_ID.colId)));
                requestedScope.K(cursor.getLong(m(cursor, RequestedScope.COL_INDEX.AUTHORIZATION_REFRESH_TOKEN_ID.colId)));
                return requestedScope;
            } catch (Exception e10) {
                String str = f17775g;
                a.d(str, "" + e10.getMessage(), e10);
            }
        }
        return null;
    }

    public int u(String str) {
        return e(f17776h[RequestedScope.COL_INDEX.APP_FAMILY_ID.colId], str);
    }

    public int v(String str) {
        return e(f17776h[RequestedScope.COL_INDEX.DIRECTED_ID.colId], str);
    }

    public int w(String str) {
        return e(f17776h[RequestedScope.COL_INDEX.SCOPE.colId], str);
    }

    public List<RequestedScope> x(String str) {
        return h(f17776h[RequestedScope.COL_INDEX.APP_FAMILY_ID.colId], str);
    }

    public List<RequestedScope> y(long j10) {
        String str = f17776h[RequestedScope.COL_INDEX.AUTHORIZATION_ACCESS_TOKEN_ID.colId];
        return h(str, "" + j10);
    }

    public List<RequestedScope> z(long j10) {
        String str = f17776h[RequestedScope.COL_INDEX.AUTHORIZATION_REFRESH_TOKEN_ID.colId];
        return h(str, "" + j10);
    }
}
