package kotlin.sequences;

import com.google.firebase.messaging.Constants;
import gm.l;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B)\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lkotlin/sequences/c;", "T", "K", "Lkotlin/sequences/m;", "", "iterator", "a", "Lkotlin/sequences/m;", "source", "Lkotlin/Function1;", "b", "Lgm/l;", "keySelector", "<init>", "(Lkotlin/sequences/m;Lgm/l;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class c<T, K> implements m<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m<T> f92761a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final l<T, K> f92762b;

    public c(@NotNull m<? extends T> mVar, @NotNull l<? super T, ? extends K> lVar) {
        f0.p(mVar, Constants.ScionAnalytics.PARAM_SOURCE);
        f0.p(lVar, "keySelector");
        this.f92761a = mVar;
        this.f92762b = lVar;
    }

    @NotNull
    public Iterator<T> iterator() {
        return new b(this.f92761a.iterator(), this.f92762b);
    }
}
