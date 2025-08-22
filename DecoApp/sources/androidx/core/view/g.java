package androidx.core.view;

import android.content.ClipData;
import androidx.core.util.x;
import java.util.function.Predicate;

public final /* synthetic */ class g implements x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Predicate f9876a;

    public /* synthetic */ g(Predicate predicate) {
        this.f9876a = predicate;
    }

    public final boolean test(Object obj) {
        return this.f9876a.test((ClipData.Item) obj);
    }
}
