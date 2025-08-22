package androidx.collection;

import com.tplink.lib.networktoolsbox.common.utils.h;
import gm.p;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.n0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n\u001a0\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00028\u0000H\n¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0002\u001a0\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00028\u0000H\b¢\u0006\u0004\b\r\u0010\u000e\u001a6\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0012\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\b\u001a/\u0010\u0013\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aQ\u0010\u0019\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000126\u0010\u0018\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0015H\b\u001a\u0016\u0010\u001b\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001\u001a\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001\"\"\u0010!\u001a\u00020\u001e\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00018Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"T", "Landroidx/collection/h;", "", "key", "", "a", "value", "Lkotlin/d1;", "j", "(Landroidx/collection/h;JLjava/lang/Object;)V", "other", "h", "defaultValue", "c", "(Landroidx/collection/h;JLjava/lang/Object;)Ljava/lang/Object;", "Lkotlin/Function0;", "d", "(Landroidx/collection/h;JLgm/a;)Ljava/lang/Object;", "f", "i", "(Landroidx/collection/h;JLjava/lang/Object;)Z", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "action", "b", "Lkotlin/collections/n0;", "g", "", "k", "", "e", "(Landroidx/collection/h;)I", "size", "collection-ktx"}, k = 2, mv = {1, 4, 0})
public final class i {

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"androidx/collection/i$a", "Lkotlin/collections/n0;", "", "hasNext", "", "b", "", "a", "I", "c", "()I", "d", "(I)V", "index", "collection-ktx"}, k = 1, mv = {1, 4, 0})
    public static final class a extends n0 {

        /* renamed from: a  reason: collision with root package name */
        private int f5455a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f5456b;

        a(h<T> hVar) {
            this.f5456b = hVar;
        }

        public long b() {
            h hVar = this.f5456b;
            int i10 = this.f5455a;
            this.f5455a = i10 + 1;
            return hVar.o(i10);
        }

        public final int c() {
            return this.f5455a;
        }

        public final void d(int i10) {
            this.f5455a = i10;
        }

        public boolean hasNext() {
            return this.f5455a < this.f5456b.y();
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\t\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"androidx/collection/i$b", "", "", "hasNext", "kotlin.jvm.PlatformType", "next", "()Ljava/lang/Object;", "", "a", "I", "()I", "b", "(I)V", "index", "collection-ktx"}, k = 1, mv = {1, 4, 0})
    public static final class b implements Iterator<T>, hm.a {

        /* renamed from: a  reason: collision with root package name */
        private int f5457a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f5458b;

        b(h<T> hVar) {
            this.f5458b = hVar;
        }

        public final int a() {
            return this.f5457a;
        }

        public final void b(int i10) {
            this.f5457a = i10;
        }

        public boolean hasNext() {
            return this.f5457a < this.f5458b.y();
        }

        public T next() {
            h hVar = this.f5458b;
            int i10 = this.f5457a;
            this.f5457a = i10 + 1;
            return hVar.z(i10);
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final <T> boolean a(@NotNull h<T> hVar, long j10) {
        f0.q(hVar, "receiver$0");
        return hVar.e(j10);
    }

    public static final <T> void b(@NotNull h<T> hVar, @NotNull p<? super Long, ? super T, d1> pVar) {
        f0.q(hVar, "receiver$0");
        f0.q(pVar, h.f54092e);
        int y10 = hVar.y();
        for (int i10 = 0; i10 < y10; i10++) {
            pVar.invoke(Long.valueOf(hVar.o(i10)), hVar.z(i10));
        }
    }

    public static final <T> T c(@NotNull h<T> hVar, long j10, T t10) {
        f0.q(hVar, "receiver$0");
        return hVar.j(j10, t10);
    }

    public static final <T> T d(@NotNull h<T> hVar, long j10, @NotNull gm.a<? extends T> aVar) {
        f0.q(hVar, "receiver$0");
        f0.q(aVar, "defaultValue");
        T i10 = hVar.i(j10);
        return i10 != null ? i10 : aVar.invoke();
    }

    public static final <T> int e(@NotNull h<T> hVar) {
        f0.q(hVar, "receiver$0");
        return hVar.y();
    }

    public static final <T> boolean f(@NotNull h<T> hVar) {
        f0.q(hVar, "receiver$0");
        return !hVar.n();
    }

    @NotNull
    public static final <T> n0 g(@NotNull h<T> hVar) {
        f0.q(hVar, "receiver$0");
        return new a(hVar);
    }

    @NotNull
    public static final <T> h<T> h(@NotNull h<T> hVar, @NotNull h<T> hVar2) {
        f0.q(hVar, "receiver$0");
        f0.q(hVar2, "other");
        h<T> hVar3 = new h<>(hVar.y() + hVar2.y());
        hVar3.q(hVar);
        hVar3.q(hVar2);
        return hVar3;
    }

    @Deprecated(message = "Replaced with member function. Remove extension import!")
    public static final <T> boolean i(@NotNull h<T> hVar, long j10, T t10) {
        f0.q(hVar, "receiver$0");
        return hVar.t(j10, t10);
    }

    public static final <T> void j(@NotNull h<T> hVar, long j10, T t10) {
        f0.q(hVar, "receiver$0");
        hVar.p(j10, t10);
    }

    @NotNull
    public static final <T> Iterator<T> k(@NotNull h<T> hVar) {
        f0.q(hVar, "receiver$0");
        return new b(hVar);
    }
}
