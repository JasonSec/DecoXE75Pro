package com.tplink.design.indicator;

import android.content.Context;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import androidx.viewpager.widget.ViewPager;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/tplink/design/indicator/ViewPagerPageIndicator;", "Lcom/tplink/design/indicator/TPPageIndicator;", "Lkotlin/d1;", "i", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "setViewPager", "m", "Landroidx/viewpager/widget/ViewPager;", "pager", "Landroidx/viewpager/widget/ViewPager$i;", "n", "Landroidx/viewpager/widget/ViewPager$i;", "internalPageChangeListener", "Landroid/database/DataSetObserver;", "o", "Landroid/database/DataSetObserver;", "getDataSetObserver", "()Landroid/database/DataSetObserver;", "dataSetObserver", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class ViewPagerPageIndicator extends TPPageIndicator {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    public ViewPager f46358m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final ViewPager.i f46359n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final DataSetObserver f46360o;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/design/indicator/ViewPagerPageIndicator$a", "Landroid/database/DataSetObserver;", "Lkotlin/d1;", "onChanged", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends DataSetObserver {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewPagerPageIndicator f46361a;

        a(ViewPagerPageIndicator viewPagerPageIndicator) {
            this.f46361a = viewPagerPageIndicator;
        }

        public void onChanged() {
            int i10;
            super.onChanged();
            if (this.f46361a.f46358m != null) {
                ViewPager h10 = this.f46361a.f46358m;
                f0.m(h10);
                androidx.viewpager.widget.a adapter = h10.getAdapter();
                int e10 = adapter != null ? adapter.e() : 0;
                int childCount = this.f46361a.getChildCount();
                ViewPagerPageIndicator viewPagerPageIndicator = this.f46361a;
                if (e10 != childCount) {
                    if (viewPagerPageIndicator.getLastPosition() < e10) {
                        ViewPager h11 = this.f46361a.f46358m;
                        f0.m(h11);
                        i10 = h11.getCurrentItem();
                    } else {
                        i10 = -1;
                    }
                    viewPagerPageIndicator.setLastPosition(i10);
                    this.f46361a.i();
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/design/indicator/ViewPagerPageIndicator$b", "Landroidx/viewpager/widget/ViewPager$i;", "", "position", "", "positionOffset", "positionOffsetPixels", "Lkotlin/d1;", "b", "a", "state", "c", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements ViewPager.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewPagerPageIndicator f46362a;

        b(ViewPagerPageIndicator viewPagerPageIndicator) {
            this.f46362a = viewPagerPageIndicator;
        }

        public void a(int i10) {
            ViewPager h10 = this.f46362a.f46358m;
            f0.m(h10);
            if (h10.getAdapter() != null) {
                ViewPager h11 = this.f46362a.f46358m;
                f0.m(h11);
                androidx.viewpager.widget.a adapter = h11.getAdapter();
                f0.m(adapter);
                if (adapter.e() > 0) {
                    this.f46362a.f(i10);
                }
            }
        }

        public void b(int i10, float f10, int i11) {
        }

        public void c(int i10) {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ViewPagerPageIndicator(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ViewPagerPageIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ViewPagerPageIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ViewPagerPageIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        this.f46359n = new b(this);
        this.f46360o = new a(this);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ViewPagerPageIndicator(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.pageIndicatorStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_PageIndicator : i11);
    }

    /* access modifiers changed from: private */
    public final void i() {
        ViewPager viewPager = this.f46358m;
        f0.m(viewPager);
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        int e10 = adapter != null ? adapter.e() : 0;
        ViewPager viewPager2 = this.f46358m;
        f0.m(viewPager2);
        e(e10, viewPager2.getCurrentItem());
    }

    @NotNull
    public final DataSetObserver getDataSetObserver() {
        return this.f46360o;
    }

    public final void setViewPager(@Nullable ViewPager viewPager) {
        this.f46358m = viewPager;
        if (viewPager != null) {
            f0.m(viewPager);
            if (viewPager.getAdapter() != null) {
                setLastPosition(-1);
                i();
                ViewPager viewPager2 = this.f46358m;
                f0.m(viewPager2);
                viewPager2.O(this.f46359n);
                ViewPager viewPager3 = this.f46358m;
                f0.m(viewPager3);
                viewPager3.c(this.f46359n);
                ViewPager.i iVar = this.f46359n;
                ViewPager viewPager4 = this.f46358m;
                f0.m(viewPager4);
                iVar.a(viewPager4.getCurrentItem());
            }
        }
    }
}
