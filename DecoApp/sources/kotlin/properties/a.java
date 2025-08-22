package kotlin.properties;

import gm.q;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.reflect.n;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0002*\u00020\u0001J\u0001\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0005\u001a\u00028\u00002Q\b\u0004\u0010\u000e\u001aK\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006H\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0001\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0005\u001a\u00028\u00002Q\b\u0004\u0010\u000e\u001aK\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00110\u0006H\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0010\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0015"}, d2 = {"Lkotlin/properties/a;", "", "T", "Lkotlin/properties/f;", "a", "initialValue", "Lkotlin/Function3;", "Lkotlin/reflect/n;", "Lkotlin/ParameterName;", "name", "property", "oldValue", "newValue", "Lkotlin/d1;", "onChange", "b", "(Ljava/lang/Object;Lgm/q;)Lkotlin/properties/f;", "", "c", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f92632a = new a();

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"kotlin/properties/a$a", "Lkotlin/properties/c;", "Lkotlin/reflect/n;", "property", "oldValue", "newValue", "Lkotlin/d1;", "c", "(Lkotlin/reflect/n;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    /* renamed from: kotlin.properties.a$a  reason: collision with other inner class name */
    public static final class C0579a extends c<T> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ q<n<?>, T, T, d1> f92633b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0579a(T t10, q<? super n<?>, ? super T, ? super T, d1> qVar) {
            super(t10);
            this.f92633b = qVar;
        }

        /* access modifiers changed from: protected */
        public void c(@NotNull n<?> nVar, T t10, T t11) {
            f0.p(nVar, "property");
            this.f92633b.invoke(nVar, t10, t11);
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"kotlin/properties/a$b", "Lkotlin/properties/c;", "Lkotlin/reflect/n;", "property", "oldValue", "newValue", "", "d", "(Lkotlin/reflect/n;Ljava/lang/Object;Ljava/lang/Object;)Z", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class b extends c<T> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ q<n<?>, T, T, Boolean> f92634b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(T t10, q<? super n<?>, ? super T, ? super T, Boolean> qVar) {
            super(t10);
            this.f92634b = qVar;
        }

        /* access modifiers changed from: protected */
        public boolean d(@NotNull n<?> nVar, T t10, T t11) {
            f0.p(nVar, "property");
            return this.f92634b.invoke(nVar, t10, t11).booleanValue();
        }
    }

    private a() {
    }

    @NotNull
    public final <T> f<Object, T> a() {
        return new b();
    }

    @NotNull
    public final <T> f<Object, T> b(T t10, @NotNull q<? super n<?>, ? super T, ? super T, d1> qVar) {
        f0.p(qVar, "onChange");
        return new C0579a(t10, qVar);
    }

    @NotNull
    public final <T> f<Object, T> c(T t10, @NotNull q<? super n<?>, ? super T, ? super T, Boolean> qVar) {
        f0.p(qVar, "onChange");
        return new b(t10, qVar);
    }
}
