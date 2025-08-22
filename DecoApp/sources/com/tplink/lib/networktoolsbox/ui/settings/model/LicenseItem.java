package com.tplink.lib.networktoolsbox.ui.settings.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/model/LicenseItem;", "", "name", "", "contentId", "", "(Ljava/lang/String;I)V", "getContentId", "()I", "getName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LicenseItem {
    private final int contentId;
    @NotNull
    private final String name;

    public LicenseItem(@NotNull String str, int i10) {
        f0.p(str, "name");
        this.name = str;
        this.contentId = i10;
    }

    public static /* synthetic */ LicenseItem copy$default(LicenseItem licenseItem, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = licenseItem.name;
        }
        if ((i11 & 2) != 0) {
            i10 = licenseItem.contentId;
        }
        return licenseItem.copy(str, i10);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.contentId;
    }

    @NotNull
    public final LicenseItem copy(@NotNull String str, int i10) {
        f0.p(str, "name");
        return new LicenseItem(str, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LicenseItem)) {
            return false;
        }
        LicenseItem licenseItem = (LicenseItem) obj;
        return f0.g(this.name, licenseItem.name) && this.contentId == licenseItem.contentId;
    }

    public final int getContentId() {
        return this.contentId;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + Integer.hashCode(this.contentId);
    }

    @NotNull
    public String toString() {
        return "LicenseItem(name=" + this.name + ", contentId=" + this.contentId + ')';
    }
}
