package com.tplink.lib.networktoolsbox.ui.wifi_interfer.model;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/DirtyLevelItem;", "", "index", "", "drawable", "Landroid/graphics/drawable/Drawable;", "level", "", "(ILandroid/graphics/drawable/Drawable;Ljava/lang/String;)V", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "getIndex", "()I", "getLevel", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DirtyLevelItem {
    @NotNull
    private final Drawable drawable;
    private final int index;
    @NotNull
    private final String level;

    public DirtyLevelItem(int i10, @NotNull Drawable drawable2, @NotNull String str) {
        f0.p(drawable2, "drawable");
        f0.p(str, "level");
        this.index = i10;
        this.drawable = drawable2;
        this.level = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DirtyLevelItem(int i10, Drawable drawable2, String str, int i11, u uVar) {
        this(i10, drawable2, (i11 & 4) != 0 ? "" : str);
    }

    public static /* synthetic */ DirtyLevelItem copy$default(DirtyLevelItem dirtyLevelItem, int i10, Drawable drawable2, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = dirtyLevelItem.index;
        }
        if ((i11 & 2) != 0) {
            drawable2 = dirtyLevelItem.drawable;
        }
        if ((i11 & 4) != 0) {
            str = dirtyLevelItem.level;
        }
        return dirtyLevelItem.copy(i10, drawable2, str);
    }

    public final int component1() {
        return this.index;
    }

    @NotNull
    public final Drawable component2() {
        return this.drawable;
    }

    @NotNull
    public final String component3() {
        return this.level;
    }

    @NotNull
    public final DirtyLevelItem copy(int i10, @NotNull Drawable drawable2, @NotNull String str) {
        f0.p(drawable2, "drawable");
        f0.p(str, "level");
        return new DirtyLevelItem(i10, drawable2, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DirtyLevelItem)) {
            return false;
        }
        DirtyLevelItem dirtyLevelItem = (DirtyLevelItem) obj;
        return this.index == dirtyLevelItem.index && f0.g(this.drawable, dirtyLevelItem.drawable) && f0.g(this.level, dirtyLevelItem.level);
    }

    @NotNull
    public final Drawable getDrawable() {
        return this.drawable;
    }

    public final int getIndex() {
        return this.index;
    }

    @NotNull
    public final String getLevel() {
        return this.level;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.index) * 31) + this.drawable.hashCode()) * 31) + this.level.hashCode();
    }

    @NotNull
    public String toString() {
        return "DirtyLevelItem(index=" + this.index + ", drawable=" + this.drawable + ", level=" + this.level + ')';
    }
}
