package s5;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0015\b\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b%\u0010&J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\b\u0010\tJL\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0011\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0012HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Ls5/c;", "", "", "a", "b", "c", "d", "", "e", "()Ljava/lang/Boolean;", "ip", "mac", "key", "name", "enable", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Ls5/c;", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "n", "(Ljava/lang/String;)V", "k", "p", "j", "o", "l", "q", "Ljava/lang/Boolean;", "h", "m", "(Ljava/lang/Boolean;)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f34787a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f34788b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f34789c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f34790d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Boolean f34791e;

    public c() {
        this((String) null, (String) null, (String) null, (String) null, (Boolean) null, 31, (u) null);
    }

    public c(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool) {
        this.f34787a = str;
        this.f34788b = str2;
        this.f34789c = str3;
        this.f34790d = str4;
        this.f34791e = bool;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ c(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.Boolean r9, int r10, kotlin.jvm.internal.u r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s5.c.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ c g(c cVar, String str, String str2, String str3, String str4, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cVar.f34787a;
        }
        if ((i10 & 2) != 0) {
            str2 = cVar.f34788b;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = cVar.f34789c;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = cVar.f34790d;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            bool = cVar.f34791e;
        }
        return cVar.f(str, str5, str6, str7, bool);
    }

    @Nullable
    public final String a() {
        return this.f34787a;
    }

    @Nullable
    public final String b() {
        return this.f34788b;
    }

    @Nullable
    public final String c() {
        return this.f34789c;
    }

    @Nullable
    public final String d() {
        return this.f34790d;
    }

    @Nullable
    public final Boolean e() {
        return this.f34791e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return f0.g(this.f34787a, cVar.f34787a) && f0.g(this.f34788b, cVar.f34788b) && f0.g(this.f34789c, cVar.f34789c) && f0.g(this.f34790d, cVar.f34790d) && f0.g(this.f34791e, cVar.f34791e);
    }

    @NotNull
    public final c f(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool) {
        return new c(str, str2, str3, str4, bool);
    }

    @Nullable
    public final Boolean h() {
        return this.f34791e;
    }

    public int hashCode() {
        String str = this.f34787a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f34788b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f34789c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f34790d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.f34791e;
        if (bool != null) {
            i10 = bool.hashCode();
        }
        return hashCode4 + i10;
    }

    @Nullable
    public final String i() {
        return this.f34787a;
    }

    @Nullable
    public final String j() {
        return this.f34789c;
    }

    @Nullable
    public final String k() {
        return this.f34788b;
    }

    @Nullable
    public final String l() {
        return this.f34790d;
    }

    public final void m(@Nullable Boolean bool) {
        this.f34791e = bool;
    }

    public final void n(@Nullable String str) {
        this.f34787a = str;
    }

    public final void o(@Nullable String str) {
        this.f34789c = str;
    }

    public final void p(@Nullable String str) {
        this.f34788b = str;
    }

    public final void q(@Nullable String str) {
        this.f34790d = str;
    }

    @NotNull
    public String toString() {
        return "ReservationItem(ip=" + this.f34787a + ", mac=" + this.f34788b + ", key=" + this.f34789c + ", name=" + this.f34790d + ", enable=" + this.f34791e + ')';
    }
}
