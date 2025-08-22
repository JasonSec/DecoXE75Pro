package com.amazon.identity.auth.device.datastore;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.utils.MAPUtils;
import com.amazon.identity.auth.map.device.utils.a;
import java.util.List;

public final class d extends c<AppInfo> {

    /* renamed from: g  reason: collision with root package name */
    private static final String f17716g = "com.amazon.identity.auth.device.datastore.d";

    /* renamed from: h  reason: collision with root package name */
    private static final String[] f17717h = AppInfo.f17637n;

    /* renamed from: i  reason: collision with root package name */
    private static d f17718i;

    private d(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    public static synchronized d A(Context context) {
        d dVar;
        synchronized (d.class) {
            if (f17718i == null) {
                f17718i = new d(MAPUtils.i(context));
            }
            dVar = f17718i;
        }
        return dVar;
    }

    public static void B() {
        f17718i = null;
        MAPUtils.m();
    }

    public String[] l() {
        return f17717h;
    }

    public String n() {
        return f17716g;
    }

    public String o() {
        return h.f17750m;
    }

    /* renamed from: t */
    public AppInfo a(Cursor cursor) {
        if (!(cursor == null || cursor.getCount() == 0)) {
            try {
                AppInfo appInfo = new AppInfo();
                appInfo.n(cursor.getLong(m(cursor, AppInfo.COL_INDEX.ROW_ID.colId)));
                appInfo.W(cursor.getString(m(cursor, AppInfo.COL_INDEX.APP_FAMILY_ID.colId)));
                appInfo.X(cursor.getString(m(cursor, AppInfo.COL_INDEX.APP_VARIANT_ID.colId)));
                appInfo.c0(cursor.getString(m(cursor, AppInfo.COL_INDEX.PACKAGE_NAME.colId)));
                appInfo.V(MAPUtils.p(cursor.getString(m(cursor, AppInfo.COL_INDEX.ALLOWED_SCOPES.colId)), AppInfo.f17638o));
                appInfo.b0(MAPUtils.p(cursor.getString(m(cursor, AppInfo.COL_INDEX.GRANTED_PERMISSIONS.colId)), AppInfo.f17638o));
                appInfo.Z(cursor.getString(m(cursor, AppInfo.COL_INDEX.CLIENT_ID.colId)));
                appInfo.Y(cursor.getString(m(cursor, AppInfo.COL_INDEX.AUTHZ_HOST.colId)));
                appInfo.a0(cursor.getString(m(cursor, AppInfo.COL_INDEX.EXCHANGE_HOST.colId)));
                appInfo.d0(cursor.getString(m(cursor, AppInfo.COL_INDEX.PAYLOAD.colId)));
                return appInfo;
            } catch (Exception e10) {
                String str = f17716g;
                a.d(str, "" + e10.getMessage(), e10);
            }
        }
        return null;
    }

    public int u(String str) {
        return e(f17717h[AppInfo.COL_INDEX.APP_FAMILY_ID.colId], str);
    }

    public int v(String str) {
        return e(f17717h[AppInfo.COL_INDEX.PACKAGE_NAME.colId], str);
    }

    public List<AppInfo> w(String str) {
        return h(f17717h[AppInfo.COL_INDEX.APP_FAMILY_ID.colId], str);
    }

    public AppInfo x(String str) {
        return (AppInfo) k(f17717h[AppInfo.COL_INDEX.APP_VARIANT_ID.colId], str);
    }

    public AppInfo y(String str) {
        return (AppInfo) k(f17717h[AppInfo.COL_INDEX.PACKAGE_NAME.colId], str);
    }

    public AppInfo z(String str) {
        return x(str);
    }
}
