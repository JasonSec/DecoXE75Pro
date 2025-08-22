package x1;

import java.util.ArrayList;
import java.util.function.BiConsumer;

public final /* synthetic */ class c implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StringBuilder f22344a;

    public /* synthetic */ c(StringBuilder sb2) {
        this.f22344a = sb2;
    }

    public final void accept(Object obj, Object obj2) {
        ((ArrayList) obj2).forEach(new a(this.f22344a, (Long) obj));
    }
}
