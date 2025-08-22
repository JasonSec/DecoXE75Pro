package androidx.navigation;

import android.os.Bundle;
import androidx.core.os.c;
import gm.l;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u0007\u001a\u00020\u00042\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R%\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0019¨\u0006\u001d"}, d2 = {"Landroidx/navigation/k;", "", "Lkotlin/Function1;", "Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "optionsBuilder", "d", "Landroidx/navigation/j;", "a", "()Landroidx/navigation/j;", "", "I", "c", "()I", "e", "(I)V", "destinationId", "", "", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "defaultArguments", "Landroidx/navigation/h0;", "Landroidx/navigation/h0;", "navOptions", "<init>", "()V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
@NavDestinationDsl
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private int f12696a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Object> f12697b = new LinkedHashMap();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private h0 f12698c;

    @NotNull
    public final j a() {
        Bundle bundle;
        int i10 = this.f12696a;
        h0 h0Var = this.f12698c;
        if (this.f12697b.isEmpty()) {
            bundle = null;
        } else {
            Object[] array = w0.J1(this.f12697b).toArray(new Pair[0]);
            if (array != null) {
                Pair[] pairArr = (Pair[]) array;
                bundle = c.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
        }
        return new j(i10, h0Var, bundle);
    }

    @NotNull
    public final Map<String, Object> b() {
        return this.f12697b;
    }

    public final int c() {
        return this.f12696a;
    }

    public final void d(@NotNull l<? super NavOptionsBuilder, d1> lVar) {
        f0.p(lVar, "optionsBuilder");
        NavOptionsBuilder navOptionsBuilder = new NavOptionsBuilder();
        lVar.invoke(navOptionsBuilder);
        this.f12698c = navOptionsBuilder.b();
    }

    public final void e(int i10) {
        this.f12696a = i10;
    }
}
