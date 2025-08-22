package com.tplink.design.indicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d0;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u000b\u0012\b\b\u0002\u0010 \u001a\u00020\u000b¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u001c\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006#"}, d2 = {"Lcom/tplink/design/indicator/RecyclerViewPageIndicator;", "Lcom/tplink/design/indicator/TPPageIndicator;", "Lkotlin/d1;", "j", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/d0;", "snapHelper", "i", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "layoutManager", "", "k", "m", "Landroidx/recyclerview/widget/RecyclerView;", "n", "Landroidx/recyclerview/widget/d0;", "Landroidx/recyclerview/widget/RecyclerView$q;", "o", "Landroidx/recyclerview/widget/RecyclerView$q;", "internalOnScrollListener", "Landroidx/recyclerview/widget/RecyclerView$i;", "p", "Landroidx/recyclerview/widget/RecyclerView$i;", "getAdapterDataObserver", "()Landroidx/recyclerview/widget/RecyclerView$i;", "adapterDataObserver", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class RecyclerViewPageIndicator extends TPPageIndicator {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    public RecyclerView f46297m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private d0 f46298n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final RecyclerView.q f46299o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final RecyclerView.i f46300p;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\"\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J \u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u000f"}, d2 = {"com/tplink/design/indicator/RecyclerViewPageIndicator$a", "Landroidx/recyclerview/widget/RecyclerView$i;", "Lkotlin/d1;", "onChanged", "", "positionStart", "itemCount", "onItemRangeChanged", "", "payload", "onItemRangeInserted", "onItemRangeRemoved", "fromPosition", "toPosition", "onItemRangeMoved", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerViewPageIndicator f46301a;

        a(RecyclerViewPageIndicator recyclerViewPageIndicator) {
            this.f46301a = recyclerViewPageIndicator;
        }

        public void onChanged() {
            int i10;
            super.onChanged();
            if (this.f46301a.f46297m != null) {
                RecyclerView h10 = this.f46301a.f46297m;
                f0.m(h10);
                RecyclerView.Adapter adapter = h10.getAdapter();
                int itemCount = adapter != null ? adapter.getItemCount() : 0;
                int childCount = this.f46301a.getChildCount();
                RecyclerViewPageIndicator recyclerViewPageIndicator = this.f46301a;
                if (itemCount != childCount) {
                    if (recyclerViewPageIndicator.getLastPosition() < itemCount) {
                        RecyclerViewPageIndicator recyclerViewPageIndicator2 = this.f46301a;
                        RecyclerView h11 = recyclerViewPageIndicator2.f46297m;
                        f0.m(h11);
                        i10 = recyclerViewPageIndicator2.k(h11.getLayoutManager());
                    } else {
                        i10 = -1;
                    }
                    recyclerViewPageIndicator.setLastPosition(i10);
                    this.f46301a.j();
                }
            }
        }

        public void onItemRangeChanged(int i10, int i11) {
            super.onItemRangeChanged(i10, i11);
            onChanged();
        }

        public void onItemRangeChanged(int i10, int i11, @Nullable Object obj) {
            super.onItemRangeChanged(i10, i11, obj);
            onChanged();
        }

        public void onItemRangeInserted(int i10, int i11) {
            super.onItemRangeInserted(i10, i11);
            onChanged();
        }

        public void onItemRangeMoved(int i10, int i11, int i12) {
            super.onItemRangeMoved(i10, i11, i12);
            onChanged();
        }

        public void onItemRangeRemoved(int i10, int i11) {
            super.onItemRangeRemoved(i10, i11);
            onChanged();
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/design/indicator/RecyclerViewPageIndicator$b", "Landroidx/recyclerview/widget/RecyclerView$q;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "Lkotlin/d1;", "onScrolled", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.q {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerViewPageIndicator f46302a;

        b(RecyclerViewPageIndicator recyclerViewPageIndicator) {
            this.f46302a = recyclerViewPageIndicator;
        }

        public void onScrolled(@NotNull @NonNull RecyclerView recyclerView, int i10, int i11) {
            f0.p(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            int k10 = this.f46302a.k(recyclerView.getLayoutManager());
            if (k10 != -1) {
                this.f46302a.f(k10);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RecyclerViewPageIndicator(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RecyclerViewPageIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RecyclerViewPageIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RecyclerViewPageIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        this.f46299o = new b(this);
        this.f46300p = new a(this);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RecyclerViewPageIndicator(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.pageIndicatorStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_PageIndicator : i11);
    }

    /* access modifiers changed from: private */
    public final void j() {
        RecyclerView recyclerView = this.f46297m;
        f0.m(recyclerView);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        RecyclerView recyclerView2 = this.f46297m;
        f0.m(recyclerView2);
        e(itemCount, k(recyclerView2.getLayoutManager()));
    }

    @NotNull
    public final RecyclerView.i getAdapterDataObserver() {
        return this.f46300p;
    }

    public final void i(@NotNull @NonNull RecyclerView recyclerView, @Nullable @NonNull d0 d0Var) {
        f0.p(recyclerView, "recyclerView");
        this.f46297m = recyclerView;
        this.f46298n = d0Var;
        setLastPosition(-1);
        j();
        recyclerView.removeOnScrollListener(this.f46299o);
        recyclerView.addOnScrollListener(this.f46299o);
    }

    public final int k(@Nullable RecyclerView.LayoutManager layoutManager) {
        if (layoutManager == null) {
            return -1;
        }
        d0 d0Var = this.f46298n;
        View findSnapView = d0Var != null ? d0Var.findSnapView(layoutManager) : null;
        if (findSnapView == null) {
            return -1;
        }
        return layoutManager.getPosition(findSnapView);
    }
}
