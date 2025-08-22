package com.tplink.apps.feature.advanced.more.rebootschedule.bean.analysis;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import n4.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\b\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b'\u0010(J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0003J?\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\bHÆ\u0001J\t\u0010\u0011\u001a\u00020\bHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u000b\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0004¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b&\u0010%¨\u0006)"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/rebootschedule/bean/analysis/RebootScheduleSetResult;", "", "", "component1", "", "component2", "Ln4/b;", "component3", "", "component4", "component5", "isEnable", "rebootTime", "repeatRule", "result", "error", "copy", "toString", "hashCode", "other", "equals", "Z", "()Z", "setEnable", "(Z)V", "I", "getRebootTime", "()I", "setRebootTime", "(I)V", "Ln4/b;", "getRepeatRule", "()Ln4/b;", "setRepeatRule", "(Ln4/b;)V", "Ljava/lang/String;", "getResult", "()Ljava/lang/String;", "getError", "<init>", "(ZILn4/b;Ljava/lang/String;Ljava/lang/String;)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class RebootScheduleSetResult {
    @SerializedName("error_info")
    @Nullable
    private final String error;
    @SerializedName("enable")
    private boolean isEnable;
    @SerializedName("reboot_time")
    private int rebootTime;
    @SerializedName("repeat_rule")
    @NotNull
    private b repeatRule;
    @Nullable
    private final String result;

    public RebootScheduleSetResult(boolean z10, int i10, @NotNull b bVar, @Nullable String str, @Nullable String str2) {
        f0.p(bVar, "repeatRule");
        this.isEnable = z10;
        this.rebootTime = i10;
        this.repeatRule = bVar;
        this.result = str;
        this.error = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RebootScheduleSetResult(boolean z10, int i10, b bVar, String str, String str2, int i11, u uVar) {
        this(z10, i10, bVar, str, (i11 & 16) != 0 ? null : str2);
    }

    public static /* synthetic */ RebootScheduleSetResult copy$default(RebootScheduleSetResult rebootScheduleSetResult, boolean z10, int i10, b bVar, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = rebootScheduleSetResult.isEnable;
        }
        if ((i11 & 2) != 0) {
            i10 = rebootScheduleSetResult.rebootTime;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            bVar = rebootScheduleSetResult.repeatRule;
        }
        b bVar2 = bVar;
        if ((i11 & 8) != 0) {
            str = rebootScheduleSetResult.result;
        }
        String str3 = str;
        if ((i11 & 16) != 0) {
            str2 = rebootScheduleSetResult.error;
        }
        return rebootScheduleSetResult.copy(z10, i12, bVar2, str3, str2);
    }

    public final boolean component1() {
        return this.isEnable;
    }

    public final int component2() {
        return this.rebootTime;
    }

    @NotNull
    public final b component3() {
        return this.repeatRule;
    }

    @Nullable
    public final String component4() {
        return this.result;
    }

    @Nullable
    public final String component5() {
        return this.error;
    }

    @NotNull
    public final RebootScheduleSetResult copy(boolean z10, int i10, @NotNull b bVar, @Nullable String str, @Nullable String str2) {
        f0.p(bVar, "repeatRule");
        return new RebootScheduleSetResult(z10, i10, bVar, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RebootScheduleSetResult)) {
            return false;
        }
        RebootScheduleSetResult rebootScheduleSetResult = (RebootScheduleSetResult) obj;
        return this.isEnable == rebootScheduleSetResult.isEnable && this.rebootTime == rebootScheduleSetResult.rebootTime && f0.g(this.repeatRule, rebootScheduleSetResult.repeatRule) && f0.g(this.result, rebootScheduleSetResult.result) && f0.g(this.error, rebootScheduleSetResult.error);
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    public final int getRebootTime() {
        return this.rebootTime;
    }

    @NotNull
    public final b getRepeatRule() {
        return this.repeatRule;
    }

    @Nullable
    public final String getResult() {
        return this.result;
    }

    public int hashCode() {
        boolean z10 = this.isEnable;
        if (z10) {
            z10 = true;
        }
        int hashCode = (((((z10 ? 1 : 0) * true) + Integer.hashCode(this.rebootTime)) * 31) + this.repeatRule.hashCode()) * 31;
        String str = this.result;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.error;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode2 + i10;
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public final void setEnable(boolean z10) {
        this.isEnable = z10;
    }

    public final void setRebootTime(int i10) {
        this.rebootTime = i10;
    }

    public final void setRepeatRule(@NotNull b bVar) {
        f0.p(bVar, "<set-?>");
        this.repeatRule = bVar;
    }

    @NotNull
    public String toString() {
        return "RebootScheduleSetResult(isEnable=" + this.isEnable + ", rebootTime=" + this.rebootTime + ", repeatRule=" + this.repeatRule + ", result=" + this.result + ", error=" + this.error + ')';
    }
}
