package com.tplink.tpm5.component.more.vpn.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.FrameMetricsAggregator;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\b\u0018\u00002\u00020\u00012\u00020\u0002Bk\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\r\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b;\u0010<J\u0006\u0010\u0004\u001a\u00020\u0003J\u0006\u0010\u0005\u001a\u00020\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\rHÆ\u0003J\t\u0010\u0010\u001a\u00020\u000fHÆ\u0003J\t\u0010\u0011\u001a\u00020\u000fHÆ\u0003Jm\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u0019\u001a\u00020\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\u000fHÆ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\u0013\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\u0019\u0010'\u001a\u00020&2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010+\u001a\u0004\b.\u0010-R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010+\u001a\u0004\b/\u0010-R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010+\u001a\u0004\b0\u0010-R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010+\u001a\u0004\b1\u0010-R\"\u0010\u0018\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0017\u0010\u0019\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0019\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u001a\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u001a\u00107\u001a\u0004\b:\u00109¨\u0006="}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "getDisplayName", "getFlagUrl", "", "component1", "component2", "component3", "component4", "component5", "component6", "", "component7", "", "component8", "component9", "viewType", "country", "countryCode", "region", "publicKey", "connectionName", "pingDelay", "countryId", "cityId", "copy", "toString", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "I", "getViewType", "()I", "Ljava/lang/String;", "getCountry", "()Ljava/lang/String;", "getCountryCode", "getRegion", "getPublicKey", "getConnectionName", "F", "getPingDelay", "()F", "setPingDelay", "(F)V", "J", "getCountryId", "()J", "getCityId", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FJJ)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class ThirdPartyServerBean implements Serializable, Parcelable {
    @NotNull
    public static final Parcelable.Creator<ThirdPartyServerBean> CREATOR = new a();
    private final long cityId;
    @Nullable
    private final String connectionName;
    @Nullable
    private final String country;
    @Nullable
    private final String countryCode;
    private final long countryId;
    private float pingDelay;
    @Nullable
    private final String publicKey;
    @Nullable
    private final String region;
    private final int viewType;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<ThirdPartyServerBean> {
        @NotNull
        /* renamed from: a */
        public final ThirdPartyServerBean createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new ThirdPartyServerBean(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readFloat(), parcel.readLong(), parcel.readLong());
        }

        @NotNull
        /* renamed from: b */
        public final ThirdPartyServerBean[] newArray(int i10) {
            return new ThirdPartyServerBean[i10];
        }
    }

    public ThirdPartyServerBean() {
        this(0, (String) null, (String) null, (String) null, (String) null, (String) null, 0.0f, 0, 0, FrameMetricsAggregator.f8108u, (u) null);
    }

    public ThirdPartyServerBean(int i10, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, float f10, long j10, long j11) {
        this.viewType = i10;
        this.country = str;
        this.countryCode = str2;
        this.region = str3;
        this.publicKey = str4;
        this.connectionName = str5;
        this.pingDelay = f10;
        this.countryId = j10;
        this.cityId = j11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ThirdPartyServerBean(int r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, float r20, long r21, long r23, int r25, kotlin.jvm.internal.u r26) {
        /*
            r13 = this;
            r0 = r25
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x0009
        L_0x0008:
            r1 = r14
        L_0x0009:
            r2 = r0 & 2
            r3 = 0
            if (r2 == 0) goto L_0x0010
            r2 = r3
            goto L_0x0011
        L_0x0010:
            r2 = r15
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r3
            goto L_0x0019
        L_0x0017:
            r4 = r16
        L_0x0019:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001f
            r5 = r3
            goto L_0x0021
        L_0x001f:
            r5 = r17
        L_0x0021:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0027
            r6 = r3
            goto L_0x0029
        L_0x0027:
            r6 = r18
        L_0x0029:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002e
            goto L_0x0030
        L_0x002e:
            r3 = r19
        L_0x0030:
            r7 = r0 & 64
            if (r7 == 0) goto L_0x0037
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L_0x0039
        L_0x0037:
            r7 = r20
        L_0x0039:
            r8 = r0 & 128(0x80, float:1.794E-43)
            r9 = -1
            if (r8 == 0) goto L_0x0041
            r11 = r9
            goto L_0x0043
        L_0x0041:
            r11 = r21
        L_0x0043:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0048
            goto L_0x004a
        L_0x0048:
            r9 = r23
        L_0x004a:
            r14 = r13
            r15 = r1
            r16 = r2
            r17 = r4
            r18 = r5
            r19 = r6
            r20 = r3
            r21 = r7
            r22 = r11
            r24 = r9
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean.<init>(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, float, long, long, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ ThirdPartyServerBean copy$default(ThirdPartyServerBean thirdPartyServerBean, int i10, String str, String str2, String str3, String str4, String str5, float f10, long j10, long j11, int i11, Object obj) {
        ThirdPartyServerBean thirdPartyServerBean2 = thirdPartyServerBean;
        int i12 = i11;
        return thirdPartyServerBean.copy((i12 & 1) != 0 ? thirdPartyServerBean2.viewType : i10, (i12 & 2) != 0 ? thirdPartyServerBean2.country : str, (i12 & 4) != 0 ? thirdPartyServerBean2.countryCode : str2, (i12 & 8) != 0 ? thirdPartyServerBean2.region : str3, (i12 & 16) != 0 ? thirdPartyServerBean2.publicKey : str4, (i12 & 32) != 0 ? thirdPartyServerBean2.connectionName : str5, (i12 & 64) != 0 ? thirdPartyServerBean2.pingDelay : f10, (i12 & 128) != 0 ? thirdPartyServerBean2.countryId : j10, (i12 & 256) != 0 ? thirdPartyServerBean2.cityId : j11);
    }

    public final int component1() {
        return this.viewType;
    }

    @Nullable
    public final String component2() {
        return this.country;
    }

    @Nullable
    public final String component3() {
        return this.countryCode;
    }

    @Nullable
    public final String component4() {
        return this.region;
    }

    @Nullable
    public final String component5() {
        return this.publicKey;
    }

    @Nullable
    public final String component6() {
        return this.connectionName;
    }

    public final float component7() {
        return this.pingDelay;
    }

    public final long component8() {
        return this.countryId;
    }

    public final long component9() {
        return this.cityId;
    }

    @NotNull
    public final ThirdPartyServerBean copy(int i10, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, float f10, long j10, long j11) {
        return new ThirdPartyServerBean(i10, str, str2, str3, str4, str5, f10, j10, j11);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThirdPartyServerBean)) {
            return false;
        }
        ThirdPartyServerBean thirdPartyServerBean = (ThirdPartyServerBean) obj;
        return this.viewType == thirdPartyServerBean.viewType && f0.g(this.country, thirdPartyServerBean.country) && f0.g(this.countryCode, thirdPartyServerBean.countryCode) && f0.g(this.region, thirdPartyServerBean.region) && f0.g(this.publicKey, thirdPartyServerBean.publicKey) && f0.g(this.connectionName, thirdPartyServerBean.connectionName) && Float.compare(this.pingDelay, thirdPartyServerBean.pingDelay) == 0 && this.countryId == thirdPartyServerBean.countryId && this.cityId == thirdPartyServerBean.cityId;
    }

    public final long getCityId() {
        return this.cityId;
    }

    @Nullable
    public final String getConnectionName() {
        return this.connectionName;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getCountryCode() {
        return this.countryCode;
    }

    public final long getCountryId() {
        return this.countryId;
    }

    @NotNull
    public final String getDisplayName() {
        String str = this.region;
        if (str == null || str.length() == 0) {
            String str2 = this.country;
            return str2 == null ? "" : str2;
        }
        return this.country + " - " + this.region;
    }

    @NotNull
    public final String getFlagUrl() {
        return "https://cdn.ss-cdn.com/assets/flags/" + this.countryCode + ".png";
    }

    public final float getPingDelay() {
        return this.pingDelay;
    }

    @Nullable
    public final String getPublicKey() {
        return this.publicKey;
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.viewType) * 31;
        String str = this.country;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.countryCode;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.region;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.publicKey;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.connectionName;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return ((((((hashCode5 + i10) * 31) + Float.hashCode(this.pingDelay)) * 31) + Long.hashCode(this.countryId)) * 31) + Long.hashCode(this.cityId);
    }

    public final void setPingDelay(float f10) {
        this.pingDelay = f10;
    }

    @NotNull
    public String toString() {
        return "ThirdPartyServerBean(viewType=" + this.viewType + ", country=" + this.country + ", countryCode=" + this.countryCode + ", region=" + this.region + ", publicKey=" + this.publicKey + ", connectionName=" + this.connectionName + ", pingDelay=" + this.pingDelay + ", countryId=" + this.countryId + ", cityId=" + this.cityId + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.viewType);
        parcel.writeString(this.country);
        parcel.writeString(this.countryCode);
        parcel.writeString(this.region);
        parcel.writeString(this.publicKey);
        parcel.writeString(this.connectionName);
        parcel.writeFloat(this.pingDelay);
        parcel.writeLong(this.countryId);
        parcel.writeLong(this.cityId);
    }
}
