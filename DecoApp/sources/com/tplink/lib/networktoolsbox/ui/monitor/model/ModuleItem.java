package com.tplink.lib.networktoolsbox.ui.monitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.StringRes;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J1\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0007HÆ\u0001J\t\u0010\u000e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ModuleItem;", "Landroid/os/Parcelable;", "", "component1", "component2", "", "component3", "", "component4", "name", "icon", "gaName", "showDragIcon", "copy", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "I", "getName", "()I", "getIcon", "Ljava/lang/String;", "getGaName", "()Ljava/lang/String;", "Z", "getShowDragIcon", "()Z", "<init>", "(IILjava/lang/String;Z)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class ModuleItem implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<ModuleItem> CREATOR = new Creator();
    @NotNull
    private final String gaName;
    private final int icon;
    private final int name;
    private final boolean showDragIcon;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ModuleItem> {
        @NotNull
        public final ModuleItem createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new ModuleItem(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt() != 0);
        }

        @NotNull
        public final ModuleItem[] newArray(int i10) {
            return new ModuleItem[i10];
        }
    }

    public ModuleItem(@StringRes int i10, int i11, @NotNull String str, boolean z10) {
        f0.p(str, "gaName");
        this.name = i10;
        this.icon = i11;
        this.gaName = str;
        this.showDragIcon = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ModuleItem(int i10, int i11, String str, boolean z10, int i12, u uVar) {
        this(i10, i11, str, (i12 & 8) != 0 ? false : z10);
    }

    public static /* synthetic */ ModuleItem copy$default(ModuleItem moduleItem, int i10, int i11, String str, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = moduleItem.name;
        }
        if ((i12 & 2) != 0) {
            i11 = moduleItem.icon;
        }
        if ((i12 & 4) != 0) {
            str = moduleItem.gaName;
        }
        if ((i12 & 8) != 0) {
            z10 = moduleItem.showDragIcon;
        }
        return moduleItem.copy(i10, i11, str, z10);
    }

    public final int component1() {
        return this.name;
    }

    public final int component2() {
        return this.icon;
    }

    @NotNull
    public final String component3() {
        return this.gaName;
    }

    public final boolean component4() {
        return this.showDragIcon;
    }

    @NotNull
    public final ModuleItem copy(@StringRes int i10, int i11, @NotNull String str, boolean z10) {
        f0.p(str, "gaName");
        return new ModuleItem(i10, i11, str, z10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModuleItem)) {
            return false;
        }
        ModuleItem moduleItem = (ModuleItem) obj;
        return this.name == moduleItem.name && this.icon == moduleItem.icon && f0.g(this.gaName, moduleItem.gaName) && this.showDragIcon == moduleItem.showDragIcon;
    }

    @NotNull
    public final String getGaName() {
        return this.gaName;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final int getName() {
        return this.name;
    }

    public final boolean getShowDragIcon() {
        return this.showDragIcon;
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.name) * 31) + Integer.hashCode(this.icon)) * 31) + this.gaName.hashCode()) * 31;
        boolean z10 = this.showDragIcon;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "ModuleItem(name=" + this.name + ", icon=" + this.icon + ", gaName=" + this.gaName + ", showDragIcon=" + this.showDragIcon + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.name);
        parcel.writeInt(this.icon);
        parcel.writeString(this.gaName);
        parcel.writeInt(this.showDragIcon ? 1 : 0);
    }
}
