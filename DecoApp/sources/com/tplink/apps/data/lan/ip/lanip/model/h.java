package com.tplink.apps.data.lan.ip.lanip.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b)\b\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b0\u00101J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0012\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u0004J\u0012\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJd\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\tHÖ\u0001J\u0013\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0004\"\u0004\b\u001d\u0010\u001eR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001f\u0010\u0004\"\u0004\b \u0010\u001eR$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R$\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010\u000b\"\u0004\b*\u0010+R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001b\u001a\u0004\b,\u0010\u0004\"\u0004\b-\u0010\u001eR$\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010(\u001a\u0004\b.\u0010\u000b\"\u0004\b/\u0010+¨\u00062"}, d2 = {"Lcom/tplink/apps/data/lan/ip/lanip/model/h;", "", "", "a", "()Ljava/lang/Boolean;", "b", "", "c", "d", "", "e", "()Ljava/lang/Integer;", "f", "g", "rdnssEnable", "ulaPrefixEnable", "ulaPrefixType", "ulaPrefix", "ulaPrefixLength", "lifeTimeEnable", "lifeTime", "h", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/tplink/apps/data/lan/ip/lanip/model/h;", "toString", "hashCode", "other", "equals", "Ljava/lang/Boolean;", "l", "s", "(Ljava/lang/Boolean;)V", "n", "u", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "w", "(Ljava/lang/String;)V", "m", "t", "Ljava/lang/Integer;", "o", "v", "(Ljava/lang/Integer;)V", "k", "r", "j", "q", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class h {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Boolean f28607a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Boolean f28608b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f28609c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f28610d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Integer f28611e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Boolean f28612f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Integer f28613g;

    public h() {
        this((Boolean) null, (Boolean) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, 127, (u) null);
    }

    public h(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Boolean bool3, @Nullable Integer num2) {
        this.f28607a = bool;
        this.f28608b = bool2;
        this.f28609c = str;
        this.f28610d = str2;
        this.f28611e = num;
        this.f28612f = bool3;
        this.f28613g = num2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ h(java.lang.Boolean r7, java.lang.Boolean r8, java.lang.String r9, java.lang.String r10, java.lang.Integer r11, java.lang.Boolean r12, java.lang.Integer r13, int r14, kotlin.jvm.internal.u r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r8
        L_0x000f:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r9
        L_0x0016:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.lan.ip.lanip.model.h.<init>(java.lang.Boolean, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Boolean, java.lang.Integer, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ h i(h hVar, Boolean bool, Boolean bool2, String str, String str2, Integer num, Boolean bool3, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = hVar.f28607a;
        }
        if ((i10 & 2) != 0) {
            bool2 = hVar.f28608b;
        }
        Boolean bool4 = bool2;
        if ((i10 & 4) != 0) {
            str = hVar.f28609c;
        }
        String str3 = str;
        if ((i10 & 8) != 0) {
            str2 = hVar.f28610d;
        }
        String str4 = str2;
        if ((i10 & 16) != 0) {
            num = hVar.f28611e;
        }
        Integer num3 = num;
        if ((i10 & 32) != 0) {
            bool3 = hVar.f28612f;
        }
        Boolean bool5 = bool3;
        if ((i10 & 64) != 0) {
            num2 = hVar.f28613g;
        }
        return hVar.h(bool, bool4, str3, str4, num3, bool5, num2);
    }

    @Nullable
    public final Boolean a() {
        return this.f28607a;
    }

    @Nullable
    public final Boolean b() {
        return this.f28608b;
    }

    @Nullable
    public final String c() {
        return this.f28609c;
    }

    @Nullable
    public final String d() {
        return this.f28610d;
    }

    @Nullable
    public final Integer e() {
        return this.f28611e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return f0.g(this.f28607a, hVar.f28607a) && f0.g(this.f28608b, hVar.f28608b) && f0.g(this.f28609c, hVar.f28609c) && f0.g(this.f28610d, hVar.f28610d) && f0.g(this.f28611e, hVar.f28611e) && f0.g(this.f28612f, hVar.f28612f) && f0.g(this.f28613g, hVar.f28613g);
    }

    @Nullable
    public final Boolean f() {
        return this.f28612f;
    }

    @Nullable
    public final Integer g() {
        return this.f28613g;
    }

    @NotNull
    public final h h(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Boolean bool3, @Nullable Integer num2) {
        return new h(bool, bool2, str, str2, num, bool3, num2);
    }

    public int hashCode() {
        Boolean bool = this.f28607a;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f28608b;
        int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.f28609c;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f28610d;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f28611e;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool3 = this.f28612f;
        int hashCode6 = (hashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num2 = this.f28613g;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return hashCode6 + i10;
    }

    @Nullable
    public final Integer j() {
        return this.f28613g;
    }

    @Nullable
    public final Boolean k() {
        return this.f28612f;
    }

    @Nullable
    public final Boolean l() {
        return this.f28607a;
    }

    @Nullable
    public final String m() {
        return this.f28610d;
    }

    @Nullable
    public final Boolean n() {
        return this.f28608b;
    }

    @Nullable
    public final Integer o() {
        return this.f28611e;
    }

    @Nullable
    public final String p() {
        return this.f28609c;
    }

    public final void q(@Nullable Integer num) {
        this.f28613g = num;
    }

    public final void r(@Nullable Boolean bool) {
        this.f28612f = bool;
    }

    public final void s(@Nullable Boolean bool) {
        this.f28607a = bool;
    }

    public final void t(@Nullable String str) {
        this.f28610d = str;
    }

    @NotNull
    public String toString() {
        return "RadvdInfo(rdnssEnable=" + this.f28607a + ", ulaPrefixEnable=" + this.f28608b + ", ulaPrefixType=" + this.f28609c + ", ulaPrefix=" + this.f28610d + ", ulaPrefixLength=" + this.f28611e + ", lifeTimeEnable=" + this.f28612f + ", lifeTime=" + this.f28613g + ')';
    }

    public final void u(@Nullable Boolean bool) {
        this.f28608b = bool;
    }

    public final void v(@Nullable Integer num) {
        this.f28611e = num;
    }

    public final void w(@Nullable String str) {
        this.f28609c = str;
    }
}
