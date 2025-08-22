package y0;

import androidx.lifecycle.u0;
import androidx.lifecycle.viewmodel.ViewModelFactoryDsl;
import androidx.lifecycle.w0;
import fm.a;
import gm.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;

@ViewModelFactoryDsl
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\b\bJ\u0006\u0010\r\u001a\u00020\fR\u001e\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010¨\u0006\u0014"}, d2 = {"Ly0/c;", "", "Landroidx/lifecycle/u0;", "T", "Lkotlin/reflect/d;", "clazz", "Lkotlin/Function1;", "Ly0/a;", "Lkotlin/ExtensionFunctionType;", "initializer", "Lkotlin/d1;", "a", "Landroidx/lifecycle/w0$b;", "b", "", "Ly0/g;", "Ljava/util/List;", "initializers", "<init>", "()V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<g<?>> f16458a = new ArrayList();

    public final <T extends u0> void a(@NotNull d<T> dVar, @NotNull l<? super a, ? extends T> lVar) {
        f0.p(dVar, "clazz");
        f0.p(lVar, "initializer");
        this.f16458a.add(new g(a.e(dVar), lVar));
    }

    @NotNull
    public final w0.b b() {
        Object[] array = this.f16458a.toArray(new g[0]);
        if (array != null) {
            g[] gVarArr = (g[]) array;
            return new b((g[]) Arrays.copyOf(gVarArr, gVarArr.length));
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }
}
