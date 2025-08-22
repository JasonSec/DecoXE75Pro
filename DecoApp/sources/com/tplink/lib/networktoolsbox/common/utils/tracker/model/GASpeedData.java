package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b'\u0010(J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0003J?\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\u0010\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b\"\u0010!R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b&\u0010%¨\u0006)"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GASpeedData;", "Landroid/os/Parcelable;", "", "component1", "", "component2", "component3", "", "component4", "component5", "bandwidth", "upload", "download", "region", "countryCode", "copy", "toString", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "I", "getBandwidth", "()I", "F", "getUpload", "()F", "getDownload", "Ljava/lang/String;", "getRegion", "()Ljava/lang/String;", "getCountryCode", "<init>", "(IFFLjava/lang/String;Ljava/lang/String;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class GASpeedData implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<GASpeedData> CREATOR = new Creator();
    private final int bandwidth;
    @Nullable
    private final String countryCode;
    private final float download;
    @Nullable
    private final String region;
    private final float upload;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GASpeedData> {
        @NotNull
        public final GASpeedData createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new GASpeedData(parcel.readInt(), parcel.readFloat(), parcel.readFloat(), parcel.readString(), parcel.readString());
        }

        @NotNull
        public final GASpeedData[] newArray(int i10) {
            return new GASpeedData[i10];
        }
    }

    public GASpeedData() {
        this(0, 0.0f, 0.0f, (String) null, (String) null, 31, (u) null);
    }

    public GASpeedData(int i10, float f10, float f11, @Nullable String str, @Nullable String str2) {
        this.bandwidth = i10;
        this.upload = f10;
        this.download = f11;
        this.region = str;
        this.countryCode = str2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ GASpeedData(int r4, float r5, float r6, java.lang.String r7, java.lang.String r8, int r9, kotlin.jvm.internal.u r10) {
        /*
            r3 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L_0x0005
            r4 = 0
        L_0x0005:
            r10 = r9 & 2
            r0 = 0
            if (r10 == 0) goto L_0x000c
            r10 = r0
            goto L_0x000d
        L_0x000c:
            r10 = r5
        L_0x000d:
            r5 = r9 & 4
            if (r5 == 0) goto L_0x0012
            goto L_0x0013
        L_0x0012:
            r0 = r6
        L_0x0013:
            r5 = r9 & 8
            java.lang.String r6 = ""
            if (r5 == 0) goto L_0x001b
            r1 = r6
            goto L_0x001c
        L_0x001b:
            r1 = r7
        L_0x001c:
            r5 = r9 & 16
            if (r5 == 0) goto L_0x0022
            r2 = r6
            goto L_0x0023
        L_0x0022:
            r2 = r8
        L_0x0023:
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.utils.tracker.model.GASpeedData.<init>(int, float, float, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ GASpeedData copy$default(GASpeedData gASpeedData, int i10, float f10, float f11, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = gASpeedData.bandwidth;
        }
        if ((i11 & 2) != 0) {
            f10 = gASpeedData.upload;
        }
        float f12 = f10;
        if ((i11 & 4) != 0) {
            f11 = gASpeedData.download;
        }
        float f13 = f11;
        if ((i11 & 8) != 0) {
            str = gASpeedData.region;
        }
        String str3 = str;
        if ((i11 & 16) != 0) {
            str2 = gASpeedData.countryCode;
        }
        return gASpeedData.copy(i10, f12, f13, str3, str2);
    }

    public final int component1() {
        return this.bandwidth;
    }

    public final float component2() {
        return this.upload;
    }

    public final float component3() {
        return this.download;
    }

    @Nullable
    public final String component4() {
        return this.region;
    }

    @Nullable
    public final String component5() {
        return this.countryCode;
    }

    @NotNull
    public final GASpeedData copy(int i10, float f10, float f11, @Nullable String str, @Nullable String str2) {
        return new GASpeedData(i10, f10, f11, str, str2);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GASpeedData)) {
            return false;
        }
        GASpeedData gASpeedData = (GASpeedData) obj;
        return this.bandwidth == gASpeedData.bandwidth && Float.compare(this.upload, gASpeedData.upload) == 0 && Float.compare(this.download, gASpeedData.download) == 0 && f0.g(this.region, gASpeedData.region) && f0.g(this.countryCode, gASpeedData.countryCode);
    }

    public final int getBandwidth() {
        return this.bandwidth;
    }

    @Nullable
    public final String getCountryCode() {
        return this.countryCode;
    }

    public final float getDownload() {
        return this.download;
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    public final float getUpload() {
        return this.upload;
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.bandwidth) * 31) + Float.hashCode(this.upload)) * 31) + Float.hashCode(this.download)) * 31;
        String str = this.region;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.countryCode;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "GASpeedData(bandwidth=" + this.bandwidth + ", upload=" + this.upload + ", download=" + this.download + ", region=" + this.region + ", countryCode=" + this.countryCode + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.bandwidth);
        parcel.writeFloat(this.upload);
        parcel.writeFloat(this.download);
        parcel.writeString(this.region);
        parcel.writeString(this.countryCode);
    }
}
