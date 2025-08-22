package com.tplink.lib.networktoolsbox.ui.monitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J&\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u0011\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002HÖ\u0001R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0004R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SignalData;", "Landroid/os/Parcelable;", "", "component1", "()Ljava/lang/Integer;", "component2", "data", "level", "copy", "(Ljava/lang/Integer;I)Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SignalData;", "", "toString", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Ljava/lang/Integer;", "getData", "I", "getLevel", "()I", "<init>", "(Ljava/lang/Integer;I)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class SignalData implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<SignalData> CREATOR = new Creator();
    @Nullable
    private final Integer data;
    private final int level;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SignalData> {
        @NotNull
        public final SignalData createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new SignalData(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt());
        }

        @NotNull
        public final SignalData[] newArray(int i10) {
            return new SignalData[i10];
        }
    }

    public SignalData() {
        this((Integer) null, 0, 3, (u) null);
    }

    public SignalData(@Nullable Integer num, int i10) {
        this.data = num;
        this.level = i10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SignalData(Integer num, int i10, int i11, u uVar) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? 0 : i10);
    }

    public static /* synthetic */ SignalData copy$default(SignalData signalData, Integer num, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = signalData.data;
        }
        if ((i11 & 2) != 0) {
            i10 = signalData.level;
        }
        return signalData.copy(num, i10);
    }

    @Nullable
    public final Integer component1() {
        return this.data;
    }

    public final int component2() {
        return this.level;
    }

    @NotNull
    public final SignalData copy(@Nullable Integer num, int i10) {
        return new SignalData(num, i10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SignalData)) {
            return false;
        }
        SignalData signalData = (SignalData) obj;
        return f0.g(this.data, signalData.data) && this.level == signalData.level;
    }

    @Nullable
    public final Integer getData() {
        return this.data;
    }

    public final int getLevel() {
        return this.level;
    }

    public int hashCode() {
        Integer num = this.data;
        return ((num == null ? 0 : num.hashCode()) * 31) + Integer.hashCode(this.level);
    }

    @NotNull
    public String toString() {
        return "SignalData(data=" + this.data + ", level=" + this.level + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        int i11;
        f0.p(parcel, "out");
        Integer num = this.data;
        if (num == null) {
            i11 = 0;
        } else {
            parcel.writeInt(1);
            i11 = num.intValue();
        }
        parcel.writeInt(i11);
        parcel.writeInt(this.level);
    }
}
