package ga;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\b\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J7\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\"\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lga/a;", "", "", "a", "b", "c", "", "d", "ispLogoUrl", "etag", "lastModified", "updateTimestamp", "e", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "l", "(Ljava/lang/String;)V", "g", "k", "i", "m", "J", "j", "()J", "n", "(J)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f47775a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f47776b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f47777c;

    /* renamed from: d  reason: collision with root package name */
    private long f47778d;

    public a() {
        this((String) null, (String) null, (String) null, 0, 15, (u) null);
    }

    public a(@Nullable String str, @Nullable String str2, @Nullable String str3, long j10) {
        this.f47775a = str;
        this.f47776b = str2;
        this.f47777c = str3;
        this.f47778d = j10;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(java.lang.String r3, java.lang.String r4, java.lang.String r5, long r6, int r8, kotlin.jvm.internal.u r9) {
        /*
            r2 = this;
            r9 = r8 & 1
            r0 = 0
            if (r9 == 0) goto L_0x0007
            r9 = r0
            goto L_0x0008
        L_0x0007:
            r9 = r3
        L_0x0008:
            r3 = r8 & 2
            if (r3 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r4
        L_0x000f:
            r3 = r8 & 4
            if (r3 == 0) goto L_0x0014
            goto L_0x0015
        L_0x0014:
            r0 = r5
        L_0x0015:
            r3 = r8 & 8
            if (r3 == 0) goto L_0x001b
            r6 = 0
        L_0x001b:
            r7 = r6
            r3 = r2
            r4 = r9
            r5 = r1
            r6 = r0
            r3.<init>(r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ga.a.<init>(java.lang.String, java.lang.String, java.lang.String, long, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ a f(a aVar, String str, String str2, String str3, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f47775a;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.f47776b;
        }
        String str4 = str2;
        if ((i10 & 4) != 0) {
            str3 = aVar.f47777c;
        }
        String str5 = str3;
        if ((i10 & 8) != 0) {
            j10 = aVar.f47778d;
        }
        return aVar.e(str, str4, str5, j10);
    }

    @Nullable
    public final String a() {
        return this.f47775a;
    }

    @Nullable
    public final String b() {
        return this.f47776b;
    }

    @Nullable
    public final String c() {
        return this.f47777c;
    }

    public final long d() {
        return this.f47778d;
    }

    @NotNull
    public final a e(@Nullable String str, @Nullable String str2, @Nullable String str3, long j10) {
        return new a(str, str2, str3, j10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f47775a, aVar.f47775a) && f0.g(this.f47776b, aVar.f47776b) && f0.g(this.f47777c, aVar.f47777c) && this.f47778d == aVar.f47778d;
    }

    @Nullable
    public final String g() {
        return this.f47776b;
    }

    @Nullable
    public final String h() {
        return this.f47775a;
    }

    public int hashCode() {
        String str = this.f47775a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f47776b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f47777c;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return ((hashCode2 + i10) * 31) + Long.hashCode(this.f47778d);
    }

    @Nullable
    public final String i() {
        return this.f47777c;
    }

    public final long j() {
        return this.f47778d;
    }

    public final void k(@Nullable String str) {
        this.f47776b = str;
    }

    public final void l(@Nullable String str) {
        this.f47775a = str;
    }

    public final void m(@Nullable String str) {
        this.f47777c = str;
    }

    public final void n(long j10) {
        this.f47778d = j10;
    }

    @NotNull
    public String toString() {
        return "IspLogoBean(ispLogoUrl=" + this.f47775a + ", etag=" + this.f47776b + ", lastModified=" + this.f47777c + ", updateTimestamp=" + this.f47778d + ')';
    }
}
