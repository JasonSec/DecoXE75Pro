package cc;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeAdapter;
import com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u0018J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016J(\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcc/b;", "Landroidx/recyclerview/widget/RecyclerView$l;", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroid/view/View;", "child", "", "k", "Landroid/graphics/Canvas;", "c", "Landroidx/recyclerview/widget/RecyclerView$x;", "state", "Lkotlin/d1;", "g", "Landroid/graphics/Rect;", "outRect", "view", "e", "Landroid/graphics/drawable/Drawable;", "a", "Landroid/graphics/drawable/Drawable;", "j", "()Landroid/graphics/drawable/Drawable;", "l", "(Landroid/graphics/drawable/Drawable;)V", "divider", "<init>", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class b extends RecyclerView.l {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Drawable f53695a;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f53696a;

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|1|2|3|4|5|6|7|8|9|10|11|12|13|15) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation[] r0 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView.ListOrientation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation r1 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView.ListOrientation.VERTICAL_LIST_WITH_VERTICAL_DRAGGING     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation r1 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView.ListOrientation.VERTICAL_LIST_WITH_UNCONSTRAINED_DRAGGING     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation r1 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView.ListOrientation.HORIZONTAL_LIST_WITH_UNCONSTRAINED_DRAGGING     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation r1 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView.ListOrientation.HORIZONTAL_LIST_WITH_HORIZONTAL_DRAGGING     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation r1 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView.ListOrientation.GRID_LIST_WITH_HORIZONTAL_SWIPING     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation r1 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView.ListOrientation.GRID_LIST_WITH_VERTICAL_SWIPING     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                f53696a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: cc.b.a.<clinit>():void");
        }
    }

    public b(@NotNull Drawable drawable) {
        f0.p(drawable, "divider");
        this.f53695a = drawable;
    }

    private final boolean k(RecyclerView recyclerView, View view) {
        RecyclerView.a0 childViewHolder = recyclerView.getChildViewHolder(view);
        f0.n(childViewHolder, "null cannot be cast to non-null type com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeAdapter.ViewHolder");
        DragDropSwipeAdapter.a aVar = (DragDropSwipeAdapter.a) childViewHolder;
        return aVar.X() || aVar.Y();
    }

    public void e(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.x xVar) {
        f0.p(rect, "outRect");
        f0.p(view, "view");
        f0.p(recyclerView, "parent");
        f0.p(xVar, "state");
        super.e(rect, view, recyclerView, xVar);
        if (recyclerView instanceof DragDropSwipeRecyclerView) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (childAdapterPosition != 0) {
                DragDropSwipeRecyclerView dragDropSwipeRecyclerView = (DragDropSwipeRecyclerView) recyclerView;
                DragDropSwipeRecyclerView.ListOrientation orientation = dragDropSwipeRecyclerView.getOrientation();
                switch (orientation == null ? -1 : a.f53696a[orientation.ordinal()]) {
                    case 1:
                    case 2:
                        rect.top = this.f53695a.getIntrinsicHeight();
                        return;
                    case 3:
                    case 4:
                        break;
                    case 5:
                    case 6:
                        if (childAdapterPosition >= dragDropSwipeRecyclerView.getNumOfColumnsPerRowInGridList()) {
                            rect.top = this.f53695a.getIntrinsicHeight();
                        }
                        if (childAdapterPosition < dragDropSwipeRecyclerView.getNumOfRowsPerColumnInGridList()) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
                rect.left = this.f53695a.getIntrinsicWidth();
                return;
            }
            return;
        }
        throw new TypeCastException("The recycler view must be an extension of DragDropSwipeRecyclerView.");
    }

    public void g(@NotNull Canvas canvas, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.x xVar) {
        Object obj;
        int i10;
        Float f10;
        Integer num;
        Integer num2;
        Drawable drawable;
        Canvas canvas2;
        View view;
        f0.p(canvas, "c");
        f0.p(recyclerView, "parent");
        f0.p(xVar, "state");
        if (recyclerView instanceof DragDropSwipeRecyclerView) {
            int childCount = ((DragDropSwipeRecyclerView) recyclerView).getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = recyclerView.getChildAt(i11);
                f0.o(childAt, "child");
                if (!k(recyclerView, childAt)) {
                    DragDropSwipeRecyclerView.ListOrientation orientation = ((DragDropSwipeRecyclerView) recyclerView).getOrientation();
                    switch (orientation == null ? -1 : a.f53696a[orientation.ordinal()]) {
                        case 1:
                        case 2:
                            a.b(childAt, canvas, this.f53695a, (Integer) null, (Integer) null, (Float) null, 56, (Object) null);
                            continue;
                        case 3:
                        case 4:
                            drawable = this.f53695a;
                            num2 = null;
                            num = null;
                            f10 = null;
                            i10 = 56;
                            obj = null;
                            view = childAt;
                            canvas2 = canvas;
                            break;
                        case 5:
                        case 6:
                            num2 = null;
                            num = null;
                            f10 = null;
                            i10 = 56;
                            obj = null;
                            view = childAt;
                            canvas2 = canvas;
                            a.b(view, canvas2, this.f53695a, (Integer) null, (Integer) null, (Float) null, 56, (Object) null);
                            drawable = this.f53695a;
                            break;
                    }
                    a.d(view, canvas2, drawable, num2, num, f10, i10, obj);
                }
            }
            return;
        }
        throw new TypeCastException("The recycler view must be an extension of DragDropSwipeRecyclerView.");
    }

    @NotNull
    public final Drawable j() {
        return this.f53695a;
    }

    public final void l(@NotNull Drawable drawable) {
        f0.p(drawable, "<set-?>");
        this.f53695a = drawable;
    }
}
