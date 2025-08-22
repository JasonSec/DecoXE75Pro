package com.tplink.lib.networktoolsbox.ui.wifi_interfer.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b*\u0010+J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J\t\u0010\t\u001a\u00020\u0002HÆ\u0003J\t\u0010\n\u001a\u00020\u0002HÆ\u0003JO\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0014\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b%\u0010!R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b&\u0010!R\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b'\u0010$R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b(\u0010!R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b)\u0010!¨\u0006,"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApInterferSettingParam;", "Landroid/os/Parcelable;", "", "component1", "", "component2", "component3", "component4", "component5", "component6", "component7", "signalNum", "identicalTrigger", "identicalMinSignal", "identicalMax", "adjacentTrigger", "adjacentMinSignal", "adjacentMax", "copy", "", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "I", "getSignalNum", "()I", "Z", "getIdenticalTrigger", "()Z", "getIdenticalMinSignal", "getIdenticalMax", "getAdjacentTrigger", "getAdjacentMinSignal", "getAdjacentMax", "<init>", "(IZIIZII)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class ApInterferSettingParam implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<ApInterferSettingParam> CREATOR = new Creator();
    private final int adjacentMax;
    private final int adjacentMinSignal;
    private final boolean adjacentTrigger;
    private final int identicalMax;
    private final int identicalMinSignal;
    private final boolean identicalTrigger;
    private final int signalNum;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ApInterferSettingParam> {
        @NotNull
        public final ApInterferSettingParam createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new ApInterferSettingParam(parcel.readInt(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt());
        }

        @NotNull
        public final ApInterferSettingParam[] newArray(int i10) {
            return new ApInterferSettingParam[i10];
        }
    }

    public ApInterferSettingParam() {
        this(0, false, 0, 0, false, 0, 0, 127, (u) null);
    }

    public ApInterferSettingParam(int i10, boolean z10, int i11, int i12, boolean z11, int i13, int i14) {
        this.signalNum = i10;
        this.identicalTrigger = z10;
        this.identicalMinSignal = i11;
        this.identicalMax = i12;
        this.adjacentTrigger = z11;
        this.adjacentMinSignal = i13;
        this.adjacentMax = i14;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ApInterferSettingParam(int r6, boolean r7, int r8, int r9, boolean r10, int r11, int r12, int r13, kotlin.jvm.internal.u r14) {
        /*
            r5 = this;
            r14 = r13 & 1
            if (r14 == 0) goto L_0x0005
            r6 = 3
        L_0x0005:
            r14 = r13 & 2
            r0 = 1
            if (r14 == 0) goto L_0x000c
            r14 = r0
            goto L_0x000d
        L_0x000c:
            r14 = r7
        L_0x000d:
            r7 = r13 & 4
            r1 = -90
            if (r7 == 0) goto L_0x0015
            r2 = r1
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r7 = r13 & 8
            r8 = 5
            if (r7 == 0) goto L_0x001d
            r3 = r8
            goto L_0x001e
        L_0x001d:
            r3 = r9
        L_0x001e:
            r7 = r13 & 16
            if (r7 == 0) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r0 = r10
        L_0x0024:
            r7 = r13 & 32
            if (r7 == 0) goto L_0x0029
            goto L_0x002a
        L_0x0029:
            r1 = r11
        L_0x002a:
            r7 = r13 & 64
            if (r7 == 0) goto L_0x0030
            r4 = r8
            goto L_0x0031
        L_0x0030:
            r4 = r12
        L_0x0031:
            r7 = r5
            r8 = r6
            r9 = r14
            r10 = r2
            r11 = r3
            r12 = r0
            r13 = r1
            r14 = r4
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApInterferSettingParam.<init>(int, boolean, int, int, boolean, int, int, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ ApInterferSettingParam copy$default(ApInterferSettingParam apInterferSettingParam, int i10, boolean z10, int i11, int i12, boolean z11, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i10 = apInterferSettingParam.signalNum;
        }
        if ((i15 & 2) != 0) {
            z10 = apInterferSettingParam.identicalTrigger;
        }
        boolean z12 = z10;
        if ((i15 & 4) != 0) {
            i11 = apInterferSettingParam.identicalMinSignal;
        }
        int i16 = i11;
        if ((i15 & 8) != 0) {
            i12 = apInterferSettingParam.identicalMax;
        }
        int i17 = i12;
        if ((i15 & 16) != 0) {
            z11 = apInterferSettingParam.adjacentTrigger;
        }
        boolean z13 = z11;
        if ((i15 & 32) != 0) {
            i13 = apInterferSettingParam.adjacentMinSignal;
        }
        int i18 = i13;
        if ((i15 & 64) != 0) {
            i14 = apInterferSettingParam.adjacentMax;
        }
        return apInterferSettingParam.copy(i10, z12, i16, i17, z13, i18, i14);
    }

    public final int component1() {
        return this.signalNum;
    }

    public final boolean component2() {
        return this.identicalTrigger;
    }

    public final int component3() {
        return this.identicalMinSignal;
    }

    public final int component4() {
        return this.identicalMax;
    }

    public final boolean component5() {
        return this.adjacentTrigger;
    }

    public final int component6() {
        return this.adjacentMinSignal;
    }

    public final int component7() {
        return this.adjacentMax;
    }

    @NotNull
    public final ApInterferSettingParam copy(int i10, boolean z10, int i11, int i12, boolean z11, int i13, int i14) {
        return new ApInterferSettingParam(i10, z10, i11, i12, z11, i13, i14);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApInterferSettingParam)) {
            return false;
        }
        ApInterferSettingParam apInterferSettingParam = (ApInterferSettingParam) obj;
        return this.signalNum == apInterferSettingParam.signalNum && this.identicalTrigger == apInterferSettingParam.identicalTrigger && this.identicalMinSignal == apInterferSettingParam.identicalMinSignal && this.identicalMax == apInterferSettingParam.identicalMax && this.adjacentTrigger == apInterferSettingParam.adjacentTrigger && this.adjacentMinSignal == apInterferSettingParam.adjacentMinSignal && this.adjacentMax == apInterferSettingParam.adjacentMax;
    }

    public final int getAdjacentMax() {
        return this.adjacentMax;
    }

    public final int getAdjacentMinSignal() {
        return this.adjacentMinSignal;
    }

    public final boolean getAdjacentTrigger() {
        return this.adjacentTrigger;
    }

    public final int getIdenticalMax() {
        return this.identicalMax;
    }

    public final int getIdenticalMinSignal() {
        return this.identicalMinSignal;
    }

    public final boolean getIdenticalTrigger() {
        return this.identicalTrigger;
    }

    public final int getSignalNum() {
        return this.signalNum;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.signalNum) * 31;
        boolean z10 = this.identicalTrigger;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int hashCode2 = (((((hashCode + (z10 ? 1 : 0)) * 31) + Integer.hashCode(this.identicalMinSignal)) * 31) + Integer.hashCode(this.identicalMax)) * 31;
        boolean z12 = this.adjacentTrigger;
        if (!z12) {
            z11 = z12;
        }
        return ((((hashCode2 + (z11 ? 1 : 0)) * 31) + Integer.hashCode(this.adjacentMinSignal)) * 31) + Integer.hashCode(this.adjacentMax);
    }

    @NotNull
    public String toString() {
        return "ApInterferSettingParam(signalNum=" + this.signalNum + ", identicalTrigger=" + this.identicalTrigger + ", identicalMinSignal=" + this.identicalMinSignal + ", identicalMax=" + this.identicalMax + ", adjacentTrigger=" + this.adjacentTrigger + ", adjacentMinSignal=" + this.adjacentMinSignal + ", adjacentMax=" + this.adjacentMax + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.signalNum);
        parcel.writeInt(this.identicalTrigger ? 1 : 0);
        parcel.writeInt(this.identicalMinSignal);
        parcel.writeInt(this.identicalMax);
        parcel.writeInt(this.adjacentTrigger ? 1 : 0);
        parcel.writeInt(this.adjacentMinSignal);
        parcel.writeInt(this.adjacentMax);
    }
}
