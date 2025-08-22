package com.amazon.identity.auth.device.datastore;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.amazon.identity.auth.device.dataobject.Profile;
import com.amazon.identity.auth.device.utils.MAPUtils;
import com.amazon.identity.auth.map.device.utils.a;

public class i extends c<Profile> {

    /* renamed from: g  reason: collision with root package name */
    private static final String f17770g = "com.amazon.identity.auth.device.datastore.i";

    /* renamed from: h  reason: collision with root package name */
    private static final String[] f17771h = Profile.f17670i;

    /* renamed from: i  reason: collision with root package name */
    private static final String f17772i = "ProfileDataSource";

    /* renamed from: j  reason: collision with root package name */
    private static i f17773j;

    /* renamed from: k  reason: collision with root package name */
    private static a f17774k;

    public i(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    public static synchronized i u(Context context) {
        i iVar;
        synchronized (i.class) {
            if (f17773j == null) {
                a.a(f17770g, "Creating new ProfileDataSource");
                f17773j = new i(MAPUtils.i(context));
                f17774k = new a(context, f17772i);
            }
            f17774k.g(f17773j);
            iVar = f17773j;
        }
        return iVar;
    }

    public static void w() {
        f17773j = null;
        MAPUtils.m();
    }

    public String[] l() {
        return f17771h;
    }

    public String n() {
        return f17770g;
    }

    public String o() {
        return h.W;
    }

    /* renamed from: t */
    public Profile a(Cursor cursor) {
        if (!(cursor == null || cursor.getCount() == 0)) {
            try {
                Profile profile = new Profile();
                profile.Q(cursor.getLong(m(cursor, Profile.COL_INDEX.ID.colId)));
                profile.J(cursor.getString(m(cursor, Profile.COL_INDEX.APP_ID.colId)));
                profile.L(h.q(cursor.getString(m(cursor, Profile.COL_INDEX.EXPIRATION_TIME.colId))));
                profile.K(f17774k.j(cursor.getString(m(cursor, Profile.COL_INDEX.DATA.colId))));
                return profile;
            } catch (Exception e10) {
                String str = f17770g;
                a.d(str, "" + e10.getMessage(), e10);
            }
        }
        return null;
    }

    public Profile v(String str) {
        return (Profile) k("AppId", str);
    }
}
