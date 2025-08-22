package ha;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0014\b\b\u0018\u00002\u00020\u0001BC\b\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b$\u0010%J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003JC\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\u000f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0014\u001a\u0004\b\"\u0010\u0016\"\u0004\b#\u0010\u0018¨\u0006&"}, d2 = {"Lha/b;", "", "", "a", "b", "c", "", "d", "e", "productID", "deviceId", "purchasedProductId", "productType", "productGroup", "f", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "o", "(Ljava/lang/String;)V", "h", "m", "l", "q", "I", "k", "()I", "p", "(I)V", "i", "n", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f47949a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f47950b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f47951c;

    /* renamed from: d  reason: collision with root package name */
    private int f47952d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f47953e;

    @JvmOverloads
    public b() {
        this((String) null, (String) null, (String) null, 0, (String) null, 31, (u) null);
    }

    @JvmOverloads
    public b(@Nullable String str) {
        this(str, (String) null, (String) null, 0, (String) null, 30, (u) null);
    }

    @JvmOverloads
    public b(@Nullable String str, @Nullable String str2) {
        this(str, str2, (String) null, 0, (String) null, 28, (u) null);
    }

    @JvmOverloads
    public b(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, str3, 0, (String) null, 24, (u) null);
    }

    @JvmOverloads
    public b(@Nullable String str, @Nullable String str2, @Nullable String str3, int i10) {
        this(str, str2, str3, i10, (String) null, 16, (u) null);
    }

    @JvmOverloads
    public b(@Nullable String str, @Nullable String str2, @Nullable String str3, int i10, @Nullable String str4) {
        this.f47949a = str;
        this.f47950b = str2;
        this.f47951c = str3;
        this.f47952d = i10;
        this.f47953e = str4;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ b(java.lang.String r5, java.lang.String r6, java.lang.String r7, int r8, java.lang.String r9, int r10, kotlin.jvm.internal.u r11) {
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
            if (r5 == 0) goto L_0x001b
            r8 = 0
        L_0x001b:
            r3 = r8
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0022
            r10 = r0
            goto L_0x0023
        L_0x0022:
            r10 = r9
        L_0x0023:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.b.<init>(java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ b g(b bVar, String str, String str2, String str3, int i10, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = bVar.f47949a;
        }
        if ((i11 & 2) != 0) {
            str2 = bVar.f47950b;
        }
        String str5 = str2;
        if ((i11 & 4) != 0) {
            str3 = bVar.f47951c;
        }
        String str6 = str3;
        if ((i11 & 8) != 0) {
            i10 = bVar.f47952d;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            str4 = bVar.f47953e;
        }
        return bVar.f(str, str5, str6, i12, str4);
    }

    @Nullable
    public final String a() {
        return this.f47949a;
    }

    @Nullable
    public final String b() {
        return this.f47950b;
    }

    @Nullable
    public final String c() {
        return this.f47951c;
    }

    public final int d() {
        return this.f47952d;
    }

    @Nullable
    public final String e() {
        return this.f47953e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f47949a, bVar.f47949a) && f0.g(this.f47950b, bVar.f47950b) && f0.g(this.f47951c, bVar.f47951c) && this.f47952d == bVar.f47952d && f0.g(this.f47953e, bVar.f47953e);
    }

    @NotNull
    public final b f(@Nullable String str, @Nullable String str2, @Nullable String str3, int i10, @Nullable String str4) {
        return new b(str, str2, str3, i10, str4);
    }

    @Nullable
    public final String h() {
        return this.f47950b;
    }

    public int hashCode() {
        String str = this.f47949a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f47950b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f47951c;
        int hashCode3 = (((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.f47952d)) * 31;
        String str4 = this.f47953e;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return hashCode3 + i10;
    }

    @Nullable
    public final String i() {
        return this.f47953e;
    }

    @Nullable
    public final String j() {
        return this.f47949a;
    }

    public final int k() {
        return this.f47952d;
    }

    @Nullable
    public final String l() {
        return this.f47951c;
    }

    public final void m(@Nullable String str) {
        this.f47950b = str;
    }

    public final void n(@Nullable String str) {
        this.f47953e = str;
    }

    public final void o(@Nullable String str) {
        this.f47949a = str;
    }

    public final void p(int i10) {
        this.f47952d = i10;
    }

    public final void q(@Nullable String str) {
        this.f47951c = str;
    }

    @NotNull
    public String toString() {
        return "NbuProductPurchase(productID=" + this.f47949a + ", deviceId=" + this.f47950b + ", purchasedProductId=" + this.f47951c + ", productType=" + this.f47952d + ", productGroup=" + this.f47953e + ')';
    }
}
