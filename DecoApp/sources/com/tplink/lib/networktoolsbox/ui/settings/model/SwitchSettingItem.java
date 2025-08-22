package com.tplink.lib.networktoolsbox.ui.settings.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/model/SwitchSettingItem;", "", "title", "", "checked", "", "(Ljava/lang/String;Z)V", "getChecked", "()Z", "setChecked", "(Z)V", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SwitchSettingItem {
    private boolean checked;
    @NotNull
    private final String title;

    public SwitchSettingItem(@NotNull String str, boolean z10) {
        f0.p(str, "title");
        this.title = str;
        this.checked = z10;
    }

    public static /* synthetic */ SwitchSettingItem copy$default(SwitchSettingItem switchSettingItem, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = switchSettingItem.title;
        }
        if ((i10 & 2) != 0) {
            z10 = switchSettingItem.checked;
        }
        return switchSettingItem.copy(str, z10);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    public final boolean component2() {
        return this.checked;
    }

    @NotNull
    public final SwitchSettingItem copy(@NotNull String str, boolean z10) {
        f0.p(str, "title");
        return new SwitchSettingItem(str, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SwitchSettingItem)) {
            return false;
        }
        SwitchSettingItem switchSettingItem = (SwitchSettingItem) obj;
        return f0.g(this.title, switchSettingItem.title) && this.checked == switchSettingItem.checked;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode = this.title.hashCode() * 31;
        boolean z10 = this.checked;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    public final void setChecked(boolean z10) {
        this.checked = z10;
    }

    @NotNull
    public String toString() {
        return "SwitchSettingItem(title=" + this.title + ", checked=" + this.checked + ')';
    }
}
