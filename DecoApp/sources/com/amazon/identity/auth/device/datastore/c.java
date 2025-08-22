package com.amazon.identity.auth.device.datastore;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.amazon.identity.auth.device.dataobject.a;
import java.util.List;

public abstract class c<K extends a> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f17710b = "com.amazon.identity.auth.device.datastore.c";

    /* renamed from: c  reason: collision with root package name */
    public static final int f17711c = -1;

    /* renamed from: d  reason: collision with root package name */
    private static final int f17712d = 1;

    /* renamed from: e  reason: collision with root package name */
    private static final int f17713e = 1;

    /* renamed from: f  reason: collision with root package name */
    static final /* synthetic */ boolean f17714f = false;

    /* renamed from: a  reason: collision with root package name */
    protected SQLiteDatabase f17715a;

    public c(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            this.f17715a = sQLiteDatabase;
            return;
        }
        throw new IllegalArgumentException("database can't be null!");
    }

    private static String p(String[] strArr, String[] strArr2) throws IllegalArgumentException {
        String str;
        if (strArr == null && strArr2 == null) {
            return null;
        }
        if (strArr == null || strArr2 == null) {
            throw new IllegalArgumentException("Both arguments have to be either null or not null!");
        } else if (strArr.length == strArr2.length) {
            int i10 = 0;
            String str2 = "";
            while (i10 < strArr.length) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str2);
                sb2.append(strArr[i10]);
                if (strArr2[i10] == null) {
                    str = " IS NULL";
                } else {
                    str = " = '" + strArr2[i10] + "'";
                }
                sb2.append(str);
                String sb3 = sb2.toString();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(sb3);
                sb4.append(i10 != strArr.length + -1 ? " AND " : "");
                str2 = sb4.toString();
                i10++;
            }
            return str2;
        } else {
            throw new IllegalArgumentException("selectionFields and selectionValues differ in length!");
        }
    }

    public abstract K a(Cursor cursor);

    public int b() {
        return d((String[]) null, (String[]) null);
    }

    public boolean c(long j10) {
        SQLiteDatabase sQLiteDatabase = this.f17715a;
        String o10 = o();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rowid = ");
        sb2.append(j10);
        return sQLiteDatabase.delete(o10, sb2.toString(), (String[]) null) == 1;
    }

    public int d(String[] strArr, String[] strArr2) {
        try {
            return this.f17715a.delete(o(), p(strArr, strArr2), (String[]) null);
        } catch (Exception e10) {
            String n10 = n();
            com.amazon.identity.auth.map.device.utils.a.d(n10, "" + e10.getMessage(), e10);
            return 0;
        }
    }

    /* access modifiers changed from: protected */
    public int e(String str, String str2) {
        return d(new String[]{str}, new String[]{str2});
    }

    public List<K> f() {
        return g((String[]) null, (String[]) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x003c, code lost:
        if (r1 != null) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003e, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0064, code lost:
        if (r1 == null) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0067, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<K> g(java.lang.String[] r11, java.lang.String[] r12) {
        /*
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            java.lang.String r5 = p(r11, r12)     // Catch:{ Exception -> 0x0044 }
            android.database.sqlite.SQLiteDatabase r2 = r10.f17715a     // Catch:{ Exception -> 0x0044 }
            java.lang.String r3 = r10.o()     // Catch:{ Exception -> 0x0044 }
            java.lang.String[] r4 = r10.l()     // Catch:{ Exception -> 0x0044 }
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x0044 }
            if (r1 == 0) goto L_0x003c
            r1.moveToFirst()     // Catch:{ Exception -> 0x0044 }
        L_0x0021:
            boolean r11 = r1.isAfterLast()     // Catch:{ Exception -> 0x0044 }
            if (r11 != 0) goto L_0x003c
            com.amazon.identity.auth.device.dataobject.a r11 = r10.a(r1)     // Catch:{ Exception -> 0x0044 }
            if (r11 == 0) goto L_0x0034
            r0.add(r11)     // Catch:{ Exception -> 0x0044 }
            r1.moveToNext()     // Catch:{ Exception -> 0x0044 }
            goto L_0x0021
        L_0x0034:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x0044 }
            java.lang.String r12 = "cursor contains invalid object!"
            r11.<init>(r12)     // Catch:{ Exception -> 0x0044 }
            throw r11     // Catch:{ Exception -> 0x0044 }
        L_0x003c:
            if (r1 == 0) goto L_0x0067
        L_0x003e:
            r1.close()
            goto L_0x0067
        L_0x0042:
            r11 = move-exception
            goto L_0x0068
        L_0x0044:
            r11 = move-exception
            java.lang.String r12 = r10.n()     // Catch:{ all -> 0x0042 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0042 }
            r2.<init>()     // Catch:{ all -> 0x0042 }
            java.lang.String r3 = ""
            r2.append(r3)     // Catch:{ all -> 0x0042 }
            java.lang.String r3 = r11.getMessage()     // Catch:{ all -> 0x0042 }
            r2.append(r3)     // Catch:{ all -> 0x0042 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0042 }
            com.amazon.identity.auth.map.device.utils.a.d(r12, r2, r11)     // Catch:{ all -> 0x0042 }
            r0.clear()     // Catch:{ all -> 0x0042 }
            if (r1 == 0) goto L_0x0067
            goto L_0x003e
        L_0x0067:
            return r0
        L_0x0068:
            if (r1 == 0) goto L_0x006d
            r1.close()
        L_0x006d:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.identity.auth.device.datastore.c.g(java.lang.String[], java.lang.String[]):java.util.List");
    }

    /* access modifiers changed from: protected */
    public List<K> h(String str, String str2) {
        return g(new String[]{str}, new String[]{str2});
    }

    public K i(long j10) {
        return j(new String[]{"rowid"}, new String[]{"" + j10});
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0049, code lost:
        if (r10 != null) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004c, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0023, code lost:
        if (r10 != null) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0025, code lost:
        r10.close();
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public K j(java.lang.String[] r10, java.lang.String[] r11) {
        /*
            r9 = this;
            r0 = 0
            java.lang.String r4 = p(r10, r11)     // Catch:{ Exception -> 0x002b, all -> 0x0029 }
            android.database.sqlite.SQLiteDatabase r1 = r9.f17715a     // Catch:{ Exception -> 0x002b, all -> 0x0029 }
            java.lang.String r2 = r9.o()     // Catch:{ Exception -> 0x002b, all -> 0x0029 }
            java.lang.String[] r3 = r9.l()     // Catch:{ Exception -> 0x002b, all -> 0x0029 }
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x002b, all -> 0x0029 }
            if (r10 == 0) goto L_0x0023
            r10.moveToFirst()     // Catch:{ Exception -> 0x0021 }
            com.amazon.identity.auth.device.dataobject.a r0 = r9.a(r10)     // Catch:{ Exception -> 0x0021 }
            goto L_0x0023
        L_0x0021:
            r11 = move-exception
            goto L_0x002d
        L_0x0023:
            if (r10 == 0) goto L_0x004c
        L_0x0025:
            r10.close()
            goto L_0x004c
        L_0x0029:
            r11 = move-exception
            goto L_0x004f
        L_0x002b:
            r11 = move-exception
            r10 = r0
        L_0x002d:
            java.lang.String r1 = r9.n()     // Catch:{ all -> 0x004d }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x004d }
            r2.<init>()     // Catch:{ all -> 0x004d }
            java.lang.String r3 = ""
            r2.append(r3)     // Catch:{ all -> 0x004d }
            java.lang.String r3 = r11.getMessage()     // Catch:{ all -> 0x004d }
            r2.append(r3)     // Catch:{ all -> 0x004d }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x004d }
            com.amazon.identity.auth.map.device.utils.a.d(r1, r2, r11)     // Catch:{ all -> 0x004d }
            if (r10 == 0) goto L_0x004c
            goto L_0x0025
        L_0x004c:
            return r0
        L_0x004d:
            r11 = move-exception
            r0 = r10
        L_0x004f:
            if (r0 == 0) goto L_0x0054
            r0.close()
        L_0x0054:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.identity.auth.device.datastore.c.j(java.lang.String[], java.lang.String[]):com.amazon.identity.auth.device.dataobject.a");
    }

    /* access modifiers changed from: protected */
    public K k(String str, String str2) {
        return j(new String[]{str}, new String[]{str2});
    }

    public abstract String[] l();

    public int m(Cursor cursor, int i10) throws IllegalArgumentException {
        if (i10 >= 0 && i10 < l().length) {
            return cursor.getColumnIndexOrThrow(l()[i10]);
        }
        throw new IllegalArgumentException("colIndex is out of bound!");
    }

    public abstract String n();

    public abstract String o();

    public long q(K k10) {
        return r(k10, (Context) null);
    }

    public long r(K k10, Context context) {
        if (k10 == null) {
            return -1;
        }
        try {
            com.amazon.identity.auth.map.device.utils.a.l(f17710b, "Insert Row table=" + o(), "vals=" + k10.i(context));
            long insert = this.f17715a.insert(o(), (String) null, k10.i(context));
            k10.n(insert);
            return insert;
        } catch (EncryptionException e10) {
            com.amazon.identity.auth.map.device.utils.a.d(f17710b, "insertRow failed", e10);
            return -1;
        }
    }

    public boolean s(long j10, ContentValues contentValues) {
        if (contentValues == null) {
            return false;
        }
        SQLiteDatabase sQLiteDatabase = this.f17715a;
        String o10 = o();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rowid = ");
        sb2.append(j10);
        return sQLiteDatabase.update(o10, contentValues, sb2.toString(), (String[]) null) == 1;
    }
}
