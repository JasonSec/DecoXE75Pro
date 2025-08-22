package com.tplink.lib.networktoolsbox.ui.monitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.FrameMetricsAggregator;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0016\u001a\u00020\f\u0012\b\b\u0002\u0010\u0017\u001a\u00020\f\u0012\b\b\u0002\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b7\u00108J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\u0005J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\r\u001a\u00020\fHÆ\u0003J\t\u0010\u000e\u001a\u00020\fHÆ\u0003J\t\u0010\u000f\u001a\u00020\fHÆ\u0003Jt\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010 \u001a\u00020\u0002HÖ\u0001J\u0019\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b*\u0010\u0005R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b+\u0010\u0005R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010)\u001a\u0004\b/\u0010\u0005R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0015\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u0016\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0016\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0017\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0017\u00103\u001a\u0004\b\u0017\u00105R\u0017\u0010\u0018\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0018\u00103\u001a\u0004\b6\u00105¨\u00069"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "Landroid/os/Parcelable;", "", "component1", "component2", "()Ljava/lang/Integer;", "component3", "", "component4", "component5", "Lcom/tplink/base/entity/wireless/wirelessdata/interference/InterferenceData;", "component6", "", "component7", "component8", "component9", "level", "cciNum", "aciNum", "currentFrequency", "bestChannel", "source", "noInterfere", "isFailed", "noLocationPermission", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/tplink/base/entity/wireless/wirelessdata/interference/InterferenceData;ZZZ)Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "I", "getLevel", "()I", "Ljava/lang/Integer;", "getCciNum", "getAciNum", "Ljava/lang/String;", "getCurrentFrequency", "()Ljava/lang/String;", "getBestChannel", "Lcom/tplink/base/entity/wireless/wirelessdata/interference/InterferenceData;", "getSource", "()Lcom/tplink/base/entity/wireless/wirelessdata/interference/InterferenceData;", "Z", "getNoInterfere", "()Z", "getNoLocationPermission", "<init>", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/tplink/base/entity/wireless/wirelessdata/interference/InterferenceData;ZZZ)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class InterfereData implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<InterfereData> CREATOR = new Creator();
    @Nullable
    private final Integer aciNum;
    @Nullable
    private final Integer bestChannel;
    @Nullable
    private final Integer cciNum;
    @Nullable
    private final String currentFrequency;
    private final boolean isFailed;
    private final int level;
    private final boolean noInterfere;
    private final boolean noLocationPermission;
    @Nullable
    private final InterferenceData source;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InterfereData> {
        @NotNull
        public final InterfereData createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new InterfereData(parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), (InterferenceData) parcel.readParcelable(InterfereData.class.getClassLoader()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
        }

        @NotNull
        public final InterfereData[] newArray(int i10) {
            return new InterfereData[i10];
        }
    }

    public InterfereData() {
        this(0, (Integer) null, (Integer) null, (String) null, (Integer) null, (InterferenceData) null, false, false, false, FrameMetricsAggregator.f8108u, (u) null);
    }

    public InterfereData(int i10, @Nullable Integer num, @Nullable Integer num2, @Nullable String str, @Nullable Integer num3, @Nullable InterferenceData interferenceData, boolean z10, boolean z11, boolean z12) {
        this.level = i10;
        this.cciNum = num;
        this.aciNum = num2;
        this.currentFrequency = str;
        this.bestChannel = num3;
        this.source = interferenceData;
        this.noInterfere = z10;
        this.isFailed = z11;
        this.noLocationPermission = z12;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ InterfereData(int r11, java.lang.Integer r12, java.lang.Integer r13, java.lang.String r14, java.lang.Integer r15, com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData r16, boolean r17, boolean r18, boolean r19, int r20, kotlin.jvm.internal.u r21) {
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
            r4 = 0
            if (r3 == 0) goto L_0x0011
            r3 = r4
            goto L_0x0012
        L_0x0011:
            r3 = r12
        L_0x0012:
            r5 = r0 & 4
            if (r5 == 0) goto L_0x0018
            r5 = r4
            goto L_0x0019
        L_0x0018:
            r5 = r13
        L_0x0019:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x001f
            r6 = r4
            goto L_0x0020
        L_0x001f:
            r6 = r14
        L_0x0020:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x0026
            r7 = r4
            goto L_0x0027
        L_0x0026:
            r7 = r15
        L_0x0027:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x002c
            goto L_0x002e
        L_0x002c:
            r4 = r16
        L_0x002e:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0034
            r8 = r2
            goto L_0x0036
        L_0x0034:
            r8 = r17
        L_0x0036:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003b
            goto L_0x003d
        L_0x003b:
            r2 = r18
        L_0x003d:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0043
            r0 = 1
            goto L_0x0045
        L_0x0043:
            r0 = r19
        L_0x0045:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r4
            r18 = r8
            r19 = r2
            r20 = r0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData.<init>(int, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Integer, com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData, boolean, boolean, boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ InterfereData copy$default(InterfereData interfereData, int i10, Integer num, Integer num2, String str, Integer num3, InterferenceData interferenceData, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
        InterfereData interfereData2 = interfereData;
        int i12 = i11;
        return interfereData.copy((i12 & 1) != 0 ? interfereData2.level : i10, (i12 & 2) != 0 ? interfereData2.cciNum : num, (i12 & 4) != 0 ? interfereData2.aciNum : num2, (i12 & 8) != 0 ? interfereData2.currentFrequency : str, (i12 & 16) != 0 ? interfereData2.bestChannel : num3, (i12 & 32) != 0 ? interfereData2.source : interferenceData, (i12 & 64) != 0 ? interfereData2.noInterfere : z10, (i12 & 128) != 0 ? interfereData2.isFailed : z11, (i12 & 256) != 0 ? interfereData2.noLocationPermission : z12);
    }

    public final int component1() {
        return this.level;
    }

    @Nullable
    public final Integer component2() {
        return this.cciNum;
    }

    @Nullable
    public final Integer component3() {
        return this.aciNum;
    }

    @Nullable
    public final String component4() {
        return this.currentFrequency;
    }

    @Nullable
    public final Integer component5() {
        return this.bestChannel;
    }

    @Nullable
    public final InterferenceData component6() {
        return this.source;
    }

    public final boolean component7() {
        return this.noInterfere;
    }

    public final boolean component8() {
        return this.isFailed;
    }

    public final boolean component9() {
        return this.noLocationPermission;
    }

    @NotNull
    public final InterfereData copy(int i10, @Nullable Integer num, @Nullable Integer num2, @Nullable String str, @Nullable Integer num3, @Nullable InterferenceData interferenceData, boolean z10, boolean z11, boolean z12) {
        return new InterfereData(i10, num, num2, str, num3, interferenceData, z10, z11, z12);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfereData)) {
            return false;
        }
        InterfereData interfereData = (InterfereData) obj;
        return this.level == interfereData.level && f0.g(this.cciNum, interfereData.cciNum) && f0.g(this.aciNum, interfereData.aciNum) && f0.g(this.currentFrequency, interfereData.currentFrequency) && f0.g(this.bestChannel, interfereData.bestChannel) && f0.g(this.source, interfereData.source) && this.noInterfere == interfereData.noInterfere && this.isFailed == interfereData.isFailed && this.noLocationPermission == interfereData.noLocationPermission;
    }

    @Nullable
    public final Integer getAciNum() {
        return this.aciNum;
    }

    @Nullable
    public final Integer getBestChannel() {
        return this.bestChannel;
    }

    @Nullable
    public final Integer getCciNum() {
        return this.cciNum;
    }

    @Nullable
    public final String getCurrentFrequency() {
        return this.currentFrequency;
    }

    public final int getLevel() {
        return this.level;
    }

    public final boolean getNoInterfere() {
        return this.noInterfere;
    }

    public final boolean getNoLocationPermission() {
        return this.noLocationPermission;
    }

    @Nullable
    public final InterferenceData getSource() {
        return this.source;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.level) * 31;
        Integer num = this.cciNum;
        int i10 = 0;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.aciNum;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.currentFrequency;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.bestChannel;
        int hashCode5 = (hashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        InterferenceData interferenceData = this.source;
        if (interferenceData != null) {
            i10 = interferenceData.hashCode();
        }
        int i11 = (hashCode5 + i10) * 31;
        boolean z10 = this.noInterfere;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i12 = (i11 + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.isFailed;
        if (z12) {
            z12 = true;
        }
        int i13 = (i12 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.noLocationPermission;
        if (!z13) {
            z11 = z13;
        }
        return i13 + (z11 ? 1 : 0);
    }

    public final boolean isFailed() {
        return this.isFailed;
    }

    @NotNull
    public String toString() {
        return "InterfereData(level=" + this.level + ", cciNum=" + this.cciNum + ", aciNum=" + this.aciNum + ", currentFrequency=" + this.currentFrequency + ", bestChannel=" + this.bestChannel + ", source=" + this.source + ", noInterfere=" + this.noInterfere + ", isFailed=" + this.isFailed + ", noLocationPermission=" + this.noLocationPermission + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.level);
        Integer num = this.cciNum;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.aciNum;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.currentFrequency);
        Integer num3 = this.bestChannel;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        parcel.writeParcelable(this.source, i10);
        parcel.writeInt(this.noInterfere ? 1 : 0);
        parcel.writeInt(this.isFailed ? 1 : 0);
        parcel.writeInt(this.noLocationPermission ? 1 : 0);
    }
}
