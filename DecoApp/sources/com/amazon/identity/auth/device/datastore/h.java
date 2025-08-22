package com.amazon.identity.auth.device.datastore;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.os.RemoteException;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.r;
import com.amazon.identity.auth.device.dataobject.RequestedScope;
import com.amazon.identity.auth.device.utils.c;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

public final class h extends SQLiteOpenHelper {
    public static final String A = "AtzAccessTokenId";
    public static final String B = "AtzRefreshTokenId";
    public static final String C = "AuthorizationToken";
    public static final String D = "Id";
    public static final String E = "AppId";
    public static final String F = "Token";
    public static final String G = "CreationTime";
    public static final String H = "ExpirationTime";
    public static final String I = "type";
    public static final String J = "MiscData";
    public static final String K = "directedId";
    public static final String L = "AuthorizationCode";
    public static final String M = "Id";
    public static final String P = "Code";
    public static final String Q = "AppId";
    public static final String S = "AuthorizationTokenId";
    public static final String V1 = "VerificationUri";
    public static final String W = "Profile";
    public static final String X = "Id";
    public static final String Y = "ExpirationTime";
    public static final String Z = "AppId";

    /* renamed from: a  reason: collision with root package name */
    private static final String f17734a = "com.amazon.identity.auth.device.datastore.h";

    /* renamed from: b  reason: collision with root package name */
    private static final String f17735b = "yyyy-MM-dd HH:mm:ss'Z'";

    /* renamed from: b1  reason: collision with root package name */
    public static final String f17736b1 = "Data";

    /* renamed from: b2  reason: collision with root package name */
    public static final String f17737b2 = "Interval";

    /* renamed from: c  reason: collision with root package name */
    private static final String f17738c = "yyyy-MM-dd HH:mm:ss";

    /* renamed from: d  reason: collision with root package name */
    private static final long f17739d = TimeUnit.MILLISECONDS.convert(1, TimeUnit.SECONDS);

    /* renamed from: e  reason: collision with root package name */
    private static final int f17740e = 4;

    /* renamed from: f  reason: collision with root package name */
    private static final int f17741f = 5;

    /* renamed from: g  reason: collision with root package name */
    private static final int f17742g = 6;

    /* renamed from: h  reason: collision with root package name */
    private static final int f17743h = 7;

    /* renamed from: i  reason: collision with root package name */
    private static final int f17744i = 8;

    /* renamed from: i1  reason: collision with root package name */
    public static final String f17745i1 = "CodePair";

    /* renamed from: i2  reason: collision with root package name */
    public static final String f17746i2 = "CreationTime";

    /* renamed from: j  reason: collision with root package name */
    private static final int f17747j = 9;

    /* renamed from: k  reason: collision with root package name */
    public static final int f17748k = 9;

    /* renamed from: l  reason: collision with root package name */
    public static final String f17749l = "MAPDataStore.db";

    /* renamed from: m  reason: collision with root package name */
    public static final String f17750m = "AppInfo";

    /* renamed from: n  reason: collision with root package name */
    public static final String f17751n = "AppFamilyId";

    /* renamed from: o  reason: collision with root package name */
    public static final String f17752o = "AppVariantId";

    /* renamed from: p  reason: collision with root package name */
    public static final String f17753p = "PackageName";

    /* renamed from: q  reason: collision with root package name */
    public static final String f17754q = "AllowedScopes";

    /* renamed from: r  reason: collision with root package name */
    public static final String f17755r = "GrantedPermissions";

    /* renamed from: s  reason: collision with root package name */
    public static final String f17756s = "ClientId";

    /* renamed from: t  reason: collision with root package name */
    public static final String f17757t = "AuthzHost";

    /* renamed from: u  reason: collision with root package name */
    public static final String f17758u = "ExchangeHost";

    /* renamed from: v  reason: collision with root package name */
    public static final String f17759v = "Payload";

    /* renamed from: v1  reason: collision with root package name */
    public static final String f17760v1 = "Id";

    /* renamed from: v2  reason: collision with root package name */
    public static final String f17761v2 = "ExpirationTime";

    /* renamed from: w  reason: collision with root package name */
    public static final String f17762w = "RequestedScope";

