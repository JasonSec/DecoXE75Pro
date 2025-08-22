package androidx.window.embedding;

import android.util.Pair;
import java.util.Set;
import java.util.function.Predicate;

public final /* synthetic */ class h implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f15323a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Set f15324b;

    public /* synthetic */ h(i iVar, Set set) {
        this.f15323a = iVar;
        this.f15324b = set;
    }

    public final boolean test(Object obj) {
        return i.n(this.f15323a, this.f15324b, (Pair) obj);
    }
}
