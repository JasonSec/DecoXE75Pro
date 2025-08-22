package androidx.window.embedding;

import android.app.Activity;
import java.util.Set;
import java.util.function.Predicate;

public final /* synthetic */ class e implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Set f15320a;

    public /* synthetic */ e(Set set) {
        this.f15320a = set;
    }

    public final boolean test(Object obj) {
        return i.p(this.f15320a, (Activity) obj);
    }
}
