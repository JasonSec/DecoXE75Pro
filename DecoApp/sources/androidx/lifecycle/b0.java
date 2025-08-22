package androidx.lifecycle;

import androidx.annotation.MainThread;
import gm.l;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a@\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0004\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004H\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\t"}, d2 = {"T", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/x;", "owner", "Lkotlin/Function1;", "Lkotlin/d1;", "onChanged", "Landroidx/lifecycle/g0;", "a", "lifecycle-livedata-core-ktx_release"}, k = 2, mv = {1, 6, 0})
public final class b0 {

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "kotlin.jvm.PlatformType", "t", "Lkotlin/d1;", "a", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 6, 0})
    public static final class a<T> implements g0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l<T, d1> f11959a;

        public a(l<? super T, d1> lVar) {
            this.f11959a = lVar;
        }

        public final void a(T t10) {
            this.f11959a.invoke(t10);
        }
    }

    @MainThread
    @NotNull
    @Deprecated(message = "This extension method is not required when using Kotlin 1.4. You should remove \"import androidx.lifecycle.observe\"")
    public static final <T> g0<T> a(@NotNull LiveData<T> liveData, @NotNull x xVar, @NotNull l<? super T, d1> lVar) {
        f0.p(liveData, "<this>");
        f0.p(xVar, "owner");
        f0.p(lVar, "onChanged");
        a aVar = new a(lVar);
        liveData.j(xVar, aVar);
        return aVar;
    }
}
