package com.tplink.apps.network.matter.bean;

import android.os.Parcel;
import android.os.Parcelable;
import chip.setuppayload.DiscoveryCapability;
import chip.setuppayload.OptionalQRCodeInfo;
import chip.setuppayload.SetupPayload;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \b\b\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0001HB\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\n\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0014¢\u0006\u0004\bE\u0010FJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0005HÆ\u0003J\t\u0010\b\u001a\u00020\u0005HÆ\u0003J\t\u0010\t\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0014HÆ\u0003J\u0001\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\n2\b\b\u0002\u0010\u001b\u001a\u00020\u00052\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u0014HÆ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\u0013\u0010$\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010%\u001a\u00020\u0005HÖ\u0001J\u0019\u0010*\u001a\u00020)2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0005HÖ\u0001R\u0017\u0010\u0016\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010+\u001a\u0004\b.\u0010-R\u0017\u0010\u0018\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010+\u001a\u0004\b/\u0010-R\u0017\u0010\u0019\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010+\u001a\u0004\b0\u0010-R\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001a\u00101\u001a\u0004\b2\u00103R\"\u0010\u001b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010+\u001a\u0004\b4\u0010-\"\u0004\b5\u00106R#\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u001c\u00107\u001a\u0004\b8\u00109R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u001d\u0010:\u001a\u0004\b;\u0010<R$\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0017\u0010\u001f\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001f\u0010B\u001a\u0004\bC\u0010D¨\u0006I"}, d2 = {"Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "toString", "", "component1", "component2", "component3", "component4", "", "component5", "component6", "", "Lcom/tplink/apps/network/matter/bean/IotMatterQrCodeInfo;", "component7", "", "Lchip/setuppayload/DiscoveryCapability;", "component8", "component9", "", "component10", "version", "vendorId", "productId", "discriminator", "setupPinCode", "commissioningFlow", "optionalQrCodeInfoMap", "discoveryCapabilities", "ipAddress", "hasShortDiscriminator", "copy", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "I", "getVersion", "()I", "getVendorId", "getProductId", "getDiscriminator", "J", "getSetupPinCode", "()J", "getCommissioningFlow", "setCommissioningFlow", "(I)V", "Ljava/util/Map;", "getOptionalQrCodeInfoMap", "()Ljava/util/Map;", "Ljava/util/Set;", "getDiscoveryCapabilities", "()Ljava/util/Set;", "Ljava/lang/String;", "getIpAddress", "()Ljava/lang/String;", "setIpAddress", "(Ljava/lang/String;)V", "Z", "getHasShortDiscriminator", "()Z", "<init>", "(IIIIJILjava/util/Map;Ljava/util/Set;Ljava/lang/String;Z)V", "Companion", "a", "matter_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class IotMatterInfoBean implements Parcelable, Serializable {
    @NotNull
    public static final Parcelable.Creator<IotMatterInfoBean> CREATOR = new b();
    @NotNull
    public static final a Companion = new a((u) null);
    private int commissioningFlow;
    @NotNull
    private final Set<DiscoveryCapability> discoveryCapabilities;
    private final int discriminator;
    private final boolean hasShortDiscriminator;
    @Nullable
    private String ipAddress;
    @NotNull
    private final Map<Integer, IotMatterQrCodeInfo> optionalQrCodeInfoMap;
    private final int productId;
    private final long setupPinCode;
    private final int vendorId;
    private final int version;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean$a;", "", "Lchip/setuppayload/SetupPayload;", "setupPayload", "Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "a", "<init>", "()V", "matter_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final IotMatterInfoBean a(@NotNull SetupPayload setupPayload) {
            SetupPayload setupPayload2 = setupPayload;
            f0.p(setupPayload2, "setupPayload");
            int i10 = setupPayload2.version;
            int i11 = setupPayload2.vendorId;
            int i12 = setupPayload2.productId;
            int i13 = setupPayload2.discriminator;
            long j10 = setupPayload2.setupPinCode;
            int i14 = setupPayload2.commissioningFlow;
            Map<Integer, OptionalQRCodeInfo> map = setupPayload2.optionalQRCodeInfo;
            f0.o(map, "setupPayload.optionalQRCodeInfo");
            LinkedHashMap linkedHashMap = new LinkedHashMap(t0.j(map.size()));
            for (Iterator<T> it2 = map.entrySet().iterator(); it2.hasNext(); it2 = it2) {
                Map.Entry entry = (Map.Entry) it2.next();
                Object key = entry.getKey();
                OptionalQRCodeInfo optionalQRCodeInfo = (OptionalQRCodeInfo) entry.getValue();
                int i15 = optionalQRCodeInfo.tag;
                OptionalQRCodeInfo.OptionalQRCodeInfoType optionalQRCodeInfoType = optionalQRCodeInfo.type;
                f0.o(optionalQRCodeInfoType, "info.type");
                String str = optionalQRCodeInfo.data;
                f0.o(str, "info.data");
                linkedHashMap.put(key, new IotMatterQrCodeInfo(i15, optionalQRCodeInfoType, str, optionalQRCodeInfo.int32));
            }
            Set<DiscoveryCapability> set = setupPayload2.discoveryCapabilities;
            f0.o(set, "setupPayload.discoveryCapabilities");
            return new IotMatterInfoBean(i10, i11, i12, i13, j10, i14, linkedHashMap, set, (String) null, setupPayload2.hasShortDiscriminator);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class b implements Parcelable.Creator<IotMatterInfoBean> {
        @NotNull
        /* renamed from: a */
        public final IotMatterInfoBean createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            int readInt = parcel.readInt();
            int readInt2 = parcel.readInt();
            int readInt3 = parcel.readInt();
            int readInt4 = parcel.readInt();
            long readLong = parcel.readLong();
            int readInt5 = parcel.readInt();
            int readInt6 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(readInt6);
            for (int i10 = 0; i10 != readInt6; i10++) {
                linkedHashMap.put(Integer.valueOf(parcel.readInt()), IotMatterQrCodeInfo.CREATOR.createFromParcel(parcel));
            }
            int readInt7 = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(readInt7);
            for (int i11 = 0; i11 != readInt7; i11++) {
                linkedHashSet.add(DiscoveryCapability.valueOf(parcel.readString()));
            }
            return new IotMatterInfoBean(readInt, readInt2, readInt3, readInt4, readLong, readInt5, linkedHashMap, linkedHashSet, parcel.readString(), parcel.readInt() != 0);
        }

        @NotNull
        /* renamed from: b */
        public final IotMatterInfoBean[] newArray(int i10) {
            return new IotMatterInfoBean[i10];
        }
    }

    public IotMatterInfoBean() {
        this(0, 0, 0, 0, 0, 0, (Map) null, (Set) null, (String) null, false, org.apache.commons.net.bsd.a.A, (u) null);
    }

    public IotMatterInfoBean(int i10, int i11, int i12, int i13, long j10, int i14, @NotNull Map<Integer, IotMatterQrCodeInfo> map, @NotNull Set<? extends DiscoveryCapability> set, @Nullable String str, boolean z10) {
        f0.p(map, "optionalQrCodeInfoMap");
        f0.p(set, "discoveryCapabilities");
        this.version = i10;
        this.vendorId = i11;
        this.productId = i12;
        this.discriminator = i13;
        this.setupPinCode = j10;
        this.commissioningFlow = i14;
        this.optionalQrCodeInfoMap = map;
        this.discoveryCapabilities = set;
        this.ipAddress = str;
        this.hasShortDiscriminator = z10;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ IotMatterInfoBean(int r13, int r14, int r15, int r16, long r17, int r19, java.util.Map r20, java.util.Set r21, java.lang.String r22, boolean r23, int r24, kotlin.jvm.internal.u r25) {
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
            if (r6 == 0) goto L_0x0027
            r6 = 0
            goto L_0x0029
        L_0x0027:
            r6 = r17
        L_0x0029:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x002f
            r8 = r2
            goto L_0x0031
        L_0x002f:
            r8 = r19
        L_0x0031:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x003a
            java.util.Map r9 = kotlin.collections.u0.z()
            goto L_0x003c
        L_0x003a:
            r9 = r20
        L_0x003c:
            r10 = r0 & 128(0x80, float:1.794E-43)
            if (r10 == 0) goto L_0x0045
            java.util.Set r10 = kotlin.collections.f1.k()
            goto L_0x0047
        L_0x0045:
            r10 = r21
        L_0x0047:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x004d
            r11 = 0
            goto L_0x004f
        L_0x004d:
            r11 = r22
        L_0x004f:
            r0 = r0 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x0054
            goto L_0x0056
        L_0x0054:
            r2 = r23
        L_0x0056:
            r13 = r12
            r14 = r1
            r15 = r3
            r16 = r4
            r17 = r5
            r18 = r6
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r2
            r13.<init>(r14, r15, r16, r17, r18, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.matter.bean.IotMatterInfoBean.<init>(int, int, int, int, long, int, java.util.Map, java.util.Set, java.lang.String, boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ IotMatterInfoBean copy$default(IotMatterInfoBean iotMatterInfoBean, int i10, int i11, int i12, int i13, long j10, int i14, Map map, Set set, String str, boolean z10, int i15, Object obj) {
        IotMatterInfoBean iotMatterInfoBean2 = iotMatterInfoBean;
        int i16 = i15;
        return iotMatterInfoBean.copy((i16 & 1) != 0 ? iotMatterInfoBean2.version : i10, (i16 & 2) != 0 ? iotMatterInfoBean2.vendorId : i11, (i16 & 4) != 0 ? iotMatterInfoBean2.productId : i12, (i16 & 8) != 0 ? iotMatterInfoBean2.discriminator : i13, (i16 & 16) != 0 ? iotMatterInfoBean2.setupPinCode : j10, (i16 & 32) != 0 ? iotMatterInfoBean2.commissioningFlow : i14, (i16 & 64) != 0 ? iotMatterInfoBean2.optionalQrCodeInfoMap : map, (i16 & 128) != 0 ? iotMatterInfoBean2.discoveryCapabilities : set, (i16 & 256) != 0 ? iotMatterInfoBean2.ipAddress : str, (i16 & 512) != 0 ? iotMatterInfoBean2.hasShortDiscriminator : z10);
    }

    public final int component1() {
        return this.version;
    }

    public final boolean component10() {
        return this.hasShortDiscriminator;
    }

    public final int component2() {
        return this.vendorId;
    }

    public final int component3() {
        return this.productId;
    }

    public final int component4() {
        return this.discriminator;
    }

    public final long component5() {
        return this.setupPinCode;
    }

    public final int component6() {
        return this.commissioningFlow;
    }

    @NotNull
    public final Map<Integer, IotMatterQrCodeInfo> component7() {
        return this.optionalQrCodeInfoMap;
    }

    @NotNull
    public final Set<DiscoveryCapability> component8() {
        return this.discoveryCapabilities;
    }

    @Nullable
    public final String component9() {
        return this.ipAddress;
    }

    @NotNull
    public final IotMatterInfoBean copy(int i10, int i11, int i12, int i13, long j10, int i14, @NotNull Map<Integer, IotMatterQrCodeInfo> map, @NotNull Set<? extends DiscoveryCapability> set, @Nullable String str, boolean z10) {
        Map<Integer, IotMatterQrCodeInfo> map2 = map;
        f0.p(map2, "optionalQrCodeInfoMap");
        Set<? extends DiscoveryCapability> set2 = set;
        f0.p(set2, "discoveryCapabilities");
        return new IotMatterInfoBean(i10, i11, i12, i13, j10, i14, map2, set2, str, z10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IotMatterInfoBean)) {
            return false;
        }
        IotMatterInfoBean iotMatterInfoBean = (IotMatterInfoBean) obj;
        return this.version == iotMatterInfoBean.version && this.vendorId == iotMatterInfoBean.vendorId && this.productId == iotMatterInfoBean.productId && this.discriminator == iotMatterInfoBean.discriminator && this.setupPinCode == iotMatterInfoBean.setupPinCode && this.commissioningFlow == iotMatterInfoBean.commissioningFlow && f0.g(this.optionalQrCodeInfoMap, iotMatterInfoBean.optionalQrCodeInfoMap) && f0.g(this.discoveryCapabilities, iotMatterInfoBean.discoveryCapabilities) && f0.g(this.ipAddress, iotMatterInfoBean.ipAddress) && this.hasShortDiscriminator == iotMatterInfoBean.hasShortDiscriminator;
    }

    public final int getCommissioningFlow() {
        return this.commissioningFlow;
    }

    @NotNull
    public final Set<DiscoveryCapability> getDiscoveryCapabilities() {
        return this.discoveryCapabilities;
    }

    public final int getDiscriminator() {
        return this.discriminator;
    }

    public final boolean getHasShortDiscriminator() {
        return this.hasShortDiscriminator;
    }

    @Nullable
    public final String getIpAddress() {
        return this.ipAddress;
    }

    @NotNull
    public final Map<Integer, IotMatterQrCodeInfo> getOptionalQrCodeInfoMap() {
        return this.optionalQrCodeInfoMap;
    }

    public final int getProductId() {
        return this.productId;
    }

    public final long getSetupPinCode() {
        return this.setupPinCode;
    }

    public final int getVendorId() {
        return this.vendorId;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((Integer.hashCode(this.version) * 31) + Integer.hashCode(this.vendorId)) * 31) + Integer.hashCode(this.productId)) * 31) + Integer.hashCode(this.discriminator)) * 31) + Long.hashCode(this.setupPinCode)) * 31) + Integer.hashCode(this.commissioningFlow)) * 31) + this.optionalQrCodeInfoMap.hashCode()) * 31) + this.discoveryCapabilities.hashCode()) * 31;
        String str = this.ipAddress;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z10 = this.hasShortDiscriminator;
        if (z10) {
            z10 = true;
        }
        return hashCode2 + (z10 ? 1 : 0);
    }

    public final void setCommissioningFlow(int i10) {
        this.commissioningFlow = i10;
    }

    public final void setIpAddress(@Nullable String str) {
        this.ipAddress = str;
    }

    @NotNull
    public String toString() {
        return "IotMatterInfoBean(version=" + this.version + ", vendorId=" + this.vendorId + ", productId=" + this.productId + ", discriminator=" + this.discriminator + ", setupPinCode=" + this.setupPinCode + ", commissioningFlow=" + this.commissioningFlow + ", optionalQrCodeInfoMap=" + this.optionalQrCodeInfoMap + ", discoveryCapabilities=" + this.discoveryCapabilities + ", ipAddress=" + this.ipAddress + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.version);
        parcel.writeInt(this.vendorId);
        parcel.writeInt(this.productId);
        parcel.writeInt(this.discriminator);
        parcel.writeLong(this.setupPinCode);
        parcel.writeInt(this.commissioningFlow);
        Map<Integer, IotMatterQrCodeInfo> map = this.optionalQrCodeInfoMap;
        parcel.writeInt(map.size());
        for (Map.Entry next : map.entrySet()) {
            parcel.writeInt(((Number) next.getKey()).intValue());
            ((IotMatterQrCodeInfo) next.getValue()).writeToParcel(parcel, i10);
        }
        Set<DiscoveryCapability> set = this.discoveryCapabilities;
        parcel.writeInt(set.size());
        for (DiscoveryCapability name : set) {
            parcel.writeString(name.name());
        }
        parcel.writeString(this.ipAddress);
        parcel.writeInt(this.hasShortDiscriminator ? 1 : 0);
    }
}
