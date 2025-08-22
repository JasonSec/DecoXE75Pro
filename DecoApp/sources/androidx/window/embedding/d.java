package androidx.window.embedding;

import android.util.Pair;
import java.util.Set;
import java.util.function.Predicate;

public final /* synthetic */ class d implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f15318a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Set f15319b;

    public /* synthetic */ d(i iVar, Set set) {
        this.f15318a = iVar;
        this.f15319b = set;
    }

    public final boolean test(Object obj) {
        return i.l(this.f15318a, this.f15319b, (Pair) obj);
    }
}
