package com.tplink.lib.networktoolsbox.ui.settings.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/model/AboutItem;", "", "title", "", "type", "Lcom/tplink/lib/networktoolsbox/ui/settings/model/AboutItemType;", "(ILcom/tplink/lib/networktoolsbox/ui/settings/model/AboutItemType;)V", "getTitle", "()I", "getType", "()Lcom/tplink/lib/networktoolsbox/ui/settings/model/AboutItemType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AboutItem {
    private final int title;
    @NotNull
    private final AboutItemType type;

    public AboutItem(int i10, @NotNull AboutItemType aboutItemType) {
        f0.p(aboutItemType, "type");
        this.title = i10;
        this.type = aboutItemType;
    }

    public static /* synthetic */ AboutItem copy$default(AboutItem aboutItem, int i10, AboutItemType aboutItemType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = aboutItem.title;
        }
        if ((i11 & 2) != 0) {
            aboutItemType = aboutItem.type;
        }
        return aboutItem.copy(i10, aboutItemType);
    }

    public final int component1() {
        return this.title;
    }

    @NotNull
    public final AboutItemType component2() {
        return this.type;
    }

    @NotNull
    public final AboutItem copy(int i10, @NotNull AboutItemType aboutItemType) {
        f0.p(aboutItemType, "type");
        return new AboutItem(i10, aboutItemType);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AboutItem)) {
            return false;
        }
        AboutItem aboutItem = (AboutItem) obj;
        return this.title == aboutItem.title && this.type == aboutItem.type;
    }

    public final int getTitle() {
        return this.title;
    }

    @NotNull
    public final AboutItemType getType() {
        return this.type;
    }

    public int hashCode() {
        return (Integer.hashCode(this.title) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "AboutItem(title=" + this.title + ", type=" + this.type + ')';
    }
}
