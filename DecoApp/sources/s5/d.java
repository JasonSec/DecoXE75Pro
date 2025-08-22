package s5;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Ls5/d;", "", "", "Ls5/c;", "a", "", "b", "()Ljava/lang/Integer;", "reservationList", "reservationListMaxCount", "c", "(Ljava/util/List;Ljava/lang/Integer;)Ls5/d;", "", "toString", "hashCode", "other", "", "equals", "Ljava/util/List;", "e", "()Ljava/util/List;", "g", "(Ljava/util/List;)V", "Ljava/lang/Integer;", "f", "h", "(Ljava/lang/Integer;)V", "<init>", "(Ljava/util/List;Ljava/lang/Integer;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private List<c> f34792a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Integer f34793b;

    public d() {
        this((List) null, (Integer) null, 3, (u) null);
    }

    public d(@Nullable List<c> list, @Nullable Integer num) {
        this.f34792a = list;
        this.f34793b = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(List list, Integer num, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : num);
    }

    public static /* synthetic */ d d(d dVar, List<c> list, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = dVar.f34792a;
        }
        if ((i10 & 2) != 0) {
            num = dVar.f34793b;
        }
        return dVar.c(list, num);
    }

    @Nullable
    public final List<c> a() {
        return this.f34792a;
    }

    @Nullable
    public final Integer b() {
        return this.f34793b;
    }

    @NotNull
    public final d c(@Nullable List<c> list, @Nullable Integer num) {
        return new d(list, num);
    }

    @Nullable
    public final List<c> e() {
        return this.f34792a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return f0.g(this.f34792a, dVar.f34792a) && f0.g(this.f34793b, dVar.f34793b);
    }

    @Nullable
    public final Integer f() {
        return this.f34793b;
    }

    public final void g(@Nullable List<c> list) {
        this.f34792a = list;
    }

    public final void h(@Nullable Integer num) {
        this.f34793b = num;
    }

    public int hashCode() {
        List<c> list = this.f34792a;
        int i10 = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.f34793b;
        if (num != null) {
            i10 = num.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "ReservationItemList(reservationList=" + this.f34792a + ", reservationListMaxCount=" + this.f34793b + ')';
    }
}
