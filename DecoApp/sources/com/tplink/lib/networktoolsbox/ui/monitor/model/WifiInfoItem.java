package com.tplink.lib.networktoolsbox.ui.monitor.model;

import androidx.annotation.StringRes;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/WifiInfoItem;", "", "title", "", "content", "", "(ILjava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getTitle", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WifiInfoItem {
    @NotNull
    private final String content;
    private final int title;

    public WifiInfoItem(@StringRes int i10, @NotNull String str) {
        f0.p(str, "content");
        this.title = i10;
        this.content = str;
    }

    public static /* synthetic */ WifiInfoItem copy$default(WifiInfoItem wifiInfoItem, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = wifiInfoItem.title;
        }
        if ((i11 & 2) != 0) {
            str = wifiInfoItem.content;
        }
        return wifiInfoItem.copy(i10, str);
    }

    public final int component1() {
        return this.title;
    }

    @NotNull
    public final String component2() {
        return this.content;
    }

    @NotNull
    public final WifiInfoItem copy(@StringRes int i10, @NotNull String str) {
        f0.p(str, "content");
        return new WifiInfoItem(i10, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WifiInfoItem)) {
            return false;
        }
        WifiInfoItem wifiInfoItem = (WifiInfoItem) obj;
        return this.title == wifiInfoItem.title && f0.g(this.content, wifiInfoItem.content);
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final int getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (Integer.hashCode(this.title) * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "WifiInfoItem(title=" + this.title + ", content=" + this.content + ')';
    }
}
