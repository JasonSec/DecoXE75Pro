package com.tplink.design.indicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/tplink/design/indicator/ViewPager2PageIndicator;", "Lcom/tplink/design/indicator/TPPageIndicator;", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Lkotlin/d1;", "l", "m", "n", "k", "setViewPager", "", "contentDescription", "setContentDescription", "Landroidx/viewpager2/widget/ViewPager2;", "pager", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "internalPageChangeCallback", "Landroidx/recyclerview/widget/RecyclerView$i;", "o", "Landroidx/recyclerview/widget/RecyclerView$i;", "getAdapterDataObserver", "()Landroidx/recyclerview/widget/RecyclerView$i;", "adapterDataObserver", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class ViewPager2PageIndicator extends TPPageIndicator {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    public ViewPager2 f46353m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final ViewPager2.OnPageChangeCallback f46354n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final RecyclerView.i f46355o;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\"\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J \u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u000f"}, d2 = {"com/tplink/design/indicator/ViewPager2PageIndicator$a", "Landroidx/recyclerview/widget/RecyclerView$i;", "Lkotlin/d1;", "onChanged", "", "positionStart", "itemCount", "onItemRangeChanged", "", "payload", "onItemRangeInserted", "onItemRangeRemoved", "fromPosition", "toPosition", "onItemRangeMoved", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewPager2PageIndicator f46356a;

        a(ViewPager2PageIndicator viewPager2PageIndicator) {
            this.f46356a = viewPager2PageIndicator;
        }

        public void onChanged() {
            int i10;
            super.onChanged();
            if (this.f46356a.f46353m != null) {
                ViewPager2 h10 = this.f46356a.f46353m;
                f0.m(h10);
                RecyclerView.Adapter adapter = h10.getAdapter();
                int itemCount = adapter != null ? adapter.getItemCount() : 0;
                int childCount = this.f46356a.getChildCount();
                ViewPager2PageIndicator viewPager2PageIndicator = this.f46356a;
                if (itemCount != childCount) {
                    if (viewPager2PageIndicator.getLastPosition() < itemCount) {
                        ViewPager2 h11 = this.f46356a.f46353m;
                        f0.m(h11);
                        i10 = h11.getCurrentItem();
                    } else {
                        i10 = -1;
                    }
                    viewPager2PageIndicator.setLastPosition(i10);
                    this.f46356a.k();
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/design/indicator/ViewPager2PageIndicator$b", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "", "position", "Lkotlin/d1;", "onPageSelected", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewPager2PageIndicator f46357a;

        b(ViewPager2PageIndicator viewPager2PageIndicator) {
            this.f46357a = viewPager2PageIndicator;
        }

        public void onPageSelected(int i10) {
            if (i10 != this.f46357a.getLastPosition()) {
                ViewPager2 h10 = this.f46357a.f46353m;
                f0.m(h10);
                if (h10.getAdapter() != null) {
                    ViewPager2 h11 = this.f46357a.f46353m;
                    f0.m(h11);
                    RecyclerView.Adapter adapter = h11.getAdapter();
                    f0.m(adapter);
                    if (adapter.getItemCount() > 0) {
                        this.f46357a.f(i10);
                    }
                }
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ViewPager2PageIndicator(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ViewPager2PageIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ViewPager2PageIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ViewPager2PageIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        this.f46354n = new b(this);
        this.f46355o = new a(this);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ViewPager2PageIndicator(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.pageIndicatorStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_PageIndicator : i11);
    }

    /* access modifiers changed from: private */
    public final void k() {
        ViewPager2 viewPager2 = this.f46353m;
        f0.m(viewPager2);
        RecyclerView.Adapter adapter = viewPager2.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        ViewPager2 viewPager22 = this.f46353m;
        f0.m(viewPager22);
        e(itemCount, viewPager22.getCurrentItem());
    }

    private final void l(ViewPager2 viewPager2) {
        g.g(this).r(new ViewPager2PageIndicator$initAccessibility$1(viewPager2)).j(new ViewPager2PageIndicator$initAccessibility$2(this, viewPager2)).c(new ViewPager2PageIndicator$initAccessibility$3(this, viewPager2));
    }

    /* access modifiers changed from: private */
    public final void m(ViewPager2 viewPager2) {
        int currentItem = viewPager2.getCurrentItem();
        RecyclerView.Adapter adapter = viewPager2.getAdapter();
        f0.m(adapter);
        if (currentItem != adapter.getItemCount() - 1) {
            int currentItem2 = viewPager2.getCurrentItem() + 1;
            viewPager2.setCurrentItem(currentItem2);
            f(currentItem2);
        }
    }

    /* access modifiers changed from: private */
    public final void n(ViewPager2 viewPager2) {
        if (viewPager2.getCurrentItem() > 0) {
            int currentItem = viewPager2.getCurrentItem() - 1;
            viewPager2.setCurrentItem(currentItem);
            f(currentItem);
        }
    }

    @NotNull
    public final RecyclerView.i getAdapterDataObserver() {
        return this.f46355o;
    }

    public void setContentDescription(@Nullable CharSequence charSequence) {
        super.setContentDescription(charSequence);
        g.g(this).r(new ViewPager2PageIndicator$setContentDescription$1(charSequence));
    }

    public final void setViewPager(@Nullable ViewPager2 viewPager2) {
        setFocusable(true);
        this.f46353m = viewPager2;
        if (viewPager2 != null) {
            f0.m(viewPager2);
            if (viewPager2.getAdapter() != null) {
                setLastPosition(-1);
                k();
                ViewPager2 viewPager22 = this.f46353m;
                f0.m(viewPager22);
                viewPager22.unregisterOnPageChangeCallback(this.f46354n);
                ViewPager2 viewPager23 = this.f46353m;
                f0.m(viewPager23);
                viewPager23.registerOnPageChangeCallback(this.f46354n);
                ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f46354n;
                ViewPager2 viewPager24 = this.f46353m;
                f0.m(viewPager24);
                onPageChangeCallback.onPageSelected(viewPager24.getCurrentItem());
                ViewPager2 viewPager25 = this.f46353m;
                f0.m(viewPager25);
                l(viewPager25);
            }
        }
    }
}
