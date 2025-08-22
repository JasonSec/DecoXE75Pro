package com.tplink.apps.feature.security.norton.analysis;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/feature/security/norton/analysis/NortonChooseTip;", "", "tip", "", "(I)V", "getTip", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "norton_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NortonChooseTip {
    private final int tip;

    public NortonChooseTip(int i10) {
        this.tip = i10;
    }

    public static /* synthetic */ NortonChooseTip copy$default(NortonChooseTip nortonChooseTip, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = nortonChooseTip.tip;
        }
        return nortonChooseTip.copy(i10);
    }

    public final int component1() {
        return this.tip;
    }

    @NotNull
    public final NortonChooseTip copy(int i10) {
        return new NortonChooseTip(i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NortonChooseTip) && this.tip == ((NortonChooseTip) obj).tip;
    }

    public final int getTip() {
        return this.tip;
    }

    public int hashCode() {
        return Integer.hashCode(this.tip);
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }
}
