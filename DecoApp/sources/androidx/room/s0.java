package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0017\u0018\u0000 \u00052\u00020\u0001:\u0003\u001d\b\u001eB'\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bB!\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001cJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J \u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017¨\u0006\u001f"}, d2 = {"Landroidx/room/s0;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$a;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "Lkotlin/d1;", "h", "j", "i", "b", "d", "", "oldVersion", "newVersion", "g", "e", "f", "Landroidx/room/e;", "Landroidx/room/e;", "configuration", "Landroidx/room/s0$b;", "Landroidx/room/s0$b;", "delegate", "", "Ljava/lang/String;", "identityHash", "legacyHash", "<init>", "(Landroidx/room/e;Landroidx/room/s0$b;Ljava/lang/String;Ljava/lang/String;)V", "(Landroidx/room/e;Landroidx/room/s0$b;Ljava/lang/String;)V", "a", "c", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class s0 extends SupportSQLiteOpenHelper.a {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f14071h = new a((u) null);
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private e f14072d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final b f14073e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f14074f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final String f14075g;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\n"}, d2 = {"Landroidx/room/s0$a;", "", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "", "b", "(Landroidx/sqlite/db/SupportSQLiteDatabase;)Z", "a", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0020, code lost:
            r1 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0021, code lost:
            kotlin.io.b.a(r3, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0024, code lost:
            throw r1;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean a(@org.jetbrains.annotations.NotNull androidx.sqlite.db.SupportSQLiteDatabase r3) {
            /*
                r2 = this;
                java.lang.String r0 = "db"
                kotlin.jvm.internal.f0.p(r3, r0)
                java.lang.String r0 = "SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"
                android.database.Cursor r3 = r3.query((java.lang.String) r0)
                boolean r0 = r3.moveToFirst()     // Catch:{ all -> 0x001e }
                r1 = 0
                if (r0 == 0) goto L_0x0019
                int r0 = r3.getInt(r1)     // Catch:{ all -> 0x001e }
                if (r0 != 0) goto L_0x0019
                r1 = 1
            L_0x0019:
                r0 = 0
                kotlin.io.b.a(r3, r0)
                return r1
            L_0x001e:
                r0 = move-exception
                throw r0     // Catch:{ all -> 0x0020 }
            L_0x0020:
                r1 = move-exception
                kotlin.io.b.a(r3, r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.s0.a.a(androidx.sqlite.db.SupportSQLiteDatabase):boolean");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0020, code lost:
            r1 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0021, code lost:
            kotlin.io.b.a(r3, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0024, code lost:
            throw r1;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean b(@org.jetbrains.annotations.NotNull androidx.sqlite.db.SupportSQLiteDatabase r3) {
            /*
                r2 = this;
                java.lang.String r0 = "db"
                kotlin.jvm.internal.f0.p(r3, r0)
                java.lang.String r0 = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"
                android.database.Cursor r3 = r3.query((java.lang.String) r0)
                boolean r0 = r3.moveToFirst()     // Catch:{ all -> 0x001e }
                r1 = 0
                if (r0 == 0) goto L_0x0019
                int r0 = r3.getInt(r1)     // Catch:{ all -> 0x001e }
                if (r0 == 0) goto L_0x0019
                r1 = 1
            L_0x0019:
                r0 = 0
                kotlin.io.b.a(r3, r0)
                return r1
            L_0x001e:
                r0 = move-exception
                throw r0     // Catch:{ all -> 0x0020 }
            L_0x0020:
                r1 = move-exception
                kotlin.io.b.a(r3, r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.s0.a.b(androidx.sqlite.db.SupportSQLiteDatabase):boolean");
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0015J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0011\u001a\u00020\u000f8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010¨\u0006\u0014"}, d2 = {"Landroidx/room/s0$b;", "", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "database", "Lkotlin/d1;", "b", "a", "d", "c", "db", "h", "Landroidx/room/s0$c;", "g", "f", "e", "", "I", "version", "<init>", "(I)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class b {
        @JvmField

        /* renamed from: a  reason: collision with root package name */
        public final int f14076a;

        public b(int i10) {
            this.f14076a = i10;
        }

        public abstract void a(@NotNull SupportSQLiteDatabase supportSQLiteDatabase);

        public abstract void b(@NotNull SupportSQLiteDatabase supportSQLiteDatabase);

        public abstract void c(@NotNull SupportSQLiteDatabase supportSQLiteDatabase);

        public abstract void d(@NotNull SupportSQLiteDatabase supportSQLiteDatabase);

        public void e(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
            f0.p(supportSQLiteDatabase, "database");
        }

        public void f(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
            f0.p(supportSQLiteDatabase, "database");
        }

        @NotNull
        public c g(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
            f0.p(supportSQLiteDatabase, "db");
            h(supportSQLiteDatabase);
            return new c(true, (String) null);
        }

        /* access modifiers changed from: protected */
        @Deprecated(message = "Use [onValidateSchema(SupportSQLiteDatabase)]")
        public void h(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
            f0.p(supportSQLiteDatabase, "db");
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Landroidx/room/s0$c;", "", "", "a", "Z", "isValid", "", "b", "Ljava/lang/String;", "expectedFoundMsg", "<init>", "(ZLjava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static class c {
        @JvmField

        /* renamed from: a  reason: collision with root package name */
        public final boolean f14077a;
        @Nullable
        @JvmField

        /* renamed from: b  reason: collision with root package name */
        public final String f14078b;

        public c(boolean z10, @Nullable String str) {
            this.f14077a = z10;
            this.f14078b = str;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public s0(@NotNull e eVar, @NotNull b bVar, @NotNull String str) {
        this(eVar, bVar, "", str);
        f0.p(eVar, "configuration");
        f0.p(bVar, "delegate");
        f0.p(str, "legacyHash");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s0(@NotNull e eVar, @NotNull b bVar, @NotNull String str, @NotNull String str2) {
        super(bVar.f14076a);
        f0.p(eVar, "configuration");
        f0.p(bVar, "delegate");
        f0.p(str, "identityHash");
        f0.p(str2, "legacyHash");
        this.f14072d = eVar;
        this.f14073e = bVar;
        this.f14074f = str;
        this.f14075g = str2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0058, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0059, code lost:
        kotlin.io.b.a(r4, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005c, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void h(androidx.sqlite.db.SupportSQLiteDatabase r4) {
        /*
            r3 = this;
            androidx.room.s0$a r0 = f14071h
            boolean r0 = r0.b(r4)
            if (r0 == 0) goto L_0x005d
            o1.b r0 = new o1.b
            java.lang.String r1 = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"
            r0.<init>(r1)
            android.database.Cursor r4 = r4.query((androidx.sqlite.db.SupportSQLiteQuery) r0)
            boolean r0 = r4.moveToFirst()     // Catch:{ all -> 0x0056 }
            r1 = 0
            if (r0 == 0) goto L_0x0020
            r0 = 0
            java.lang.String r0 = r4.getString(r0)     // Catch:{ all -> 0x0056 }
            goto L_0x0021
        L_0x0020:
            r0 = r1
        L_0x0021:
            kotlin.io.b.a(r4, r1)
            java.lang.String r4 = r3.f14074f
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r4 != 0) goto L_0x006f
            java.lang.String r4 = r3.f14075g
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r4 == 0) goto L_0x0035
            goto L_0x006f
        L_0x0035:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: "
            r1.append(r2)
            java.lang.String r2 = r3.f14074f
            r1.append(r2)
            java.lang.String r2 = ", found: "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r4.<init>(r0)
            throw r4
        L_0x0056:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0058 }
        L_0x0058:
            r1 = move-exception
            kotlin.io.b.a(r4, r0)
            throw r1
        L_0x005d:
            androidx.room.s0$b r0 = r3.f14073e
            androidx.room.s0$c r0 = r0.g(r4)
            boolean r1 = r0.f14077a
            if (r1 == 0) goto L_0x0070
            androidx.room.s0$b r0 = r3.f14073e
            r0.e(r4)
            r3.j(r4)
        L_0x006f:
            return
        L_0x0070:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Pre-packaged database has an invalid schema: "
            r1.append(r2)
            java.lang.String r0 = r0.f14078b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.s0.h(androidx.sqlite.db.SupportSQLiteDatabase):void");
    }

    private final void i(SupportSQLiteDatabase supportSQLiteDatabase) {
        supportSQLiteDatabase.execSQL(r0.f14067g);
    }

    private final void j(SupportSQLiteDatabase supportSQLiteDatabase) {
        i(supportSQLiteDatabase);
        supportSQLiteDatabase.execSQL(r0.a(this.f14074f));
    }

    public void b(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
        f0.p(supportSQLiteDatabase, "db");
        super.b(supportSQLiteDatabase);
    }

    public void d(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
        f0.p(supportSQLiteDatabase, "db");
        boolean a10 = f14071h.a(supportSQLiteDatabase);
        this.f14073e.a(supportSQLiteDatabase);
        if (!a10) {
            c g10 = this.f14073e.g(supportSQLiteDatabase);
            if (!g10.f14077a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g10.f14078b);
            }
        }
        j(supportSQLiteDatabase);
        this.f14073e.c(supportSQLiteDatabase);
    }

    public void e(@NotNull SupportSQLiteDatabase supportSQLiteDatabase, int i10, int i11) {
        f0.p(supportSQLiteDatabase, "db");
        g(supportSQLiteDatabase, i10, i11);
    }

    public void f(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
        f0.p(supportSQLiteDatabase, "db");
        super.f(supportSQLiteDatabase);
        h(supportSQLiteDatabase);
        this.f14073e.d(supportSQLiteDatabase);
        this.f14072d = null;
    }

    public void g(@NotNull SupportSQLiteDatabase supportSQLiteDatabase, int i10, int i11) {
        List<k1.b> e10;
        f0.p(supportSQLiteDatabase, "db");
        e eVar = this.f14072d;
        boolean z10 = false;
        if (!(eVar == null || (e10 = eVar.f13937d.e(i10, i11)) == null)) {
            this.f14073e.f(supportSQLiteDatabase);
            for (k1.b a10 : e10) {
                a10.a(supportSQLiteDatabase);
            }
            c g10 = this.f14073e.g(supportSQLiteDatabase);
            if (g10.f14077a) {
                this.f14073e.e(supportSQLiteDatabase);
                j(supportSQLiteDatabase);
                z10 = true;
            } else {
                throw new IllegalStateException("Migration didn't properly handle: " + g10.f14078b);
            }
        }
        if (!z10) {
            e eVar2 = this.f14072d;
            if (eVar2 == null || eVar2.a(i10, i11)) {
                throw new IllegalStateException("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
            }
            this.f14073e.b(supportSQLiteDatabase);
            this.f14073e.a(supportSQLiteDatabase);
        }
    }
}
