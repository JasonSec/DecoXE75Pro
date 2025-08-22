package com.tplink.apps.data.parentalcontrols.athome.model;

import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.app.FrameMetricsAggregator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.apache.commons.net.nntp.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b1\b\b\u0018\u00002\u00020\u0001B{\b\u0007\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0017\u0012\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001a¢\u0006\u0004\bI\u0010JJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u0016\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001aHÆ\u0003J\u0001\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001aHÆ\u0001¢\u0006\u0004\b%\u0010&J\t\u0010'\u001a\u00020\rHÖ\u0001J\t\u0010(\u001a\u00020\u0006HÖ\u0001J\u0013\u0010*\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u001c\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u00100\u001a\u0004\b1\u0010\u0010\"\u0004\b2\u00103R$\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u00104\u001a\u0004\b5\u0010\u0012\"\u0004\b6\u00107R$\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u00100\u001a\u0004\b8\u0010\u0010\"\u0004\b9\u00103R$\u0010 \u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u00104\u001a\u0004\b:\u0010\u0012\"\u0004\b;\u00107R$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u00100\u001a\u0004\b<\u0010\u0010\"\u0004\b=\u00103R$\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u00104\u001a\u0004\b>\u0010\u0012\"\u0004\b?\u00107R$\u0010#\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010@\u001a\u0004\bA\u0010\u0019\"\u0004\bB\u0010CR*\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006K"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/l;", "", "", "w", "y", "x", "", "index", "v", "m", "limitTime", "Lkotlin/d1;", "z", "", "a", "b", "()Ljava/lang/Boolean;", "c", "()Ljava/lang/Integer;", "d", "e", "f", "g", "", "h", "()Ljava/lang/Byte;", "", "i", "mode", "enable", "dailyTime", "workdayTimeLimit", "workdayTime", "weekendTimeLimit", "weekendTime", "enableCustomDay", "customTime", "j", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Byte;Ljava/util/List;)Lcom/tplink/apps/data/parentalcontrols/athome/model/l;", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "q", "()Ljava/lang/String;", "E", "(Ljava/lang/String;)V", "Ljava/lang/Boolean;", "o", "C", "(Ljava/lang/Boolean;)V", "Ljava/lang/Integer;", "n", "B", "(Ljava/lang/Integer;)V", "u", "I", "t", "H", "s", "G", "r", "F", "Ljava/lang/Byte;", "p", "D", "(Ljava/lang/Byte;)V", "Ljava/util/List;", "l", "()Ljava/util/List;", "A", "(Ljava/util/List;)V", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Byte;Ljava/util/List;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class l {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f28767a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Boolean f28768b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Integer f28769c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Boolean f28770d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Integer f28771e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Boolean f28772f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Integer f28773g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Byte f28774h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private List<Integer> f28775i;

    @JvmOverloads
    public l() {
        this((String) null, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, FrameMetricsAggregator.f8108u, (u) null);
    }

    @JvmOverloads
    public l(@Nullable String str) {
        this(str, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, v.g.f6263r, (u) null);
    }

    @JvmOverloads
    public l(@Nullable String str, @Nullable Boolean bool) {
        this(str, bool, (Integer) null, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, v.g.f6261p, (u) null);
    }

    @JvmOverloads
    public l(@Nullable String str, @Nullable Boolean bool, @Nullable Integer num) {
        this(str, bool, num, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, 504, (u) null);
    }

    @JvmOverloads
    public l(@Nullable String str, @Nullable Boolean bool, @Nullable Integer num, @Nullable Boolean bool2) {
        this(str, bool, num, bool2, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, 496, (u) null);
    }

    @JvmOverloads
    public l(@Nullable String str, @Nullable Boolean bool, @Nullable Integer num, @Nullable Boolean bool2, @Nullable Integer num2) {
        this(str, bool, num, bool2, num2, (Boolean) null, (Integer) null, (Byte) null, (List) null, h.G, (u) null);
    }

    @JvmOverloads
    public l(@Nullable String str, @Nullable Boolean bool, @Nullable Integer num, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Boolean bool3) {
        this(str, bool, num, bool2, num2, bool3, (Integer) null, (Byte) null, (List) null, 448, (u) null);
    }

    @JvmOverloads
    public l(@Nullable String str, @Nullable Boolean bool, @Nullable Integer num, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Boolean bool3, @Nullable Integer num3) {
        this(str, bool, num, bool2, num2, bool3, num3, (Byte) null, (List) null, 384, (u) null);
    }

    @JvmOverloads
    public l(@Nullable String str, @Nullable Boolean bool, @Nullable Integer num, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Boolean bool3, @Nullable Integer num3, @Nullable Byte b10) {
        this(str, bool, num, bool2, num2, bool3, num3, b10, (List) null, 256, (u) null);
    }

    @JvmOverloads
    public l(@Nullable String str, @Nullable Boolean bool, @Nullable Integer num, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Boolean bool3, @Nullable Integer num3, @Nullable Byte b10, @Nullable List<Integer> list) {
        this.f28767a = str;
        this.f28768b = bool;
        this.f28769c = num;
        this.f28770d = bool2;
        this.f28771e = num2;
        this.f28772f = bool3;
        this.f28773g = num3;
        this.f28774h = b10;
        this.f28775i = list;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ l(java.lang.String r11, java.lang.Boolean r12, java.lang.Integer r13, java.lang.Boolean r14, java.lang.Integer r15, java.lang.Boolean r16, java.lang.Integer r17, java.lang.Byte r18, java.util.List r19, int r20, kotlin.jvm.internal.u r21) {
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
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r14
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r15
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002e
        L_0x002c:
            r7 = r16
        L_0x002e:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0034
            r8 = r2
            goto L_0x0036
        L_0x0034:
            r8 = r17
        L_0x0036:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003c
            r9 = r2
            goto L_0x003e
        L_0x003c:
            r9 = r18
        L_0x003e:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0043
            goto L_0x0045
        L_0x0043:
            r2 = r19
        L_0x0045:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.model.l.<init>(java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Boolean, java.lang.Integer, java.lang.Boolean, java.lang.Integer, java.lang.Byte, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ l k(l lVar, String str, Boolean bool, Integer num, Boolean bool2, Integer num2, Boolean bool3, Integer num3, Byte b10, List list, int i10, Object obj) {
        l lVar2 = lVar;
        int i11 = i10;
        return lVar.j((i11 & 1) != 0 ? lVar2.f28767a : str, (i11 & 2) != 0 ? lVar2.f28768b : bool, (i11 & 4) != 0 ? lVar2.f28769c : num, (i11 & 8) != 0 ? lVar2.f28770d : bool2, (i11 & 16) != 0 ? lVar2.f28771e : num2, (i11 & 32) != 0 ? lVar2.f28772f : bool3, (i11 & 64) != 0 ? lVar2.f28773g : num3, (i11 & 128) != 0 ? lVar2.f28774h : b10, (i11 & 256) != 0 ? lVar2.f28775i : list);
    }

    public final void A(@Nullable List<Integer> list) {
        this.f28775i = list;
    }

    public final void B(@Nullable Integer num) {
        this.f28769c = num;
    }

    public final void C(@Nullable Boolean bool) {
        this.f28768b = bool;
    }

    public final void D(@Nullable Byte b10) {
        this.f28774h = b10;
    }

    public final void E(@Nullable String str) {
        this.f28767a = str;
    }

    public final void F(@Nullable Integer num) {
        this.f28773g = num;
    }

    public final void G(@Nullable Boolean bool) {
        this.f28772f = bool;
    }

    public final void H(@Nullable Integer num) {
        this.f28771e = num;
    }

    public final void I(@Nullable Boolean bool) {
        this.f28770d = bool;
    }

    @Nullable
    public final String a() {
        return this.f28767a;
    }

    @Nullable
    public final Boolean b() {
        return this.f28768b;
    }

    @Nullable
    public final Integer c() {
        return this.f28769c;
    }

    @Nullable
    public final Boolean d() {
        return this.f28770d;
    }

    @Nullable
    public final Integer e() {
        return this.f28771e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return f0.g(this.f28767a, lVar.f28767a) && f0.g(this.f28768b, lVar.f28768b) && f0.g(this.f28769c, lVar.f28769c) && f0.g(this.f28770d, lVar.f28770d) && f0.g(this.f28771e, lVar.f28771e) && f0.g(this.f28772f, lVar.f28772f) && f0.g(this.f28773g, lVar.f28773g) && f0.g(this.f28774h, lVar.f28774h) && f0.g(this.f28775i, lVar.f28775i);
    }

    @Nullable
    public final Boolean f() {
        return this.f28772f;
    }

    @Nullable
    public final Integer g() {
        return this.f28773g;
    }

    @Nullable
    public final Byte h() {
        return this.f28774h;
    }

    public int hashCode() {
        String str = this.f28767a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.f28768b;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.f28769c;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.f28770d;
        int hashCode4 = (hashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num2 = this.f28771e;
        int hashCode5 = (hashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool3 = this.f28772f;
        int hashCode6 = (hashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num3 = this.f28773g;
        int hashCode7 = (hashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Byte b10 = this.f28774h;
        int hashCode8 = (hashCode7 + (b10 == null ? 0 : b10.hashCode())) * 31;
        List<Integer> list = this.f28775i;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode8 + i10;
    }

    @Nullable
    public final List<Integer> i() {
        return this.f28775i;
    }

    @NotNull
    public final l j(@Nullable String str, @Nullable Boolean bool, @Nullable Integer num, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Boolean bool3, @Nullable Integer num3, @Nullable Byte b10, @Nullable List<Integer> list) {
        return new l(str, bool, num, bool2, num2, bool3, num3, b10, list);
    }

    @Nullable
    public final List<Integer> l() {
        return this.f28775i;
    }

    public final int m(int i10) {
        List<Integer> list = this.f28775i;
        if (list == null) {
            return 0;
        }
        f0.m(list);
        if (list.size() <= i10) {
            return 0;
        }
        List<Integer> list2 = this.f28775i;
        f0.m(list2);
        return list2.get(i10).intValue();
    }

    @Nullable
    public final Integer n() {
        return this.f28769c;
    }

    @Nullable
    public final Boolean o() {
        return this.f28768b;
    }

    @Nullable
    public final Byte p() {
        return this.f28774h;
    }

    @Nullable
    public final String q() {
        return this.f28767a;
    }

    @Nullable
    public final Integer r() {
        return this.f28773g;
    }

    @Nullable
    public final Boolean s() {
        return this.f28772f;
    }

    @Nullable
    public final Integer t() {
        return this.f28771e;
    }

    @NotNull
    public String toString() {
        return "ProfileTimeLimits(mode=" + this.f28767a + ", enable=" + this.f28768b + ", dailyTime=" + this.f28769c + ", workdayTimeLimit=" + this.f28770d + ", workdayTime=" + this.f28771e + ", weekendTimeLimit=" + this.f28772f + ", weekendTime=" + this.f28773g + ", enableCustomDay=" + this.f28774h + ", customTime=" + this.f28775i + ')';
    }

    @Nullable
    public final Boolean u() {
        return this.f28770d;
    }

    public final boolean v(int i10) {
        Byte b10 = this.f28774h;
        return (((b10 != null ? b10.byteValue() : 0) >> (6 - i10)) & 1) == 1;
    }

    public final boolean w() {
        Integer num = this.f28769c;
        return (num != null ? num.intValue() : 0) < 1440;
    }

    public final boolean x() {
        Boolean bool = this.f28772f;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean y() {
        Boolean bool = this.f28770d;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void z(int i10, int i11) {
        if (this.f28775i == null) {
            this.f28775i = new ArrayList();
        }
        List<Integer> list = this.f28775i;
        List<Integer> list2 = null;
        int[] P5 = list != null ? CollectionsKt___CollectionsKt.P5(list) : null;
        if (P5 != null) {
            P5[i10] = i11;
        }
        if (P5 != null) {
            list2 = m.r(P5);
        }
        this.f28775i = list2;
    }
}
