package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ.\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAGuideInfo;", "", "places", "", "", "selections", "([Ljava/lang/String;[Ljava/lang/String;)V", "getPlaces", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getSelections", "component1", "component2", "copy", "([Ljava/lang/String;[Ljava/lang/String;)Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAGuideInfo;", "equals", "", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GAGuideInfo {
    @NotNull
    private final String[] places;
    @NotNull
    private final String[] selections;

    public GAGuideInfo(@NotNull String[] strArr, @NotNull String[] strArr2) {
        f0.p(strArr, "places");
        f0.p(strArr2, "selections");
        this.places = strArr;
        this.selections = strArr2;
    }

    public static /* synthetic */ GAGuideInfo copy$default(GAGuideInfo gAGuideInfo, String[] strArr, String[] strArr2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            strArr = gAGuideInfo.places;
        }
        if ((i10 & 2) != 0) {
            strArr2 = gAGuideInfo.selections;
        }
        return gAGuideInfo.copy(strArr, strArr2);
    }

    @NotNull
    public final String[] component1() {
        return this.places;
    }

    @NotNull
    public final String[] component2() {
        return this.selections;
    }

    @NotNull
    public final GAGuideInfo copy(@NotNull String[] strArr, @NotNull String[] strArr2) {
        f0.p(strArr, "places");
        f0.p(strArr2, "selections");
        return new GAGuideInfo(strArr, strArr2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GAGuideInfo)) {
            return false;
        }
        GAGuideInfo gAGuideInfo = (GAGuideInfo) obj;
        return f0.g(this.places, gAGuideInfo.places) && f0.g(this.selections, gAGuideInfo.selections);
    }

    @NotNull
    public final String[] getPlaces() {
        return this.places;
    }

    @NotNull
    public final String[] getSelections() {
        return this.selections;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.places) * 31) + Arrays.hashCode(this.selections);
    }

    @NotNull
    public String toString() {
        return "GAGuideInfo(places=" + Arrays.toString(this.places) + ", selections=" + Arrays.toString(this.selections) + ')';
    }
}
