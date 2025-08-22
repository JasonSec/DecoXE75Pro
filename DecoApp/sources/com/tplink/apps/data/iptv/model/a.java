package com.tplink.apps.data.iptv.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\bQ\b\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\b\u0002\u0010\u001e\u001a\u00020\f\u0012\b\b\u0002\u0010\u001f\u001a\u00020\f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\u0004\b[\u0010\\J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\t\u0010\r\u001a\u00020\fHÆ\u0003J\t\u0010\u000e\u001a\u00020\fHÆ\u0003J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\bJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\bJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\bJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\bJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\bJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\bJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\bJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tHÆ\u0003JØ\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u001f\u001a\u00020\f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b)\u0010*J\t\u0010+\u001a\u00020\u0002HÖ\u0001J\t\u0010,\u001a\u00020\fHÖ\u0001J\u0013\u0010.\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010/\u001a\u0004\b4\u00101\"\u0004\b5\u00103R$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010/\u001a\u0004\b6\u00101\"\u0004\b7\u00103R$\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u00108\u001a\u0004\b9\u0010\b\"\u0004\b:\u0010;R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u001e\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010A\u001a\u0004\bB\u0010C\"\u0004\bA\u0010DR\"\u0010\u001f\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010A\u001a\u0004\bE\u0010C\"\u0004\bF\u0010DR$\u0010 \u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u00108\u001a\u0004\bG\u0010\b\"\u0004\bH\u0010;R$\u0010!\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u00108\u001a\u0004\bI\u0010\b\"\u0004\bJ\u0010;R$\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u00108\u001a\u0004\bK\u0010\b\"\u0004\bL\u0010;R$\u0010#\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u00108\u001a\u0004\bM\u0010\b\"\u0004\bN\u0010;R$\u0010$\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u00108\u001a\u0004\bO\u0010\b\"\u0004\bP\u0010;R$\u0010%\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u00108\u001a\u0004\bQ\u0010\b\"\u0004\bR\u0010;R$\u0010&\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u00108\u001a\u0004\bS\u0010\b\"\u0004\bT\u0010;R$\u0010'\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010U\u001a\u0004\bV\u0010\u0017\"\u0004\bW\u0010XR*\u0010(\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010<\u001a\u0004\bY\u0010>\"\u0004\bZ\u0010@¨\u0006]"}, d2 = {"Lcom/tplink/apps/data/iptv/model/a;", "", "", "a", "i", "j", "", "k", "()Ljava/lang/Boolean;", "", "Lcom/tplink/apps/data/iptv/model/PortItem;", "l", "", "m", "n", "o", "p", "b", "c", "d", "e", "f", "g", "()Ljava/lang/Integer;", "h", "name", "mac", "id", "online", "portList", "categoryImageResource", "portImageResource", "isGatewayDevice", "isInetAvailable", "isWanIPErrorWithISP", "isMainDevice", "isLteBackupOnline", "isNrBackupOnline", "isGroupStatusConnected", "deviceComboPortIndex", "ethernetBackhaulPorts", "q", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;IILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;)Lcom/tplink/apps/data/iptv/model/a;", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "x", "()Ljava/lang/String;", "S", "(Ljava/lang/String;)V", "w", "Q", "v", "N", "Ljava/lang/Boolean;", "y", "U", "(Ljava/lang/Boolean;)V", "Ljava/util/List;", "A", "()Ljava/util/List;", "W", "(Ljava/util/List;)V", "I", "s", "()I", "(I)V", "z", "V", "B", "L", "D", "O", "H", "X", "F", "R", "E", "P", "G", "T", "C", "M", "Ljava/lang/Integer;", "t", "J", "(Ljava/lang/Integer;)V", "u", "K", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;IILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;)V", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f28515a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f28516b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f28517c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Boolean f28518d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private List<PortItem> f28519e;

    /* renamed from: f  reason: collision with root package name */
    private int f28520f;

    /* renamed from: g  reason: collision with root package name */
    private int f28521g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Boolean f28522h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private Boolean f28523i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private Boolean f28524j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private Boolean f28525k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private Boolean f28526l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private Boolean f28527m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private Boolean f28528n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private Integer f28529o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private List<Integer> f28530p;

    public a() {
        this((String) null, (String) null, (String) null, (Boolean) null, (List) null, 0, 0, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (List) null, 65535, (u) null);
    }

    public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable List<PortItem> list, int i10, int i11, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable Boolean bool7, @Nullable Boolean bool8, @Nullable Integer num, @Nullable List<Integer> list2) {
        this.f28515a = str;
        this.f28516b = str2;
        this.f28517c = str3;
        this.f28518d = bool;
        this.f28519e = list;
        this.f28520f = i10;
        this.f28521g = i11;
        this.f28522h = bool2;
        this.f28523i = bool3;
        this.f28524j = bool4;
        this.f28525k = bool5;
        this.f28526l = bool6;
        this.f28527m = bool7;
        this.f28528n = bool8;
        this.f28529o = num;
        this.f28530p = list2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.Boolean r21, java.util.List r22, int r23, int r24, java.lang.Boolean r25, java.lang.Boolean r26, java.lang.Boolean r27, java.lang.Boolean r28, java.lang.Boolean r29, java.lang.Boolean r30, java.lang.Boolean r31, java.lang.Integer r32, java.util.List r33, int r34, kotlin.jvm.internal.u r35) {
        /*
            r17 = this;
            r0 = r34
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r18
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r19
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r20
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r21
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r22
        L_0x002a:
            r7 = r0 & 32
            r8 = -1
            if (r7 == 0) goto L_0x0031
            r7 = r8
            goto L_0x0033
        L_0x0031:
            r7 = r23
        L_0x0033:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0038
            goto L_0x003a
        L_0x0038:
            r8 = r24
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0041
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            goto L_0x0043
        L_0x0041:
            r9 = r25
        L_0x0043:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x004a
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            goto L_0x004c
        L_0x004a:
            r10 = r26
        L_0x004c:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0053
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            goto L_0x0055
        L_0x0053:
            r11 = r27
        L_0x0055:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x005c
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            goto L_0x005e
        L_0x005c:
            r12 = r28
        L_0x005e:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0065
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            goto L_0x0067
        L_0x0065:
            r13 = r29
        L_0x0067:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x006e
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            goto L_0x0070
        L_0x006e:
            r14 = r30
        L_0x0070:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0076
            r15 = 0
            goto L_0x0078
        L_0x0076:
            r15 = r31
        L_0x0078:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x007e
            r2 = 0
            goto L_0x0080
        L_0x007e:
            r2 = r32
        L_0x0080:
            r16 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r16
            if (r0 == 0) goto L_0x0089
            r0 = 0
            goto L_0x008b
        L_0x0089:
            r0 = r33
        L_0x008b:
            r18 = r17
            r19 = r1
            r20 = r3
            r21 = r4
            r22 = r5
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r28 = r11
            r29 = r12
            r30 = r13
            r31 = r14
            r32 = r15
            r33 = r2
            r34 = r0
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.iptv.model.a.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, java.util.List, int, int, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Integer, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ a r(a aVar, String str, String str2, String str3, Boolean bool, List list, int i10, int i11, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Integer num, List list2, int i12, Object obj) {
        a aVar2 = aVar;
        int i13 = i12;
        return aVar.q((i13 & 1) != 0 ? aVar2.f28515a : str, (i13 & 2) != 0 ? aVar2.f28516b : str2, (i13 & 4) != 0 ? aVar2.f28517c : str3, (i13 & 8) != 0 ? aVar2.f28518d : bool, (i13 & 16) != 0 ? aVar2.f28519e : list, (i13 & 32) != 0 ? aVar2.f28520f : i10, (i13 & 64) != 0 ? aVar2.f28521g : i11, (i13 & 128) != 0 ? aVar2.f28522h : bool2, (i13 & 256) != 0 ? aVar2.f28523i : bool3, (i13 & 512) != 0 ? aVar2.f28524j : bool4, (i13 & 1024) != 0 ? aVar2.f28525k : bool5, (i13 & 2048) != 0 ? aVar2.f28526l : bool6, (i13 & 4096) != 0 ? aVar2.f28527m : bool7, (i13 & 8192) != 0 ? aVar2.f28528n : bool8, (i13 & 16384) != 0 ? aVar2.f28529o : num, (i13 & 32768) != 0 ? aVar2.f28530p : list2);
    }

    @Nullable
    public final List<PortItem> A() {
        return this.f28519e;
    }

    @Nullable
    public final Boolean B() {
        return this.f28522h;
    }

    @Nullable
    public final Boolean C() {
        return this.f28528n;
    }

    @Nullable
    public final Boolean D() {
        return this.f28523i;
    }

    @Nullable
    public final Boolean E() {
        return this.f28526l;
    }

    @Nullable
    public final Boolean F() {
        return this.f28525k;
    }

    @Nullable
    public final Boolean G() {
        return this.f28527m;
    }

    @Nullable
    public final Boolean H() {
        return this.f28524j;
    }

    public final void I(int i10) {
        this.f28520f = i10;
    }

    public final void J(@Nullable Integer num) {
        this.f28529o = num;
    }

    public final void K(@Nullable List<Integer> list) {
        this.f28530p = list;
    }

    public final void L(@Nullable Boolean bool) {
        this.f28522h = bool;
    }

    public final void M(@Nullable Boolean bool) {
        this.f28528n = bool;
    }

    public final void N(@Nullable String str) {
        this.f28517c = str;
    }

    public final void O(@Nullable Boolean bool) {
        this.f28523i = bool;
    }

    public final void P(@Nullable Boolean bool) {
        this.f28526l = bool;
    }

    public final void Q(@Nullable String str) {
        this.f28516b = str;
    }

    public final void R(@Nullable Boolean bool) {
        this.f28525k = bool;
    }

    public final void S(@Nullable String str) {
        this.f28515a = str;
    }

    public final void T(@Nullable Boolean bool) {
        this.f28527m = bool;
    }

    public final void U(@Nullable Boolean bool) {
        this.f28518d = bool;
    }

    public final void V(int i10) {
        this.f28521g = i10;
    }

    public final void W(@Nullable List<PortItem> list) {
        this.f28519e = list;
    }

    public final void X(@Nullable Boolean bool) {
        this.f28524j = bool;
    }

    @Nullable
    public final String a() {
        return this.f28515a;
    }

    @Nullable
    public final Boolean b() {
        return this.f28524j;
    }

    @Nullable
    public final Boolean c() {
        return this.f28525k;
    }

    @Nullable
    public final Boolean d() {
        return this.f28526l;
    }

    @Nullable
    public final Boolean e() {
        return this.f28527m;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f28515a, aVar.f28515a) && f0.g(this.f28516b, aVar.f28516b) && f0.g(this.f28517c, aVar.f28517c) && f0.g(this.f28518d, aVar.f28518d) && f0.g(this.f28519e, aVar.f28519e) && this.f28520f == aVar.f28520f && this.f28521g == aVar.f28521g && f0.g(this.f28522h, aVar.f28522h) && f0.g(this.f28523i, aVar.f28523i) && f0.g(this.f28524j, aVar.f28524j) && f0.g(this.f28525k, aVar.f28525k) && f0.g(this.f28526l, aVar.f28526l) && f0.g(this.f28527m, aVar.f28527m) && f0.g(this.f28528n, aVar.f28528n) && f0.g(this.f28529o, aVar.f28529o) && f0.g(this.f28530p, aVar.f28530p);
    }

    @Nullable
    public final Boolean f() {
        return this.f28528n;
    }

    @Nullable
    public final Integer g() {
        return this.f28529o;
    }

    @Nullable
    public final List<Integer> h() {
        return this.f28530p;
    }

    public int hashCode() {
        String str = this.f28515a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f28516b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f28517c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.f28518d;
        int hashCode4 = (hashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<PortItem> list = this.f28519e;
        int hashCode5 = (((((hashCode4 + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.f28520f)) * 31) + Integer.hashCode(this.f28521g)) * 31;
        Boolean bool2 = this.f28522h;
        int hashCode6 = (hashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f28523i;
        int hashCode7 = (hashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.f28524j;
        int hashCode8 = (hashCode7 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.f28525k;
        int hashCode9 = (hashCode8 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.f28526l;
        int hashCode10 = (hashCode9 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.f28527m;
        int hashCode11 = (hashCode10 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.f28528n;
        int hashCode12 = (hashCode11 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Integer num = this.f28529o;
        int hashCode13 = (hashCode12 + (num == null ? 0 : num.hashCode())) * 31;
        List<Integer> list2 = this.f28530p;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return hashCode13 + i10;
    }

    @Nullable
    public final String i() {
        return this.f28516b;
    }

    @Nullable
    public final String j() {
        return this.f28517c;
    }

    @Nullable
    public final Boolean k() {
        return this.f28518d;
    }

    @Nullable
    public final List<PortItem> l() {
        return this.f28519e;
    }

    public final int m() {
        return this.f28520f;
    }

    public final int n() {
        return this.f28521g;
    }

    @Nullable
    public final Boolean o() {
        return this.f28522h;
    }

    @Nullable
    public final Boolean p() {
        return this.f28523i;
    }

    @NotNull
    public final a q(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable List<PortItem> list, int i10, int i11, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable Boolean bool7, @Nullable Boolean bool8, @Nullable Integer num, @Nullable List<Integer> list2) {
        return new a(str, str2, str3, bool, list, i10, i11, bool2, bool3, bool4, bool5, bool6, bool7, bool8, num, list2);
    }

    public final int s() {
        return this.f28520f;
    }

    @Nullable
    public final Integer t() {
        return this.f28529o;
    }

    @NotNull
    public String toString() {
        return "IPTVPortDeviceItem(name=" + this.f28515a + ", mac=" + this.f28516b + ", id=" + this.f28517c + ", online=" + this.f28518d + ", portList=" + this.f28519e + ", categoryImageResource=" + this.f28520f + ", portImageResource=" + this.f28521g + ", isGatewayDevice=" + this.f28522h + ", isInetAvailable=" + this.f28523i + ", isWanIPErrorWithISP=" + this.f28524j + ", isMainDevice=" + this.f28525k + ", isLteBackupOnline=" + this.f28526l + ", isNrBackupOnline=" + this.f28527m + ", isGroupStatusConnected=" + this.f28528n + ", deviceComboPortIndex=" + this.f28529o + ", ethernetBackhaulPorts=" + this.f28530p + ')';
    }

    @Nullable
    public final List<Integer> u() {
        return this.f28530p;
    }

    @Nullable
    public final String v() {
        return this.f28517c;
    }

    @Nullable
    public final String w() {
        return this.f28516b;
    }

    @Nullable
    public final String x() {
        return this.f28515a;
    }

    @Nullable
    public final Boolean y() {
        return this.f28518d;
    }

    public final int z() {
        return this.f28521g;
    }
}
