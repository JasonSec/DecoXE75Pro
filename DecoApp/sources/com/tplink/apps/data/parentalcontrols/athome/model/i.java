package com.tplink.apps.data.parentalcontrols.athome.model;

import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.app.FrameMetricsAggregator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.apache.commons.net.nntp.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b1\b\b\u0018\u00002\u00020\u0001B\u0001\b\u0007\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0016\u0012\u0016\b\u0002\u0010\"\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0007¢\u0006\u0004\bE\u0010FJ\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u0004J\u001c\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0007HÆ\u0003J\u0001\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00162\u0016\b\u0002\u0010\"\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b#\u0010$J\t\u0010%\u001a\u00020\rHÖ\u0001J\t\u0010&\u001a\u00020\u0004HÖ\u0001J\u0013\u0010(\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u001a\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010.\u001a\u0004\b/\u0010\u0010\"\u0004\b0\u00101R*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010.\u001a\u0004\b7\u0010\u0010\"\u0004\b8\u00101R*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u00102\u001a\u0004\b9\u00104\"\u0004\b:\u00106R$\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010.\u001a\u0004\b;\u0010\u0010\"\u0004\b<\u00101R*\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u00102\u001a\u0004\b=\u00104\"\u0004\b>\u00106R$\u0010!\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010?\u001a\u0004\b@\u0010\u0018\"\u0004\bA\u0010BR0\u0010\"\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u00102\u001a\u0004\bC\u00104\"\u0004\bD\u00106¨\u0006G"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/i;", "", "", "v", "", "index", "w", "", "", "m", "list", "Lkotlin/d1;", "x", "", "a", "b", "()Ljava/lang/Boolean;", "c", "d", "e", "f", "g", "", "h", "()Ljava/lang/Byte;", "i", "mode", "enable", "dailyOffTime", "enableWorkday", "workdayOffTime", "enableWeekend", "weekendOffTime", "enableCustomDay", "customOffTime", "j", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Byte;Ljava/util/List;)Lcom/tplink/apps/data/parentalcontrols/athome/model/i;", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "s", "()Ljava/lang/String;", "E", "(Ljava/lang/String;)V", "Ljava/lang/Boolean;", "o", "A", "(Ljava/lang/Boolean;)V", "Ljava/util/List;", "n", "()Ljava/util/List;", "z", "(Ljava/util/List;)V", "r", "D", "u", "G", "q", "C", "t", "F", "Ljava/lang/Byte;", "p", "B", "(Ljava/lang/Byte;)V", "l", "y", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Byte;Ljava/util/List;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f28755a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Boolean f28756b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private List<Short> f28757c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Boolean f28758d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private List<Short> f28759e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Boolean f28760f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private List<Short> f28761g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Byte f28762h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private List<? extends List<Short>> f28763i;

    @JvmOverloads
    public i() {
        this((String) null, (Boolean) null, (List) null, (Boolean) null, (List) null, (Boolean) null, (List) null, (Byte) null, (List) null, FrameMetricsAggregator.f8108u, (u) null);
    }

    @JvmOverloads
    public i(@Nullable String str) {
        this(str, (Boolean) null, (List) null, (Boolean) null, (List) null, (Boolean) null, (List) null, (Byte) null, (List) null, v.g.f6263r, (u) null);
    }

    @JvmOverloads
    public i(@Nullable String str, @Nullable Boolean bool) {
        this(str, bool, (List) null, (Boolean) null, (List) null, (Boolean) null, (List) null, (Byte) null, (List) null, v.g.f6261p, (u) null);
    }

    @JvmOverloads
    public i(@Nullable String str, @Nullable Boolean bool, @Nullable List<Short> list) {
        this(str, bool, list, (Boolean) null, (List) null, (Boolean) null, (List) null, (Byte) null, (List) null, 504, (u) null);
    }

    @JvmOverloads
    public i(@Nullable String str, @Nullable Boolean bool, @Nullable List<Short> list, @Nullable Boolean bool2) {
        this(str, bool, list, bool2, (List) null, (Boolean) null, (List) null, (Byte) null, (List) null, 496, (u) null);
    }

    @JvmOverloads
    public i(@Nullable String str, @Nullable Boolean bool, @Nullable List<Short> list, @Nullable Boolean bool2, @Nullable List<Short> list2) {
        this(str, bool, list, bool2, list2, (Boolean) null, (List) null, (Byte) null, (List) null, h.G, (u) null);
    }

    @JvmOverloads
    public i(@Nullable String str, @Nullable Boolean bool, @Nullable List<Short> list, @Nullable Boolean bool2, @Nullable List<Short> list2, @Nullable Boolean bool3) {
        this(str, bool, list, bool2, list2, bool3, (List) null, (Byte) null, (List) null, 448, (u) null);
    }

    @JvmOverloads
    public i(@Nullable String str, @Nullable Boolean bool, @Nullable List<Short> list, @Nullable Boolean bool2, @Nullable List<Short> list2, @Nullable Boolean bool3, @Nullable List<Short> list3) {
        this(str, bool, list, bool2, list2, bool3, list3, (Byte) null, (List) null, 384, (u) null);
    }

    @JvmOverloads
    public i(@Nullable String str, @Nullable Boolean bool, @Nullable List<Short> list, @Nullable Boolean bool2, @Nullable List<Short> list2, @Nullable Boolean bool3, @Nullable List<Short> list3, @Nullable Byte b10) {
        this(str, bool, list, bool2, list2, bool3, list3, b10, (List) null, 256, (u) null);
    }

    @JvmOverloads
    public i(@Nullable String str, @Nullable Boolean bool, @Nullable List<Short> list, @Nullable Boolean bool2, @Nullable List<Short> list2, @Nullable Boolean bool3, @Nullable List<Short> list3, @Nullable Byte b10, @Nullable List<? extends List<Short>> list4) {
        this.f28755a = str;
        this.f28756b = bool;
        this.f28757c = list;
        this.f28758d = bool2;
        this.f28759e = list2;
        this.f28760f = bool3;
        this.f28761g = list3;
        this.f28762h = b10;
        this.f28763i = list4;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ i(java.lang.String r11, java.lang.Boolean r12, java.util.List r13, java.lang.Boolean r14, java.util.List r15, java.lang.Boolean r16, java.util.List r17, java.lang.Byte r18, java.util.List r19, int r20, kotlin.jvm.internal.u r21) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.model.i.<init>(java.lang.String, java.lang.Boolean, java.util.List, java.lang.Boolean, java.util.List, java.lang.Boolean, java.util.List, java.lang.Byte, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ i k(i iVar, String str, Boolean bool, List list, Boolean bool2, List list2, Boolean bool3, List list3, Byte b10, List list4, int i10, Object obj) {
        i iVar2 = iVar;
        int i11 = i10;
        return iVar.j((i11 & 1) != 0 ? iVar2.f28755a : str, (i11 & 2) != 0 ? iVar2.f28756b : bool, (i11 & 4) != 0 ? iVar2.f28757c : list, (i11 & 8) != 0 ? iVar2.f28758d : bool2, (i11 & 16) != 0 ? iVar2.f28759e : list2, (i11 & 32) != 0 ? iVar2.f28760f : bool3, (i11 & 64) != 0 ? iVar2.f28761g : list3, (i11 & 128) != 0 ? iVar2.f28762h : b10, (i11 & 256) != 0 ? iVar2.f28763i : list4);
    }

    public final void A(@Nullable Boolean bool) {
        this.f28756b = bool;
    }

    public final void B(@Nullable Byte b10) {
        this.f28762h = b10;
    }

    public final void C(@Nullable Boolean bool) {
        this.f28760f = bool;
    }

    public final void D(@Nullable Boolean bool) {
        this.f28758d = bool;
    }

    public final void E(@Nullable String str) {
        this.f28755a = str;
    }

    public final void F(@Nullable List<Short> list) {
        this.f28761g = list;
    }

    public final void G(@Nullable List<Short> list) {
        this.f28759e = list;
    }

    @Nullable
    public final String a() {
        return this.f28755a;
    }

    @Nullable
    public final Boolean b() {
        return this.f28756b;
    }

    @Nullable
    public final List<Short> c() {
        return this.f28757c;
    }

    @Nullable
    public final Boolean d() {
        return this.f28758d;
    }

    @Nullable
    public final List<Short> e() {
        return this.f28759e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return f0.g(this.f28755a, iVar.f28755a) && f0.g(this.f28756b, iVar.f28756b) && f0.g(this.f28757c, iVar.f28757c) && f0.g(this.f28758d, iVar.f28758d) && f0.g(this.f28759e, iVar.f28759e) && f0.g(this.f28760f, iVar.f28760f) && f0.g(this.f28761g, iVar.f28761g) && f0.g(this.f28762h, iVar.f28762h) && f0.g(this.f28763i, iVar.f28763i);
    }

    @Nullable
    public final Boolean f() {
        return this.f28760f;
    }

    @Nullable
    public final List<Short> g() {
        return this.f28761g;
    }

    @Nullable
    public final Byte h() {
        return this.f28762h;
    }

    public int hashCode() {
        String str = this.f28755a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.f28756b;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Short> list = this.f28757c;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool2 = this.f28758d;
        int hashCode4 = (hashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<Short> list2 = this.f28759e;
        int hashCode5 = (hashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool3 = this.f28760f;
        int hashCode6 = (hashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        List<Short> list3 = this.f28761g;
        int hashCode7 = (hashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Byte b10 = this.f28762h;
        int hashCode8 = (hashCode7 + (b10 == null ? 0 : b10.hashCode())) * 31;
        List<? extends List<Short>> list4 = this.f28763i;
        if (list4 != null) {
            i10 = list4.hashCode();
        }
        return hashCode8 + i10;
    }

    @Nullable
    public final List<List<Short>> i() {
        return this.f28763i;
    }

    @NotNull
    public final i j(@Nullable String str, @Nullable Boolean bool, @Nullable List<Short> list, @Nullable Boolean bool2, @Nullable List<Short> list2, @Nullable Boolean bool3, @Nullable List<Short> list3, @Nullable Byte b10, @Nullable List<? extends List<Short>> list4) {
        return new i(str, bool, list, bool2, list2, bool3, list3, b10, list4);
    }

    @Nullable
    public final List<List<Short>> l() {
        return this.f28763i;
    }

    @NotNull
    public final List<Short> m(int i10) {
        List<? extends List<Short>> list = this.f28763i;
        if (list != null) {
            f0.m(list);
            if (list.size() > i10) {
                List<? extends List<Short>> list2 = this.f28763i;
                f0.m(list2);
                return (List) list2.get(i10);
            }
        }
        return new ArrayList();
    }

    @Nullable
    public final List<Short> n() {
        return this.f28757c;
    }

    @Nullable
    public final Boolean o() {
        return this.f28756b;
    }

    @Nullable
    public final Byte p() {
        return this.f28762h;
    }

    @Nullable
    public final Boolean q() {
        return this.f28760f;
    }

    @Nullable
    public final Boolean r() {
        return this.f28758d;
    }

    @Nullable
    public final String s() {
        return this.f28755a;
    }

    @Nullable
    public final List<Short> t() {
        return this.f28761g;
    }

    @NotNull
    public String toString() {
        return "ProfileOffTime(mode=" + this.f28755a + ", enable=" + this.f28756b + ", dailyOffTime=" + this.f28757c + ", enableWorkday=" + this.f28758d + ", workdayOffTime=" + this.f28759e + ", enableWeekend=" + this.f28760f + ", weekendOffTime=" + this.f28761g + ", enableCustomDay=" + this.f28762h + ", customOffTime=" + this.f28763i + ')';
    }

    @Nullable
    public final List<Short> u() {
        return this.f28759e;
    }

    public final boolean v() {
        Byte b10 = this.f28762h;
        return (b10 != null ? b10.byteValue() : 0) != 0;
    }

    public final boolean w(int i10) {
        Byte b10 = this.f28762h;
        return (((b10 != null ? b10.byteValue() : 0) >> (6 - i10)) & 1) == 1;
    }

    public final void x(int i10, @NotNull List<Short> list) {
        f0.p(list, "list");
        Collection collection = this.f28763i;
        if (collection == null || collection.isEmpty()) {
            this.f28763i = CollectionsKt__CollectionsKt.s(CollectionsKt__CollectionsKt.M((short) 0, (short) 0, (short) 0, (short) 0, (short) 0, (short) 0), CollectionsKt__CollectionsKt.M((short) 0, (short) 0, (short) 0, (short) 0, (short) 0, (short) 0), CollectionsKt__CollectionsKt.M((short) 0, (short) 0, (short) 0, (short) 0, (short) 0, (short) 0), CollectionsKt__CollectionsKt.M((short) 0, (short) 0, (short) 0, (short) 0, (short) 0, (short) 0), CollectionsKt__CollectionsKt.M((short) 0, (short) 0, (short) 0, (short) 0, (short) 0, (short) 0), CollectionsKt__CollectionsKt.M((short) 0, (short) 0, (short) 0, (short) 0, (short) 0, (short) 0), CollectionsKt__CollectionsKt.M((short) 0, (short) 0, (short) 0, (short) 0, (short) 0, (short) 0));
        }
        List<? extends List<Short>> list2 = this.f28763i;
        f0.n(list2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.collections.List<kotlin.Short>>");
        if (((ArrayList) list2).size() > i10) {
            List<? extends List<Short>> list3 = this.f28763i;
            f0.n(list3, "null cannot be cast to non-null type java.util.ArrayList<kotlin.collections.List<kotlin.Short>>");
            ((ArrayList) list3).set(i10, list);
        }
    }

    public final void y(@Nullable List<? extends List<Short>> list) {
        this.f28763i = list;
    }

    public final void z(@Nullable List<Short> list) {
        this.f28757c = list;
    }
}
