package androidx.window.embedding;

import android.content.Intent;
import java.util.Set;
import java.util.function.Predicate;

public final /* synthetic */ class g implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Set f15322a;

    public /* synthetic */ g(Set set) {
        this.f15322a = set;
    }

    public final boolean test(Object obj) {
        return i.r(this.f15322a, (Intent) obj);
    }
}
