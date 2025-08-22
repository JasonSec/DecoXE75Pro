package com.tplink.apps.feature.qos.dpi.adapter;

import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a-\u0010\t\u001a\u00020\b*\u00020\u00002!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u0001\u001a\u001c\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000b*\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0002¨\u0006\u000e"}, d2 = {"Landroidx/recyclerview/widget/GridLayoutManager;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "position", "", "range", "Lkotlin/d1;", "a", "Landroidx/recyclerview/widget/ConcatAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "b", "dpi_release"}, k = 2, mv = {1, 7, 1})
public final class u {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/apps/feature/qos/dpi/adapter/u$a", "Landroidx/recyclerview/widget/GridLayoutManager$c;", "", "position", "f", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ l<Integer, Boolean> f38366e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f38367f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ GridLayoutManager.c f38368g;

        a(l<? super Integer, Boolean> lVar, int i10, GridLayoutManager.c cVar) {
            this.f38366e = lVar;
            this.f38367f = i10;
            this.f38368g = cVar;
        }

        public int f(int i10) {
            return this.f38366e.invoke(Integer.valueOf(i10)).booleanValue() ? this.f38367f : this.f38368g.f(i10);
        }
    }

    public static final void a(@NotNull GridLayoutManager gridLayoutManager, @NotNull l<? super Integer, Boolean> lVar) {
        f0.p(gridLayoutManager, "<this>");
        f0.p(lVar, "range");
        gridLayoutManager.F(new a(lVar, gridLayoutManager.v(), gridLayoutManager.z()));
    }

    @Nullable
    public static final RecyclerView.Adapter<? extends RecyclerView.a0> b(@NotNull ConcatAdapter concatAdapter, int i10) {
        f0.p(concatAdapter, "<this>");
        List<? extends RecyclerView.Adapter<? extends RecyclerView.a0>> g10 = concatAdapter.g();
        f0.o(g10, "adapters");
        for (RecyclerView.Adapter<? extends RecyclerView.a0> adapter : g10) {
            if (i10 >= adapter.getItemCount()) {
                i10 -= adapter.getItemCount();
            } else if (i10 < 0) {
                return null;
            } else {
                return adapter;
            }
        }
        return null;
    }
}
