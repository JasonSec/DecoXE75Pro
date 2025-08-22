package androidx.room.util;

import android.annotation.SuppressLint;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\tB+\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\u0004\b\u0012\u0010\u0013B'\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0015J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\f8\u0006X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\f8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0017"}, d2 = {"Landroidx/room/util/d;", "", "other", "", "equals", "", "hashCode", "", "toString", "a", "Ljava/lang/String;", "name", "", "b", "Ljava/util/Set;", "columns", "c", "options", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;)V", "createSql", "(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;)V", "d", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class d {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f14117d = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final String[] f14118e = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};
    @NotNull
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public final String f14119a;
    @NotNull
    @JvmField

    /* renamed from: b  reason: collision with root package name */
    public final Set<String> f14120b;
    @NotNull
    @JvmField

    /* renamed from: c  reason: collision with root package name */
    public final Set<String> f14121c;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Landroidx/room/util/d$a;", "", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "database", "", "tableName", "", "c", "d", "Landroidx/room/util/d;", "b", "createStatement", "a", "", "FTS_OPTIONS", "[Ljava/lang/String;", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:14:0x004a, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x004b, code lost:
            kotlin.io.b.a(r4, r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x004e, code lost:
            throw r0;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final java.util.Set<java.lang.String> c(androidx.sqlite.db.SupportSQLiteDatabase r4, java.lang.String r5) {
            /*
                r3 = this;
                java.util.Set r0 = kotlin.collections.e1.d()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "PRAGMA table_info(`"
                r1.append(r2)
                r1.append(r5)
                java.lang.String r5 = "`)"
                r1.append(r5)
                java.lang.String r5 = r1.toString()
                android.database.Cursor r4 = r4.query((java.lang.String) r5)
                int r5 = r4.getColumnCount()     // Catch:{ all -> 0x0048 }
                if (r5 <= 0) goto L_0x003d
                java.lang.String r5 = "name"
                int r5 = r4.getColumnIndex(r5)     // Catch:{ all -> 0x0048 }
            L_0x002a:
                boolean r1 = r4.moveToNext()     // Catch:{ all -> 0x0048 }
                if (r1 == 0) goto L_0x003d
                java.lang.String r1 = r4.getString(r5)     // Catch:{ all -> 0x0048 }
                java.lang.String r2 = "cursor.getString(nameIndex)"
                kotlin.jvm.internal.f0.o(r1, r2)     // Catch:{ all -> 0x0048 }
                r0.add(r1)     // Catch:{ all -> 0x0048 }
                goto L_0x002a
            L_0x003d:
                kotlin.d1 r5 = kotlin.d1.f92397a     // Catch:{ all -> 0x0048 }
                r5 = 0
                kotlin.io.b.a(r4, r5)
                java.util.Set r4 = kotlin.collections.e1.a(r0)
                return r4
            L_0x0048:
                r5 = move-exception
                throw r5     // Catch:{ all -> 0x004a }
            L_0x004a:
                r0 = move-exception
                kotlin.io.b.a(r4, r5)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.d.a.c(androidx.sqlite.db.SupportSQLiteDatabase, java.lang.String):java.util.Set");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x003b, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x003c, code lost:
            kotlin.io.b.a(r3, r4);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x003f, code lost:
            throw r0;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final java.util.Set<java.lang.String> d(androidx.sqlite.db.SupportSQLiteDatabase r3, java.lang.String r4) {
            /*
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "SELECT * FROM sqlite_master WHERE `name` = '"
                r0.append(r1)
                r0.append(r4)
                r4 = 39
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                android.database.Cursor r3 = r3.query((java.lang.String) r4)
                boolean r4 = r3.moveToFirst()     // Catch:{ all -> 0x0039 }
                java.lang.String r0 = "sql"
                if (r4 == 0) goto L_0x002b
                int r4 = r3.getColumnIndexOrThrow(r0)     // Catch:{ all -> 0x0039 }
                java.lang.String r4 = r3.getString(r4)     // Catch:{ all -> 0x0039 }
                goto L_0x002d
            L_0x002b:
                java.lang.String r4 = ""
            L_0x002d:
                r1 = 0
                kotlin.io.b.a(r3, r1)
                kotlin.jvm.internal.f0.o(r4, r0)
                java.util.Set r3 = r2.a(r4)
                return r3
            L_0x0039:
                r4 = move-exception
                throw r4     // Catch:{ all -> 0x003b }
            L_0x003b:
                r0 = move-exception
                kotlin.io.b.a(r3, r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.d.a.d(androidx.sqlite.db.SupportSQLiteDatabase, java.lang.String):java.util.Set");
        }

        @JvmStatic
        @NotNull
        @VisibleForTesting
        public final Set<String> a(@NotNull String str) {
            boolean z10;
            f0.p(str, "createStatement");
            if (str.length() == 0) {
                return f1.k();
            }
            String str2 = str;
            String substring = str.substring(StringsKt__StringsKt.q3(str2, '(', 0, false, 6, (Object) null) + 1, StringsKt__StringsKt.E3(str2, ')', 0, false, 6, (Object) null));
            f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            ArrayList arrayList = new ArrayList();
            ArrayDeque arrayDeque = new ArrayDeque();
            int i10 = -1;
            int i11 = 0;
            int i12 = 0;
            while (i11 < substring.length()) {
                char charAt = substring.charAt(i11);
                int i13 = i12 + 1;
                if (!((charAt == '\'' || charAt == '\"') || charAt == '`')) {
                    if (charAt == '[') {
                        if (!arrayDeque.isEmpty()) {
                        }
                    } else if (charAt == ']') {
                        if (!arrayDeque.isEmpty()) {
                            Character ch2 = (Character) arrayDeque.peek();
                            if (ch2 != null) {
                                if (ch2.charValue() != '[') {
                                }
                                arrayDeque.pop();
                            }
                        }
                    } else if (charAt == ',' && arrayDeque.isEmpty()) {
                        String substring2 = substring.substring(i10 + 1, i12);
                        f0.o(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        int length = substring2.length() - 1;
                        int i14 = 0;
                        boolean z11 = false;
                        while (i14 <= length) {
                            boolean z12 = f0.t(substring2.charAt(!z11 ? i14 : length), 32) <= 0;
                            if (!z11) {
                                if (!z12) {
                                    z11 = true;
                                } else {
                                    i14++;
                                }
                            } else if (!z12) {
                                break;
                            } else {
                                length--;
                            }
                        }
                        arrayList.add(substring2.subSequence(i14, length + 1).toString());
                        i10 = i12;
                    }
                    i11++;
                    i12 = i13;
                } else if (!arrayDeque.isEmpty()) {
                    Character ch3 = (Character) arrayDeque.peek();
                    if (ch3 != null) {
                        if (ch3.charValue() != charAt) {
                        }
                        arrayDeque.pop();
                    }
                    i11++;
                    i12 = i13;
                }
                arrayDeque.push(Character.valueOf(charAt));
                i11++;
                i12 = i13;
            }
            String substring3 = substring.substring(i10 + 1);
            f0.o(substring3, "this as java.lang.String).substring(startIndex)");
            arrayList.add(StringsKt__StringsKt.E5(substring3).toString());
            ArrayList arrayList2 = new ArrayList();
            for (Object next : arrayList) {
                String str3 = (String) next;
                String[] a10 = d.f14118e;
                int length2 = a10.length;
                int i15 = 0;
                while (true) {
                    if (i15 >= length2) {
                        z10 = false;
                        break;
                    } else if (u.u2(str3, a10[i15], false, 2, (Object) null)) {
                        z10 = true;
                        break;
                    } else {
                        i15++;
                    }
                }
                if (z10) {
                    arrayList2.add(next);
                }
            }
            return CollectionsKt___CollectionsKt.V5(arrayList2);
        }

        @JvmStatic
        @NotNull
        @SuppressLint({"SyntheticAccessor"})
        public final d b(@NotNull SupportSQLiteDatabase supportSQLiteDatabase, @NotNull String str) {
            f0.p(supportSQLiteDatabase, "database");
            f0.p(str, "tableName");
            return new d(str, c(supportSQLiteDatabase, str), d(supportSQLiteDatabase, str));
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public d(@NotNull String str, @NotNull Set<String> set, @NotNull String str2) {
        this(str, set, f14117d.a(str2));
        f0.p(str, "name");
        f0.p(set, "columns");
        f0.p(str2, "createSql");
    }

    public d(@NotNull String str, @NotNull Set<String> set, @NotNull Set<String> set2) {
        f0.p(str, "name");
        f0.p(set, "columns");
        f0.p(set2, "options");
        this.f14119a = str;
        this.f14120b = set;
        this.f14121c = set2;
    }

    @JvmStatic
    @NotNull
    @VisibleForTesting
    public static final Set<String> b(@NotNull String str) {
        return f14117d.a(str);
    }

    @JvmStatic
    @NotNull
    @SuppressLint({"SyntheticAccessor"})
    public static final d c(@NotNull SupportSQLiteDatabase supportSQLiteDatabase, @NotNull String str) {
        return f14117d.b(supportSQLiteDatabase, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (f0.g(this.f14119a, dVar.f14119a) && f0.g(this.f14120b, dVar.f14120b)) {
            return f0.g(this.f14121c, dVar.f14121c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f14119a.hashCode() * 31) + this.f14120b.hashCode()) * 31) + this.f14121c.hashCode();
    }

    @NotNull
    public String toString() {
        return "FtsTableInfo{name='" + this.f14119a + "', columns=" + this.f14120b + ", options=" + this.f14121c + "'}";
    }
}
