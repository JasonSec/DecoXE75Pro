package androidx.collection;

import com.tplink.lib.networktoolsbox.common.utils.h;
import gm.p;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.m0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n\u001a0\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00028\u0000H\n¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0002\u001a0\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00028\u0000H\b¢\u0006\u0004\b\r\u0010\u000e\u001a6\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0012\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\b\u001a/\u0010\u0013\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aQ\u0010\u0019\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000126\u0010\u0018\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0015H\b\u001a\u0016\u0010\u001b\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001\u001a\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001\"\"\u0010 \u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00018Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"T", "Landroidx/collection/m;", "", "key", "", "a", "value", "Lkotlin/d1;", "j", "(Landroidx/collection/m;ILjava/lang/Object;)V", "other", "h", "defaultValue", "c", "(Landroidx/collection/m;ILjava/lang/Object;)Ljava/lang/Object;", "Lkotlin/Function0;", "d", "(Landroidx/collection/m;ILgm/a;)Ljava/lang/Object;", "f", "i", "(Landroidx/collection/m;ILjava/lang/Object;)Z", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "action", "b", "Lkotlin/collections/m0;", "g", "", "k", "e", "(Landroidx/collection/m;)I", "size", "collection-ktx"}, k = 2, mv = {1, 4, 0})
public final class n {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\"\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"androidx/collection/n$a", "Lkotlin/collections/m0;", "", "hasNext", "", "b", "a", "I", "c", "()I", "d", "(I)V", "index", "collection-ktx"}, k = 1, mv = {1, 4, 0})
    public static final class a extends m0 {

        /* renamed from: a  reason: collision with root package name */
        private int f5491a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m f5492b;

        a(m<T> mVar) {
            this.f5492b = mVar;
        }

        public int b() {
            m mVar = this.f5492b;
            int i10 = this.f5491a;
            this.f5491a = i10 + 1;
            return mVar.o(i10);
        }

        public final int c() {
            return this.f5491a;
        }

        public final void d(int i10) {
            this.f5491a = i10;
        }

        public boolean hasNext() {
            return this.f5491a < this.f5492b.z();
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\t\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"androidx/collection/n$b", "", "", "hasNext", "kotlin.jvm.PlatformType", "next", "()Ljava/lang/Object;", "", "a", "I", "()I", "b", "(I)V", "index", "collection-ktx"}, k = 1, mv = {1, 4, 0})
    public static final class b implements Iterator<T>, hm.a {

        /* renamed from: a  reason: collision with root package name */
        private int f5493a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m f5494b;

        b(m<T> mVar) {
            this.f5494b = mVar;
        }

        public final int a() {
            return this.f5493a;
        }

        public final void b(int i10) {
            this.f5493a = i10;
        }

        public boolean hasNext() {
            return this.f5493a < this.f5494b.z();
        }

        public T next() {
            m mVar = this.f5494b;
            int i10 = this.f5493a;
            this.f5493a = i10 + 1;
            return mVar.A(i10);
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final <T> boolean a(@NotNull m<T> mVar, int i10) {
        f0.q(mVar, "receiver$0");
        return mVar.e(i10);
    }

    public static final <T> void b(@NotNull m<T> mVar, @NotNull p<? super Integer, ? super T, d1> pVar) {
        f0.q(mVar, "receiver$0");
        f0.q(pVar, h.f54092e);
        int z10 = mVar.z();
        for (int i10 = 0; i10 < z10; i10++) {
            pVar.invoke(Integer.valueOf(mVar.o(i10)), mVar.A(i10));
        }
    }

    public static final <T> T c(@NotNull m<T> mVar, int i10, T t10) {
        f0.q(mVar, "receiver$0");
        return mVar.j(i10, t10);
    }

    public static final <T> T d(@NotNull m<T> mVar, int i10, @NotNull gm.a<? extends T> aVar) {
        f0.q(mVar, "receiver$0");
        f0.q(aVar, "defaultValue");
        T i11 = mVar.i(i10);
        return i11 != null ? i11 : aVar.invoke();
    }

    public static final <T> int e(@NotNull m<T> mVar) {
        f0.q(mVar, "receiver$0");
        return mVar.z();
    }

    public static final <T> boolean f(@NotNull m<T> mVar) {
        f0.q(mVar, "receiver$0");
        return !mVar.n();
    }

    @NotNull
    public static final <T> m0 g(@NotNull m<T> mVar) {
        f0.q(mVar, "receiver$0");
        return new a(mVar);
    }

    @NotNull
    public static final <T> m<T> h(@NotNull m<T> mVar, @NotNull m<T> mVar2) {
        f0.q(mVar, "receiver$0");
        f0.q(mVar2, "other");
        m<T> mVar3 = new m<>(mVar.z() + mVar2.z());
        mVar3.q(mVar);
        mVar3.q(mVar2);
        return mVar3;
    }

    @Deprecated(message = "Replaced with member function. Remove extension import!")
    public static final <T> boolean i(@NotNull m<T> mVar, int i10, T t10) {
        f0.q(mVar, "receiver$0");
        return mVar.t(i10, t10);
    }

    public static final <T> void j(@NotNull m<T> mVar, int i10, T t10) {
        f0.q(mVar, "receiver$0");
        mVar.p(i10, t10);
    }

    @NotNull
    public static final <T> Iterator<T> k(@NotNull m<T> mVar) {
        f0.q(mVar, "receiver$0");
        return new b(mVar);
    }
}
