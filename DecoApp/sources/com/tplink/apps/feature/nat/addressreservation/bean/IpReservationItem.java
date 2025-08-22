package com.tplink.apps.feature.nat.addressreservation.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.c;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0002B}\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bM\u0010NB\u001b\b\u0016\u0012\u0006\u0010P\u001a\u00020O\u0012\b\u0010R\u001a\u0004\u0018\u00010Q¢\u0006\u0004\bM\u0010SJ\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000H\u0002J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u000e\u001a\u00020\rHÆ\u0003J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0001\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001J\u0013\u0010\"\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010#\u001a\u00020\u0004HÖ\u0001J\u0019\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0004HÖ\u0001R$\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R$\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010*\u001a\u0004\b2\u0010,\"\u0004\b3\u0010.R$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b4\u0010*\u001a\u0004\b5\u0010,\"\u0004\b6\u0010.R$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b7\u0010*\u001a\u0004\b8\u0010,\"\u0004\b9\u0010.R$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b:\u0010*\u001a\u0004\b;\u0010,\"\u0004\b<\u0010.R\"\u0010\u0019\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010\u001a\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\b>\u0010\u0010\"\u0004\bE\u0010FR$\u0010\u001b\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bG\u0010D\u001a\u0004\bH\u0010\u0010\"\u0004\bI\u0010FR$\u0010\u001c\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bJ\u0010D\u001a\u0004\bK\u0010\u0010\"\u0004\bL\u0010F¨\u0006T"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/bean/IpReservationItem;", "Landroid/os/Parcelable;", "", "other", "", "c", "", "k", "p", "s", "t", "u", "v", "", "w", "E", "()Ljava/lang/Boolean;", "G", "m", "ip", "mac", "key", "displayMac", "clientName", "clientType", "isOnline", "isTop", "isBottom", "isMiddle", "H", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/tplink/apps/feature/nat/addressreservation/bean/IpReservationItem;", "toString", "hashCode", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "a", "Ljava/lang/String;", "S", "()Ljava/lang/String;", "e0", "(Ljava/lang/String;)V", "b", "V", "g0", "T", "f0", "d", "Q", "d0", "e", "K", "b0", "f", "L", "c0", "g", "Z", "Y", "()Z", "i0", "(Z)V", "h", "Ljava/lang/Boolean;", "j0", "(Ljava/lang/Boolean;)V", "i", "W", "a0", "j", "X", "h0", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Ls5/c;", "reservationBean", "Ls5/a;", "clientBean", "(Ls5/c;Ls5/a;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class IpReservationItem implements Parcelable, Comparable<IpReservationItem> {
    @NotNull
    public static final Parcelable.Creator<IpReservationItem> CREATOR = new a();
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f32351a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f32352b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f32353c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f32354d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f32355e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f32356f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f32357g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Boolean f32358h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private Boolean f32359i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private Boolean f32360j;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<IpReservationItem> {
        @NotNull
        /* renamed from: a */
        public final IpReservationItem createFromParcel(@NotNull Parcel parcel) {
            Boolean bool;
            Boolean bool2;
            f0.p(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            boolean z10 = true;
            boolean z11 = parcel.readInt() != 0;
            Boolean bool3 = null;
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                bool2 = null;
            } else {
                bool2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z10 = false;
                }
                bool3 = Boolean.valueOf(z10);
            }
            return new IpReservationItem(readString, readString2, readString3, readString4, readString5, readString6, z11, bool, bool2, bool3);
        }

        @NotNull
        /* renamed from: b */
        public final IpReservationItem[] newArray(int i10) {
            return new IpReservationItem[i10];
        }
    }

    public IpReservationItem() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (Boolean) null, (Boolean) null, (Boolean) null, org.apache.commons.net.bsd.a.A, (u) null);
    }

    public IpReservationItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, boolean z10, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        this.f32351a = str;
        this.f32352b = str2;
        this.f32353c = str3;
        this.f32354d = str4;
        this.f32355e = str5;
        this.f32356f = str6;
        this.f32357g = z10;
        this.f32358h = bool;
        this.f32359i = bool2;
        this.f32360j = bool3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ IpReservationItem(java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, boolean r18, java.lang.Boolean r19, java.lang.Boolean r20, java.lang.Boolean r21, int r22, kotlin.jvm.internal.u r23) {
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
            r8 = 0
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, int, kotlin.jvm.internal.u):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public IpReservationItem(@NotNull c cVar, @Nullable s5.a aVar) {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (Boolean) null, (Boolean) null, (Boolean) null, org.apache.commons.net.bsd.a.A, (u) null);
        f0.p(cVar, "reservationBean");
        this.f32351a = cVar.i();
        this.f32352b = cVar.k();
        this.f32353c = cVar.j();
        if (aVar != null) {
            this.f32354d = aVar.k();
            this.f32355e = aVar.l();
            this.f32356f = aVar.i();
            return;
        }
        this.f32355e = cVar.l();
        this.f32354d = this.f32352b;
    }

    public static /* synthetic */ IpReservationItem J(IpReservationItem ipReservationItem, String str, String str2, String str3, String str4, String str5, String str6, boolean z10, Boolean bool, Boolean bool2, Boolean bool3, int i10, Object obj) {
        IpReservationItem ipReservationItem2 = ipReservationItem;
        int i11 = i10;
        return ipReservationItem.H((i11 & 1) != 0 ? ipReservationItem2.f32351a : str, (i11 & 2) != 0 ? ipReservationItem2.f32352b : str2, (i11 & 4) != 0 ? ipReservationItem2.f32353c : str3, (i11 & 8) != 0 ? ipReservationItem2.f32354d : str4, (i11 & 16) != 0 ? ipReservationItem2.f32355e : str5, (i11 & 32) != 0 ? ipReservationItem2.f32356f : str6, (i11 & 64) != 0 ? ipReservationItem2.f32357g : z10, (i11 & 128) != 0 ? ipReservationItem2.f32358h : bool, (i11 & 256) != 0 ? ipReservationItem2.f32359i : bool2, (i11 & 512) != 0 ? ipReservationItem2.f32360j : bool3);
    }

    @Nullable
    public final Boolean E() {
        return this.f32358h;
    }

    @Nullable
    public final Boolean G() {
        return this.f32359i;
    }

    @NotNull
    public final IpReservationItem H(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, boolean z10, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        return new IpReservationItem(str, str2, str3, str4, str5, str6, z10, bool, bool2, bool3);
    }

    @Nullable
    public final String K() {
        return this.f32355e;
    }

    @Nullable
    public final String L() {
        return this.f32356f;
    }

    @Nullable
    public final String Q() {
        return this.f32354d;
    }

    @Nullable
    public final String S() {
        return this.f32351a;
    }

    @Nullable
    public final String T() {
        return this.f32353c;
    }

    @Nullable
    public final String V() {
        return this.f32352b;
    }

    @Nullable
    public final Boolean W() {
        return this.f32359i;
    }

    @Nullable
    public final Boolean X() {
        return this.f32360j;
    }

    public final boolean Y() {
        return this.f32357g;
    }

    @Nullable
    public final Boolean Z() {
        return this.f32358h;
    }

    public final void a0(@Nullable Boolean bool) {
        this.f32359i = bool;
    }

    public final void b0(@Nullable String str) {
        this.f32355e = str;
    }

    /* renamed from: c */
    public int compareTo(@Nullable IpReservationItem ipReservationItem) {
        if (ipReservationItem == null) {
            return -1;
        }
        String str = this.f32355e;
        if (str == null && ipReservationItem.f32355e == null) {
            return 0;
        }
        if (ipReservationItem.f32355e == null) {
            return -1;
        }
        if (str == null) {
            return 1;
        }
        f0.m(str);
        String str2 = ipReservationItem.f32355e;
        f0.m(str2);
        return u.r1(str, str2, true);
    }

    public final void c0(@Nullable String str) {
        this.f32356f = str;
    }

    public final void d0(@Nullable String str) {
        this.f32354d = str;
    }

    public int describeContents() {
        return 0;
    }

    public final void e0(@Nullable String str) {
        this.f32351a = str;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IpReservationItem)) {
            return false;
        }
        IpReservationItem ipReservationItem = (IpReservationItem) obj;
        return f0.g(this.f32351a, ipReservationItem.f32351a) && f0.g(this.f32352b, ipReservationItem.f32352b) && f0.g(this.f32353c, ipReservationItem.f32353c) && f0.g(this.f32354d, ipReservationItem.f32354d) && f0.g(this.f32355e, ipReservationItem.f32355e) && f0.g(this.f32356f, ipReservationItem.f32356f) && this.f32357g == ipReservationItem.f32357g && f0.g(this.f32358h, ipReservationItem.f32358h) && f0.g(this.f32359i, ipReservationItem.f32359i) && f0.g(this.f32360j, ipReservationItem.f32360j);
    }

    public final void f0(@Nullable String str) {
        this.f32353c = str;
    }

    public final void g0(@Nullable String str) {
        this.f32352b = str;
    }

    public final void h0(@Nullable Boolean bool) {
        this.f32360j = bool;
    }

    public int hashCode() {
        String str = this.f32351a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f32352b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f32353c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f32354d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f32355e;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f32356f;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        boolean z10 = this.f32357g;
        if (z10) {
            z10 = true;
        }
        int i11 = (hashCode6 + (z10 ? 1 : 0)) * 31;
        Boolean bool = this.f32358h;
        int hashCode7 = (i11 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f32359i;
        int hashCode8 = (hashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f32360j;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return hashCode8 + i10;
    }

    public final void i0(boolean z10) {
        this.f32357g = z10;
    }

    public final void j0(@Nullable Boolean bool) {
        this.f32358h = bool;
    }

    @Nullable
    public final String k() {
        return this.f32351a;
    }

    @Nullable
    public final Boolean m() {
        return this.f32360j;
    }

    @Nullable
    public final String p() {
        return this.f32352b;
    }

    @Nullable
    public final String s() {
        return this.f32353c;
    }

    @Nullable
    public final String t() {
        return this.f32354d;
    }

    @NotNull
    public String toString() {
        return "IpReservationItem(ip=" + this.f32351a + ", mac=" + this.f32352b + ", key=" + this.f32353c + ", displayMac=" + this.f32354d + ", clientName=" + this.f32355e + ", clientType=" + this.f32356f + ", isOnline=" + this.f32357g + ", isTop=" + this.f32358h + ", isBottom=" + this.f32359i + ", isMiddle=" + this.f32360j + ')';
    }

    @Nullable
    public final String u() {
        return this.f32355e;
    }

    @Nullable
    public final String v() {
        return this.f32356f;
    }

    public final boolean w() {
        return this.f32357g;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeString(this.f32351a);
        parcel.writeString(this.f32352b);
        parcel.writeString(this.f32353c);
        parcel.writeString(this.f32354d);
        parcel.writeString(this.f32355e);
        parcel.writeString(this.f32356f);
        parcel.writeInt(this.f32357g ? 1 : 0);
        Boolean bool = this.f32358h;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.f32359i;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.f32360j;
        if (bool3 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(bool3.booleanValue() ? 1 : 0);
    }
}
