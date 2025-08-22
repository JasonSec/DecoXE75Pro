package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAFeedbackStatus;", "", "withImage", "", "withLog", "(ZZ)V", "getWithImage", "()Z", "getWithLog", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GAFeedbackStatus {
    private final boolean withImage;
    private final boolean withLog;

    public GAFeedbackStatus(boolean z10, boolean z11) {
        this.withImage = z10;
        this.withLog = z11;
    }

    public static /* synthetic */ GAFeedbackStatus copy$default(GAFeedbackStatus gAFeedbackStatus, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = gAFeedbackStatus.withImage;
        }
        if ((i10 & 2) != 0) {
            z11 = gAFeedbackStatus.withLog;
        }
        return gAFeedbackStatus.copy(z10, z11);
    }

    public final boolean component1() {
        return this.withImage;
    }

    public final boolean component2() {
        return this.withLog;
    }

    @NotNull
    public final GAFeedbackStatus copy(boolean z10, boolean z11) {
        return new GAFeedbackStatus(z10, z11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GAFeedbackStatus)) {
            return false;
        }
        GAFeedbackStatus gAFeedbackStatus = (GAFeedbackStatus) obj;
        return this.withImage == gAFeedbackStatus.withImage && this.withLog == gAFeedbackStatus.withLog;
    }

    public final boolean getWithImage() {
        return this.withImage;
    }

    public final boolean getWithLog() {
        return this.withLog;
    }

    public int hashCode() {
        boolean z10 = this.withImage;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.withLog;
        if (!z12) {
            z11 = z12;
        }
        return i10 + (z11 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "GAFeedbackStatus(withImage=" + this.withImage + ", withLog=" + this.withLog + ')';
    }
}
