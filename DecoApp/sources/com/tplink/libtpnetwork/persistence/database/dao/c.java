package com.tplink.libtpnetwork.persistence.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.x0;
import androidx.sqlite.db.SupportSQLiteStatement;
import io.reactivex.i0;
import io.reactivex.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

public final class c extends b {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f56773a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final androidx.room.h<md.a> f56774b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final androidx.room.g<md.a> f56775c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final SharedSQLiteStatement f56776d;

    class a extends androidx.room.h<md.a> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `billing` (`id`,`account_id`,`package_name`,`sku`,`purchase_token`) VALUES (nullif(?, 0),?,?,?,?)";
        }

        /* renamed from: t */
        public void i(SupportSQLiteStatement supportSQLiteStatement, md.a aVar) {
            supportSQLiteStatement.bindLong(1, (long) aVar.b());
            if (aVar.a() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, aVar.a());
            }
            if (aVar.c() == null) {
                supportSQLiteStatement.bindNull(3);
            } else {
                supportSQLiteStatement.bindString(3, aVar.c());
            }
            if (aVar.e() == null) {
                supportSQLiteStatement.bindNull(4);
            } else {
                supportSQLiteStatement.bindString(4, aVar.e());
            }
            if (aVar.d() == null) {
                supportSQLiteStatement.bindNull(5);
            } else {
                supportSQLiteStatement.bindString(5, aVar.d());
            }
        }
    }

    class b extends androidx.room.g<md.a> {
        b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "UPDATE OR IGNORE `billing` SET `id` = ?,`account_id` = ?,`package_name` = ?,`sku` = ?,`purchase_token` = ? WHERE `id` = ?";
        }

        /* renamed from: m */
        public void i(SupportSQLiteStatement supportSQLiteStatement, md.a aVar) {
            supportSQLiteStatement.bindLong(1, (long) aVar.b());
            if (aVar.a() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, aVar.a());
            }
            if (aVar.c() == null) {
                supportSQLiteStatement.bindNull(3);
            } else {
                supportSQLiteStatement.bindString(3, aVar.c());
            }
            if (aVar.e() == null) {
                supportSQLiteStatement.bindNull(4);
            } else {
                supportSQLiteStatement.bindString(4, aVar.e());
            }
            if (aVar.d() == null) {
                supportSQLiteStatement.bindNull(5);
            } else {
                supportSQLiteStatement.bindString(5, aVar.d());
            }
            supportSQLiteStatement.bindLong(6, (long) aVar.b());
        }
    }

    /* renamed from: com.tplink.libtpnetwork.persistence.database.dao.c$c  reason: collision with other inner class name */
    class C0447c extends SharedSQLiteStatement {
        C0447c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "DELETE FROM billing WHERE purchase_token = ?";
        }
    }

    class d implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ md.a f56780a;

        d(md.a aVar) {
            this.f56780a = aVar;
        }

        /* JADX INFO: finally extract failed */
        /* renamed from: a */
        public Void call() throws Exception {
            c.this.f56773a.e();
            try {
                c.this.f56774b.k(this.f56780a);
                c.this.f56773a.O();
                c.this.f56773a.k();
                return null;
            } catch (Throwable th2) {
                c.this.f56773a.k();
                throw th2;
            }
        }
    }

    class e implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ md.a f56782a;

        e(md.a aVar) {
            this.f56782a = aVar;
        }

        /* JADX INFO: finally extract failed */
        /* renamed from: a */
        public Void call() throws Exception {
            c.this.f56773a.e();
            try {
                c.this.f56775c.j(this.f56782a);
                c.this.f56773a.O();
                c.this.f56773a.k();
                return null;
            } catch (Throwable th2) {
                c.this.f56773a.k();
                throw th2;
            }
        }
    }

    class f implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f56784a;

        f(String str) {
            this.f56784a = str;
        }

        /* JADX INFO: finally extract failed */
        /* renamed from: a */
        public Void call() throws Exception {
            SupportSQLiteStatement b10 = c.this.f56776d.b();
            String str = this.f56784a;
            if (str == null) {
                b10.bindNull(1);
            } else {
                b10.bindString(1, str);
            }
            c.this.f56773a.e();
            try {
                b10.executeUpdateDelete();
                c.this.f56773a.O();
                c.this.f56773a.k();
                c.this.f56776d.h(b10);
                return null;
            } catch (Throwable th2) {
                c.this.f56773a.k();
                c.this.f56776d.h(b10);
                throw th2;
            }
        }
    }

    class g implements Callable<md.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomSQLiteQuery f56786a;

        g(RoomSQLiteQuery roomSQLiteQuery) {
            this.f56786a = roomSQLiteQuery;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: md.a} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.String} */
        /* JADX WARNING: type inference failed for: r3v0 */
        /* JADX WARNING: type inference failed for: r3v3 */
        /* JADX WARNING: type inference failed for: r3v5 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public md.a call() throws java.lang.Exception {
            /*
                r8 = this;
                com.tplink.libtpnetwork.persistence.database.dao.c r0 = com.tplink.libtpnetwork.persistence.database.dao.c.this
                androidx.room.RoomDatabase r0 = r0.f56773a
                androidx.room.RoomSQLiteQuery r1 = r8.f56786a
                r2 = 0
                r3 = 0
                android.database.Cursor r0 = androidx.room.util.b.f(r0, r1, r2, r3)
                java.lang.String r1 = "id"
                int r1 = androidx.room.util.a.e(r0, r1)     // Catch:{ all -> 0x007e }
                java.lang.String r2 = "account_id"
                int r2 = androidx.room.util.a.e(r0, r2)     // Catch:{ all -> 0x007e }
                java.lang.String r4 = "package_name"
                int r4 = androidx.room.util.a.e(r0, r4)     // Catch:{ all -> 0x007e }
                java.lang.String r5 = "sku"
                int r5 = androidx.room.util.a.e(r0, r5)     // Catch:{ all -> 0x007e }
                java.lang.String r6 = "purchase_token"
                int r6 = androidx.room.util.a.e(r0, r6)     // Catch:{ all -> 0x007e }
                boolean r7 = r0.moveToFirst()     // Catch:{ all -> 0x007e }
                if (r7 == 0) goto L_0x007a
                md.a r7 = new md.a     // Catch:{ all -> 0x007e }
                r7.<init>()     // Catch:{ all -> 0x007e }
                int r1 = r0.getInt(r1)     // Catch:{ all -> 0x007e }
                r7.g(r1)     // Catch:{ all -> 0x007e }
                boolean r1 = r0.isNull(r2)     // Catch:{ all -> 0x007e }
                if (r1 == 0) goto L_0x0046
                r1 = r3
                goto L_0x004a
            L_0x0046:
                java.lang.String r1 = r0.getString(r2)     // Catch:{ all -> 0x007e }
            L_0x004a:
                r7.f(r1)     // Catch:{ all -> 0x007e }
                boolean r1 = r0.isNull(r4)     // Catch:{ all -> 0x007e }
                if (r1 == 0) goto L_0x0055
                r1 = r3
                goto L_0x0059
            L_0x0055:
                java.lang.String r1 = r0.getString(r4)     // Catch:{ all -> 0x007e }
            L_0x0059:
                r7.h(r1)     // Catch:{ all -> 0x007e }
                boolean r1 = r0.isNull(r5)     // Catch:{ all -> 0x007e }
                if (r1 == 0) goto L_0x0064
                r1 = r3
                goto L_0x0068
            L_0x0064:
                java.lang.String r1 = r0.getString(r5)     // Catch:{ all -> 0x007e }
            L_0x0068:
                r7.j(r1)     // Catch:{ all -> 0x007e }
                boolean r1 = r0.isNull(r6)     // Catch:{ all -> 0x007e }
                if (r1 == 0) goto L_0x0072
                goto L_0x0076
            L_0x0072:
                java.lang.String r3 = r0.getString(r6)     // Catch:{ all -> 0x007e }
            L_0x0076:
                r7.i(r3)     // Catch:{ all -> 0x007e }
                r3 = r7
            L_0x007a:
                r0.close()
                return r3
            L_0x007e:
                r1 = move-exception
                r0.close()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.persistence.database.dao.c.g.call():md.a");
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            this.f56786a.release();
        }
    }

    class h implements Callable<List<md.a>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomSQLiteQuery f56788a;

        h(RoomSQLiteQuery roomSQLiteQuery) {
            this.f56788a = roomSQLiteQuery;
        }

        public List<md.a> call() throws Exception {
            Cursor f10 = androidx.room.util.b.f(c.this.f56773a, this.f56788a, false, (CancellationSignal) null);
            try {
                int e10 = androidx.room.util.a.e(f10, "id");
                int e11 = androidx.room.util.a.e(f10, "account_id");
                int e12 = androidx.room.util.a.e(f10, "package_name");
                int e13 = androidx.room.util.a.e(f10, "sku");
                int e14 = androidx.room.util.a.e(f10, "purchase_token");
                ArrayList arrayList = new ArrayList(f10.getCount());
                while (f10.moveToNext()) {
                    md.a aVar = new md.a();
                    aVar.g(f10.getInt(e10));
                    aVar.f(f10.isNull(e11) ? null : f10.getString(e11));
                    aVar.h(f10.isNull(e12) ? null : f10.getString(e12));
                    aVar.j(f10.isNull(e13) ? null : f10.getString(e13));
                    aVar.i(f10.isNull(e14) ? null : f10.getString(e14));
                    arrayList.add(aVar);
                }
                return arrayList;
            } finally {
                f10.close();
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            this.f56788a.release();
        }
    }

    public c(RoomDatabase roomDatabase) {
        this.f56773a = roomDatabase;
        this.f56774b = new a(roomDatabase);
        this.f56775c = new b(roomDatabase);
        this.f56776d = new C0447c(roomDatabase);
    }

    public static List<Class<?>> m() {
        return Collections.emptyList();
    }

    public io.reactivex.a b(String str) {
        return io.reactivex.a.W(new f(str));
    }

    public io.reactivex.a c(md.a aVar) {
        return io.reactivex.a.W(new d(aVar));
    }

    public q<md.a> f(String str) {
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT * FROM billing WHERE purchase_token = ?", 1);
        if (str == null) {
            g10.bindNull(1);
        } else {
            g10.bindString(1, str);
        }
        return q.m0(new g(g10));
    }

    public i0<List<md.a>> g(String str) {
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT * FROM billing WHERE account_id = ?", 1);
        if (str == null) {
            g10.bindNull(1);
        } else {
            g10.bindString(1, str);
        }
        return x0.g(new h(g10));
    }

    public io.reactivex.a h(md.a aVar) {
        return io.reactivex.a.W(new e(aVar));
    }
}
