package com.tplink.lib.networktoolsbox.ui.monitor.model;

import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardInfo;", "", "type", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardType;", "showCount", "", "hide", "", "(Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardType;IZ)V", "getHide", "()Z", "setHide", "(Z)V", "getShowCount", "()I", "setShowCount", "(I)V", "getType", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardType;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TipsCardInfo {
    private boolean hide;
    private int showCount;
    @Nullable
    private final TipsCardType type;

    public TipsCardInfo(@Nullable TipsCardType tipsCardType, int i10, boolean z10) {
        this.type = tipsCardType;
        this.showCount = i10;
        this.hide = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TipsCardInfo(TipsCardType tipsCardType, int i10, boolean z10, int i11, u uVar) {
        this(tipsCardType, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? false : z10);
    }

    public static /* synthetic */ TipsCardInfo copy$default(TipsCardInfo tipsCardInfo, TipsCardType tipsCardType, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            tipsCardType = tipsCardInfo.type;
        }
        if ((i11 & 2) != 0) {
            i10 = tipsCardInfo.showCount;
        }
        if ((i11 & 4) != 0) {
            z10 = tipsCardInfo.hide;
        }
        return tipsCardInfo.copy(tipsCardType, i10, z10);
    }

    @Nullable
    public final TipsCardType component1() {
        return this.type;
    }

    public final int component2() {
        return this.showCount;
    }

    public final boolean component3() {
        return this.hide;
    }

    @NotNull
    public final TipsCardInfo copy(@Nullable TipsCardType tipsCardType, int i10, boolean z10) {
        return new TipsCardInfo(tipsCardType, i10, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TipsCardInfo)) {
            return false;
        }
        TipsCardInfo tipsCardInfo = (TipsCardInfo) obj;
        return this.type == tipsCardInfo.type && this.showCount == tipsCardInfo.showCount && this.hide == tipsCardInfo.hide;
    }

    public final boolean getHide() {
        return this.hide;
    }

    public final int getShowCount() {
        return this.showCount;
    }

    @Nullable
    public final TipsCardType getType() {
        return this.type;
    }

    public int hashCode() {
        TipsCardType tipsCardType = this.type;
        int hashCode = (((tipsCardType == null ? 0 : tipsCardType.hashCode()) * 31) + Integer.hashCode(this.showCount)) * 31;
        boolean z10 = this.hide;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    public final void setHide(boolean z10) {
        this.hide = z10;
    }

    public final void setShowCount(int i10) {
        this.showCount = i10;
    }

    @NotNull
    public String toString() {
        return "TipsCardInfo(type=" + this.type + ", showCount=" + this.showCount + ", hide=" + this.hide + ')';
    }
}
