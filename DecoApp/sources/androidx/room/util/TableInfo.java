package androidx.room.util;

import android.annotation.SuppressLint;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.room.ColumnInfo;
import androidx.room.Index;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0006\t\u000e\u001d\u0013\u0017\u001cBC\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0011¢\u0006\u0004\b\u0019\u0010\u001aB3\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0019\u0010\u001bJ\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00118\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014¨\u0006\u001e"}, d2 = {"Landroidx/room/util/TableInfo;", "", "other", "", "equals", "", "hashCode", "", "toString", "a", "Ljava/lang/String;", "name", "", "Landroidx/room/util/TableInfo$a;", "b", "Ljava/util/Map;", "columns", "", "Landroidx/room/util/TableInfo$c;", "c", "Ljava/util/Set;", "foreignKeys", "Landroidx/room/util/TableInfo$e;", "d", "indices", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;)V", "e", "CreatedFrom", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class TableInfo {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final b f14084e = new b((u) null);

    /* renamed from: f  reason: collision with root package name */
    public static final int f14085f = 0;

    /* renamed from: g  reason: collision with root package name */
    public static final int f14086g = 1;

    /* renamed from: h  reason: collision with root package name */
    public static final int f14087h = 2;
    @NotNull
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public final String f14088a;
    @NotNull
    @JvmField

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, a> f14089b;
    @NotNull
    @JvmField

    /* renamed from: c  reason: collision with root package name */
    public final Set<c> f14090c;
    @Nullable
    @JvmField

    /* renamed from: d  reason: collision with root package name */
    public final Set<e> f14091d;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/room/util/TableInfo$CreatedFrom;", "", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @Retention(AnnotationRetention.SOURCE)
    @java.lang.annotation.Retention(RetentionPolicy.SOURCE)
    public @interface CreatedFrom {
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\u0018\u0000 !2\u00020\u0001:\u0001\u000bB9\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fB)\b\u0017\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010 J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\fR\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u001a\u0010\u001b\u001a\u00020\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u0012\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001c¨\u0006\""}, d2 = {"Landroidx/room/util/TableInfo$a;", "", "", "type", "", "b", "other", "", "equals", "hashCode", "toString", "a", "Ljava/lang/String;", "name", "c", "Z", "notNull", "d", "I", "primaryKeyPosition", "e", "defaultValue", "f", "createdFrom", "g", "getAffinity$annotations", "()V", "affinity", "()Z", "isPrimaryKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V", "(Ljava/lang/String;Ljava/lang/String;ZI)V", "h", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        public static final C0133a f14092h = new C0133a((u) null);
        @NotNull
        @JvmField

        /* renamed from: a  reason: collision with root package name */
        public final String f14093a;
        @NotNull
        @JvmField

        /* renamed from: b  reason: collision with root package name */
        public final String f14094b;
        @JvmField

        /* renamed from: c  reason: collision with root package name */
        public final boolean f14095c;
        @JvmField

        /* renamed from: d  reason: collision with root package name */
        public final int f14096d;
        @Nullable
        @JvmField

        /* renamed from: e  reason: collision with root package name */
        public final String f14097e;
        @JvmField

        /* renamed from: f  reason: collision with root package name */
        public final int f14098f;
        @JvmField

        /* renamed from: g  reason: collision with root package name */
        public final int f14099g;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\n"}, d2 = {"Landroidx/room/util/TableInfo$a$a;", "", "", "current", "", "a", "other", "b", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: androidx.room.util.TableInfo$a$a  reason: collision with other inner class name */
        public static final class C0133a {
            private C0133a() {
            }

            public /* synthetic */ C0133a(u uVar) {
                this();
            }

            private final boolean a(String str) {
                if (str.length() == 0) {
                    return false;
                }
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                while (i10 < str.length()) {
                    char charAt = str.charAt(i10);
                    int i13 = i12 + 1;
                    if (i12 == 0 && charAt != '(') {
                        return false;
                    }
                    if (charAt == '(') {
                        i11++;
                    } else if (charAt == ')' && i11 - 1 == 0 && i12 != str.length() - 1) {
                        return false;
                    }
                    i10++;
                    i12 = i13;
                }
                return i11 == 0;
            }

            @JvmStatic
            @VisibleForTesting
            @SuppressLint({"SyntheticAccessor"})
            public final boolean b(@NotNull String str, @Nullable String str2) {
                f0.p(str, "current");
                if (f0.g(str, str2)) {
                    return true;
                }
                if (!a(str)) {
                    return false;
                }
                String substring = str.substring(1, str.length() - 1);
                f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                return f0.g(StringsKt__StringsKt.E5(substring).toString(), str2);
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        @Deprecated(message = "Use {@link Column#Column(String, String, boolean, int, String, int)} instead.")
        public a(@NotNull String str, @NotNull String str2, boolean z10, int i10) {
            this(str, str2, z10, i10, (String) null, 0);
            f0.p(str, "name");
            f0.p(str2, "type");
        }

        public a(@NotNull String str, @NotNull String str2, boolean z10, int i10, @Nullable String str3, int i11) {
            f0.p(str, "name");
            f0.p(str2, "type");
            this.f14093a = str;
            this.f14094b = str2;
            this.f14095c = z10;
            this.f14096d = i10;
            this.f14097e = str3;
            this.f14098f = i11;
            this.f14099g = b(str2);
        }

        @JvmStatic
        @VisibleForTesting
        @SuppressLint({"SyntheticAccessor"})
        public static final boolean a(@NotNull String str, @Nullable String str2) {
            return f14092h.b(str, str2);
        }

        @ColumnInfo.SQLiteTypeAffinity
        private final int b(String str) {
            if (str == null) {
                return 5;
            }
            Locale locale = Locale.US;
            f0.o(locale, "US");
            String upperCase = str.toUpperCase(locale);
            f0.o(upperCase, "this as java.lang.String).toUpperCase(locale)");
            if (StringsKt__StringsKt.V2(upperCase, "INT", false, 2, (Object) null)) {
                return 3;
            }
            if (StringsKt__StringsKt.V2(upperCase, "CHAR", false, 2, (Object) null) || StringsKt__StringsKt.V2(upperCase, "CLOB", false, 2, (Object) null) || StringsKt__StringsKt.V2(upperCase, "TEXT", false, 2, (Object) null)) {
                return 2;
            }
            if (StringsKt__StringsKt.V2(upperCase, "BLOB", false, 2, (Object) null)) {
                return 5;
            }
            return (StringsKt__StringsKt.V2(upperCase, "REAL", false, 2, (Object) null) || StringsKt__StringsKt.V2(upperCase, "FLOA", false, 2, (Object) null) || StringsKt__StringsKt.V2(upperCase, "DOUB", false, 2, (Object) null)) ? 4 : 1;
        }

        @ColumnInfo.SQLiteTypeAffinity
        public static /* synthetic */ void c() {
        }

        public final boolean d() {
            return this.f14096d > 0;
        }

        public boolean equals(@Nullable Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a) || this.f14096d != ((a) obj).f14096d) {
                return false;
            }
            a aVar = (a) obj;
            if (!f0.g(this.f14093a, aVar.f14093a) || this.f14095c != aVar.f14095c) {
                return false;
            }
            if (this.f14098f == 1 && aVar.f14098f == 2 && (str3 = this.f14097e) != null && !f14092h.b(str3, aVar.f14097e)) {
                return false;
            }
            if (this.f14098f == 2 && aVar.f14098f == 1 && (str2 = aVar.f14097e) != null && !f14092h.b(str2, this.f14097e)) {
                return false;
            }
            int i10 = this.f14098f;
            if (i10 != 0 && i10 == aVar.f14098f) {
                if ((str = this.f14097e) == null ? aVar.f14097e != null : !f14092h.b(str, aVar.f14097e)) {
                    return false;
                }
            }
            return this.f14099g == aVar.f14099g;
        }

        public int hashCode() {
            return (((((this.f14093a.hashCode() * 31) + this.f14099g) * 31) + (this.f14095c ? 1231 : 1237)) * 31) + this.f14096d;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Column{name='");
            sb2.append(this.f14093a);
            sb2.append("', type='");
            sb2.append(this.f14094b);
            sb2.append("', affinity='");
            sb2.append(this.f14099g);
            sb2.append("', notNull=");
            sb2.append(this.f14095c);
            sb2.append(", primaryKeyPosition=");
            sb2.append(this.f14096d);
            sb2.append(", defaultValue='");
            String str = this.f14097e;
            if (str == null) {
                str = "undefined";
            }
            sb2.append(str);
            sb2.append("'}");
            return sb2.toString();
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u000f"}, d2 = {"Landroidx/room/util/TableInfo$b;", "", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "database", "", "tableName", "Landroidx/room/util/TableInfo;", "a", "", "CREATED_FROM_DATABASE", "I", "CREATED_FROM_ENTITY", "CREATED_FROM_UNKNOWN", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TableInfo a(@NotNull SupportSQLiteDatabase supportSQLiteDatabase, @NotNull String str) {
            f0.p(supportSQLiteDatabase, "database");
            f0.p(str, "tableName");
            return f.f(supportSQLiteDatabase, str);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0018"}, d2 = {"Landroidx/room/util/TableInfo$c;", "", "other", "", "equals", "", "hashCode", "", "toString", "a", "Ljava/lang/String;", "referenceTable", "b", "onDelete", "c", "onUpdate", "", "d", "Ljava/util/List;", "columnNames", "e", "referenceColumnNames", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class c {
        @NotNull
        @JvmField

        /* renamed from: a  reason: collision with root package name */
        public final String f14100a;
        @NotNull
        @JvmField

        /* renamed from: b  reason: collision with root package name */
        public final String f14101b;
        @NotNull
        @JvmField

        /* renamed from: c  reason: collision with root package name */
        public final String f14102c;
        @NotNull
        @JvmField

        /* renamed from: d  reason: collision with root package name */
        public final List<String> f14103d;
        @NotNull
        @JvmField

        /* renamed from: e  reason: collision with root package name */
        public final List<String> f14104e;

        public c(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<String> list, @NotNull List<String> list2) {
            f0.p(str, "referenceTable");
            f0.p(str2, "onDelete");
            f0.p(str3, "onUpdate");
            f0.p(list, "columnNames");
            f0.p(list2, "referenceColumnNames");
            this.f14100a = str;
            this.f14101b = str2;
            this.f14102c = str3;
            this.f14103d = list;
            this.f14104e = list2;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (f0.g(this.f14100a, cVar.f14100a) && f0.g(this.f14101b, cVar.f14101b) && f0.g(this.f14102c, cVar.f14102c) && f0.g(this.f14103d, cVar.f14103d)) {
                return f0.g(this.f14104e, cVar.f14104e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f14100a.hashCode() * 31) + this.f14101b.hashCode()) * 31) + this.f14102c.hashCode()) * 31) + this.f14103d.hashCode()) * 31) + this.f14104e.hashCode();
        }

        @NotNull
        public String toString() {
            return "ForeignKey{referenceTable='" + this.f14100a + "', onDelete='" + this.f14101b + " +', onUpdate='" + this.f14102c + "', columnNames=" + this.f14103d + ", referenceColumnNames=" + this.f14104e + '}';
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H\u0002R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\n\u0010\u0007R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0016"}, d2 = {"Landroidx/room/util/TableInfo$d;", "", "other", "", "a", "I", "e", "()I", "id", "b", "g", "sequence", "", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "from", "d", "h", "to", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements Comparable<d> {

        /* renamed from: a  reason: collision with root package name */
        private final int f14105a;

        /* renamed from: b  reason: collision with root package name */
        private final int f14106b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String f14107c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final String f14108d;

        public d(int i10, int i11, @NotNull String str, @NotNull String str2) {
            f0.p(str, "from");
            f0.p(str2, v.h.f6268d);
            this.f14105a = i10;
            this.f14106b = i11;
            this.f14107c = str;
            this.f14108d = str2;
        }

        /* renamed from: a */
        public int compareTo(@NotNull d dVar) {
            f0.p(dVar, "other");
            int i10 = this.f14105a - dVar.f14105a;
            return i10 == 0 ? this.f14106b - dVar.f14106b : i10;
        }

        @NotNull
        public final String c() {
            return this.f14107c;
        }

        public final int e() {
            return this.f14105a;
        }

        public final int g() {
            return this.f14106b;
        }

        @NotNull
        public final String h() {
            return this.f14108d;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\n\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\tB3\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f¢\u0006\u0004\b\u0015\u0010\u0016B'\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f¢\u0006\u0004\b\u0015\u0010\u0017J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0019"}, d2 = {"Landroidx/room/util/TableInfo$e;", "", "other", "", "equals", "", "hashCode", "", "toString", "a", "Ljava/lang/String;", "name", "b", "Z", "unique", "", "c", "Ljava/util/List;", "columns", "d", "orders", "<init>", "(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V", "(Ljava/lang/String;ZLjava/util/List;)V", "e", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class e {
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final a f14109e = new a((u) null);
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public static final String f14110f = "index_";
        @NotNull
        @JvmField

        /* renamed from: a  reason: collision with root package name */
        public final String f14111a;
        @JvmField

        /* renamed from: b  reason: collision with root package name */
        public final boolean f14112b;
        @NotNull
        @JvmField

        /* renamed from: c  reason: collision with root package name */
        public final List<String> f14113c;
        @NotNull
        @JvmField

        /* renamed from: d  reason: collision with root package name */
        public List<String> f14114d;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/room/util/TableInfo$e$a;", "", "", "DEFAULT_PREFIX", "Ljava/lang/String;", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(u uVar) {
                this();
            }
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        @kotlin.Deprecated(message = "Use {@link #Index(String, boolean, List, List)}")
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public e(@org.jetbrains.annotations.NotNull java.lang.String r5, boolean r6, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r7) {
            /*
                r4 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.f0.p(r5, r0)
                java.lang.String r0 = "columns"
                kotlin.jvm.internal.f0.p(r7, r0)
                int r0 = r7.size()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r0)
                r2 = 0
            L_0x0014:
                if (r2 >= r0) goto L_0x0022
                androidx.room.Index$Order r3 = androidx.room.Index.Order.ASC
                java.lang.String r3 = r3.name()
                r1.add(r3)
                int r2 = r2 + 1
                goto L_0x0014
            L_0x0022:
                r4.<init>(r5, r6, r7, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.TableInfo.e.<init>(java.lang.String, boolean, java.util.List):void");
        }

        public e(@NotNull String str, boolean z10, @NotNull List<String> list, @NotNull List<String> list2) {
            f0.p(str, "name");
            f0.p(list, "columns");
            f0.p(list2, "orders");
            this.f14111a = str;
            this.f14112b = z10;
            this.f14113c = list;
            this.f14114d = list2;
            Collection collection = list2;
            boolean isEmpty = collection.isEmpty();
            ArrayList arrayList = collection;
            if (isEmpty) {
                int size = list.size();
                ArrayList arrayList2 = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList2.add(Index.Order.ASC.name());
                }
                arrayList = arrayList2;
            }
            this.f14114d = (List) arrayList;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (this.f14112b == eVar.f14112b && f0.g(this.f14113c, eVar.f14113c) && f0.g(this.f14114d, eVar.f14114d)) {
                return u.u2(this.f14111a, f14110f, false, 2, (Object) null) ? u.u2(eVar.f14111a, f14110f, false, 2, (Object) null) : f0.g(this.f14111a, eVar.f14111a);
            }
            return false;
        }

        public int hashCode() {
            return ((((((u.u2(this.f14111a, f14110f, false, 2, (Object) null) ? -1184239155 : this.f14111a.hashCode()) * 31) + (this.f14112b ? 1 : 0)) * 31) + this.f14113c.hashCode()) * 31) + this.f14114d.hashCode();
        }

        @NotNull
        public String toString() {
            return "Index{name='" + this.f14111a + "', unique=" + this.f14112b + ", columns=" + this.f14113c + ", orders=" + this.f14114d + "'}";
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TableInfo(@NotNull String str, @NotNull Map<String, a> map, @NotNull Set<c> set) {
        this(str, map, set, f1.k());
        f0.p(str, "name");
        f0.p(map, "columns");
        f0.p(set, "foreignKeys");
    }

    public TableInfo(@NotNull String str, @NotNull Map<String, a> map, @NotNull Set<c> set, @Nullable Set<e> set2) {
        f0.p(str, "name");
        f0.p(map, "columns");
        f0.p(set, "foreignKeys");
        this.f14088a = str;
        this.f14089b = map;
        this.f14090c = set;
        this.f14091d = set2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TableInfo(String str, Map map, Set set, Set set2, int i10, u uVar) {
        this(str, map, set, (i10 & 8) != 0 ? null : set2);
    }

    @JvmStatic
    @NotNull
    public static final TableInfo a(@NotNull SupportSQLiteDatabase supportSQLiteDatabase, @NotNull String str) {
        return f14084e.a(supportSQLiteDatabase, str);
    }

    public boolean equals(@Nullable Object obj) {
        Set<e> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo)) {
            return false;
        }
        TableInfo tableInfo = (TableInfo) obj;
        if (!f0.g(this.f14088a, tableInfo.f14088a) || !f0.g(this.f14089b, tableInfo.f14089b) || !f0.g(this.f14090c, tableInfo.f14090c)) {
            return false;
        }
        Set<e> set2 = this.f14091d;
        if (set2 == null || (set = tableInfo.f14091d) == null) {
            return true;
        }
        return f0.g(set2, set);
    }

    public int hashCode() {
        return (((this.f14088a.hashCode() * 31) + this.f14089b.hashCode()) * 31) + this.f14090c.hashCode();
    }

    @NotNull
    public String toString() {
        return "TableInfo{name='" + this.f14088a + "', columns=" + this.f14089b + ", foreignKeys=" + this.f14090c + ", indices=" + this.f14091d + '}';
    }
}
