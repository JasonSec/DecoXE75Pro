package com.tplink.apps.data.security.homeshield.model;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\b\b\u0018\u00002\u00020\u0001B?\b\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#J\u000e\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0002HÆ\u0003J\t\u0010\f\u001a\u00020\u0002HÆ\u0003J?\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\bHÖ\u0001J\u0013\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b!\u0010 ¨\u0006$"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/p;", "", "", "isEncryptSafe", "n", "m", "", "a", "", "b", "c", "d", "e", "band", "strength", "encryption", "enable", "isSecurityScanStep1", "f", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "I", "k", "()I", "j", "Z", "i", "()Z", "l", "<init>", "(Ljava/lang/String;ILjava/lang/String;ZZ)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class p {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f29094a;

    /* renamed from: b  reason: collision with root package name */
    private final int f29095b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f29096c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f29097d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f29098e;

    @JvmOverloads
    public p() {
        this((String) null, 0, (String) null, false, false, 31, (u) null);
    }

    @JvmOverloads
    public p(@Nullable String str) {
        this(str, 0, (String) null, false, false, 30, (u) null);
    }

    @JvmOverloads
    public p(@Nullable String str, int i10) {
        this(str, i10, (String) null, false, false, 28, (u) null);
    }

    @JvmOverloads
    public p(@Nullable String str, int i10, @Nullable String str2) {
        this(str, i10, str2, false, false, 24, (u) null);
    }

    @JvmOverloads
    public p(@Nullable String str, int i10, @Nullable String str2, boolean z10) {
        this(str, i10, str2, z10, false, 16, (u) null);
    }

    @JvmOverloads
    public p(@Nullable String str, int i10, @Nullable String str2, boolean z10, boolean z11) {
        this.f29094a = str;
        this.f29095b = i10;
        this.f29096c = str2;
        this.f29097d = z10;
        this.f29098e = z11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ p(java.lang.String r5, int r6, java.lang.String r7, boolean r8, boolean r9, int r10, kotlin.jvm.internal.u r11) {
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
            r1 = 0
            if (r5 == 0) goto L_0x000f
            r2 = r1
            goto L_0x0010
        L_0x000f:
            r2 = r6
        L_0x0010:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r0 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r1
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r1
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r2
            r8 = r0
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.model.p.<init>(java.lang.String, int, java.lang.String, boolean, boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ p g(p pVar, String str, int i10, String str2, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = pVar.f29094a;
        }
        if ((i11 & 2) != 0) {
            i10 = pVar.f29095b;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            str2 = pVar.f29096c;
        }
        String str3 = str2;
        if ((i11 & 8) != 0) {
            z10 = pVar.f29097d;
        }
        boolean z12 = z10;
        if ((i11 & 16) != 0) {
            z11 = pVar.f29098e;
        }
        return pVar.f(str, i12, str3, z12, z11);
    }

    @Nullable
    public final String a() {
        return this.f29094a;
    }

    public final int b() {
        return this.f29095b;
    }

    @Nullable
    public final String c() {
        return this.f29096c;
    }

    public final boolean d() {
        return this.f29097d;
    }

    public final boolean e() {
        return this.f29098e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return f0.g(this.f29094a, pVar.f29094a) && this.f29095b == pVar.f29095b && f0.g(this.f29096c, pVar.f29096c) && this.f29097d == pVar.f29097d && this.f29098e == pVar.f29098e;
    }

    @NotNull
    public final p f(@Nullable String str, int i10, @Nullable String str2, boolean z10, boolean z11) {
        return new p(str, i10, str2, z10, z11);
    }

    @Nullable
    public final String h() {
        return this.f29094a;
    }

    public int hashCode() {
        String str = this.f29094a;
        int i10 = 0;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f29095b)) * 31;
        String str2 = this.f29096c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        int i11 = (hashCode + i10) * 31;
        boolean z10 = this.f29097d;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i12 = (i11 + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.f29098e;
        if (!z12) {
            z11 = z12;
        }
        return i12 + (z11 ? 1 : 0);
    }

    public final boolean i() {
        return this.f29097d;
    }

    @Nullable
    public final String j() {
        return this.f29096c;
    }

    public final int k() {
        return this.f29095b;
    }

    public final boolean l() {
        return this.f29098e;
    }

    public final boolean m() {
        if (this.f29098e) {
            if (this.f29095b <= 20) {
                return true;
            }
        } else if (this.f29095b < 40) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002f, code lost:
        r0.equals(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean n(boolean r5) {
        /*
            r4 = this;
            java.lang.String r0 = r4.f29096c
            r1 = 1
            if (r0 != 0) goto L_0x0006
            goto L_0x0040
        L_0x0006:
            int r2 = r0.hashCode()
            r3 = 0
            switch(r2) {
                case -1020489334: goto L_0x0036;
                case 110461: goto L_0x0033;
                case 3387192: goto L_0x002d;
                case 3655818: goto L_0x0024;
                case 3655819: goto L_0x001b;
                case 381799463: goto L_0x000f;
                default: goto L_0x000e;
            }
        L_0x000e:
            goto L_0x0040
        L_0x000f:
            java.lang.String r2 = "wpa2+wpa"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0018
            goto L_0x0040
        L_0x0018:
            if (r5 != 0) goto L_0x003f
            goto L_0x0040
        L_0x001b:
            java.lang.String r5 = "wpa3"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x003f
            goto L_0x0040
        L_0x0024:
            java.lang.String r5 = "wpa2"
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L_0x0040
            goto L_0x003f
        L_0x002d:
            java.lang.String r5 = "none"
        L_0x002f:
            r0.equals(r5)
            goto L_0x0040
        L_0x0033:
            java.lang.String r5 = "owe"
            goto L_0x002f
        L_0x0036:
            java.lang.String r5 = "wpa3+wpa2"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r1 = r3
        L_0x0040:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.model.p.n(boolean):boolean");
    }

    @NotNull
    public String toString() {
        return "WifiPwdStrength(band=" + this.f29094a + ", strength=" + this.f29095b + ", encryption=" + this.f29096c + ", enable=" + this.f29097d + ", isSecurityScanStep1=" + this.f29098e + ')';
    }
}
