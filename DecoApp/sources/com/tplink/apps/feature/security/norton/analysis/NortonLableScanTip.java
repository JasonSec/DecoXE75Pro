package com.tplink.apps.feature.security.norton.analysis;

import com.tplink.apps.feature.security.homeshield.bean.analysis.AntivirusAnalysis;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/feature/security/norton/analysis/NortonLableScanTip;", "", "count", "", "tips", "", "(ILjava/util/List;)V", "getCount", "()I", "getTips", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "norton_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NortonLableScanTip {
    private final int count;
    @NotNull
    private final List<Integer> tips;

    public NortonLableScanTip(int i10, @NotNull List<Integer> list) {
        f0.p(list, AntivirusAnalysis.LABEL_SECURITY_LOCATION_TYPE_TIPS);
        this.count = i10;
        this.tips = list;
    }

    public static /* synthetic */ NortonLableScanTip copy$default(NortonLableScanTip nortonLableScanTip, int i10, List<Integer> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = nortonLableScanTip.count;
        }
        if ((i11 & 2) != 0) {
            list = nortonLableScanTip.tips;
        }
        return nortonLableScanTip.copy(i10, list);
    }

    public final int component1() {
        return this.count;
    }

    @NotNull
    public final List<Integer> component2() {
        return this.tips;
    }

    @NotNull
    public final NortonLableScanTip copy(int i10, @NotNull List<Integer> list) {
        f0.p(list, AntivirusAnalysis.LABEL_SECURITY_LOCATION_TYPE_TIPS);
        return new NortonLableScanTip(i10, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NortonLableScanTip)) {
            return false;
        }
        NortonLableScanTip nortonLableScanTip = (NortonLableScanTip) obj;
        return this.count == nortonLableScanTip.count && f0.g(this.tips, nortonLableScanTip.tips);
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<Integer> getTips() {
        return this.tips;
    }

    public int hashCode() {
        return (Integer.hashCode(this.count) * 31) + this.tips.hashCode();
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }
}
