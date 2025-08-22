package androidx.room.paging;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.paging.l;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.o;
import androidx.sqlite.db.SupportSQLiteQuery;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class a<T> extends l<T> {

    /* renamed from: c  reason: collision with root package name */
    private final RoomSQLiteQuery f14033c;

    /* renamed from: d  reason: collision with root package name */
    private final String f14034d;

    /* renamed from: e  reason: collision with root package name */
    private final String f14035e;

    /* renamed from: f  reason: collision with root package name */
    private final RoomDatabase f14036f;

    /* renamed from: g  reason: collision with root package name */
    private final o.c f14037g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f14038h;

    /* renamed from: i  reason: collision with root package name */
    private final AtomicBoolean f14039i;

    /* renamed from: androidx.room.paging.a$a  reason: collision with other inner class name */
    class C0132a extends o.c {
        C0132a(String[] strArr) {
            super(strArr);
        }

        public void c(@NonNull Set<String> set) {
            a.this.d();
        }
    }

    protected a(@NonNull RoomDatabase roomDatabase, @NonNull RoomSQLiteQuery roomSQLiteQuery, boolean z10, boolean z11, @NonNull String... strArr) {
        this.f14039i = new AtomicBoolean(false);
        this.f14036f = roomDatabase;
        this.f14033c = roomSQLiteQuery;
        this.f14038h = z10;
        this.f14034d = "SELECT COUNT(*) FROM ( " + roomSQLiteQuery.c() + " )";
        this.f14035e = "SELECT * FROM ( " + roomSQLiteQuery.c() + " ) LIMIT ? OFFSET ?";
        this.f14037g = new C0132a(strArr);
        if (z11) {
            w();
        }
    }

    protected a(@NonNull RoomDatabase roomDatabase, @NonNull RoomSQLiteQuery roomSQLiteQuery, boolean z10, @NonNull String... strArr) {
        this(roomDatabase, roomSQLiteQuery, z10, true, strArr);
    }

    protected a(@NonNull RoomDatabase roomDatabase, @NonNull SupportSQLiteQuery supportSQLiteQuery, boolean z10, boolean z11, @NonNull String... strArr) {
        this(roomDatabase, RoomSQLiteQuery.j(supportSQLiteQuery), z10, z11, strArr);
    }

    protected a(@NonNull RoomDatabase roomDatabase, @NonNull SupportSQLiteQuery supportSQLiteQuery, boolean z10, @NonNull String... strArr) {
        this(roomDatabase, RoomSQLiteQuery.j(supportSQLiteQuery), z10, strArr);
    }

    private RoomSQLiteQuery u(int i10, int i11) {
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g(this.f14035e, this.f14033c.a() + 2);
        g10.h(this.f14033c);
        g10.bindLong(g10.a() - 1, (long) i11);
        g10.bindLong(g10.a(), (long) i10);
        return g10;
    }

    private void w() {
        if (this.f14039i.compareAndSet(false, true)) {
            this.f14036f.p().c(this.f14037g);
        }
    }

    public boolean f() {
        w();
        this.f14036f.p().r();
        return super.f();
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0058  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void n(@androidx.annotation.NonNull androidx.paging.l.d r7, @androidx.annotation.NonNull androidx.paging.l.b<T> r8) {
        /*
            r6 = this;
            r6.w()
            java.util.List r0 = java.util.Collections.emptyList()
            androidx.room.RoomDatabase r1 = r6.f14036f
            r1.e()
            r1 = 0
            int r2 = r6.t()     // Catch:{ all -> 0x004a }
            if (r2 == 0) goto L_0x0035
            int r0 = androidx.paging.l.j(r7, r2)     // Catch:{ all -> 0x004a }
            int r7 = androidx.paging.l.k(r7, r0, r2)     // Catch:{ all -> 0x004a }
            androidx.room.RoomSQLiteQuery r7 = r6.u(r0, r7)     // Catch:{ all -> 0x004a }
            androidx.room.RoomDatabase r3 = r6.f14036f     // Catch:{ all -> 0x0033 }
            android.database.Cursor r1 = r3.H(r7)     // Catch:{ all -> 0x0033 }
            java.util.List r3 = r6.s(r1)     // Catch:{ all -> 0x0033 }
            androidx.room.RoomDatabase r4 = r6.f14036f     // Catch:{ all -> 0x0033 }
            r4.O()     // Catch:{ all -> 0x0033 }
            r5 = r3
            r3 = r7
            r7 = r0
            r0 = r5
            goto L_0x0037
        L_0x0033:
            r8 = move-exception
            goto L_0x004c
        L_0x0035:
            r7 = 0
            r3 = r1
        L_0x0037:
            if (r1 == 0) goto L_0x003c
            r1.close()
        L_0x003c:
            androidx.room.RoomDatabase r1 = r6.f14036f
            r1.k()
            if (r3 == 0) goto L_0x0046
            r3.release()
        L_0x0046:
            r8.b(r0, r7, r2)
            return
        L_0x004a:
            r8 = move-exception
            r7 = r1
        L_0x004c:
            if (r1 == 0) goto L_0x0051
            r1.close()
        L_0x0051:
            androidx.room.RoomDatabase r0 = r6.f14036f
            r0.k()
            if (r7 == 0) goto L_0x005b
            r7.release()
        L_0x005b:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.paging.a.n(androidx.paging.l$d, androidx.paging.l$b):void");
    }

    public void o(@NonNull l.g gVar, @NonNull l.e<T> eVar) {
        eVar.a(v(gVar.f12968a, gVar.f12969b));
    }

    /* access modifiers changed from: protected */
    @NonNull
    public abstract List<T> s(@NonNull Cursor cursor);

    public int t() {
        w();
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g(this.f14034d, this.f14033c.a());
        g10.h(this.f14033c);
        Cursor H = this.f14036f.H(g10);
        try {
            if (H.moveToFirst()) {
                return H.getInt(0);
            }
            H.close();
            g10.release();
            return 0;
        } finally {
            H.close();
            g10.release();
        }
    }

    @NonNull
    public List<T> v(int i10, int i11) {
        List<T> s10;
        RoomSQLiteQuery u10 = u(i10, i11);
        if (this.f14038h) {
            this.f14036f.e();
            Cursor cursor = null;
            try {
                cursor = this.f14036f.H(u10);
                s10 = s(cursor);
                this.f14036f.O();
                if (cursor != null) {
                    cursor.close();
                }
                this.f14036f.k();
            } catch (Throwable th2) {
                if (cursor != null) {
                    cursor.close();
                }
                this.f14036f.k();
                u10.release();
                throw th2;
            }
        } else {
            Cursor H = this.f14036f.H(u10);
            try {
                s10 = s(H);
                H.close();
            } catch (Throwable th3) {
                H.close();
                u10.release();
                throw th3;
            }
        }
        u10.release();
        return s10;
    }
}
