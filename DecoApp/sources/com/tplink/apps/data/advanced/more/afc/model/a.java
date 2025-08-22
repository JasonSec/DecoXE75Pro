package com.tplink.apps.data.advanced.more.afc.model;

import androidx.core.app.FrameMetricsAggregator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b&\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001Bi\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\t¢\u0006\u0004\bD\u0010EJ\u0011\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H\u0002J\t\u0010\u0005\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\tHÆ\u0003Jr\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0016\u001a\u00020\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\u0013\u0010!\u001a\u00020\t2\b\u0010\u0002\u001a\u0004\u0018\u00010 HÖ\u0003R\"\u0010\u0013\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0014\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010(\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R\"\u0010\u0016\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u00105\u001a\u0004\b6\u0010\f\"\u0004\b7\u00108R$\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b9\u00105\u001a\u0004\b:\u0010\f\"\u0004\b\"\u00108R$\u0010\u0019\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010;\u001a\u0004\b<\u0010\u0010\"\u0004\b=\u0010>R\"\u0010\u001a\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\"\u001a\u0004\b?\u0010$\"\u0004\b@\u0010&R\"\u0010\u001b\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bA\u00100\u001a\u0004\bB\u00102\"\u0004\bC\u00104¨\u0006F"}, d2 = {"Lcom/tplink/apps/data/advanced/more/afc/model/a;", "", "other", "", "a", "c", "", "e", "g", "", "h", "j", "()Ljava/lang/Integer;", "k", "", "l", "()Ljava/lang/Long;", "m", "p", "deviceRes", "deviceName", "deviceId", "isGatewayDevice", "channel", "powerImprove", "timeStamp", "afcState", "outdoor", "q", "(ILjava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;IZ)Lcom/tplink/apps/data/advanced/more/afc/model/a;", "toString", "hashCode", "", "equals", "I", "w", "()I", "F", "(I)V", "b", "Ljava/lang/String;", "v", "()Ljava/lang/String;", "E", "(Ljava/lang/String;)V", "u", "D", "d", "Z", "A", "()Z", "G", "(Z)V", "Ljava/lang/Integer;", "t", "C", "(Ljava/lang/Integer;)V", "f", "y", "Ljava/lang/Long;", "z", "J", "(Ljava/lang/Long;)V", "s", "B", "i", "x", "H", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;IZ)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class a implements Comparable<a> {

    /* renamed from: a  reason: collision with root package name */
    private int f28129a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f28130b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f28131c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f28132d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Integer f28133e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Integer f28134f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Long f28135g;

    /* renamed from: h  reason: collision with root package name */
    private int f28136h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f28137i;

    public a() {
        this(0, (String) null, (String) null, false, (Integer) null, (Integer) null, (Long) null, 0, false, FrameMetricsAggregator.f8108u, (u) null);
    }

    public a(int i10, @NotNull String str, @Nullable String str2, boolean z10, @Nullable Integer num, @Nullable Integer num2, @Nullable Long l10, int i11, boolean z11) {
        f0.p(str, "deviceName");
        this.f28129a = i10;
        this.f28130b = str;
        this.f28131c = str2;
        this.f28132d = z10;
        this.f28133e = num;
        this.f28134f = num2;
        this.f28135g = l10;
        this.f28136h = i11;
        this.f28137i = z11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(int r11, java.lang.String r12, java.lang.String r13, boolean r14, java.lang.Integer r15, java.lang.Integer r16, java.lang.Long r17, int r18, boolean r19, int r20, kotlin.jvm.internal.u r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0011
            java.lang.String r3 = ""
            goto L_0x0012
        L_0x0011:
            r3 = r12
        L_0x0012:
            r4 = r0 & 4
            r5 = 0
            if (r4 == 0) goto L_0x0019
            r4 = r5
            goto L_0x001a
        L_0x0019:
            r4 = r13
        L_0x001a:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x0020
            r6 = r2
            goto L_0x0021
        L_0x0020:
            r6 = r14
        L_0x0021:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x0027
            r7 = r5
            goto L_0x0028
        L_0x0027:
            r7 = r15
        L_0x0028:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x002e
            r8 = r5
            goto L_0x0030
        L_0x002e:
            r8 = r16
        L_0x0030:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0035
            goto L_0x0037
        L_0x0035:
            r5 = r17
        L_0x0037:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003e
            r9 = 1001(0x3e9, float:1.403E-42)
            goto L_0x0040
        L_0x003e:
            r9 = r18
        L_0x0040:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0045
            goto L_0x0047
        L_0x0045:
            r2 = r19
        L_0x0047:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r5
            r19 = r9
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.advanced.more.afc.model.a.<init>(int, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Long, int, boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ a r(a aVar, int i10, String str, String str2, boolean z10, Integer num, Integer num2, Long l10, int i11, boolean z11, int i12, Object obj) {
        a aVar2 = aVar;
        int i13 = i12;
        return aVar.q((i13 & 1) != 0 ? aVar2.f28129a : i10, (i13 & 2) != 0 ? aVar2.f28130b : str, (i13 & 4) != 0 ? aVar2.f28131c : str2, (i13 & 8) != 0 ? aVar2.f28132d : z10, (i13 & 16) != 0 ? aVar2.f28133e : num, (i13 & 32) != 0 ? aVar2.f28134f : num2, (i13 & 64) != 0 ? aVar2.f28135g : l10, (i13 & 128) != 0 ? aVar2.f28136h : i11, (i13 & 256) != 0 ? aVar2.f28137i : z11);
    }

    public final boolean A() {
        return this.f28132d;
    }

    public final void B(int i10) {
        this.f28136h = i10;
    }

    public final void C(@Nullable Integer num) {
        this.f28133e = num;
    }

    public final void D(@Nullable String str) {
        this.f28131c = str;
    }

    public final void E(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f28130b = str;
    }

    public final void F(int i10) {
        this.f28129a = i10;
    }

    public final void G(boolean z10) {
        this.f28132d = z10;
    }

    public final void H(boolean z10) {
        this.f28137i = z10;
    }

    public final void I(@Nullable Integer num) {
        this.f28134f = num;
    }

    public final void J(@Nullable Long l10) {
        this.f28135g = l10;
    }

    /* renamed from: a */
    public int compareTo(@NotNull a aVar) {
        f0.p(aVar, "other");
        if (this.f28132d) {
            return -1;
        }
        if (aVar.f28132d) {
            return 1;
        }
        return u.r1(this.f28130b, aVar.f28130b, true);
    }

    public final int c() {
        return this.f28129a;
    }

    @NotNull
    public final String e() {
        return this.f28130b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f28129a == aVar.f28129a && f0.g(this.f28130b, aVar.f28130b) && f0.g(this.f28131c, aVar.f28131c) && this.f28132d == aVar.f28132d && f0.g(this.f28133e, aVar.f28133e) && f0.g(this.f28134f, aVar.f28134f) && f0.g(this.f28135g, aVar.f28135g) && this.f28136h == aVar.f28136h && this.f28137i == aVar.f28137i;
    }

    @Nullable
    public final String g() {
        return this.f28131c;
    }

    public final boolean h() {
        return this.f28132d;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.f28129a) * 31) + this.f28130b.hashCode()) * 31;
        String str = this.f28131c;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z10 = this.f28132d;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i11 = (hashCode2 + (z10 ? 1 : 0)) * 31;
        Integer num = this.f28133e;
        int hashCode3 = (i11 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f28134f;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l10 = this.f28135g;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        int hashCode5 = (((hashCode4 + i10) * 31) + Integer.hashCode(this.f28136h)) * 31;
        boolean z12 = this.f28137i;
        if (!z12) {
            z11 = z12;
        }
        return hashCode5 + (z11 ? 1 : 0);
    }

    @Nullable
    public final Integer j() {
        return this.f28133e;
    }

    @Nullable
    public final Integer k() {
        return this.f28134f;
    }

    @Nullable
    public final Long l() {
        return this.f28135g;
    }

    public final int m() {
        return this.f28136h;
    }

    public final boolean p() {
        return this.f28137i;
    }

    @NotNull
    public final a q(int i10, @NotNull String str, @Nullable String str2, boolean z10, @Nullable Integer num, @Nullable Integer num2, @Nullable Long l10, int i11, boolean z11) {
        f0.p(str, "deviceName");
        return new a(i10, str, str2, z10, num, num2, l10, i11, z11);
    }

    public final int s() {
        return this.f28136h;
    }

    @Nullable
    public final Integer t() {
        return this.f28133e;
    }

    @NotNull
    public String toString() {
        return "AfcDeviceBean(deviceRes=" + this.f28129a + ", deviceName=" + this.f28130b + ", deviceId=" + this.f28131c + ", isGatewayDevice=" + this.f28132d + ", channel=" + this.f28133e + ", powerImprove=" + this.f28134f + ", timeStamp=" + this.f28135g + ", afcState=" + this.f28136h + ", outdoor=" + this.f28137i + ')';
    }

    @Nullable
    public final String u() {
        return this.f28131c;
    }

    @NotNull
    public final String v() {
        return this.f28130b;
    }

    public final int w() {
        return this.f28129a;
    }

    public final boolean x() {
        return this.f28137i;
    }

    @Nullable
    public final Integer y() {
        return this.f28134f;
    }

    @Nullable
    public final Long z() {
        return this.f28135g;
    }
}
