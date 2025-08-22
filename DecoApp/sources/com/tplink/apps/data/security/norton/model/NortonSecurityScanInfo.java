package com.tplink.apps.data.security.norton.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\b\u0018\u00002\u00020\u0001BE\b\u0007\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b?\u0010@J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J \u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0002J \u0010\u000e\u001a\u00020\u000b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\rH\u0002J \u0010\u0010\u001a\u00020\u000b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000fH\u0002J \u0010\u0012\u001a\u00020\u000b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0011H\u0002J \u0010\u0014\u001a\u00020\u000b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0013H\u0002J\u0006\u0010\u0015\u001a\u00020\u000bJ\u0006\u0010\u0016\u001a\u00020\u0002J\u0013\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0002H\u0016J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0013HÆ\u0003JE\u0010%\u001a\u00020\u00002\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\t\u0010'\u001a\u00020&HÖ\u0001J\t\u0010(\u001a\u00020\u0002HÖ\u0001J\u0019\u0010-\u001a\u00020,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0002HÖ\u0001R\u0019\u0010 \u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010!\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u001b\u00102\u001a\u0004\b3\u00104R\u0019\u0010\"\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u001c\u00105\u001a\u0004\b6\u00107R\u0019\u0010#\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u001d\u00108\u001a\u0004\b9\u0010:R\u0019\u0010$\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/tplink/apps/data/security/norton/model/NortonSecurityScanInfo;", "Landroid/os/Parcelable;", "", "p", "E", "G", "o", "n", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityNetworkInfo;", "bean", "otherBean", "", "S", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityPswInfo;", "V", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityTPLinkIdBindInfo;", "Y", "Lcom/tplink/apps/data/security/norton/model/NortonSecurity2FAInfo;", "J", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityLoginInfo;", "L", "X", "H", "", "other", "equals", "hashCode", "b", "c", "d", "f", "i", "nortonSecurityNetworkInfo", "nortonSecurityPswInfo", "nortonSecurityTPLinkIdBindInfo", "nortonSecurity2FAInfo", "nortonSecurityLoginInfo", "k", "", "toString", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "a", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityNetworkInfo;", "u", "()Lcom/tplink/apps/data/security/norton/model/NortonSecurityNetworkInfo;", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityPswInfo;", "v", "()Lcom/tplink/apps/data/security/norton/model/NortonSecurityPswInfo;", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityTPLinkIdBindInfo;", "w", "()Lcom/tplink/apps/data/security/norton/model/NortonSecurityTPLinkIdBindInfo;", "Lcom/tplink/apps/data/security/norton/model/NortonSecurity2FAInfo;", "s", "()Lcom/tplink/apps/data/security/norton/model/NortonSecurity2FAInfo;", "e", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityLoginInfo;", "t", "()Lcom/tplink/apps/data/security/norton/model/NortonSecurityLoginInfo;", "<init>", "(Lcom/tplink/apps/data/security/norton/model/NortonSecurityNetworkInfo;Lcom/tplink/apps/data/security/norton/model/NortonSecurityPswInfo;Lcom/tplink/apps/data/security/norton/model/NortonSecurityTPLinkIdBindInfo;Lcom/tplink/apps/data/security/norton/model/NortonSecurity2FAInfo;Lcom/tplink/apps/data/security/norton/model/NortonSecurityLoginInfo;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class NortonSecurityScanInfo implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<NortonSecurityScanInfo> CREATOR = new a();
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final NortonSecurityNetworkInfo f29173a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final NortonSecurityPswInfo f29174b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final NortonSecurityTPLinkIdBindInfo f29175c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final NortonSecurity2FAInfo f29176d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final NortonSecurityLoginInfo f29177e;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<NortonSecurityScanInfo> {
        @NotNull
        /* renamed from: a */
        public final NortonSecurityScanInfo createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            NortonSecurityLoginInfo nortonSecurityLoginInfo = null;
            NortonSecurityNetworkInfo createFromParcel = parcel.readInt() == 0 ? null : NortonSecurityNetworkInfo.CREATOR.createFromParcel(parcel);
            NortonSecurityPswInfo createFromParcel2 = parcel.readInt() == 0 ? null : NortonSecurityPswInfo.CREATOR.createFromParcel(parcel);
            NortonSecurityTPLinkIdBindInfo createFromParcel3 = parcel.readInt() == 0 ? null : NortonSecurityTPLinkIdBindInfo.CREATOR.createFromParcel(parcel);
            NortonSecurity2FAInfo createFromParcel4 = parcel.readInt() == 0 ? null : NortonSecurity2FAInfo.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                nortonSecurityLoginInfo = NortonSecurityLoginInfo.CREATOR.createFromParcel(parcel);
            }
            return new NortonSecurityScanInfo(createFromParcel, createFromParcel2, createFromParcel3, createFromParcel4, nortonSecurityLoginInfo);
        }

        @NotNull
        /* renamed from: b */
        public final NortonSecurityScanInfo[] newArray(int i10) {
            return new NortonSecurityScanInfo[i10];
        }
    }

    @JvmOverloads
    public NortonSecurityScanInfo() {
        this((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 31, (u) null);
    }

    @JvmOverloads
    public NortonSecurityScanInfo(@Nullable NortonSecurityNetworkInfo nortonSecurityNetworkInfo) {
        this(nortonSecurityNetworkInfo, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 30, (u) null);
    }

    @JvmOverloads
    public NortonSecurityScanInfo(@Nullable NortonSecurityNetworkInfo nortonSecurityNetworkInfo, @Nullable NortonSecurityPswInfo nortonSecurityPswInfo) {
        this(nortonSecurityNetworkInfo, nortonSecurityPswInfo, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 28, (u) null);
    }

    @JvmOverloads
    public NortonSecurityScanInfo(@Nullable NortonSecurityNetworkInfo nortonSecurityNetworkInfo, @Nullable NortonSecurityPswInfo nortonSecurityPswInfo, @Nullable NortonSecurityTPLinkIdBindInfo nortonSecurityTPLinkIdBindInfo) {
        this(nortonSecurityNetworkInfo, nortonSecurityPswInfo, nortonSecurityTPLinkIdBindInfo, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 24, (u) null);
    }

    @JvmOverloads
    public NortonSecurityScanInfo(@Nullable NortonSecurityNetworkInfo nortonSecurityNetworkInfo, @Nullable NortonSecurityPswInfo nortonSecurityPswInfo, @Nullable NortonSecurityTPLinkIdBindInfo nortonSecurityTPLinkIdBindInfo, @Nullable NortonSecurity2FAInfo nortonSecurity2FAInfo) {
        this(nortonSecurityNetworkInfo, nortonSecurityPswInfo, nortonSecurityTPLinkIdBindInfo, nortonSecurity2FAInfo, (NortonSecurityLoginInfo) null, 16, (u) null);
    }

    @JvmOverloads
    public NortonSecurityScanInfo(@Nullable NortonSecurityNetworkInfo nortonSecurityNetworkInfo, @Nullable NortonSecurityPswInfo nortonSecurityPswInfo, @Nullable NortonSecurityTPLinkIdBindInfo nortonSecurityTPLinkIdBindInfo, @Nullable NortonSecurity2FAInfo nortonSecurity2FAInfo, @Nullable NortonSecurityLoginInfo nortonSecurityLoginInfo) {
        this.f29173a = nortonSecurityNetworkInfo;
        this.f29174b = nortonSecurityPswInfo;
        this.f29175c = nortonSecurityTPLinkIdBindInfo;
        this.f29176d = nortonSecurity2FAInfo;
        this.f29177e = nortonSecurityLoginInfo;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ NortonSecurityScanInfo(com.tplink.apps.data.security.norton.model.NortonSecurityNetworkInfo r5, com.tplink.apps.data.security.norton.model.NortonSecurityPswInfo r6, com.tplink.apps.data.security.norton.model.NortonSecurityTPLinkIdBindInfo r7, com.tplink.apps.data.security.norton.model.NortonSecurity2FAInfo r8, com.tplink.apps.data.security.norton.model.NortonSecurityLoginInfo r9, int r10, kotlin.jvm.internal.u r11) {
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
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.norton.model.NortonSecurityScanInfo.<init>(com.tplink.apps.data.security.norton.model.NortonSecurityNetworkInfo, com.tplink.apps.data.security.norton.model.NortonSecurityPswInfo, com.tplink.apps.data.security.norton.model.NortonSecurityTPLinkIdBindInfo, com.tplink.apps.data.security.norton.model.NortonSecurity2FAInfo, com.tplink.apps.data.security.norton.model.NortonSecurityLoginInfo, int, kotlin.jvm.internal.u):void");
    }

    private final int E() {
        List<NetworkPsw> i10;
        NortonSecurityPswInfo nortonSecurityPswInfo = this.f29174b;
        if (nortonSecurityPswInfo == null || (i10 = nortonSecurityPswInfo.i()) == null) {
            return 0;
        }
        return i10.size();
    }

    private final int G() {
        NortonSecurityTPLinkIdBindInfo nortonSecurityTPLinkIdBindInfo = this.f29175c;
        if (nortonSecurityTPLinkIdBindInfo != null) {
            return nortonSecurityTPLinkIdBindInfo.f() ^ true ? 1 : 0;
        }
        return 0;
    }

    private final boolean J(NortonSecurity2FAInfo nortonSecurity2FAInfo, NortonSecurity2FAInfo nortonSecurity2FAInfo2) {
        if (nortonSecurity2FAInfo == null && nortonSecurity2FAInfo2 == null) {
            return true;
        }
        return nortonSecurity2FAInfo != null && nortonSecurity2FAInfo.equals(nortonSecurity2FAInfo2);
    }

    static /* synthetic */ boolean K(NortonSecurityScanInfo nortonSecurityScanInfo, NortonSecurity2FAInfo nortonSecurity2FAInfo, NortonSecurity2FAInfo nortonSecurity2FAInfo2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            nortonSecurity2FAInfo = null;
        }
        if ((i10 & 2) != 0) {
            nortonSecurity2FAInfo2 = null;
        }
        return nortonSecurityScanInfo.J(nortonSecurity2FAInfo, nortonSecurity2FAInfo2);
    }

    private final boolean L(NortonSecurityLoginInfo nortonSecurityLoginInfo, NortonSecurityLoginInfo nortonSecurityLoginInfo2) {
        if (nortonSecurityLoginInfo == null && nortonSecurityLoginInfo2 == null) {
            return true;
        }
        return nortonSecurityLoginInfo != null && nortonSecurityLoginInfo.equals(nortonSecurityLoginInfo2);
    }

    static /* synthetic */ boolean Q(NortonSecurityScanInfo nortonSecurityScanInfo, NortonSecurityLoginInfo nortonSecurityLoginInfo, NortonSecurityLoginInfo nortonSecurityLoginInfo2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            nortonSecurityLoginInfo = null;
        }
        if ((i10 & 2) != 0) {
            nortonSecurityLoginInfo2 = null;
        }
        return nortonSecurityScanInfo.L(nortonSecurityLoginInfo, nortonSecurityLoginInfo2);
    }

    private final boolean S(NortonSecurityNetworkInfo nortonSecurityNetworkInfo, NortonSecurityNetworkInfo nortonSecurityNetworkInfo2) {
        if (nortonSecurityNetworkInfo == null && nortonSecurityNetworkInfo2 == null) {
            return true;
        }
        return nortonSecurityNetworkInfo != null && nortonSecurityNetworkInfo.equals(nortonSecurityNetworkInfo2);
    }

    static /* synthetic */ boolean T(NortonSecurityScanInfo nortonSecurityScanInfo, NortonSecurityNetworkInfo nortonSecurityNetworkInfo, NortonSecurityNetworkInfo nortonSecurityNetworkInfo2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            nortonSecurityNetworkInfo = null;
        }
        if ((i10 & 2) != 0) {
            nortonSecurityNetworkInfo2 = null;
        }
        return nortonSecurityScanInfo.S(nortonSecurityNetworkInfo, nortonSecurityNetworkInfo2);
    }

    private final boolean V(NortonSecurityPswInfo nortonSecurityPswInfo, NortonSecurityPswInfo nortonSecurityPswInfo2) {
        if (nortonSecurityPswInfo == null && nortonSecurityPswInfo2 == null) {
            return true;
        }
        return nortonSecurityPswInfo != null && nortonSecurityPswInfo.equals(nortonSecurityPswInfo2);
    }

    static /* synthetic */ boolean W(NortonSecurityScanInfo nortonSecurityScanInfo, NortonSecurityPswInfo nortonSecurityPswInfo, NortonSecurityPswInfo nortonSecurityPswInfo2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            nortonSecurityPswInfo = null;
        }
        if ((i10 & 2) != 0) {
            nortonSecurityPswInfo2 = null;
        }
        return nortonSecurityScanInfo.V(nortonSecurityPswInfo, nortonSecurityPswInfo2);
    }

    private final boolean Y(NortonSecurityTPLinkIdBindInfo nortonSecurityTPLinkIdBindInfo, NortonSecurityTPLinkIdBindInfo nortonSecurityTPLinkIdBindInfo2) {
        if (nortonSecurityTPLinkIdBindInfo == null && nortonSecurityTPLinkIdBindInfo2 == null) {
            return true;
        }
        return nortonSecurityTPLinkIdBindInfo != null && nortonSecurityTPLinkIdBindInfo.equals(nortonSecurityTPLinkIdBindInfo2);
    }

    static /* synthetic */ boolean Z(NortonSecurityScanInfo nortonSecurityScanInfo, NortonSecurityTPLinkIdBindInfo nortonSecurityTPLinkIdBindInfo, NortonSecurityTPLinkIdBindInfo nortonSecurityTPLinkIdBindInfo2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            nortonSecurityTPLinkIdBindInfo = null;
        }
        if ((i10 & 2) != 0) {
            nortonSecurityTPLinkIdBindInfo2 = null;
        }
        return nortonSecurityScanInfo.Y(nortonSecurityTPLinkIdBindInfo, nortonSecurityTPLinkIdBindInfo2);
    }

    public static /* synthetic */ NortonSecurityScanInfo m(NortonSecurityScanInfo nortonSecurityScanInfo, NortonSecurityNetworkInfo nortonSecurityNetworkInfo, NortonSecurityPswInfo nortonSecurityPswInfo, NortonSecurityTPLinkIdBindInfo nortonSecurityTPLinkIdBindInfo, NortonSecurity2FAInfo nortonSecurity2FAInfo, NortonSecurityLoginInfo nortonSecurityLoginInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            nortonSecurityNetworkInfo = nortonSecurityScanInfo.f29173a;
        }
        if ((i10 & 2) != 0) {
            nortonSecurityPswInfo = nortonSecurityScanInfo.f29174b;
        }
        NortonSecurityPswInfo nortonSecurityPswInfo2 = nortonSecurityPswInfo;
        if ((i10 & 4) != 0) {
            nortonSecurityTPLinkIdBindInfo = nortonSecurityScanInfo.f29175c;
        }
        NortonSecurityTPLinkIdBindInfo nortonSecurityTPLinkIdBindInfo2 = nortonSecurityTPLinkIdBindInfo;
        if ((i10 & 8) != 0) {
            nortonSecurity2FAInfo = nortonSecurityScanInfo.f29176d;
        }
        NortonSecurity2FAInfo nortonSecurity2FAInfo2 = nortonSecurity2FAInfo;
        if ((i10 & 16) != 0) {
            nortonSecurityLoginInfo = nortonSecurityScanInfo.f29177e;
        }
        return nortonSecurityScanInfo.k(nortonSecurityNetworkInfo, nortonSecurityPswInfo2, nortonSecurityTPLinkIdBindInfo2, nortonSecurity2FAInfo2, nortonSecurityLoginInfo);
    }

    private final int n() {
        NortonSecurity2FAInfo nortonSecurity2FAInfo = this.f29176d;
        if (nortonSecurity2FAInfo != null) {
            return nortonSecurity2FAInfo.f() ^ true ? 1 : 0;
        }
        return 0;
    }

    private final int o() {
        NortonSecurityLoginInfo nortonSecurityLoginInfo = this.f29177e;
        if (nortonSecurityLoginInfo == null) {
            return 0;
        }
        if (!nortonSecurityLoginInfo.f()) {
            return 1;
        }
        return n();
    }

    private final int p() {
        List<NetworkEncryption> i10;
        NortonSecurityNetworkInfo nortonSecurityNetworkInfo = this.f29173a;
        if (nortonSecurityNetworkInfo == null || (i10 = nortonSecurityNetworkInfo.i()) == null) {
            return 0;
        }
        return i10.size();
    }

    public final int H() {
        int i10 = 0;
        int i11 = (p() >= 1 ? 1 : 0) + 0;
        if (E() >= 1) {
            i10 = 1;
        }
        return i11 + i10 + G() + o();
    }

    public final boolean X() {
        return (this.f29173a == null && this.f29174b == null) && (this.f29175c == null && this.f29176d == null && this.f29177e == null);
    }

    @Nullable
    public final NortonSecurityNetworkInfo b() {
        return this.f29173a;
    }

    @Nullable
    public final NortonSecurityPswInfo c() {
        return this.f29174b;
    }

    @Nullable
    public final NortonSecurityTPLinkIdBindInfo d() {
        return this.f29175c;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f0.g(obj.getClass(), NortonSecurityScanInfo.class)) {
            NortonSecurityScanInfo nortonSecurityScanInfo = obj instanceof NortonSecurityScanInfo ? (NortonSecurityScanInfo) obj : null;
            if (nortonSecurityScanInfo != null) {
                return S(this.f29173a, nortonSecurityScanInfo.f29173a) && V(this.f29174b, nortonSecurityScanInfo.f29174b) && Y(this.f29175c, nortonSecurityScanInfo.f29175c) && J(this.f29176d, nortonSecurityScanInfo.f29176d) && L(this.f29177e, nortonSecurityScanInfo.f29177e);
            }
        }
        return false;
    }

    @Nullable
    public final NortonSecurity2FAInfo f() {
        return this.f29176d;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.f29173a, this.f29174b, this.f29175c, this.f29176d, this.f29177e});
    }

    @Nullable
    public final NortonSecurityLoginInfo i() {
        return this.f29177e;
    }

    @NotNull
    public final NortonSecurityScanInfo k(@Nullable NortonSecurityNetworkInfo nortonSecurityNetworkInfo, @Nullable NortonSecurityPswInfo nortonSecurityPswInfo, @Nullable NortonSecurityTPLinkIdBindInfo nortonSecurityTPLinkIdBindInfo, @Nullable NortonSecurity2FAInfo nortonSecurity2FAInfo, @Nullable NortonSecurityLoginInfo nortonSecurityLoginInfo) {
        return new NortonSecurityScanInfo(nortonSecurityNetworkInfo, nortonSecurityPswInfo, nortonSecurityTPLinkIdBindInfo, nortonSecurity2FAInfo, nortonSecurityLoginInfo);
    }

    @Nullable
    public final NortonSecurity2FAInfo s() {
        return this.f29176d;
    }

    @Nullable
    public final NortonSecurityLoginInfo t() {
        return this.f29177e;
    }

    @NotNull
    public String toString() {
        return "NortonSecurityScanInfo(nortonSecurityNetworkInfo=" + this.f29173a + ", nortonSecurityPswInfo=" + this.f29174b + ", nortonSecurityTPLinkIdBindInfo=" + this.f29175c + ", nortonSecurity2FAInfo=" + this.f29176d + ", nortonSecurityLoginInfo=" + this.f29177e + ')';
    }

    @Nullable
    public final NortonSecurityNetworkInfo u() {
        return this.f29173a;
    }

    @Nullable
    public final NortonSecurityPswInfo v() {
        return this.f29174b;
    }

    @Nullable
    public final NortonSecurityTPLinkIdBindInfo w() {
        return this.f29175c;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        NortonSecurityNetworkInfo nortonSecurityNetworkInfo = this.f29173a;
        if (nortonSecurityNetworkInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            nortonSecurityNetworkInfo.writeToParcel(parcel, i10);
        }
        NortonSecurityPswInfo nortonSecurityPswInfo = this.f29174b;
        if (nortonSecurityPswInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            nortonSecurityPswInfo.writeToParcel(parcel, i10);
        }
        NortonSecurityTPLinkIdBindInfo nortonSecurityTPLinkIdBindInfo = this.f29175c;
        if (nortonSecurityTPLinkIdBindInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            nortonSecurityTPLinkIdBindInfo.writeToParcel(parcel, i10);
        }
        NortonSecurity2FAInfo nortonSecurity2FAInfo = this.f29176d;
        if (nortonSecurity2FAInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            nortonSecurity2FAInfo.writeToParcel(parcel, i10);
        }
        NortonSecurityLoginInfo nortonSecurityLoginInfo = this.f29177e;
        if (nortonSecurityLoginInfo == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        nortonSecurityLoginInfo.writeToParcel(parcel, i10);
    }
}
