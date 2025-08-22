package com.amazon.identity.auth.device.datastore;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.amazon.identity.auth.device.dataobject.AuthorizationToken;
import com.amazon.identity.auth.device.dataobject.b;
import com.amazon.identity.auth.device.utils.MAPUtils;
import com.amazon.identity.auth.map.device.utils.a;
import java.util.List;

public final class e extends c<AuthorizationToken> {

    /* renamed from: g  reason: collision with root package name */
    private static final String f17719g = "com.amazon.identity.auth.device.datastore.e";

    /* renamed from: h  reason: collision with root package name */
    private static final String[] f17720h = AuthorizationToken.f17650m;

    /* renamed from: i  reason: collision with root package name */
    private static final String f17721i = "AuthTokenDataSource";

    /* renamed from: j  reason: collision with root package name */
    private static e f17722j;

    /* renamed from: k  reason: collision with root package name */
    private static a f17723k;

    private e(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    public static synchronized e A(Context context) {
        e eVar;
        synchronized (e.class) {
            if (f17722j == null) {
                a.a(f17719g, "Creating AuthTokenDataSource Instance");
                f17722j = new e(MAPUtils.i(context));
                f17723k = new a(context, f17721i);
            }
            f17723k.g(f17722j);
            eVar = f17722j;
        }
        return eVar;
    }

    public static void B() {
        f17722j = null;
        MAPUtils.m();
    }

    public String[] l() {
        return f17720h;
    }

    public String n() {
        return f17719g;
    }

    public String o() {
        return h.C;
    }

    /* renamed from: t */
    public AuthorizationToken a(Cursor cursor) {
        if (!(cursor == null || cursor.getCount() == 0)) {
            try {
                AuthorizationToken a10 = b.a(AuthorizationToken.AUTHZ_TOKEN_TYPE.values()[cursor.getInt(m(cursor, AuthorizationToken.COL_INDEX.TYPE.colId))]);
                a10.T(cursor.getLong(m(cursor, AuthorizationToken.COL_INDEX.ID.colId)));
                a10.K(cursor.getString(m(cursor, AuthorizationToken.COL_INDEX.APP_FAMILY_ID.colId)));
                a10.W(f17723k.j(cursor.getString(m(cursor, AuthorizationToken.COL_INDEX.TOKEN.colId))));
                a10.L(h.q(cursor.getString(m(cursor, AuthorizationToken.COL_INDEX.CREATION_TIME.colId))));
                a10.S(h.q(cursor.getString(m(cursor, AuthorizationToken.COL_INDEX.EXPIRATION_TIME.colId))));
                a10.V(cursor.getBlob(m(cursor, AuthorizationToken.COL_INDEX.MISC_DATA.colId)));
                a10.Q(cursor.getString(m(cursor, AuthorizationToken.COL_INDEX.DIRECTED_ID.colId)));
                return a10;
            } catch (Exception e10) {
                String str = f17719g;
                a.d(str, "" + e10.getMessage(), e10);
            }
        }
        return null;
    }

    public int u(String str) {
        return e(f17720h[AuthorizationToken.COL_INDEX.APP_FAMILY_ID.colId], str);
    }

    public int v(String str) {
        return e(f17720h[AuthorizationToken.COL_INDEX.DIRECTED_ID.colId], str);
    }

    public List<AuthorizationToken> w(String str) {
        return h(f17720h[AuthorizationToken.COL_INDEX.APP_FAMILY_ID.colId], str);
    }

    public List<AuthorizationToken> x(String str) {
        return h(f17720h[AuthorizationToken.COL_INDEX.DIRECTED_ID.colId], str);
    }

    public AuthorizationToken y(long j10) {
        return (AuthorizationToken) i(j10);
    }

    public AuthorizationToken z(long j10) {
        return (AuthorizationToken) i(j10);
    }
}
