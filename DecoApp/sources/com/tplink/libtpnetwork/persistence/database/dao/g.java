package com.tplink.libtpnetwork.persistence.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.x0;
import androidx.sqlite.db.SupportSQLiteStatement;
import io.reactivex.q;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

public final class g extends f {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f56818a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final androidx.room.h<md.c> f56819b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final SharedSQLiteStatement f56820c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final SharedSQLiteStatement f56821d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final SharedSQLiteStatement f56822e;

    class a implements Callable<md.c> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomSQLiteQuery f56823a;

        a(RoomSQLiteQuery roomSQLiteQuery) {
            this.f56823a = roomSQLiteQuery;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: md.c} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.String} */
        /* JADX WARNING: type inference failed for: r3v0 */
        /* JADX WARNING: type inference failed for: r3v3 */
        /* JADX WARNING: type inference failed for: r3v5 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public md.c call() throws java.lang.Exception {
            /*
                r10 = this;
                com.tplink.libtpnetwork.persistence.database.dao.g r0 = com.tplink.libtpnetwork.persistence.database.dao.g.this
                androidx.room.RoomDatabase r0 = r0.f56818a
                androidx.room.RoomSQLiteQuery r1 = r10.f56823a
                r2 = 0
                r3 = 0
                android.database.Cursor r0 = androidx.room.util.b.f(r0, r1, r2, r3)
                java.lang.String r1 = "NETWORK_KEY"
                int r1 = androidx.room.util.a.e(r0, r1)     // Catch:{ all -> 0x009b }
                java.lang.String r2 = "MODULE_TAG"
                int r2 = androidx.room.util.a.e(r0, r2)     // Catch:{ all -> 0x009b }
                java.lang.String r4 = "EXTRAS_TAG"
                int r4 = androidx.room.util.a.e(r0, r4)     // Catch:{ all -> 0x009b }
                java.lang.String r5 = "EXTRAS"
                int r5 = androidx.room.util.a.e(r0, r5)     // Catch:{ all -> 0x009b }
                java.lang.String r6 = "NETWORK_GROUP_ID"
                int r6 = androidx.room.util.a.e(r0, r6)     // Catch:{ all -> 0x009b }
                java.lang.String r7 = "NETWORK_MASTER_DEVICE_ID"
                int r7 = androidx.room.util.a.e(r0, r7)     // Catch:{ all -> 0x009b }
                boolean r8 = r0.moveToFirst()     // Catch:{ all -> 0x009b }
                if (r8 == 0) goto L_0x0097
                md.c r8 = new md.c     // Catch:{ all -> 0x009b }
                r8.<init>()     // Catch:{ all -> 0x009b }
                boolean r9 = r0.isNull(r1)     // Catch:{ all -> 0x009b }
                if (r9 == 0) goto L_0x0045
                r1 = r3
                goto L_0x0049
            L_0x0045:
                java.lang.String r1 = r0.getString(r1)     // Catch:{ all -> 0x009b }
            L_0x0049:
                r8.k(r1)     // Catch:{ all -> 0x009b }
                boolean r1 = r0.isNull(r2)     // Catch:{ all -> 0x009b }
                if (r1 == 0) goto L_0x0054
                r1 = r3
                goto L_0x0058
            L_0x0054:
                java.lang.String r1 = r0.getString(r2)     // Catch:{ all -> 0x009b }
            L_0x0058:
                r8.i(r1)     // Catch:{ all -> 0x009b }
                boolean r1 = r0.isNull(r4)     // Catch:{ all -> 0x009b }
                if (r1 == 0) goto L_0x0063
                r1 = r3
                goto L_0x0067
            L_0x0063:
                java.lang.String r1 = r0.getString(r4)     // Catch:{ all -> 0x009b }
            L_0x0067:
                r8.h(r1)     // Catch:{ all -> 0x009b }
                boolean r1 = r0.isNull(r5)     // Catch:{ all -> 0x009b }
                if (r1 == 0) goto L_0x0072
                r1 = r3
                goto L_0x0076
            L_0x0072:
                java.lang.String r1 = r0.getString(r5)     // Catch:{ all -> 0x009b }
            L_0x0076:
                r8.g(r1)     // Catch:{ all -> 0x009b }
                boolean r1 = r0.isNull(r6)     // Catch:{ all -> 0x009b }
                if (r1 == 0) goto L_0x0081
                r1 = r3
                goto L_0x0085
            L_0x0081:
                java.lang.String r1 = r0.getString(r6)     // Catch:{ all -> 0x009b }
            L_0x0085:
                r8.j(r1)     // Catch:{ all -> 0x009b }
                boolean r1 = r0.isNull(r7)     // Catch:{ all -> 0x009b }
                if (r1 == 0) goto L_0x008f
                goto L_0x0093
            L_0x008f:
                java.lang.String r3 = r0.getString(r7)     // Catch:{ all -> 0x009b }
            L_0x0093:
                r8.l(r3)     // Catch:{ all -> 0x009b }
                r3 = r8
            L_0x0097:
                r0.close()
                return r3
            L_0x009b:
                r1 = move-exception
                r0.close()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.persistence.database.dao.g.a.call():md.c");
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            this.f56823a.release();
        }
    }

    class b implements Callable<List<md.c>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomSQLiteQuery f56825a;

        b(RoomSQLiteQuery roomSQLiteQuery) {
            this.f56825a = roomSQLiteQuery;
        }

        public List<md.c> call() throws Exception {
            Cursor f10 = androidx.room.util.b.f(g.this.f56818a, this.f56825a, false, (CancellationSignal) null);
            try {
                int e10 = androidx.room.util.a.e(f10, "NETWORK_KEY");
                int e11 = androidx.room.util.a.e(f10, "MODULE_TAG");
                int e12 = androidx.room.util.a.e(f10, "EXTRAS_TAG");
                int e13 = androidx.room.util.a.e(f10, "EXTRAS");
                int e14 = androidx.room.util.a.e(f10, "NETWORK_GROUP_ID");
                int e15 = androidx.room.util.a.e(f10, "NETWORK_MASTER_DEVICE_ID");
                ArrayList arrayList = new ArrayList(f10.getCount());
                while (f10.moveToNext()) {
                    md.c cVar = new md.c();
                    cVar.k(f10.isNull(e10) ? null : f10.getString(e10));
                    cVar.i(f10.isNull(e11) ? null : f10.getString(e11));
                    cVar.h(f10.isNull(e12) ? null : f10.getString(e12));
                    cVar.g(f10.isNull(e13) ? null : f10.getString(e13));
                    cVar.j(f10.isNull(e14) ? null : f10.getString(e14));
                    cVar.l(f10.isNull(e15) ? null : f10.getString(e15));
                    arrayList.add(cVar);
                }
                return arrayList;
            } finally {
                f10.close();
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            this.f56825a.release();
        }
    }

    class c implements Callable<md.c> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomSQLiteQuery f56827a;

        c(RoomSQLiteQuery roomSQLiteQuery) {
            this.f56827a = roomSQLiteQuery;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: md.c} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.String} */
        /* JADX WARNING: type inference failed for: r3v0 */
        /* JADX WARNING: type inference failed for: r3v3 */
        /* JADX WARNING: type inference failed for: r3v5 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public md.c call() throws java.lang.Exception {
            /*
                r10 = this;
                com.tplink.libtpnetwork.persistence.database.dao.g r0 = com.tplink.libtpnetwork.persistence.database.dao.g.this
                androidx.room.RoomDatabase r0 = r0.f56818a
                androidx.room.RoomSQLiteQuery r1 = r10.f56827a
                r2 = 0
                r3 = 0
                android.database.Cursor r0 = androidx.room.util.b.f(r0, r1, r2, r3)
                java.lang.String r1 = "NETWORK_KEY"
                int r1 = androidx.room.util.a.e(r0, r1)     // Catch:{ all -> 0x009b }
                java.lang.String r2 = "MODULE_TAG"
                int r2 = androidx.room.util.a.e(r0, r2)     // Catch:{ all -> 0x009b }
                java.lang.String r4 = "EXTRAS_TAG"
                int r4 = androidx.room.util.a.e(r0, r4)     // Catch:{ all -> 0x009b }
                java.lang.String r5 = "EXTRAS"
                int r5 = androidx.room.util.a.e(r0, r5)     // Catch:{ all -> 0x009b }
                java.lang.String r6 = "NETWORK_GROUP_ID"
                int r6 = androidx.room.util.a.e(r0, r6)     // Catch:{ all -> 0x009b }
                java.lang.String r7 = "NETWORK_MASTER_DEVICE_ID"
                int r7 = androidx.room.util.a.e(r0, r7)     // Catch:{ all -> 0x009b }
                boolean r8 = r0.moveToFirst()     // Catch:{ all -> 0x009b }
                if (r8 == 0) goto L_0x0097
                md.c r8 = new md.c     // Catch:{ all -> 0x009b }
                r8.<init>()     // Catch:{ all -> 0x009b }
                boolean r9 = r0.isNull(r1)     // Catch:{ all -> 0x009b }
                if (r9 == 0) goto L_0x0045
                r1 = r3
                goto L_0x0049
            L_0x0045:
                java.lang.String r1 = r0.getString(r1)     // Catch:{ all -> 0x009b }
            L_0x0049:
                r8.k(r1)     // Catch:{ all -> 0x009b }
                boolean r1 = r0.isNull(r2)     // Catch:{ all -> 0x009b }
                if (r1 == 0) goto L_0x0054
                r1 = r3
                goto L_0x0058
            L_0x0054:
                java.lang.String r1 = r0.getString(r2)     // Catch:{ all -> 0x009b }
            L_0x0058:
                r8.i(r1)     // Catch:{ all -> 0x009b }
                boolean r1 = r0.isNull(r4)     // Catch:{ all -> 0x009b }
                if (r1 == 0) goto L_0x0063
                r1 = r3
                goto L_0x0067
            L_0x0063:
                java.lang.String r1 = r0.getString(r4)     // Catch:{ all -> 0x009b }
            L_0x0067:
                r8.h(r1)     // Catch:{ all -> 0x009b }
                boolean r1 = r0.isNull(r5)     // Catch:{ all -> 0x009b }
                if (r1 == 0) goto L_0x0072
                r1 = r3
                goto L_0x0076
            L_0x0072:
                java.lang.String r1 = r0.getString(r5)     // Catch:{ all -> 0x009b }
            L_0x0076:
                r8.g(r1)     // Catch:{ all -> 0x009b }
                boolean r1 = r0.isNull(r6)     // Catch:{ all -> 0x009b }
                if (r1 == 0) goto L_0x0081
                r1 = r3
                goto L_0x0085
            L_0x0081:
                java.lang.String r1 = r0.getString(r6)     // Catch:{ all -> 0x009b }
            L_0x0085:
                r8.j(r1)     // Catch:{ all -> 0x009b }
                boolean r1 = r0.isNull(r7)     // Catch:{ all -> 0x009b }
                if (r1 == 0) goto L_0x008f
                goto L_0x0093
            L_0x008f:
                java.lang.String r3 = r0.getString(r7)     // Catch:{ all -> 0x009b }
            L_0x0093:
                r8.l(r3)     // Catch:{ all -> 0x009b }
                r3 = r8
            L_0x0097:
                r0.close()
                return r3
            L_0x009b:
                r1 = move-exception
                r0.close()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.persistence.database.dao.g.c.call():md.c");
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            this.f56827a.release();
        }
    }

    class d extends androidx.room.h<md.c> {
        d(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `NETWORK_MODULE_INFO` (`NETWORK_KEY`,`MODULE_TAG`,`EXTRAS_TAG`,`EXTRAS`,`NETWORK_GROUP_ID`,`NETWORK_MASTER_DEVICE_ID`) VALUES (?,?,?,?,?,?)";
        }

        /* renamed from: t */
        public void i(SupportSQLiteStatement supportSQLiteStatement, md.c cVar) {
            if (cVar.e() == null) {
                supportSQLiteStatement.bindNull(1);
            } else {
                supportSQLiteStatement.bindString(1, cVar.e());
            }
            if (cVar.c() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, cVar.c());
            }
            if (cVar.b() == null) {
                supportSQLiteStatement.bindNull(3);
            } else {
                supportSQLiteStatement.bindString(3, cVar.b());
            }
            if (cVar.a() == null) {
                supportSQLiteStatement.bindNull(4);
            } else {
                supportSQLiteStatement.bindString(4, cVar.a());
            }
            if (cVar.d() == null) {
                supportSQLiteStatement.bindNull(5);
            } else {
                supportSQLiteStatement.bindString(5, cVar.d());
            }
            if (cVar.f() == null) {
                supportSQLiteStatement.bindNull(6);
            } else {
                supportSQLiteStatement.bindString(6, cVar.f());
            }
        }
    }

    class e extends SharedSQLiteStatement {
        e(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "DELETE FROM NETWORK_MODULE_INFO WHERE NETWORK_KEY = ? AND MODULE_TAG = ?";
        }
    }

    class f extends SharedSQLiteStatement {
        f(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "DELETE FROM NETWORK_MODULE_INFO WHERE NETWORK_KEY = ? AND MODULE_TAG = ? AND EXTRAS_TAG = ?";
        }
    }

    /* renamed from: com.tplink.libtpnetwork.persistence.database.dao.g$g  reason: collision with other inner class name */
    class C0449g extends SharedSQLiteStatement {
        C0449g(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "DELETE FROM NETWORK_MODULE_INFO WHERE NETWORK_KEY = ?";
        }
    }

    class h implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ md.c f56833a;

        h(md.c cVar) {
            this.f56833a = cVar;
        }

        /* JADX INFO: finally extract failed */
        /* renamed from: a */
        public Void call() throws Exception {
            g.this.f56818a.e();
            try {
                g.this.f56819b.k(this.f56833a);
                g.this.f56818a.O();
                g.this.f56818a.k();
                return null;
            } catch (Throwable th2) {
                g.this.f56818a.k();
                throw th2;
            }
        }
    }

    class i implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f56835a;

        i(List list) {
            this.f56835a = list;
        }

        /* JADX INFO: finally extract failed */
        /* renamed from: a */
        public Void call() throws Exception {
            g.this.f56818a.e();
            try {
                g.this.f56819b.j(this.f56835a);
                g.this.f56818a.O();
                g.this.f56818a.k();
                return null;
            } catch (Throwable th2) {
                g.this.f56818a.k();
                throw th2;
            }
        }
    }

    class j implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f56837a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f56838b;

        j(String str, String str2) {
            this.f56837a = str;
            this.f56838b = str2;
        }

        /* JADX INFO: finally extract failed */
        /* renamed from: a */
        public Void call() throws Exception {
            SupportSQLiteStatement b10 = g.this.f56820c.b();
            String str = this.f56837a;
            if (str == null) {
                b10.bindNull(1);
            } else {
                b10.bindString(1, str);
            }
            String str2 = this.f56838b;
            if (str2 == null) {
                b10.bindNull(2);
            } else {
                b10.bindString(2, str2);
            }
            g.this.f56818a.e();
            try {
                b10.executeUpdateDelete();
                g.this.f56818a.O();
                g.this.f56818a.k();
                g.this.f56820c.h(b10);
                return null;
            } catch (Throwable th2) {
                g.this.f56818a.k();
                g.this.f56820c.h(b10);
                throw th2;
            }
        }
    }

    class k implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f56840a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f56841b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f56842c;

        k(String str, String str2, String str3) {
            this.f56840a = str;
            this.f56841b = str2;
            this.f56842c = str3;
        }

        /* JADX INFO: finally extract failed */
        /* renamed from: a */
        public Void call() throws Exception {
            SupportSQLiteStatement b10 = g.this.f56821d.b();
            String str = this.f56840a;
            if (str == null) {
                b10.bindNull(1);
            } else {
                b10.bindString(1, str);
            }
            String str2 = this.f56841b;
            if (str2 == null) {
                b10.bindNull(2);
            } else {
                b10.bindString(2, str2);
            }
            String str3 = this.f56842c;
            if (str3 == null) {
                b10.bindNull(3);
            } else {
                b10.bindString(3, str3);
            }
            g.this.f56818a.e();
            try {
                b10.executeUpdateDelete();
                g.this.f56818a.O();
                g.this.f56818a.k();
                g.this.f56821d.h(b10);
                return null;
            } catch (Throwable th2) {
                g.this.f56818a.k();
                g.this.f56821d.h(b10);
                throw th2;
            }
        }
    }

    class l implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f56844a;

        l(String str) {
            this.f56844a = str;
        }

        /* JADX INFO: finally extract failed */
        /* renamed from: a */
        public Void call() throws Exception {
            SupportSQLiteStatement b10 = g.this.f56822e.b();
            String str = this.f56844a;
            if (str == null) {
                b10.bindNull(1);
            } else {
                b10.bindString(1, str);
            }
            g.this.f56818a.e();
            try {
                b10.executeUpdateDelete();
                g.this.f56818a.O();
                g.this.f56818a.k();
                g.this.f56822e.h(b10);
                return null;
            } catch (Throwable th2) {
                g.this.f56818a.k();
                g.this.f56822e.h(b10);
                throw th2;
            }
        }
    }

    public g(RoomDatabase roomDatabase) {
        this.f56818a = roomDatabase;
        this.f56819b = new d(roomDatabase);
        this.f56820c = new e(roomDatabase);
        this.f56821d = new f(roomDatabase);
        this.f56822e = new C0449g(roomDatabase);
    }

    public static List<Class<?>> o() {
        return Collections.emptyList();
    }

    public io.reactivex.a a(String str) {
        return io.reactivex.a.W(new l(str));
    }

    public io.reactivex.a b(String str, String str2) {
        return io.reactivex.a.W(new j(str, str2));
    }

    public io.reactivex.a c(String str, String str2, String str3) {
        return io.reactivex.a.W(new k(str, str2, str3));
    }

    public z<md.c> d(String str, String str2, String str3) {
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT * FROM NETWORK_MODULE_INFO WHERE NETWORK_KEY = ? AND MODULE_TAG = ? AND EXTRAS_TAG = ?", 3);
        if (str == null) {
            g10.bindNull(1);
        } else {
            g10.bindString(1, str);
        }
        if (str2 == null) {
            g10.bindNull(2);
        } else {
            g10.bindString(2, str2);
        }
        if (str3 == null) {
            g10.bindNull(3);
        } else {
            g10.bindString(3, str3);
        }
        return x0.d(this.f56818a, false, new String[]{"NETWORK_MODULE_INFO"}, new c(g10));
    }

    public q<List<md.c>> e(String str, String str2) {
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT * FROM NETWORK_MODULE_INFO WHERE NETWORK_KEY = ? AND MODULE_TAG = ?", 2);
        if (str == null) {
            g10.bindNull(1);
        } else {
            g10.bindString(1, str);
        }
        if (str2 == null) {
            g10.bindNull(2);
        } else {
            g10.bindString(2, str2);
        }
        return q.m0(new b(g10));
    }

    public q<md.c> f(String str, String str2, String str3) {
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT * FROM NETWORK_MODULE_INFO WHERE NETWORK_KEY = ? AND MODULE_TAG = ? AND EXTRAS_TAG = ?", 3);
        if (str == null) {
            g10.bindNull(1);
        } else {
            g10.bindString(1, str);
        }
        if (str2 == null) {
            g10.bindNull(2);
        } else {
            g10.bindString(2, str2);
        }
        if (str3 == null) {
            g10.bindNull(3);
        } else {
            g10.bindString(3, str3);
        }
        return q.m0(new a(g10));
    }

    public io.reactivex.a g(List<md.c> list) {
        return io.reactivex.a.W(new i(list));
    }

    public io.reactivex.a i(md.c cVar) {
        return io.reactivex.a.W(new h(cVar));
    }
}
