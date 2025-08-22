package androidx.room.util;

import androidx.annotation.RestrictTo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\tB\u0019\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u0011"}, d2 = {"Landroidx/room/util/h;", "", "other", "", "equals", "", "hashCode", "", "toString", "a", "Ljava/lang/String;", "name", "b", "sql", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "c", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class h {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f14123c = new a((u) null);
    @NotNull
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public final String f14124a;
    @Nullable
    @JvmField

    /* renamed from: b  reason: collision with root package name */
    public final String f14125b;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Landroidx/room/util/h$a;", "", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "database", "", "viewName", "Landroidx/room/util/h;", "a", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x004c, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x004d, code lost:
            kotlin.io.b.a(r4, r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0050, code lost:
            throw r0;
         */
        @kotlin.jvm.JvmStatic
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final androidx.room.util.h a(@org.jetbrains.annotations.NotNull androidx.sqlite.db.SupportSQLiteDatabase r4, @org.jetbrains.annotations.NotNull java.lang.String r5) {
            /*
                r3 = this;
                java.lang.String r0 = "database"
                kotlin.jvm.internal.f0.p(r4, r0)
                java.lang.String r0 = "viewName"
                kotlin.jvm.internal.f0.p(r5, r0)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "SELECT name, sql FROM sqlite_master WHERE type = 'view' AND name = '"
                r0.append(r1)
                r0.append(r5)
                r1 = 39
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                android.database.Cursor r4 = r4.query((java.lang.String) r0)
                boolean r0 = r4.moveToFirst()     // Catch:{ all -> 0x004a }
                r1 = 0
                if (r0 == 0) goto L_0x0040
                androidx.room.util.h r5 = new androidx.room.util.h     // Catch:{ all -> 0x004a }
                r0 = 0
                java.lang.String r0 = r4.getString(r0)     // Catch:{ all -> 0x004a }
                java.lang.String r2 = "cursor.getString(0)"
                kotlin.jvm.internal.f0.o(r0, r2)     // Catch:{ all -> 0x004a }
                r2 = 1
                java.lang.String r2 = r4.getString(r2)     // Catch:{ all -> 0x004a }
                r5.<init>(r0, r2)     // Catch:{ all -> 0x004a }
                goto L_0x0046
            L_0x0040:
                androidx.room.util.h r0 = new androidx.room.util.h     // Catch:{ all -> 0x004a }
                r0.<init>(r5, r1)     // Catch:{ all -> 0x004a }
                r5 = r0
            L_0x0046:
                kotlin.io.b.a(r4, r1)
                return r5
            L_0x004a:
                r5 = move-exception
                throw r5     // Catch:{ all -> 0x004c }
            L_0x004c:
                r0 = move-exception
                kotlin.io.b.a(r4, r5)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.h.a.a(androidx.sqlite.db.SupportSQLiteDatabase, java.lang.String):androidx.room.util.h");
        }
    }

    public h(@NotNull String str, @Nullable String str2) {
        f0.p(str, "name");
        this.f14124a = str;
        this.f14125b = str2;
    }

    @JvmStatic
    @NotNull
    public static final h a(@NotNull SupportSQLiteDatabase supportSQLiteDatabase, @NotNull String str) {
        return f14123c.a(supportSQLiteDatabase, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (f0.g(this.f14124a, hVar.f14124a)) {
            String str = this.f14125b;
            String str2 = hVar.f14125b;
            if (str != null ? f0.g(str, str2) : str2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f14124a.hashCode() * 31;
        String str = this.f14125b;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ViewInfo{name='" + this.f14124a + "', sql='" + this.f14125b + "'}";
    }
}