    /* renamed from: w2  reason: collision with root package name */
    public static final String f17763w2 = "AppId";

    /* renamed from: x  reason: collision with root package name */
    public static final String f17764x = "Scope";

    /* renamed from: x1  reason: collision with root package name */
    public static final String f17765x1 = "UserCode";

    /* renamed from: x2  reason: collision with root package name */
    public static final String f17766x2 = "Scopes";

    /* renamed from: y  reason: collision with root package name */
    public static final String f17767y = "AppId";

    /* renamed from: y1  reason: collision with root package name */
    public static final String f17768y1 = "DeviceCode";

    /* renamed from: z  reason: collision with root package name */
    public static final String f17769z = "DirectedId";

    static class a extends c<Bundle> {
        a() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: c */
        public Bundle a(Context context, com.amazon.identity.auth.device.authorization.a aVar) throws AuthError, RemoteException {
            h.h(context, aVar);
            return new Bundle();
        }
    }

    public h(Context context) {
        super(context, f17749l, (SQLiteDatabase.CursorFactory) null, 9);
        com.amazon.identity.auth.map.device.utils.a.l(f17734a, "DatabaseHelper created ver=9", "MAP_DB_NAME=MAPDataStore.db");
    }

    public static void c(Context context) {
        com.amazon.identity.auth.map.device.utils.a.g(f17734a, "Clearing Authorization Locally");
        d.A(context).b();
        e.A(context).b();
        j.D(context).b();
        i.u(context).b();
        f.u(context).b();
    }

    public static void e(Context context) throws AuthError {
        g(context, new r());
    }

    public static void g(Context context, r rVar) throws AuthError {
        new a().b(context, rVar);
    }

    /* access modifiers changed from: private */
    public static void h(Context context, com.amazon.identity.auth.device.authorization.a aVar) throws AuthError, RemoteException {
        com.amazon.identity.auth.map.device.utils.a.g(f17734a, "Clearing Authorization via Service");
        Bundle H2 = aVar.H((Bundle) null, context.getPackageName());
        if (H2 != null && H2.containsKey(AuthError.AUTH_ERROR_EXECEPTION)) {
            throw AuthError.extractError(H2);
        }
    }

