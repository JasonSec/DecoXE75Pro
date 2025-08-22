package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAStartUpInfo;", "", "locationEnable", "", "ueImproveEnable", "(ZZ)V", "getLocationEnable", "()Z", "getUeImproveEnable", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GAStartUpInfo {
    private final boolean locationEnable;
    private final boolean ueImproveEnable;

    public GAStartUpInfo(boolean z10, boolean z11) {
        this.locationEnable = z10;
        this.ueImproveEnable = z11;
    }

    public static /* synthetic */ GAStartUpInfo copy$default(GAStartUpInfo gAStartUpInfo, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = gAStartUpInfo.locationEnable;
        }
        if ((i10 & 2) != 0) {
            z11 = gAStartUpInfo.ueImproveEnable;
        }
        return gAStartUpInfo.copy(z10, z11);
    }

    public final boolean component1() {
        return this.locationEnable;
    }

    public final boolean component2() {
        return this.ueImproveEnable;
    }

    @NotNull
    public final GAStartUpInfo copy(boolean z10, boolean z11) {
        return new GAStartUpInfo(z10, z11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GAStartUpInfo)) {
            return false;
        }
        GAStartUpInfo gAStartUpInfo = (GAStartUpInfo) obj;
        return this.locationEnable == gAStartUpInfo.locationEnable && this.ueImproveEnable == gAStartUpInfo.ueImproveEnable;
    }

    public final boolean getLocationEnable() {
        return this.locationEnable;
    }

    public final boolean getUeImproveEnable() {
        return this.ueImproveEnable;
    }

    public int hashCode() {
        boolean z10 = this.locationEnable;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.ueImproveEnable;
        if (!z12) {
            z11 = z12;
        }
        return i10 + (z11 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "GAStartUpInfo(locationEnable=" + this.locationEnable + ", ueImproveEnable=" + this.ueImproveEnable + ')';
    }
}
