package androidx.window.embedding;

import android.view.WindowMetrics;
import java.util.function.Predicate;

public final /* synthetic */ class f implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SplitRule f15321a;

    public /* synthetic */ f(SplitRule splitRule) {
        this.f15321a = splitRule;
    }

    public final boolean test(Object obj) {
        return i.t(this.f15321a, (WindowMetrics) obj);
    }
}