    public static SimpleDateFormat l() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f17735b, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat;
    }

    public static SimpleDateFormat m() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    }

    public static Date q(String str) throws ParseException {
        return (str.endsWith("Z") ? l() : m()).parse(str);
    }

    public static Date r(Date date) {
        if (date == null) {
            return null;
        }
        long time = date.getTime();
        long j10 = f17739d;
        date.setTime((time / j10) * j10);
        return date;
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [java.lang.String[]] */
    /* JADX WARNING: type inference failed for: r1v6, types: [android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r1v8 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean j(android.database.sqlite.SQLiteDatabase r7, java.lang.String r8, java.lang.String r9) {
        /*
            r6 = this;
            java.lang.String r0 = f17734a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Checking if COL="
            r1.append(r2)
            r1.append(r9)
            java.lang.String r2 = " in table="
            r1.append(r2)
            r1.append(r8)
            java.lang.String r2 = " exists"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.amazon.identity.auth.map.device.utils.a.g(r0, r1)
            boolean r1 = android.text.TextUtils.isEmpty(r9)
            r2 = 0
            java.lang.String r3 = "Column does NOT exist"
            if (r1 != 0) goto L_0x00a6
            boolean r1 = android.text.TextUtils.isEmpty(r8)
            if (r1 != 0) goto L_0x00a6
            if (r7 == 0) goto L_0x00a6
            boolean r1 = r7.isOpen()
            if (r1 != 0) goto L_0x003b
            goto L_0x00a6
        L_0x003b:
            r1 = 0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0080 }
            r4.<init>()     // Catch:{ SQLiteException -> 0x0080 }
            java.lang.String r5 = "select * from sqlite_master where name = '"
            r4.append(r5)     // Catch:{ SQLiteException -> 0x0080 }
            r4.append(r8)     // Catch:{ SQLiteException -> 0x0080 }
            java.lang.String r8 = "' and sql like '%"
            r4.append(r8)     // Catch:{ SQLiteException -> 0x0080 }
            r4.append(r9)     // Catch:{ SQLiteException -> 0x0080 }
            java.lang.String r8 = "%' "
            r4.append(r8)     // Catch:{ SQLiteException -> 0x0080 }
            java.lang.String r8 = r4.toString()     // Catch:{ SQLiteException -> 0x0080 }
            android.database.Cursor r1 = r7.rawQuery(r8, r1)     // Catch:{ SQLiteException -> 0x0080 }
            if (r1 != 0) goto L_0x0067
            com.amazon.identity.auth.map.device.utils.a.g(r0, r3)     // Catch:{ SQLiteException -> 0x0080 }
            r1.close()
            return r2
        L_0x0067:
            boolean r7 = r1.moveToFirst()     // Catch:{ SQLiteException -> 0x0080 }
            if (r7 == 0) goto L_0x0077
            java.lang.String r7 = "Column does exist"
            com.amazon.identity.auth.map.device.utils.a.g(r0, r7)     // Catch:{ SQLiteException -> 0x0080 }
            r1.close()
            r7 = 1
            return r7
        L_0x0077:
            r1.close()
            com.amazon.identity.auth.map.device.utils.a.g(r0, r3)
            return r2
        L_0x007e:
            r7 = move-exception
            goto L_0x00a2
        L_0x0080:
            r7 = move-exception
            java.lang.String r8 = f17734a     // Catch:{ all -> 0x007e }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x007e }
            r9.<init>()     // Catch:{ all -> 0x007e }
            java.lang.String r0 = "SQLiteException: "
            r9.append(r0)     // Catch:{ all -> 0x007e }
            java.lang.String r7 = r7.getMessage()     // Catch:{ all -> 0x007e }
            r9.append(r7)     // Catch:{ all -> 0x007e }
            java.lang.String r7 = r9.toString()     // Catch:{ all -> 0x007e }
            com.amazon.identity.auth.map.device.utils.a.g(r8, r7)     // Catch:{ all -> 0x007e }
            com.amazon.identity.auth.map.device.utils.a.g(r8, r3)     // Catch:{ all -> 0x007e }
            r1.close()
            return r2
        L_0x00a2:
            r1.close()
            throw r7
        L_0x00a6:
            com.amazon.identity.auth.map.device.utils.a.g(r0, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.identity.auth.device.datastore.h.j(android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String):boolean");
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        String str = f17734a;
        com.amazon.identity.auth.map.device.utils.a.g(str, "onCreate called");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppInfo (AppFamilyId TEXT NOT NULL, PackageName TEXT NOT NULL, AllowedScopes TEXT, GrantedPermissions TEXT, ClientId TEXT, AppVariantId TEXT,AuthzHost TEXT, ExchangeHost TEXT, Payload TEXT,UNIQUE (PackageName), PRIMARY KEY (AppVariantId))");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS app_info_index_pkg_name ON AppInfo (PackageName)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS app_info_index_app_variant_id ON AppInfo (AppVariantId)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RequestedScope (Scope TEXT NOT NULL, AppId TEXT NOT NULL, DirectedId TEXT, AtzAccessTokenId INTEGER NOT NULL, AtzRefreshTokenId INTEGER NOT NULL, PRIMARY KEY (Scope,AppId,AtzAccessTokenId,AtzRefreshTokenId))");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS requested_scope_index_scope ON RequestedScope (Scope)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS requested_scope_index_app_id ON RequestedScope (AppId)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS requested_scope_index_atz_access_token_id ON RequestedScope (AtzAccessTokenId)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS requested_scope_index_directed_id ON RequestedScope (DirectedId)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS requested_scope_index_atz_refresh_token_id ON RequestedScope (AtzRefreshTokenId)");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CREATE TRIGGER IF NOT EXISTS requested_scope_valid_atz_access_token_id BEFORE INSERT ON RequestedScope FOR EACH ROW BEGIN SELECT CASE WHEN (new.AtzAccessTokenId != ");
        RequestedScope.OUTCOME outcome = RequestedScope.OUTCOME.UNKNOWN;
        sb2.append(outcome.longVal);
        sb2.append(" AND new.");
        sb2.append(A);
        sb2.append(" != ");
        RequestedScope.OUTCOME outcome2 = RequestedScope.OUTCOME.REJECTED;
        sb2.append(outcome2.longVal);
        sb2.append(" AND new.");
        sb2.append(A);
        sb2.append(" < ");
        RequestedScope.OUTCOME outcome3 = RequestedScope.OUTCOME.GRANTED_LOCALLY;
        sb2.append(outcome3.longVal);
        sb2.append(") THEN RAISE(ABORT, 'Invalid authorization token ID') END; END;");
        sQLiteDatabase.execSQL(sb2.toString());
        sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS requested_scope_valid_atz_refresh_token_id BEFORE INSERT ON RequestedScope FOR EACH ROW BEGIN SELECT CASE WHEN (new.AtzRefreshTokenId != " + outcome.longVal + " AND new." + B + " != " + outcome2.longVal + " AND new." + B + " < " + outcome3.longVal + ") THEN RAISE(ABORT, 'Invalid authorization token ID') END; END;");
        com.amazon.identity.auth.map.device.utils.a.a(str, "Attempting to create authorizationTokenTable TABLE");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AuthorizationToken (Id INTEGER PRIMARY KEY AUTOINCREMENT, AppId TEXT NOT NULL, Token TEXT NOT NULL, CreationTime DATETIME NOT NULL, ExpirationTime DATETIME NOT NULL, MiscData BLOB, type INTEGER NOT NULL, directedId TEXT )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS authz_token_index_app_id ON AuthorizationToken (AppId)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS authz_token_index_directed_id ON AuthorizationToken (directedId)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AuthorizationCode (Id INTEGER PRIMARY KEY AUTOINCREMENT, Code TEXT NOT NULL, AppId TEXT NOT NULL, AuthorizationTokenId INTEGER NOT NULL )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS authz_code_index_app_id ON AuthorizationCode (AppId)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS authz_code_index_token_id ON AuthorizationCode (AuthorizationTokenId)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS Profile (Id INTEGER PRIMARY KEY AUTOINCREMENT, ExpirationTime DATETIME NOT NULL, AppId TEXT NOT NULL, Data TEXT NOT NULL )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS profile_index_app_id ON Profile (AppId)");
        sQLiteDatabase.compileStatement("CREATE TABLE IF NOT EXISTS CodePair (Id INTEGER PRIMARY KEY AUTOINCREMENT, UserCode TEXT NOT NULL, DeviceCode TEXT NOT NULL, VerificationUri TEXT NOT NULL, Interval INTEGER NOT NULL, CreationTime DATETIME NOT NULL, ExpirationTime DATETIME NOT NULL, AppId TEXT NOT NULL, Scopes TEXT NOT NULL )").execute();
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        String str = f17734a;
        com.amazon.identity.auth.map.device.utils.a.g(str, "onUpgrade called old=" + i10 + " new=" + i11);
        if (i10 < 4 && i11 >= 4) {
            com.amazon.identity.auth.map.device.utils.a.g(str, "Doing upgrades for 4");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS AuthorizationToken");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS RequestedScope");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS AppInfo");
            sQLiteDatabase.execSQL("DROP INDEX IF EXISTS RequestedScope.requested_scope_index_directed_id");
            sQLiteDatabase.execSQL("DROP INDEX IF EXISTS RequestedScope.requested_scope_index_atz_token_id");
            sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS requested_scope_valid_atz_token_id");
        }
        if (i10 < 5 && i11 >= 5) {
            com.amazon.identity.auth.map.device.utils.a.g(str, "Doing upgrades for 5");
        }
        if (i10 < 6 && i11 >= 6) {
            com.amazon.identity.auth.map.device.utils.a.g(str, "Doing upgrades for 6");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS AppInfo");
        }
        if ((i10 < 8 && i11 >= 8) || (i10 < 9 && i11 >= 9)) {
            com.amazon.identity.auth.map.device.utils.a.g(str, "Doing upgrades for 8");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS AppInfo");
        }
        if (i11 <= 9) {
            onCreate(sQLiteDatabase);
            return;
        }
        throw new IllegalStateException("Database version was updated, but no upgrade was done ver=8");
    }
}
