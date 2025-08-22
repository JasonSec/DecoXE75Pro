package com.tplink.apps.data.lan.ip.lanip.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.apache.commons.net.bsd.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\"\b\b\u0018\u00002\u00020\u0001B\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b=\u0010>J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0001\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u001c\u001a\u00020\u0002HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001dHÖ\u0001J\u0013\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010!\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010!\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%R$\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\b\"\u0004\b,\u0010-R$\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010!\u001a\u0004\b3\u0010#\"\u0004\b4\u0010%R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010!\u001a\u0004\b5\u0010#\"\u0004\b6\u0010%R$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010!\u001a\u0004\b7\u0010#\"\u0004\b8\u0010%R$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010!\u001a\u0004\b9\u0010#\"\u0004\b:\u0010%R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010!\u001a\u0004\b;\u0010#\"\u0004\b<\u0010%¨\u0006?"}, d2 = {"Lcom/tplink/apps/data/lan/ip/lanip/model/b;", "", "", "a", "c", "d", "", "e", "()Ljava/lang/Boolean;", "Lcom/tplink/apps/data/lan/ip/lanip/model/i;", "f", "g", "h", "i", "j", "b", "lanMacAddress", "lanIp", "subnetMask", "secondIpSupport", "secondIp", "customValue", "lanType", "lanGw", "priDns", "sndDns", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/tplink/apps/data/lan/ip/lanip/model/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tplink/apps/data/lan/ip/lanip/model/b;", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "z", "(Ljava/lang/String;)V", "o", "y", "v", "F", "Ljava/lang/Boolean;", "t", "D", "(Ljava/lang/Boolean;)V", "Lcom/tplink/apps/data/lan/ip/lanip/model/i;", "s", "()Lcom/tplink/apps/data/lan/ip/lanip/model/i;", "C", "(Lcom/tplink/apps/data/lan/ip/lanip/model/i;)V", "m", "w", "q", "A", "n", "x", "r", "B", "u", "E", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/tplink/apps/data/lan/ip/lanip/model/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f28569a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f28570b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f28571c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Boolean f28572d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private i f28573e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f28574f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f28575g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private String f28576h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private String f28577i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private String f28578j;

    public b() {
        this((String) null, (String) null, (String) null, (Boolean) null, (i) null, (String) null, (String) null, (String) null, (String) null, (String) null, a.A, (u) null);
    }

    public b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable i iVar, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.f28569a = str;
        this.f28570b = str2;
        this.f28571c = str3;
        this.f28572d = bool;
        this.f28573e = iVar;
        this.f28574f = str4;
        this.f28575g = str5;
        this.f28576h = str6;
        this.f28577i = str7;
        this.f28578j = str8;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ b(java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.Boolean r15, com.tplink.apps.data.lan.ip.lanip.model.i r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, int r22, kotlin.jvm.internal.u r23) {
        /*
            r11 = this;
            r0 = r22
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r12
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r13
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r14
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r15
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0027
        L_0x0025:
            r6 = r16
        L_0x0027:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002d
            r7 = r2
            goto L_0x002f
        L_0x002d:
            r7 = r17
        L_0x002f:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0035
            r8 = r2
            goto L_0x0037
        L_0x0035:
            r8 = r18
        L_0x0037:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003d
            r9 = r2
            goto L_0x003f
        L_0x003d:
            r9 = r19
        L_0x003f:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0045
            r10 = r2
            goto L_0x0047
        L_0x0045:
            r10 = r20
        L_0x0047:
            r0 = r0 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x004c
            goto L_0x004e
        L_0x004c:
            r2 = r21
        L_0x004e:
            r12 = r11
            r13 = r1
            r14 = r3
            r15 = r4
            r16 = r5
            r17 = r6
            r18 = r7
            r19 = r8
            r20 = r9
            r21 = r10
            r22 = r2
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.lan.ip.lanip.model.b.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, com.tplink.apps.data.lan.ip.lanip.model.i, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ b l(b bVar, String str, String str2, String str3, Boolean bool, i iVar, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        b bVar2 = bVar;
        int i11 = i10;
        return bVar.k((i11 & 1) != 0 ? bVar2.f28569a : str, (i11 & 2) != 0 ? bVar2.f28570b : str2, (i11 & 4) != 0 ? bVar2.f28571c : str3, (i11 & 8) != 0 ? bVar2.f28572d : bool, (i11 & 16) != 0 ? bVar2.f28573e : iVar, (i11 & 32) != 0 ? bVar2.f28574f : str4, (i11 & 64) != 0 ? bVar2.f28575g : str5, (i11 & 128) != 0 ? bVar2.f28576h : str6, (i11 & 256) != 0 ? bVar2.f28577i : str7, (i11 & 512) != 0 ? bVar2.f28578j : str8);
    }

    public final void A(@Nullable String str) {
        this.f28575g = str;
    }

    public final void B(@Nullable String str) {
        this.f28577i = str;
    }

    public final void C(@Nullable i iVar) {
        this.f28573e = iVar;
    }

    public final void D(@Nullable Boolean bool) {
        this.f28572d = bool;
    }

    public final void E(@Nullable String str) {
        this.f28578j = str;
    }

    public final void F(@Nullable String str) {
        this.f28571c = str;
    }

    @Nullable
    public final String a() {
        return this.f28569a;
    }

    @Nullable
    public final String b() {
        return this.f28578j;
    }

    @Nullable
    public final String c() {
        return this.f28570b;
    }

    @Nullable
    public final String d() {
        return this.f28571c;
    }

    @Nullable
    public final Boolean e() {
        return this.f28572d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f28569a, bVar.f28569a) && f0.g(this.f28570b, bVar.f28570b) && f0.g(this.f28571c, bVar.f28571c) && f0.g(this.f28572d, bVar.f28572d) && f0.g(this.f28573e, bVar.f28573e) && f0.g(this.f28574f, bVar.f28574f) && f0.g(this.f28575g, bVar.f28575g) && f0.g(this.f28576h, bVar.f28576h) && f0.g(this.f28577i, bVar.f28577i) && f0.g(this.f28578j, bVar.f28578j);
    }

    @Nullable
    public final i f() {
        return this.f28573e;
    }

    @Nullable
    public final String g() {
        return this.f28574f;
    }

    @Nullable
    public final String h() {
        return this.f28575g;
    }

    public int hashCode() {
        String str = this.f28569a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f28570b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f28571c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.f28572d;
        int hashCode4 = (hashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        i iVar = this.f28573e;
        int hashCode5 = (hashCode4 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        String str4 = this.f28574f;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f28575g;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f28576h;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f28577i;
        int hashCode9 = (hashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f28578j;
        if (str8 != null) {
            i10 = str8.hashCode();
        }
        return hashCode9 + i10;
    }

    @Nullable
    public final String i() {
        return this.f28576h;
    }

    @Nullable
    public final String j() {
        return this.f28577i;
    }

    @NotNull
    public final b k(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable i iVar, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        return new b(str, str2, str3, bool, iVar, str4, str5, str6, str7, str8);
    }

    @Nullable
    public final String m() {
        return this.f28574f;
    }

    @Nullable
    public final String n() {
        return this.f28576h;
    }

    @Nullable
    public final String o() {
        return this.f28570b;
    }

    @Nullable
    public final String p() {
        return this.f28569a;
    }

    @Nullable
    public final String q() {
        return this.f28575g;
    }

    @Nullable
    public final String r() {
        return this.f28577i;
    }

    @Nullable
    public final i s() {
        return this.f28573e;
    }

    @Nullable
    public final Boolean t() {
        return this.f28572d;
    }

    @NotNull
    public String toString() {
        return "Ipv4(lanMacAddress=" + this.f28569a + ", lanIp=" + this.f28570b + ", subnetMask=" + this.f28571c + ", secondIpSupport=" + this.f28572d + ", secondIp=" + this.f28573e + ", customValue=" + this.f28574f + ", lanType=" + this.f28575g + ", lanGw=" + this.f28576h + ", priDns=" + this.f28577i + ", sndDns=" + this.f28578j + ')';
    }

    @Nullable
    public final String u() {
        return this.f28578j;
    }

    @Nullable
    public final String v() {
        return this.f28571c;
    }

    public final void w(@Nullable String str) {
        this.f28574f = str;
    }

    public final void x(@Nullable String str) {
        this.f28576h = str;
    }

    public final void y(@Nullable String str) {
        this.f28570b = str;
    }

    public final void z(@Nullable String str) {
        this.f28569a = str;
    }
}
