package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAUEImprovementProgramState;", "", "enable", "", "(Z)V", "getEnable", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GAUEImprovementProgramState {
    private final boolean enable;

    public GAUEImprovementProgramState(boolean z10) {
        this.enable = z10;
    }

    public static /* synthetic */ GAUEImprovementProgramState copy$default(GAUEImprovementProgramState gAUEImprovementProgramState, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = gAUEImprovementProgramState.enable;
        }
        return gAUEImprovementProgramState.copy(z10);
    }

    public final boolean component1() {
        return this.enable;
    }

    @NotNull
    public final GAUEImprovementProgramState copy(boolean z10) {
        return new GAUEImprovementProgramState(z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GAUEImprovementProgramState) && this.enable == ((GAUEImprovementProgramState) obj).enable;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public int hashCode() {
        boolean z10 = this.enable;
        if (z10) {
            return 1;
        }
        return z10 ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "GAUEImprovementProgramState(enable=" + this.enable + ')';
    }
}
