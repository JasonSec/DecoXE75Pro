package com.tplink.apps.feature.qos.dpi.adapter;

import android.view.View;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B!\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007H\u0016R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/s;", "T", "Landroidx/recyclerview/widget/n$f;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView$a0;", "viewHolder", "", "l", "target", "", "A", "direction", "Lkotlin/d1;", "D", "Landroid/view/View$OnClickListener;", "i", "Landroid/view/View$OnClickListener;", "onItemSortChangeListener", "Lcom/tplink/apps/feature/qos/dpi/adapter/r;", "j", "Lcom/tplink/apps/feature/qos/dpi/adapter/r;", "mAdapter", "adapter", "<init>", "(Lcom/tplink/apps/feature/qos/dpi/adapter/r;Landroid/view/View$OnClickListener;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class s<T> extends n.f {
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private final View.OnClickListener f38364i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private r<T> f38365j;

    public s(@NotNull r<T> rVar, @Nullable View.OnClickListener onClickListener) {
        f0.p(rVar, "adapter");
        this.f38364i = onClickListener;
        this.f38365j = rVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(r rVar, View.OnClickListener onClickListener, int i10, u uVar) {
        this(rVar, (i10 & 2) != 0 ? null : onClickListener);
    }

    public boolean A(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.a0 a0Var, @NotNull RecyclerView.a0 a0Var2) {
        f0.p(recyclerView, "recyclerView");
        f0.p(a0Var, "viewHolder");
        f0.p(a0Var2, v.a.M);
        int m10 = a0Var.m();
        int m11 = a0Var2.m();
        if (m10 < m11) {
            int i10 = m10;
            while (i10 < m11) {
                int i11 = i10 + 1;
                Collections.swap(this.f38365j.e(), i10, i11);
                i10 = i11;
            }
        } else {
            int i12 = m11 + 1;
            if (i12 <= m10) {
                int i13 = m10;
                while (true) {
                    Collections.swap(this.f38365j.e(), i13, i13 - 1);
                    if (i13 == i12) {
                        break;
                    }
                    i13--;
                }
            }
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyItemMoved(m10, m11);
        }
        RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyItemChanged(m10);
        }
        RecyclerView.Adapter adapter3 = recyclerView.getAdapter();
        if (adapter3 != null) {
            adapter3.notifyItemChanged(m11);
        }
        View.OnClickListener onClickListener = this.f38364i;
        if (onClickListener == null) {
            return true;
        }
        onClickListener.onClick(recyclerView);
        return true;
    }

    public void D(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "viewHolder");
        int m10 = a0Var.m();
        if (i10 == 32) {
            List<T> e10 = this.f38365j.e();
            f0.n(e10, "null cannot be cast to non-null type java.util.ArrayList<T of com.tplink.apps.feature.qos.dpi.adapter.DragSortItemTouchCallBack>");
            ((ArrayList) e10).remove(m10);
            this.f38365j.notifyItemRemoved(m10);
        }
    }

    public int l(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.a0 a0Var) {
        f0.p(recyclerView, "recyclerView");
        f0.p(a0Var, "viewHolder");
        return n.f.v(recyclerView.getLayoutManager() != null ? 3 : 0, 0);
    }
}
