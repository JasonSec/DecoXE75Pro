package androidx.window.layout;

import androidx.annotation.RestrictTo;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0017\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0013\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Landroidx/window/layout/u;", "", "", "toString", "other", "", "equals", "", "hashCode", "", "Landroidx/window/layout/g;", "a", "Ljava/util/List;", "()Ljava/util/List;", "displayFeatures", "<init>", "(Ljava/util/List;)V", "window_release"}, k = 1, mv = {1, 6, 0})
public final class u {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<g> f15462a;

    @RestrictTo({RestrictTo.Scope.TESTS})
    public u(@NotNull List<? extends g> list) {
        f0.p(list, "displayFeatures");
        this.f15462a = list;
    }

    @NotNull
    public final List<g> a() {
        return this.f15462a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !f0.g(u.class, obj.getClass())) {
            return false;
        }
        return f0.g(this.f15462a, ((u) obj).f15462a);
    }

    public int hashCode() {
        return this.f15462a.hashCode();
    }

    @NotNull
    public String toString() {
        return CollectionsKt___CollectionsKt.h3(this.f15462a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", 0, (CharSequence) null, (l) null, 56, (Object) null);
    }
}
