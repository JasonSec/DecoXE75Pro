package n7;

import com.tplink.apps.feature.advanced.more.rebootschedule.bean.RebootScheduleType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\b\u001a\u00020\u0006HÆ\u0003J1\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006HÆ\u0001J\t\u0010\u000e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001b¨\u0006\u001f"}, d2 = {"Ln7/a;", "", "Lcom/tplink/apps/feature/advanced/more/rebootschedule/bean/RebootScheduleType;", "a", "", "b", "", "c", "d", "type", "actionMode", "title", "value", "e", "toString", "hashCode", "other", "", "equals", "Lcom/tplink/apps/feature/advanced/more/rebootschedule/bean/RebootScheduleType;", "i", "()Lcom/tplink/apps/feature/advanced/more/rebootschedule/bean/RebootScheduleType;", "I", "g", "()I", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "j", "<init>", "(Lcom/tplink/apps/feature/advanced/more/rebootschedule/bean/RebootScheduleType;ILjava/lang/String;Ljava/lang/String;)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final RebootScheduleType f33831a;

    /* renamed from: b  reason: collision with root package name */
    private final int f33832b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f33833c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f33834d;

    public a(@NotNull RebootScheduleType rebootScheduleType, int i10, @NotNull String str, @NotNull String str2) {
        f0.p(rebootScheduleType, "type");
        f0.p(str, "title");
        f0.p(str2, "value");
        this.f33831a = rebootScheduleType;
        this.f33832b = i10;
        this.f33833c = str;
        this.f33834d = str2;
    }

    public static /* synthetic */ a f(a aVar, RebootScheduleType rebootScheduleType, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            rebootScheduleType = aVar.f33831a;
        }
        if ((i11 & 2) != 0) {
            i10 = aVar.f33832b;
        }
        if ((i11 & 4) != 0) {
            str = aVar.f33833c;
        }
        if ((i11 & 8) != 0) {
            str2 = aVar.f33834d;
        }
        return aVar.e(rebootScheduleType, i10, str, str2);
    }

    @NotNull
    public final RebootScheduleType a() {
        return this.f33831a;
    }

    public final int b() {
        return this.f33832b;
    }

    @NotNull
    public final String c() {
        return this.f33833c;
    }

    @NotNull
    public final String d() {
        return this.f33834d;
    }

    @NotNull
    public final a e(@NotNull RebootScheduleType rebootScheduleType, int i10, @NotNull String str, @NotNull String str2) {
        f0.p(rebootScheduleType, "type");
        f0.p(str, "title");
        f0.p(str2, "value");
        return new a(rebootScheduleType, i10, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f33831a == aVar.f33831a && this.f33832b == aVar.f33832b && f0.g(this.f33833c, aVar.f33833c) && f0.g(this.f33834d, aVar.f33834d);
    }

    public final int g() {
        return this.f33832b;
    }

    @NotNull
    public final String h() {
        return this.f33833c;
    }

    public int hashCode() {
        return (((((this.f33831a.hashCode() * 31) + Integer.hashCode(this.f33832b)) * 31) + this.f33833c.hashCode()) * 31) + this.f33834d.hashCode();
    }

    @NotNull
    public final RebootScheduleType i() {
        return this.f33831a;
    }

    @NotNull
    public final String j() {
        return this.f33834d;
    }

    @NotNull
    public String toString() {
        return "RebootScheduleItem(type=" + this.f33831a + ", actionMode=" + this.f33832b + ", title=" + this.f33833c + ", value=" + this.f33834d + ')';
    }
}
