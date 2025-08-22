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

public final class e extends d {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f56790a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final androidx.room.h<md.b> f56791b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final SharedSQLiteStatement f56792c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final SharedSQLiteStatement f56793d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final SharedSQLiteStatement f56794e;

    class a implements Callable<md.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomSQLiteQuery f56795a;

        a(RoomSQLiteQuery roomSQLiteQuery) {
            this.f56795a = roomSQLiteQuery;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: md.b} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.String} */
        /* JADX WARNING: type inference failed for: r3v0 */
        /* JADX WARNING: type inference failed for: r3v3 */
        /* JADX WARNING: type inference failed for: r3v5 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public md.b call() throws java.lang.Exception {
            /*
                r8 = this;
                com.tplink.libtpnetwork.persistence.database.dao.e r0 = com.tplink.libtpnetwork.persistence.database.dao.e.this
                androidx.room.RoomDatabase r0 = r0.f56790a
                androidx.room.RoomSQLiteQuery r1 = r8.f56795a
                r2 = 0
                r3 = 0
                android.database.Cursor r0 = androidx.room.util.b.f(r0, r1, r2, r3)
                java.lang.String r1 = "ACCOUNT_KEY"
                int r1 = androidx.room.util.a.e(r0, r1)     // Catch:{ all -> 0x0071 }
                java.lang.String r2 = "MODULE_TAG"
                int r2 = androidx.room.util.a.e(r0, r2)     // Catch:{ all -> 0x0071 }
                java.lang.String r4 = "EXTRAS_TAG"
                int r4 = androidx.room.util.a.e(r0, r4)     // Catch:{ all -> 0x0071 }
                java.lang.String r5 = "EXTRAS"
                int r5 = androidx.room.util.a.e(r0, r5)     // Catch:{ all -> 0x0071 }
                boolean r6 = r0.moveToFirst()     // Catch:{ all -> 0x0071 }
                if (r6 == 0) goto L_0x006d
                md.b r6 = new md.b     // Catch:{ all -> 0x0071 }
                r6.<init>()     // Catch:{ all -> 0x0071 }
                boolean r7 = r0.isNull(r1)     // Catch:{ all -> 0x0071 }
                if (r7 == 0) goto L_0x0039
                r1 = r3
                goto L_0x003d
            L_0x0039:
                java.lang.String r1 = r0.getString(r1)     // Catch:{ all -> 0x0071 }
            L_0x003d:
                r6.e(r1)     // Catch:{ all -> 0x0071 }
                boolean r1 = r0.isNull(r2)     // Catch:{ all -> 0x0071 }
                if (r1 == 0) goto L_0x0048
                r1 = r3
                goto L_0x004c
            L_0x0048:
                java.lang.String r1 = r0.getString(r2)     // Catch:{ all -> 0x0071 }
            L_0x004c:
                r6.h(r1)     // Catch:{ all -> 0x0071 }
                boolean r1 = r0.isNull(r4)     // Catch:{ all -> 0x0071 }
                if (r1 == 0) goto L_0x0057
                r1 = r3
                goto L_0x005b
            L_0x0057:
                java.lang.String r1 = r0.getString(r4)     // Catch:{ all -> 0x0071 }
            L_0x005b:
                r6.g(r1)     // Catch:{ all -> 0x0071 }
                boolean r1 = r0.isNull(r5)     // Catch:{ all -> 0x0071 }
                if (r1 == 0) goto L_0x0065
                goto L_0x0069
            L_0x0065:
                java.lang.String r3 = r0.getString(r5)     // Catch:{ all -> 0x0071 }
            L_0x0069:
                r6.f(r3)     // Catch:{ all -> 0x0071 }
                r3 = r6
            L_0x006d:
                r0.close()
                return r3
            L_0x0071:
                r1 = move-exception
                r0.close()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.persistence.database.dao.e.a.call():md.b");
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            this.f56795a.release();
        }
    }

    class b implements Callable<List<md.b>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomSQLiteQuery f56797a;

        b(RoomSQLiteQuery roomSQLiteQuery) {
            this.f56797a = roomSQLiteQuery;
        }

        public List<md.b> call() throws Exception {
            Cursor f10 = androidx.room.util.b.f(e.this.f56790a, this.f56797a, false, (CancellationSignal) null);
            try {
                int e10 = androidx.room.util.a.e(f10, "ACCOUNT_KEY");
                int e11 = androidx.room.util.a.e(f10, "MODULE_TAG");
                int e12 = androidx.room.util.a.e(f10, "EXTRAS_TAG");
                int e13 = androidx.room.util.a.e(f10, "EXTRAS");
                ArrayList arrayList = new ArrayList(f10.getCount());
                while (f10.moveToNext()) {
                    md.b bVar = new md.b();
                    bVar.e(f10.isNull(e10) ? null : f10.getString(e10));
                    bVar.h(f10.isNull(e11) ? null : f10.getString(e11));
                    bVar.g(f10.isNull(e12) ? null : f10.getString(e12));
                    bVar.f(f10.isNull(e13) ? null : f10.getString(e13));
                    arrayList.add(bVar);
                }
                return arrayList;
            } finally {
                f10.close();
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            this.f56797a.release();
        }
    }

    class c implements Callable<md.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomSQLiteQuery f56799a;

        c(RoomSQLiteQuery roomSQLiteQuery) {
            this.f56799a = roomSQLiteQuery;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: md.b} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.String} */
        /* JADX WARNING: type inference failed for: r3v0 */
        /* JADX WARNING: type inference failed for: r3v3 */
        /* JADX WARNING: type inference failed for: r3v5 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public md.b call() throws java.lang.Exception {
            /*
                r8 = this;
                com.tplink.libtpnetwork.persistence.database.dao.e r0 = com.tplink.libtpnetwork.persistence.database.dao.e.this
                androidx.room.RoomDatabase r0 = r0.f56790a
                androidx.room.RoomSQLiteQuery r1 = r8.f56799a
                r2 = 0
                r3 = 0
                android.database.Cursor r0 = androidx.room.util.b.f(r0, r1, r2, r3)
                java.lang.String r1 = "ACCOUNT_KEY"
                int r1 = androidx.room.util.a.e(r0, r1)     // Catch:{ all -> 0x0071 }
                java.lang.String r2 = "MODULE_TAG"
                int r2 = androidx.room.util.a.e(r0, r2)     // Catch:{ all -> 0x0071 }
                java.lang.String r4 = "EXTRAS_TAG"
                int r4 = androidx.room.util.a.e(r0, r4)     // Catch:{ all -> 0x0071 }
                java.lang.String r5 = "EXTRAS"
                int r5 = androidx.room.util.a.e(r0, r5)     // Catch:{ all -> 0x0071 }
                boolean r6 = r0.moveToFirst()     // Catch:{ all -> 0x0071 }
                if (r6 == 0) goto L_0x006d
                md.b r6 = new md.b     // Catch:{ all -> 0x0071 }
                r6.<init>()     // Catch:{ all -> 0x0071 }
                boolean r7 = r0.isNull(r1)     // Catch:{ all -> 0x0071 }
                if (r7 == 0) goto L_0x0039
                r1 = r3
                goto L_0x003d
            L_0x0039:
                java.lang.String r1 = r0.getString(r1)     // Catch:{ all -> 0x0071 }
            L_0x003d:
                r6.e(r1)     // Catch:{ all -> 0x0071 }
                boolean r1 = r0.isNull(r2)     // Catch:{ all -> 0x0071 }
                if (r1 == 0) goto L_0x0048
                r1 = r3
                goto L_0x004c
            L_0x0048:
                java.lang.String r1 = r0.getString(r2)     // Catch:{ all -> 0x0071 }
            L_0x004c:
                r6.h(r1)     // Catch:{ all -> 0x0071 }
                boolean r1 = r0.isNull(r4)     // Catch:{ all -> 0x0071 }
                if (r1 == 0) goto L_0x0057
                r1 = r3
                goto L_0x005b
            L_0x0057:
                java.lang.String r1 = r0.getString(r4)     // Catch:{ all -> 0x0071 }
            L_0x005b:
                r6.g(r1)     // Catch:{ all -> 0x0071 }
                boolean r1 = r0.isNull(r5)     // Catch:{ all -> 0x0071 }
                if (r1 == 0) goto L_0x0065
                goto L_0x0069
            L_0x0065:
                java.lang.String r3 = r0.getString(r5)     // Catch:{ all -> 0x0071 }
            L_0x0069:
                r6.f(r3)     // Catch:{ all -> 0x0071 }
                r3 = r6
            L_0x006d:
                r0.close()
                return r3
            L_0x0071:
                r1 = move-exception
                r0.close()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.persistence.database.dao.e.c.call():md.b");
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            this.f56799a.release();
        }
    }

    class d extends androidx.room.h<md.b> {
        d(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `CLOUD_MODULE_INFO` (`ACCOUNT_KEY`,`MODULE_TAG`,`EXTRAS_TAG`,`EXTRAS`) VALUES (?,?,?,?)";
        }

        /* renamed from: t */
        public void i(SupportSQLiteStatement supportSQLiteStatement, md.b bVar) {
            if (bVar.a() == null) {
                supportSQLiteStatement.bindNull(1);
            } else {
                supportSQLiteStatement.bindString(1, bVar.a());
            }
            if (bVar.d() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, bVar.d());
            }
            if (bVar.c() == null) {
                supportSQLiteStatement.bindNull(3);
            } else {
                supportSQLiteStatement.bindString(3, bVar.c());
            }
            if (bVar.b() == null) {
                supportSQLiteStatement.bindNull(4);
            } else {
                supportSQLiteStatement.bindString(4, bVar.b());
            }
        }
    }

    /* renamed from: com.tplink.libtpnetwork.persistence.database.dao.e$e  reason: collision with other inner class name */
    class C0448e extends SharedSQLiteStatement {
        C0448e(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "DELETE FROM CLOUD_MODULE_INFO WHERE ACCOUNT_KEY = ? AND MODULE_TAG = ?";
        }
    }

    class f extends SharedSQLiteStatement {
        f(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "DELETE FROM CLOUD_MODULE_INFO WHERE ACCOUNT_KEY = ? AND MODULE_TAG = ? AND EXTRAS_TAG = ?";
        }
    }

    class g extends SharedSQLiteStatement {
        g(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "DELETE FROM CLOUD_MODULE_INFO WHERE ACCOUNT_KEY = ?";
        }
    }

    class h implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ md.b f56805a;

        h(md.b bVar) {
            this.f56805a = bVar;
        }

        /* JADX INFO: finally extract failed */
        /* renamed from: a */
        public Void call() throws Exception {
            e.this.f56790a.e();
            try {
                e.this.f56791b.k(this.f56805a);
                e.this.f56790a.O();
                e.this.f56790a.k();
                return null;
            } catch (Throwable th2) {
                e.this.f56790a.k();
                throw th2;
            }
        }
    }

    class i implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f56807a;

        i(List list) {
            this.f56807a = list;
        }

        /* JADX INFO: finally extract failed */
        /* renamed from: a */
        public Void call() throws Exception {
            e.this.f56790a.e();
            try {
                e.this.f56791b.j(this.f56807a);
                e.this.f56790a.O();
                e.this.f56790a.k();
                return null;
            } catch (Throwable th2) {
                e.this.f56790a.k();
                throw th2;
            }
        }
    }

    class j implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f56809a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f56810b;

        j(String str, String str2) {
            this.f56809a = str;
            this.f56810b = str2;
        }

        /* JADX INFO: finally extract failed */
        /* renamed from: a */
        public Void call() throws Exception {
            SupportSQLiteStatement b10 = e.this.f56792c.b();
            String str = this.f56809a;
            if (str == null) {
                b10.bindNull(1);
            } else {
                b10.bindString(1, str);
            }
            String str2 = this.f56810b;
            if (str2 == null) {
                b10.bindNull(2);
            } else {
                b10.bindString(2, str2);
            }
            e.this.f56790a.e();
            try {
                b10.executeUpdateDelete();
                e.this.f56790a.O();
                e.this.f56790a.k();
                e.this.f56792c.h(b10);
                return null;
            } catch (Throwable th2) {
                e.this.f56790a.k();
                e.this.f56792c.h(b10);
                throw th2;
            }
        }
    }

    class k implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f56812a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f56813b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f56814c;

        k(String str, String str2, String str3) {
            this.f56812a = str;
            this.f56813b = str2;
            this.f56814c = str3;
        }

        /* JADX INFO: finally extract failed */
        /* renamed from: a */
        public Void call() throws Exception {
            SupportSQLiteStatement b10 = e.this.f56793d.b();
            String str = this.f56812a;
            if (str == null) {
                b10.bindNull(1);
            } else {
                b10.bindString(1, str);
            }
            String str2 = this.f56813b;
            if (str2 == null) {
                b10.bindNull(2);
            } else {
                b10.bindString(2, str2);
            }
            String str3 = this.f56814c;
            if (str3 == null) {
                b10.bindNull(3);
            } else {
                b10.bindString(3, str3);
            }
            e.this.f56790a.e();
            try {
                b10.executeUpdateDelete();
                e.this.f56790a.O();
                e.this.f56790a.k();
                e.this.f56793d.h(b10);
                return null;
            } catch (Throwable th2) {
                e.this.f56790a.k();
                e.this.f56793d.h(b10);
                throw th2;
            }
        }
    }

    class l implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f56816a;

        l(String str) {
            this.f56816a = str;
        }

        /* JADX INFO: finally extract failed */
        /* renamed from: a */
        public Void call() throws Exception {
            SupportSQLiteStatement b10 = e.this.f56794e.b();
            String str = this.f56816a;
            if (str == null) {
                b10.bindNull(1);
            } else {
                b10.bindString(1, str);
            }
            e.this.f56790a.e();
            try {
                b10.executeUpdateDelete();
                e.this.f56790a.O();
                e.this.f56790a.k();
                e.this.f56794e.h(b10);
                return null;
            } catch (Throwable th2) {
                e.this.f56790a.k();
                e.this.f56794e.h(b10);
                throw th2;
            }
        }
    }

    public e(RoomDatabase roomDatabase) {
        this.f56790a = roomDatabase;
        this.f56791b = new d(roomDatabase);
        this.f56792c = new C0448e(roomDatabase);
        this.f56793d = new f(roomDatabase);
        this.f56794e = new g(roomDatabase);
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

    public z<md.b> d(String str, String str2, String str3) {
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT * FROM CLOUD_MODULE_INFO WHERE ACCOUNT_KEY = ? AND MODULE_TAG = ? AND EXTRAS_TAG = ?", 3);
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
        return x0.d(this.f56790a, false, new String[]{"CLOUD_MODULE_INFO"}, new c(g10));
    }

    public q<List<md.b>> e(String str, String str2) {
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT * FROM CLOUD_MODULE_INFO WHERE ACCOUNT_KEY = ? AND MODULE_TAG = ?", 2);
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

    public q<md.b> f(String str, String str2, String str3) {
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT * FROM CLOUD_MODULE_INFO WHERE ACCOUNT_KEY = ? AND MODULE_TAG = ? AND EXTRAS_TAG = ?", 3);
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

    public io.reactivex.a g(List<md.b> list) {
        return io.reactivex.a.W(new i(list));
    }

    public io.reactivex.a i(md.b bVar) {
        return io.reactivex.a.W(new h(bVar));
    }
}
