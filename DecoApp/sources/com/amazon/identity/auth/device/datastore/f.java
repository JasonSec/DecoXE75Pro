package com.amazon.identity.auth.device.datastore;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.amazon.identity.auth.device.dataobject.CodePair;
import com.amazon.identity.auth.device.utils.MAPUtils;
import com.amazon.identity.auth.device.utils.g;
import com.amazon.identity.auth.map.device.utils.a;
import java.net.URI;

public class f extends c<CodePair> {

    /* renamed from: g  reason: collision with root package name */
    private static final String f17724g = "com.amazon.identity.auth.device.datastore.f";

    /* renamed from: h  reason: collision with root package name */
    private static final String[] f17725h = CodePair.f17659m;

    /* renamed from: i  reason: collision with root package name */
    private static f f17726i = null;

    /* renamed from: j  reason: collision with root package name */
    private static a f17727j = null;

    /* renamed from: k  reason: collision with root package name */
    private static final String f17728k = "CodePairDataSource";

    public f(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    public static synchronized f u(Context context) {
        f fVar;
        synchronized (f.class) {
            if (f17726i == null) {
                a.a(f17724g, "Creating CodePairDataSource instance");
                f17726i = new f(MAPUtils.i(context));
                f17727j = new a(context, f17728k);
            }
            f17727j.g(f17726i);
            fVar = f17726i;
        }
        return fVar;
    }

    public static void v() {
        f17726i = null;
        MAPUtils.m();
    }

    public String[] l() {
        return f17725h;
    }

    public String n() {
        return f17724g;
    }

    public String o() {
        return h.f17745i1;
    }

    /* renamed from: t */
    public CodePair a(Cursor cursor) {
        if (!(cursor == null || cursor.getCount() == 0)) {
            try {
                String string = cursor.getString(m(cursor, CodePair.COL_INDEX.APP_ID.colId));
                String string2 = cursor.getString(m(cursor, CodePair.COL_INDEX.USER_CODE.colId));
                String j10 = f17727j.j(cursor.getString(m(cursor, CodePair.COL_INDEX.DEVICE_CODE.colId)));
                String string3 = cursor.getString(m(cursor, CodePair.COL_INDEX.VERIFICATION_URI.colId));
                CodePair codePair = new CodePair(string, string2, j10, new URI(string3), cursor.getInt(m(cursor, CodePair.COL_INDEX.INTERVAL.colId)), h.q(cursor.getString(m(cursor, CodePair.COL_INDEX.CREATION_TIME.colId))), h.q(cursor.getString(m(cursor, CodePair.COL_INDEX.EXPIRATION_TIME.colId))), g.b(cursor.getString(m(cursor, CodePair.COL_INDEX.SCOPES.colId))));
                codePair.n(cursor.getLong(m(cursor, CodePair.COL_INDEX.ID.colId)));
                return codePair;
            } catch (Exception e10) {
                String str = f17724g;
                a.d(str, "" + e10.getMessage(), e10);
            }
        }
        return null;
    }
}
