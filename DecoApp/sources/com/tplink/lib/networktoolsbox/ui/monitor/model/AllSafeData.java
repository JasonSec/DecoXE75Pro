package com.tplink.lib.networktoolsbox.ui.monitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0002HÆ\u0003J;\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\u0019\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\b\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\t\u0010\u001cR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\n\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u000b\u0010\u001cR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\f\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSafeData;", "Landroid/os/Parcelable;", "", "component1", "component2", "component3", "component4", "component5", "isEncrypted", "isFishing", "isArpAttack", "isDNSHijack", "isConfigurationEmpty", "copy", "", "toString", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Z", "()Z", "<init>", "(ZZZZZ)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class AllSafeData implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<AllSafeData> CREATOR = new Creator();
    private final boolean isArpAttack;
    private final boolean isConfigurationEmpty;
    private final boolean isDNSHijack;
    private final boolean isEncrypted;
    private final boolean isFishing;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AllSafeData> {
        @NotNull
        public final AllSafeData createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new AllSafeData(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
        }

        @NotNull
        public final AllSafeData[] newArray(int i10) {
            return new AllSafeData[i10];
        }
    }

    public AllSafeData() {
        this(false, false, false, false, false, 31, (u) null);
    }

    public AllSafeData(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.isEncrypted = z10;
        this.isFishing = z11;
        this.isArpAttack = z12;
        this.isDNSHijack = z13;
        this.isConfigurationEmpty = z14;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AllSafeData(boolean r5, boolean r6, boolean r7, boolean r8, boolean r9, int r10, kotlin.jvm.internal.u r11) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.model.AllSafeData.<init>(boolean, boolean, boolean, boolean, boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ AllSafeData copy$default(AllSafeData allSafeData, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = allSafeData.isEncrypted;
        }
        if ((i10 & 2) != 0) {
            z11 = allSafeData.isFishing;
        }
        boolean z15 = z11;
        if ((i10 & 4) != 0) {
            z12 = allSafeData.isArpAttack;
        }
        boolean z16 = z12;
        if ((i10 & 8) != 0) {
            z13 = allSafeData.isDNSHijack;
        }
        boolean z17 = z13;
        if ((i10 & 16) != 0) {
            z14 = allSafeData.isConfigurationEmpty;
        }
        return allSafeData.copy(z10, z15, z16, z17, z14);
    }

    public final boolean component1() {
        return this.isEncrypted;
    }

    public final boolean component2() {
        return this.isFishing;
    }

    public final boolean component3() {
        return this.isArpAttack;
    }

    public final boolean component4() {
        return this.isDNSHijack;
    }

    public final boolean component5() {
        return this.isConfigurationEmpty;
    }

    @NotNull
    public final AllSafeData copy(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new AllSafeData(z10, z11, z12, z13, z14);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AllSafeData)) {
            return false;
        }
        AllSafeData allSafeData = (AllSafeData) obj;
        return this.isEncrypted == allSafeData.isEncrypted && this.isFishing == allSafeData.isFishing && this.isArpAttack == allSafeData.isArpAttack && this.isDNSHijack == allSafeData.isDNSHijack && this.isConfigurationEmpty == allSafeData.isConfigurationEmpty;
    }

    public int hashCode() {
        boolean z10 = this.isEncrypted;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.isFishing;
        if (z12) {
            z12 = true;
        }
        int i11 = (i10 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.isArpAttack;
        if (z13) {
            z13 = true;
        }
        int i12 = (i11 + (z13 ? 1 : 0)) * 31;
        boolean z14 = this.isDNSHijack;
        if (z14) {
            z14 = true;
        }
        int i13 = (i12 + (z14 ? 1 : 0)) * 31;
        boolean z15 = this.isConfigurationEmpty;
        if (!z15) {
            z11 = z15;
        }
        return i13 + (z11 ? 1 : 0);
    }

    public final boolean isArpAttack() {
        return this.isArpAttack;
    }

    public final boolean isConfigurationEmpty() {
        return this.isConfigurationEmpty;
    }

    public final boolean isDNSHijack() {
        return this.isDNSHijack;
    }

    public final boolean isEncrypted() {
        return this.isEncrypted;
    }

    public final boolean isFishing() {
        return this.isFishing;
    }

    @NotNull
    public String toString() {
        return "AllSafeData(isEncrypted=" + this.isEncrypted + ", isFishing=" + this.isFishing + ", isArpAttack=" + this.isArpAttack + ", isDNSHijack=" + this.isDNSHijack + ", isConfigurationEmpty=" + this.isConfigurationEmpty + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.isEncrypted ? 1 : 0);
        parcel.writeInt(this.isFishing ? 1 : 0);
        parcel.writeInt(this.isArpAttack ? 1 : 0);
        parcel.writeInt(this.isDNSHijack ? 1 : 0);
        parcel.writeInt(this.isConfigurationEmpty ? 1 : 0);
    }
}
