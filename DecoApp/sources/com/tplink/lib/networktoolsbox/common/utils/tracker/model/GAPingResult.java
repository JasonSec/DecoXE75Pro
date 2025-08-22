package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import androidx.constraintlayout.core.motion.utils.v;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAPingResult;", "", "ping", "", "loss", "", "target", "time", "", "(ILjava/lang/String;Ljava/lang/String;J)V", "getLoss", "()Ljava/lang/String;", "getPing", "()I", "getTarget", "getTime", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GAPingResult {
    @NotNull
    private final String loss;
    private final int ping;
    @NotNull
    private final String target;
    private final long time;

    public GAPingResult(int i10, @NotNull String str, @NotNull String str2, long j10) {
        f0.p(str, "loss");
        f0.p(str2, v.a.M);
        this.ping = i10;
        this.loss = str;
        this.target = str2;
        this.time = j10;
    }

    public static /* synthetic */ GAPingResult copy$default(GAPingResult gAPingResult, int i10, String str, String str2, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = gAPingResult.ping;
        }
        if ((i11 & 2) != 0) {
            str = gAPingResult.loss;
        }
        String str3 = str;
        if ((i11 & 4) != 0) {
            str2 = gAPingResult.target;
        }
        String str4 = str2;
        if ((i11 & 8) != 0) {
            j10 = gAPingResult.time;
        }
        return gAPingResult.copy(i10, str3, str4, j10);
    }

    public final int component1() {
        return this.ping;
    }

    @NotNull
    public final String component2() {
        return this.loss;
    }

    @NotNull
    public final String component3() {
        return this.target;
    }

    public final long component4() {
        return this.time;
    }

    @NotNull
    public final GAPingResult copy(int i10, @NotNull String str, @NotNull String str2, long j10) {
        f0.p(str, "loss");
        f0.p(str2, v.a.M);
        return new GAPingResult(i10, str, str2, j10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GAPingResult)) {
            return false;
        }
        GAPingResult gAPingResult = (GAPingResult) obj;
        return this.ping == gAPingResult.ping && f0.g(this.loss, gAPingResult.loss) && f0.g(this.target, gAPingResult.target) && this.time == gAPingResult.time;
    }

    @NotNull
    public final String getLoss() {
        return this.loss;
    }

    public final int getPing() {
        return this.ping;
    }

    @NotNull
    public final String getTarget() {
        return this.target;
    }

    public final long getTime() {
        return this.time;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.ping) * 31) + this.loss.hashCode()) * 31) + this.target.hashCode()) * 31) + Long.hashCode(this.time);
    }

    @NotNull
    public String toString() {
        return "GAPingResult(ping=" + this.ping + ", loss=" + this.loss + ", target=" + this.target + ", time=" + this.time + ')';
    }
}
