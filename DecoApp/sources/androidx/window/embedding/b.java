package androidx.window.embedding;

import androidx.window.core.ExperimentalWindowApi;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/window/embedding/b;", "Landroidx/window/embedding/m;", "Landroidx/window/embedding/a;", "filter", "c", "(Landroidx/window/embedding/a;)Landroidx/window/embedding/b;", "", "other", "", "equals", "", "hashCode", "a", "Z", "()Z", "alwaysExpand", "", "b", "Ljava/util/Set;", "()Ljava/util/Set;", "filters", "<init>", "(Ljava/util/Set;Z)V", "window_release"}, k = 1, mv = {1, 6, 0})
@ExperimentalWindowApi
public final class b extends m {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f15314a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Set<a> f15315b;

    public b(@NotNull Set<a> set, boolean z10) {
        f0.p(set, "filters");
        this.f15314a = z10;
        this.f15315b = CollectionsKt___CollectionsKt.V5(set);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Set set, boolean z10, int i10, u uVar) {
        this(set, (i10 & 2) != 0 ? false : z10);
    }

    public final boolean a() {
        return this.f15314a;
    }

    @NotNull
    public final Set<a> b() {
        return this.f15315b;
    }

    @NotNull
    public final b c(@NotNull a aVar) {
        f0.p(aVar, "filter");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.f15315b);
        linkedHashSet.add(aVar);
        return new b(CollectionsKt___CollectionsKt.V5(linkedHashSet), this.f15314a);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f15315b, bVar.f15315b) && this.f15314a == bVar.f15314a;
    }

    public int hashCode() {
        return (this.f15315b.hashCode() * 31) + Boolean.hashCode(this.f15314a);
    }
}
