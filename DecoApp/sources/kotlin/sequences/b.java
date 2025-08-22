package kotlin.sequences;

import com.google.firebase.messaging.Constants;
import gm.l;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.a;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B)\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0005\u001a\u00020\u0004H\u0014R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR$\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00028\u00010\u000ej\b\u0012\u0004\u0012\u00028\u0001`\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lkotlin/sequences/b;", "T", "K", "Lkotlin/collections/a;", "Lkotlin/d1;", "a", "", "c", "Ljava/util/Iterator;", "source", "Lkotlin/Function1;", "d", "Lgm/l;", "keySelector", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "e", "Ljava/util/HashSet;", "observed", "<init>", "(Ljava/util/Iterator;Lgm/l;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class b<T, K> extends a<T> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Iterator<T> f92758c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final l<T, K> f92759d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final HashSet<K> f92760e = new HashSet<>();

    public b(@NotNull Iterator<? extends T> it2, @NotNull l<? super T, ? extends K> lVar) {
        f0.p(it2, Constants.ScionAnalytics.PARAM_SOURCE);
        f0.p(lVar, "keySelector");
        this.f92758c = it2;
        this.f92759d = lVar;
    }

    /* access modifiers changed from: protected */
    public void a() {
        while (this.f92758c.hasNext()) {
            T next = this.f92758c.next();
            if (this.f92760e.add(this.f92759d.invoke(next))) {
                c(next);
                return;
            }
        }
        b();
    }
}
