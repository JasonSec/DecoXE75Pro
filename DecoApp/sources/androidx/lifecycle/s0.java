package androidx.lifecycle;

import androidx.annotation.CheckResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a>\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\b\u0004\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\bø\u0001\u0000\u001aF\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001c\b\u0004\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00020\u0003H\bø\u0001\u0000\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\b\u0002\u0007\n\u0005\b20\u0001¨\u0006\b"}, d2 = {"X", "Y", "Landroidx/lifecycle/LiveData;", "Lkotlin/Function1;", "transform", "b", "c", "a", "lifecycle-livedata-ktx_release"}, k = 2, mv = {1, 6, 0})
public final class s0 {

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0007\u0010\u0000\u001a\n \u0002*\u0004\u0018\u0001H\u0001H\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0004\u001a\n \u0002*\u0004\u0018\u0001H\u0003H\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "Y", "kotlin.jvm.PlatformType", "X", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 6, 0}, xi = 176)
    public static final class a<I, O> implements m.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l<X, Y> f12049a;

        public a(l<? super X, ? extends Y> lVar) {
            this.f12049a = lVar;
        }

        public final Y apply(X x10) {
            return this.f12049a.invoke(x10);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00018\u00018\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00018\u00018\u0001\u0018\u00010\u00040\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "Landroidx/lifecycle/LiveData;", "a", "(Ljava/lang/Object;)Landroidx/lifecycle/LiveData;"}, k = 3, mv = {1, 6, 0})
    public static final class b<I, O> implements m.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l<X, LiveData<Y>> f12050a;

        public b(l<? super X, ? extends LiveData<Y>> lVar) {
            this.f12050a = lVar;
        }

        /* renamed from: a */
        public final LiveData<Y> apply(X x10) {
            return this.f12050a.invoke(x10);
        }
    }

    @CheckResult
    @NotNull
    public static final <X> LiveData<X> a(@NotNull LiveData<X> liveData) {
        f0.p(liveData, "<this>");
        LiveData<X> a10 = r0.a(liveData);
        f0.o(a10, "distinctUntilChanged(this)");
        return a10;
    }

    @CheckResult
    @NotNull
    public static final <X, Y> LiveData<Y> b(@NotNull LiveData<X> liveData, @NotNull l<? super X, ? extends Y> lVar) {
        f0.p(liveData, "<this>");
        f0.p(lVar, "transform");
        LiveData<Y> b10 = r0.b(liveData, new a(lVar));
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @CheckResult
    @NotNull
    public static final <X, Y> LiveData<Y> c(@NotNull LiveData<X> liveData, @NotNull l<? super X, ? extends LiveData<Y>> lVar) {
        f0.p(liveData, "<this>");
        f0.p(lVar, "transform");
        LiveData<Y> c10 = r0.c(liveData, new b(lVar));
        f0.o(c10, "crossinline transform: (…p(this) { transform(it) }");
        return c10;
    }
}
