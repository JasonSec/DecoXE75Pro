package com.tplink.apps.data.lan.ip.lanip.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\b\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b-\u0010.J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003Ji\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\u0014\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0015HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001eR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010\u001eR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001a\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001eR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001a\u001a\u0004\b+\u0010\u001c\"\u0004\b,\u0010\u001e¨\u0006/"}, d2 = {"Lcom/tplink/apps/data/lan/ip/lanip/model/f;", "", "", "a", "b", "c", "d", "e", "f", "g", "h", "macAddr", "ipAddr", "maskType", "customValue", "lanType", "lanGw", "priDns", "sndDns", "i", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "w", "(Ljava/lang/String;)V", "l", "t", "p", "x", "k", "s", "n", "v", "m", "u", "q", "y", "r", "z", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class f {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f28592a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f28593b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f28594c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f28595d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f28596e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f28597f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f28598g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private String f28599h;

    public f() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 255, (u) null);
    }

    public f(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.f28592a = str;
        this.f28593b = str2;
        this.f28594c = str3;
        this.f28595d = str4;
        this.f28596e = str5;
        this.f28597f = str6;
        this.f28598g = str7;
        this.f28599h = str8;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ f(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, int r18, kotlin.jvm.internal.u r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r11
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r12
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r13
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r14
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002d
        L_0x002c:
            r7 = r15
        L_0x002d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0033
            r8 = r2
            goto L_0x0035
        L_0x0033:
            r8 = r16
        L_0x0035:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r2 = r17
        L_0x003c:
            r10 = r9
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.lan.ip.lanip.model.f.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ f j(f fVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        f fVar2 = fVar;
        int i11 = i10;
        return fVar.i((i11 & 1) != 0 ? fVar2.f28592a : str, (i11 & 2) != 0 ? fVar2.f28593b : str2, (i11 & 4) != 0 ? fVar2.f28594c : str3, (i11 & 8) != 0 ? fVar2.f28595d : str4, (i11 & 16) != 0 ? fVar2.f28596e : str5, (i11 & 32) != 0 ? fVar2.f28597f : str6, (i11 & 64) != 0 ? fVar2.f28598g : str7, (i11 & 128) != 0 ? fVar2.f28599h : str8);
    }

    @Nullable
    public final String a() {
        return this.f28592a;
    }

    @Nullable
    public final String b() {
        return this.f28593b;
    }

    @Nullable
    public final String c() {
        return this.f28594c;
    }

    @Nullable
    public final String d() {
        return this.f28595d;
    }

    @Nullable
    public final String e() {
        return this.f28596e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return f0.g(this.f28592a, fVar.f28592a) && f0.g(this.f28593b, fVar.f28593b) && f0.g(this.f28594c, fVar.f28594c) && f0.g(this.f28595d, fVar.f28595d) && f0.g(this.f28596e, fVar.f28596e) && f0.g(this.f28597f, fVar.f28597f) && f0.g(this.f28598g, fVar.f28598g) && f0.g(this.f28599h, fVar.f28599h);
    }

    @Nullable
    public final String f() {
        return this.f28597f;
    }

    @Nullable
    public final String g() {
        return this.f28598g;
    }

    @Nullable
    public final String h() {
        return this.f28599h;
    }

    public int hashCode() {
        String str = this.f28592a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f28593b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f28594c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f28595d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f28596e;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f28597f;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f28598g;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f28599h;
        if (str8 != null) {
            i10 = str8.hashCode();
        }
        return hashCode7 + i10;
    }

    @NotNull
    public final f i(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        return new f(str, str2, str3, str4, str5, str6, str7, str8);
    }

    @Nullable
    public final String k() {
        return this.f28595d;
    }

    @Nullable
    public final String l() {
        return this.f28593b;
    }

    @Nullable
    public final String m() {
        return this.f28597f;
    }

    @Nullable
    public final String n() {
        return this.f28596e;
    }

    @Nullable
    public final String o() {
        return this.f28592a;
    }

    @Nullable
    public final String p() {
        return this.f28594c;
    }

    @Nullable
    public final String q() {
        return this.f28598g;
    }

    @Nullable
    public final String r() {
        return this.f28599h;
    }

    public final void s(@Nullable String str) {
        this.f28595d = str;
    }

    public final void t(@Nullable String str) {
        this.f28593b = str;
    }

    @NotNull
    public String toString() {
        return "LanSettingInfo(macAddr=" + this.f28592a + ", ipAddr=" + this.f28593b + ", maskType=" + this.f28594c + ", customValue=" + this.f28595d + ", lanType=" + this.f28596e + ", lanGw=" + this.f28597f + ", priDns=" + this.f28598g + ", sndDns=" + this.f28599h + ')';
    }

    public final void u(@Nullable String str) {
        this.f28597f = str;
    }

    public final void v(@Nullable String str) {
        this.f28596e = str;
    }

    public final void w(@Nullable String str) {
        this.f28592a = str;
    }

    public final void x(@Nullable String str) {
        this.f28594c = str;
    }

    public final void y(@Nullable String str) {
        this.f28598g = str;
    }

    public final void z(@Nullable String str) {
        this.f28599h = str;
    }
}
