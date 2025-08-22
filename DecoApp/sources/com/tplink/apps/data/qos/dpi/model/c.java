package com.tplink.apps.data.qos.dpi.model;

import com.tplink.tpm5.component.appwidget.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tl.y;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b)\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0001\b\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\bL\u0010MJ\u0011\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H\u0002J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0012\u0010\f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\f\u0010\tJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÆ\u0003J \u0001\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0004\b!\u0010\"J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\u0013\u0010&\u001a\u00020\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010%HÖ\u0003R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b(\u0010)R$\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\t\"\u0004\b-\u0010.R$\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010'\u001a\u0004\b/\u0010)\"\u0004\b0\u00101R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b2\u0010'\u001a\u0004\b3\u0010)R$\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010+\u001a\u0004\b4\u0010\t\"\u0004\b5\u0010.R$\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u000e\"\u0004\b9\u0010:R$\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010'\u001a\u0004\b;\u0010)\"\u0004\b<\u00101R$\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010+\u001a\u0004\b=\u0010\t\"\u0004\b>\u0010.R*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010@\u001a\u0004\bE\u0010B\"\u0004\bF\u0010DR$\u0010 \u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006N"}, d2 = {"Lcom/tplink/apps/data/qos/dpi/model/c;", "", "other", "", "a", "", "c", "", "h", "()Ljava/lang/Boolean;", "j", "k", "l", "m", "()Ljava/lang/Integer;", "p", "q", "", "r", "e", "Lcom/tplink/apps/data/qos/dpi/model/e;", "g", "id", "selected", "name", "mode", "isSpeedUpMode", "priority", "icon", "isAllAppApply", "categoryList", "appList", "speedUpApps", "s", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lcom/tplink/apps/data/qos/dpi/model/e;)Lcom/tplink/apps/data/qos/dpi/model/c;", "toString", "hashCode", "", "equals", "Ljava/lang/String;", "x", "()Ljava/lang/String;", "b", "Ljava/lang/Boolean;", "A", "K", "(Ljava/lang/Boolean;)V", "getName", "I", "(Ljava/lang/String;)V", "d", "y", "D", "M", "f", "Ljava/lang/Integer;", "z", "J", "(Ljava/lang/Integer;)V", "w", "H", "C", "E", "i", "Ljava/util/List;", "v", "()Ljava/util/List;", "G", "(Ljava/util/List;)V", "u", "F", "Lcom/tplink/apps/data/qos/dpi/model/e;", "B", "()Lcom/tplink/apps/data/qos/dpi/model/e;", "L", "(Lcom/tplink/apps/data/qos/dpi/model/e;)V", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lcom/tplink/apps/data/qos/dpi/model/e;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class c implements Comparable<c> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f28951a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Boolean f28952b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f28953c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f28954d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Boolean f28955e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Integer f28956f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f28957g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Boolean f28958h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private List<String> f28959i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private List<String> f28960j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private e f28961k;

    @JvmOverloads
    public c() {
        this((String) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Integer) null, (String) null, (Boolean) null, (List) null, (List) null, (e) null, 2047, (u) null);
    }

    @JvmOverloads
    public c(@Nullable String str) {
        this(str, (Boolean) null, (String) null, (String) null, (Boolean) null, (Integer) null, (String) null, (Boolean) null, (List) null, (List) null, (e) null, 2046, (u) null);
    }

    @JvmOverloads
    public c(@Nullable String str, @Nullable Boolean bool) {
        this(str, bool, (String) null, (String) null, (Boolean) null, (Integer) null, (String) null, (Boolean) null, (List) null, (List) null, (e) null, 2044, (u) null);
    }

    @JvmOverloads
    public c(@Nullable String str, @Nullable Boolean bool, @Nullable String str2) {
        this(str, bool, str2, (String) null, (Boolean) null, (Integer) null, (String) null, (Boolean) null, (List) null, (List) null, (e) null, 2040, (u) null);
    }

    @JvmOverloads
    public c(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3) {
        this(str, bool, str2, str3, (Boolean) null, (Integer) null, (String) null, (Boolean) null, (List) null, (List) null, (e) null, 2032, (u) null);
    }

    @JvmOverloads
    public c(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool2) {
        this(str, bool, str2, str3, bool2, (Integer) null, (String) null, (Boolean) null, (List) null, (List) null, (e) null, i.F, (u) null);
    }

    @JvmOverloads
    public c(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool2, @Nullable Integer num) {
        this(str, bool, str2, str3, bool2, num, (String) null, (Boolean) null, (List) null, (List) null, (e) null, 1984, (u) null);
    }

    @JvmOverloads
    public c(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool2, @Nullable Integer num, @Nullable String str4) {
        this(str, bool, str2, str3, bool2, num, str4, (Boolean) null, (List) null, (List) null, (e) null, 1920, (u) null);
    }

    @JvmOverloads
    public c(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool2, @Nullable Integer num, @Nullable String str4, @Nullable Boolean bool3) {
        this(str, bool, str2, str3, bool2, num, str4, bool3, (List) null, (List) null, (e) null, 1792, (u) null);
    }

    @JvmOverloads
    public c(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool2, @Nullable Integer num, @Nullable String str4, @Nullable Boolean bool3, @Nullable List<String> list) {
        this(str, bool, str2, str3, bool2, num, str4, bool3, list, (List) null, (e) null, y.f98327cd, (u) null);
    }

    @JvmOverloads
    public c(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool2, @Nullable Integer num, @Nullable String str4, @Nullable Boolean bool3, @Nullable List<String> list, @Nullable List<String> list2) {
        this(str, bool, str2, str3, bool2, num, str4, bool3, list, list2, (e) null, 1024, (u) null);
    }

    @JvmOverloads
    public c(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool2, @Nullable Integer num, @Nullable String str4, @Nullable Boolean bool3, @Nullable List<String> list, @Nullable List<String> list2, @Nullable e eVar) {
        this.f28951a = str;
        this.f28952b = bool;
        this.f28953c = str2;
        this.f28954d = str3;
        this.f28955e = bool2;
        this.f28956f = num;
        this.f28957g = str4;
        this.f28958h = bool3;
        this.f28959i = list;
        this.f28960j = list2;
        this.f28961k = eVar;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ c(java.lang.String r13, java.lang.Boolean r14, java.lang.String r15, java.lang.String r16, java.lang.Boolean r17, java.lang.Integer r18, java.lang.String r19, java.lang.Boolean r20, java.util.List r21, java.util.List r22, com.tplink.apps.data.qos.dpi.model.e r23, int r24, kotlin.jvm.internal.u r25) {
        /*
            r12 = this;
            r0 = r24
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r13
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r14
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r15
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x0020
        L_0x001e:
            r5 = r16
        L_0x0020:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0026
            r6 = r2
            goto L_0x0028
        L_0x0026:
            r6 = r17
        L_0x0028:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002e
            r7 = r2
            goto L_0x0030
        L_0x002e:
            r7 = r18
        L_0x0030:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0036
            r8 = r2
            goto L_0x0038
        L_0x0036:
            r8 = r19
        L_0x0038:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003e
            r9 = r2
            goto L_0x0040
        L_0x003e:
            r9 = r20
        L_0x0040:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0046
            r10 = r2
            goto L_0x0048
        L_0x0046:
            r10 = r21
        L_0x0048:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x004e
            r11 = r2
            goto L_0x0050
        L_0x004e:
            r11 = r22
        L_0x0050:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0055
            goto L_0x0057
        L_0x0055:
            r2 = r23
        L_0x0057:
            r13 = r12
            r14 = r1
            r15 = r3
            r16 = r4
            r17 = r5
            r18 = r6
            r19 = r7
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r2
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.qos.dpi.model.c.<init>(java.lang.String, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.String, java.lang.Boolean, java.util.List, java.util.List, com.tplink.apps.data.qos.dpi.model.e, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ c t(c cVar, String str, Boolean bool, String str2, String str3, Boolean bool2, Integer num, String str4, Boolean bool3, List list, List list2, e eVar, int i10, Object obj) {
        c cVar2 = cVar;
        int i11 = i10;
        return cVar.s((i11 & 1) != 0 ? cVar2.f28951a : str, (i11 & 2) != 0 ? cVar2.f28952b : bool, (i11 & 4) != 0 ? cVar2.f28953c : str2, (i11 & 8) != 0 ? cVar2.f28954d : str3, (i11 & 16) != 0 ? cVar2.f28955e : bool2, (i11 & 32) != 0 ? cVar2.f28956f : num, (i11 & 64) != 0 ? cVar2.f28957g : str4, (i11 & 128) != 0 ? cVar2.f28958h : bool3, (i11 & 256) != 0 ? cVar2.f28959i : list, (i11 & 512) != 0 ? cVar2.f28960j : list2, (i11 & 1024) != 0 ? cVar2.f28961k : eVar);
    }

    @Nullable
    public final Boolean A() {
        return this.f28952b;
    }

    @Nullable
    public final e B() {
        return this.f28961k;
    }

    @Nullable
    public final Boolean C() {
        return this.f28958h;
    }

    @Nullable
    public final Boolean D() {
        return this.f28955e;
    }

    public final void E(@Nullable Boolean bool) {
        this.f28958h = bool;
    }

    public final void F(@Nullable List<String> list) {
        this.f28960j = list;
    }

    public final void G(@Nullable List<String> list) {
        this.f28959i = list;
    }

    public final void H(@Nullable String str) {
        this.f28957g = str;
    }

    public final void I(@Nullable String str) {
        this.f28953c = str;
    }

    public final void J(@Nullable Integer num) {
        this.f28956f = num;
    }

    public final void K(@Nullable Boolean bool) {
        this.f28952b = bool;
    }

    public final void L(@Nullable e eVar) {
        this.f28961k = eVar;
    }

    public final void M(@Nullable Boolean bool) {
        this.f28955e = bool;
    }

    /* renamed from: a */
    public int compareTo(@NotNull c cVar) {
        f0.p(cVar, "other");
        Integer num = this.f28956f;
        if (num == null && cVar.f28956f == null) {
            return 0;
        }
        if (num == null) {
            return 1;
        }
        if (cVar.f28956f == null) {
            return -1;
        }
        f0.m(num);
        int intValue = num.intValue();
        Integer num2 = cVar.f28956f;
        f0.m(num2);
        return f0.t(intValue, num2.intValue());
    }

    @Nullable
    public final String c() {
        return this.f28951a;
    }

    @Nullable
    public final List<String> e() {
        return this.f28960j;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return f0.g(this.f28951a, cVar.f28951a) && f0.g(this.f28952b, cVar.f28952b) && f0.g(this.f28953c, cVar.f28953c) && f0.g(this.f28954d, cVar.f28954d) && f0.g(this.f28955e, cVar.f28955e) && f0.g(this.f28956f, cVar.f28956f) && f0.g(this.f28957g, cVar.f28957g) && f0.g(this.f28958h, cVar.f28958h) && f0.g(this.f28959i, cVar.f28959i) && f0.g(this.f28960j, cVar.f28960j) && f0.g(this.f28961k, cVar.f28961k);
    }

    @Nullable
    public final e g() {
        return this.f28961k;
    }

    @Nullable
    public final String getName() {
        return this.f28953c;
    }

    @Nullable
    public final Boolean h() {
        return this.f28952b;
    }

    public int hashCode() {
        String str = this.f28951a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.f28952b;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.f28953c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f28954d;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool2 = this.f28955e;
        int hashCode5 = (hashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.f28956f;
        int hashCode6 = (hashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.f28957g;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool3 = this.f28958h;
        int hashCode8 = (hashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        List<String> list = this.f28959i;
        int hashCode9 = (hashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.f28960j;
        int hashCode10 = (hashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        e eVar = this.f28961k;
        if (eVar != null) {
            i10 = eVar.hashCode();
        }
        return hashCode10 + i10;
    }

    @Nullable
    public final String j() {
        return this.f28953c;
    }

    @Nullable
    public final String k() {
        return this.f28954d;
    }

    @Nullable
    public final Boolean l() {
        return this.f28955e;
    }

    @Nullable
    public final Integer m() {
        return this.f28956f;
    }

    @Nullable
    public final String p() {
        return this.f28957g;
    }

    @Nullable
    public final Boolean q() {
        return this.f28958h;
    }

    @Nullable
    public final List<String> r() {
        return this.f28959i;
    }

    @NotNull
    public final c s(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool2, @Nullable Integer num, @Nullable String str4, @Nullable Boolean bool3, @Nullable List<String> list, @Nullable List<String> list2, @Nullable e eVar) {
        return new c(str, bool, str2, str3, bool2, num, str4, bool3, list, list2, eVar);
    }

    @NotNull
    public String toString() {
        return "DpiQosScene(id=" + this.f28951a + ", selected=" + this.f28952b + ", name=" + this.f28953c + ", mode=" + this.f28954d + ", isSpeedUpMode=" + this.f28955e + ", priority=" + this.f28956f + ", icon=" + this.f28957g + ", isAllAppApply=" + this.f28958h + ", categoryList=" + this.f28959i + ", appList=" + this.f28960j + ", speedUpApps=" + this.f28961k + ')';
    }

    @Nullable
    public final List<String> u() {
        return this.f28960j;
    }

    @Nullable
    public final List<String> v() {
        return this.f28959i;
    }

    @Nullable
    public final String w() {
        return this.f28957g;
    }

    @Nullable
    public final String x() {
        return this.f28951a;
    }

    @Nullable
    public final String y() {
        return this.f28954d;
    }

    @Nullable
    public final Integer z() {
        return this.f28956f;
    }
}
