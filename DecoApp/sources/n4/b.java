package n4;

import com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Ln4/b;", "", "Lcom/tplink/apps/data/advanced/more/rebootschedule/model/RebootScheduleDefine$RepeatRuleMode;", "a", "", "b", "mode", "modeDetail", "c", "", "toString", "hashCode", "other", "", "equals", "Lcom/tplink/apps/data/advanced/more/rebootschedule/model/RebootScheduleDefine$RepeatRuleMode;", "e", "()Lcom/tplink/apps/data/advanced/more/rebootschedule/model/RebootScheduleDefine$RepeatRuleMode;", "g", "(Lcom/tplink/apps/data/advanced/more/rebootschedule/model/RebootScheduleDefine$RepeatRuleMode;)V", "I", "f", "()I", "h", "(I)V", "<init>", "(Lcom/tplink/apps/data/advanced/more/rebootschedule/model/RebootScheduleDefine$RepeatRuleMode;I)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private RebootScheduleDefine.RepeatRuleMode f33823a;

    /* renamed from: b  reason: collision with root package name */
    private int f33824b;

    public b() {
        this((RebootScheduleDefine.RepeatRuleMode) null, 0, 3, (u) null);
    }

    public b(@NotNull RebootScheduleDefine.RepeatRuleMode repeatRuleMode, int i10) {
        f0.p(repeatRuleMode, "mode");
        this.f33823a = repeatRuleMode;
        this.f33824b = i10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(RebootScheduleDefine.RepeatRuleMode repeatRuleMode, int i10, int i11, u uVar) {
        this((i11 & 1) != 0 ? RebootScheduleDefine.RepeatRuleMode.EVERY_DAY : repeatRuleMode, (i11 & 2) != 0 ? 0 : i10);
    }

    public static /* synthetic */ b d(b bVar, RebootScheduleDefine.RepeatRuleMode repeatRuleMode, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            repeatRuleMode = bVar.f33823a;
        }
        if ((i11 & 2) != 0) {
            i10 = bVar.f33824b;
        }
        return bVar.c(repeatRuleMode, i10);
    }

    @NotNull
    public final RebootScheduleDefine.RepeatRuleMode a() {
        return this.f33823a;
    }

    public final int b() {
        return this.f33824b;
    }

    @NotNull
    public final b c(@NotNull RebootScheduleDefine.RepeatRuleMode repeatRuleMode, int i10) {
        f0.p(repeatRuleMode, "mode");
        return new b(repeatRuleMode, i10);
    }

    @NotNull
    public final RebootScheduleDefine.RepeatRuleMode e() {
        return this.f33823a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f33823a == bVar.f33823a && this.f33824b == bVar.f33824b;
    }

    public final int f() {
        return this.f33824b;
    }

    public final void g(@NotNull RebootScheduleDefine.RepeatRuleMode repeatRuleMode) {
        f0.p(repeatRuleMode, "<set-?>");
        this.f33823a = repeatRuleMode;
    }

    public final void h(int i10) {
        this.f33824b = i10;
    }

    public int hashCode() {
        return (this.f33823a.hashCode() * 31) + Integer.hashCode(this.f33824b);
    }

    @NotNull
    public String toString() {
        return "RepeatTime(mode=" + this.f33823a + ", modeDetail=" + this.f33824b + ')';
    }
}
