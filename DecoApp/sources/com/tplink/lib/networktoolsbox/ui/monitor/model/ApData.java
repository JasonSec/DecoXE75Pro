package com.tplink.lib.networktoolsbox.ui.monitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u0011\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\t\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ApData;", "Landroid/os/Parcelable;", "", "component1", "component2", "", "component3", "level", "data", "isFailed", "copy", "", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "I", "getLevel", "()I", "getData", "Z", "()Z", "<init>", "(IIZ)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class ApData implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<ApData> CREATOR = new Creator();
    private final int data;
    private final boolean isFailed;
    private final int level;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ApData> {
        @NotNull
        public final ApData createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new ApData(parcel.readInt(), parcel.readInt(), parcel.readInt() != 0);
        }

        @NotNull
        public final ApData[] newArray(int i10) {
            return new ApData[i10];
        }
    }

    public ApData() {
        this(0, 0, false, 7, (u) null);
    }

    public ApData(int i10, int i11, boolean z10) {
        this.level = i10;
        this.data = i11;
        this.isFailed = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ApData(int i10, int i11, boolean z10, int i12, u uVar) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? false : z10);
    }

    public static /* synthetic */ ApData copy$default(ApData apData, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = apData.level;
        }
        if ((i12 & 2) != 0) {
            i11 = apData.data;
        }
        if ((i12 & 4) != 0) {
            z10 = apData.isFailed;
        }
        return apData.copy(i10, i11, z10);
    }

    public final int component1() {
        return this.level;
    }

    public final int component2() {
        return this.data;
    }

    public final boolean component3() {
        return this.isFailed;
    }

    @NotNull
    public final ApData copy(int i10, int i11, boolean z10) {
        return new ApData(i10, i11, z10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApData)) {
            return false;
        }
        ApData apData = (ApData) obj;
        return this.level == apData.level && this.data == apData.data && this.isFailed == apData.isFailed;
    }

    public final int getData() {
        return this.data;
    }

    public final int getLevel() {
        return this.level;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.level) * 31) + Integer.hashCode(this.data)) * 31;
        boolean z10 = this.isFailed;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    public final boolean isFailed() {
        return this.isFailed;
    }

    @NotNull
    public String toString() {
        return "ApData(level=" + this.level + ", data=" + this.data + ", isFailed=" + this.isFailed + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.level);
        parcel.writeInt(this.data);
        parcel.writeInt(this.isFailed ? 1 : 0);
    }
}
