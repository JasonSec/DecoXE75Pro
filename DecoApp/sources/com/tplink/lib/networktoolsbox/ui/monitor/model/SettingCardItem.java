package com.tplink.lib.networktoolsbox.ui.monitor.model;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SettingCardItem;", "", "icon", "Landroid/graphics/drawable/Drawable;", "label", "", "type", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SettingCardType;", "showDivider", "", "(Landroid/graphics/drawable/Drawable;ILcom/tplink/lib/networktoolsbox/ui/monitor/model/SettingCardType;Z)V", "getIcon", "()Landroid/graphics/drawable/Drawable;", "getLabel", "()I", "getShowDivider", "()Z", "getType", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SettingCardType;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SettingCardItem {
    @NotNull
    private final Drawable icon;
    private final int label;
    private final boolean showDivider;
    @NotNull
    private final SettingCardType type;

    public SettingCardItem(@NotNull Drawable drawable, int i10, @NotNull SettingCardType settingCardType, boolean z10) {
        f0.p(drawable, "icon");
        f0.p(settingCardType, "type");
        this.icon = drawable;
        this.label = i10;
        this.type = settingCardType;
        this.showDivider = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SettingCardItem(Drawable drawable, int i10, SettingCardType settingCardType, boolean z10, int i11, u uVar) {
        this(drawable, i10, settingCardType, (i11 & 8) != 0 ? true : z10);
    }

    public static /* synthetic */ SettingCardItem copy$default(SettingCardItem settingCardItem, Drawable drawable, int i10, SettingCardType settingCardType, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            drawable = settingCardItem.icon;
        }
        if ((i11 & 2) != 0) {
            i10 = settingCardItem.label;
        }
        if ((i11 & 4) != 0) {
            settingCardType = settingCardItem.type;
        }
        if ((i11 & 8) != 0) {
            z10 = settingCardItem.showDivider;
        }
        return settingCardItem.copy(drawable, i10, settingCardType, z10);
    }

    @NotNull
    public final Drawable component1() {
        return this.icon;
    }

    public final int component2() {
        return this.label;
    }

    @NotNull
    public final SettingCardType component3() {
        return this.type;
    }

    public final boolean component4() {
        return this.showDivider;
    }

    @NotNull
    public final SettingCardItem copy(@NotNull Drawable drawable, int i10, @NotNull SettingCardType settingCardType, boolean z10) {
        f0.p(drawable, "icon");
        f0.p(settingCardType, "type");
        return new SettingCardItem(drawable, i10, settingCardType, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SettingCardItem)) {
            return false;
        }
        SettingCardItem settingCardItem = (SettingCardItem) obj;
        return f0.g(this.icon, settingCardItem.icon) && this.label == settingCardItem.label && this.type == settingCardItem.type && this.showDivider == settingCardItem.showDivider;
    }

    @NotNull
    public final Drawable getIcon() {
        return this.icon;
    }

    public final int getLabel() {
        return this.label;
    }

    public final boolean getShowDivider() {
        return this.showDivider;
    }

    @NotNull
    public final SettingCardType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = ((((this.icon.hashCode() * 31) + Integer.hashCode(this.label)) * 31) + this.type.hashCode()) * 31;
        boolean z10 = this.showDivider;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "SettingCardItem(icon=" + this.icon + ", label=" + this.label + ", type=" + this.type + ", showDivider=" + this.showDivider + ')';
    }
}
