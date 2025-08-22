package com.tplink.lib.networktoolsbox.ui.guiding.model;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J#\u0010\n\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/model/GuideHistory;", "", "history", "Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/guiding/model/GuideListItem;", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "getHistory", "()Ljava/util/ArrayList;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GuideHistory {
    @NotNull
    private final ArrayList<GuideListItem> history;

    public GuideHistory(@NotNull ArrayList<GuideListItem> arrayList) {
        f0.p(arrayList, "history");
        this.history = arrayList;
    }

    public static /* synthetic */ GuideHistory copy$default(GuideHistory guideHistory, ArrayList<GuideListItem> arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = guideHistory.history;
        }
        return guideHistory.copy(arrayList);
    }

    @NotNull
    public final ArrayList<GuideListItem> component1() {
        return this.history;
    }

    @NotNull
    public final GuideHistory copy(@NotNull ArrayList<GuideListItem> arrayList) {
        f0.p(arrayList, "history");
        return new GuideHistory(arrayList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GuideHistory) && f0.g(this.history, ((GuideHistory) obj).history);
    }

    @NotNull
    public final ArrayList<GuideListItem> getHistory() {
        return this.history;
    }

    public int hashCode() {
        return this.history.hashCode();
    }

    @NotNull
    public String toString() {
        return "GuideHistory(history=" + this.history + ')';
    }
}
