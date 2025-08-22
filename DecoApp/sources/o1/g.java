package o1;

import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'J\"\u0010\b\u001a\u00020\u0007*\u00060\u0002j\u0002`\u00032\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002J'\u0010\u000b\u001a\u00020\u0007*\u00060\u0002j\u0002`\u00032\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\r\u001a\u00020\u0000J\u001f\u0010\u000e\u001a\u00020\u00002\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0012\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0011\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0004J\u0006\u0010\u001d\u001a\u00020\u001cR\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010!R \u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\"\u0010\u0011\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010%R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001e¨\u0006("}, d2 = {"Lo1/g;", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "", "name", "clause", "Lkotlin/d1;", "a", "", "columns", "b", "(Ljava/lang/StringBuilder;[Ljava/lang/String;)V", "f", "d", "([Ljava/lang/String;)Lo1/g;", "selection", "bindArgs", "k", "(Ljava/lang/String;[Ljava/lang/Object;)Lo1/g;", "groupBy", "g", "having", "h", "orderBy", "j", "limit", "i", "Landroidx/sqlite/db/SupportSQLiteQuery;", "e", "Ljava/lang/String;", "table", "", "Z", "distinct", "c", "[Ljava/lang/String;", "[Ljava/lang/Object;", "<init>", "(Ljava/lang/String;)V", "sqlite_release"}, k = 1, mv = {1, 7, 1})
public final class g {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final a f16319j = new a((u) null);

    /* renamed from: k  reason: collision with root package name */
    private static final Pattern f16320k = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f16321a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f16322b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String[] f16323c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f16324d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Object[] f16325e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f16326f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f16327g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private String f16328h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private String f16329i;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u001c\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lo1/g$a;", "", "", "tableName", "Lo1/g;", "a", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "limitPattern", "Ljava/util/regex/Pattern;", "<init>", "()V", "sqlite_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final g a(@NotNull String str) {
            f0.p(str, "tableName");
            return new g(str, (u) null);
        }
    }

    private g(String str) {
        this.f16321a = str;
    }

    public /* synthetic */ g(String str, u uVar) {
        this(str);
    }

    private final void a(StringBuilder sb2, String str, String str2) {
        if (!(str2 == null || str2.length() == 0)) {
            sb2.append(str);
            sb2.append(str2);
        }
    }

    private final void b(StringBuilder sb2, String[] strArr) {
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        sb2.append(' ');
    }

    @JvmStatic
    @NotNull
    public static final g c(@NotNull String str) {
        return f16319j.a(str);
    }

    @NotNull
    public final g d(@Nullable String[] strArr) {
        this.f16323c = strArr;
        return this;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0047, code lost:
        if ((r3.length == 0) != false) goto L_0x0049;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0096  */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.sqlite.db.SupportSQLiteQuery e() {
        /*
            r5 = this;
            java.lang.String r0 = r5.f16326f
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x000f
            int r0 = r0.length()
            if (r0 != 0) goto L_0x000d
            goto L_0x000f
        L_0x000d:
            r0 = r1
            goto L_0x0010
        L_0x000f:
            r0 = r2
        L_0x0010:
            if (r0 == 0) goto L_0x0025
            java.lang.String r0 = r5.f16327g
            if (r0 == 0) goto L_0x001f
            int r0 = r0.length()
            if (r0 != 0) goto L_0x001d
            goto L_0x001f
        L_0x001d:
            r0 = r1
            goto L_0x0020
        L_0x001f:
            r0 = r2
        L_0x0020:
            if (r0 == 0) goto L_0x0023
            goto L_0x0025
        L_0x0023:
            r0 = r1
            goto L_0x0026
        L_0x0025:
            r0 = r2
        L_0x0026:
            if (r0 == 0) goto L_0x0096
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 120(0x78, float:1.68E-43)
            r0.<init>(r3)
            java.lang.String r3 = "SELECT "
            r0.append(r3)
            boolean r3 = r5.f16322b
            if (r3 == 0) goto L_0x003d
            java.lang.String r3 = "DISTINCT "
            r0.append(r3)
        L_0x003d:
            java.lang.String[] r3 = r5.f16323c
            if (r3 == 0) goto L_0x0049
            int r4 = r3.length
            if (r4 != 0) goto L_0x0046
            r4 = r2
            goto L_0x0047
        L_0x0046:
            r4 = r1
        L_0x0047:
            if (r4 == 0) goto L_0x004a
        L_0x0049:
            r1 = r2
        L_0x004a:
            if (r1 != 0) goto L_0x0053
            kotlin.jvm.internal.f0.m(r3)
            r5.b(r0, r3)
            goto L_0x0058
        L_0x0053:
            java.lang.String r1 = "* "
            r0.append(r1)
        L_0x0058:
            java.lang.String r1 = "FROM "
            r0.append(r1)
            java.lang.String r1 = r5.f16321a
            r0.append(r1)
            java.lang.String r1 = " WHERE "
            java.lang.String r2 = r5.f16324d
            r5.a(r0, r1, r2)
            java.lang.String r1 = " GROUP BY "
            java.lang.String r2 = r5.f16326f
            r5.a(r0, r1, r2)
            java.lang.String r1 = " HAVING "
            java.lang.String r2 = r5.f16327g
            r5.a(r0, r1, r2)
            java.lang.String r1 = " ORDER BY "
            java.lang.String r2 = r5.f16328h
            r5.a(r0, r1, r2)
            java.lang.String r1 = " LIMIT "
            java.lang.String r2 = r5.f16329i
            r5.a(r0, r1, r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StringBuilder(capacity).…builderAction).toString()"
            kotlin.jvm.internal.f0.o(r0, r1)
            o1.b r1 = new o1.b
            java.lang.Object[] r2 = r5.f16325e
            r1.<init>(r0, r2)
            return r1
        L_0x0096:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "HAVING clauses are only permitted when using a groupBy clause"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.g.e():androidx.sqlite.db.SupportSQLiteQuery");
    }

    @NotNull
    public final g f() {
        this.f16322b = true;
        return this;
    }

    @NotNull
    public final g g(@Nullable String str) {
        this.f16326f = str;
        return this;
    }

    @NotNull
    public final g h(@Nullable String str) {
        this.f16327g = str;
        return this;
    }

    @NotNull
    public final g i(@NotNull String str) {
        f0.p(str, "limit");
        boolean matches = f16320k.matcher(str).matches();
        boolean z10 = true;
        if (!(str.length() == 0) && !matches) {
            z10 = false;
        }
        if (z10) {
            this.f16329i = str;
            return this;
        }
        throw new IllegalArgumentException(("invalid LIMIT clauses:" + str).toString());
    }

    @NotNull
    public final g j(@Nullable String str) {
        this.f16328h = str;
        return this;
    }

    @NotNull
    public final g k(@Nullable String str, @Nullable Object[] objArr) {
        this.f16324d = str;
        this.f16325e = objArr;
        return this;
    }
}
