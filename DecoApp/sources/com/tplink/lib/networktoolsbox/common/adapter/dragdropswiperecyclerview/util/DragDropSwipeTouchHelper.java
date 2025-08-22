package com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util;

import android.graphics.Canvas;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeAdapter;
import com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView;
import com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.listener.OnItemSwipeListener;
import com.tplink.lib.networktoolsbox.common.utils.h;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0000\u0018\u00002\u00020\u0001:\u0004\u001eVWXB1\u0012\u0006\u0010(\u001a\u00020%\u0012\u0006\u0010,\u001a\u00020)\u0012\u0006\u00100\u001a\u00020-\u0012\u0006\u00103\u001a\u000201\u0012\b\u0010\u0019\u001a\u0004\u0018\u000104¢\u0006\u0004\bT\u0010UJD\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0015\u001a\u00020\fH\u0016J\b\u0010\u0016\u001a\u00020\fH\u0016J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J \u0010\u001c\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0016J \u0010\u001e\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0016J\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\nH\u0016J@\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J@\u0010#\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u001a\u0010$\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010!\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R\u0014\u0010(\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u00102R$\u0010\u0019\u001a\u0004\u0018\u0001048\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010A\u001a\u0004\u0018\u00010;8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010G\u001a\u00020\n8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\bB\u00107\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010K\u001a\u00020\n8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\bH\u00107\u001a\u0004\bI\u0010D\"\u0004\bJ\u0010FR\u0016\u0010N\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0016\u0010Q\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u00107R\u0014\u0010S\u001a\u00020;8BX\u0004¢\u0006\u0006\u001a\u0004\bR\u0010>¨\u0006Y"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper;", "Landroidx/recyclerview/widget/n$f;", "Landroid/graphics/Canvas;", "canvasUnder", "canvasOver", "Landroidx/recyclerview/widget/RecyclerView$a0;", "viewHolder", "", "dX", "dY", "", "actionState", "", "isCurrentlyActive", "Lkotlin/d1;", "J", "N", "O", "L", "K", "M", "t", "s", "n", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "l", "target", "A", "current", "a", "direction", "D", "c", "w", "x", "C", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$a;", "i", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$a;", "itemDragListener", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$b;", "j", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$b;", "itemSwipeListener", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemStateChangeListener;", "k", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemStateChangeListener;", "itemStateChangeListener", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemLayoutPositionChangeListener;", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemLayoutPositionChangeListener;", "itemLayoutPositionChangeListener", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView;", "m", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView;", "I", "()Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView;", "S", "(Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView;)V", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$ListOrientation;", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$ListOrientation;", "H", "()Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$ListOrientation;", "R", "(Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$ListOrientation;)V", "orientation", "o", "E", "()I", "P", "(I)V", "disabledDragFlagsValue", "p", "F", "Q", "disabledSwipeFlagsValue", "q", "Z", "isDragging", "r", "isSwiping", "initialItemPositionForOngoingDraggingEvent", "G", "mOrientation", "<init>", "(Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$a;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$b;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemStateChangeListener;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemLayoutPositionChangeListener;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView;)V", "OnItemLayoutPositionChangeListener", "OnItemStateChangeListener", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class DragDropSwipeTouchHelper extends n.f {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final a f53891i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final b f53892j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final OnItemStateChangeListener f53893k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final OnItemLayoutPositionChangeListener f53894l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private DragDropSwipeRecyclerView f53895m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private DragDropSwipeRecyclerView.ListOrientation f53896n;

    /* renamed from: o  reason: collision with root package name */
    private int f53897o;

    /* renamed from: p  reason: collision with root package name */
    private int f53898p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f53899q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f53900r;

    /* renamed from: s  reason: collision with root package name */
    private int f53901s = -1;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0010JD\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\fH\u0016¨\u0006\u0011"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemLayoutPositionChangeListener;", "", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemLayoutPositionChangeListener$Action;", "action", "Landroidx/recyclerview/widget/RecyclerView$a0;", "viewHolder", "", "offsetX", "offsetY", "Landroid/graphics/Canvas;", "canvasUnder", "canvasOver", "", "isUserControlled", "Lkotlin/d1;", "a", "Action", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public interface OnItemLayoutPositionChangeListener {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemLayoutPositionChangeListener$Action;", "", "(Ljava/lang/String;I)V", "DRAGGING", "SWIPING", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public enum Action {
            DRAGGING,
            SWIPING
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a {
            public static void a(@NotNull OnItemLayoutPositionChangeListener onItemLayoutPositionChangeListener, @NotNull Action action, @NotNull RecyclerView.a0 a0Var, int i10, int i11, @Nullable Canvas canvas, @Nullable Canvas canvas2, boolean z10) {
                f0.p(action, h.f54092e);
                f0.p(a0Var, "viewHolder");
            }
        }

        void a(@NotNull Action action, @NotNull RecyclerView.a0 a0Var, int i10, int i11, @Nullable Canvas canvas, @Nullable Canvas canvas2, boolean z10);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemStateChangeListener;", "", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemStateChangeListener$StateChangeType;", "newState", "Landroidx/recyclerview/widget/RecyclerView$a0;", "viewHolder", "Lkotlin/d1;", "a", "StateChangeType", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public interface OnItemStateChangeListener {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemStateChangeListener$StateChangeType;", "", "(Ljava/lang/String;I)V", "DRAG_STARTED", "DRAG_FINISHED", "SWIPE_STARTED", "SWIPE_FINISHED", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public enum StateChangeType {
            DRAG_STARTED,
            DRAG_FINISHED,
            SWIPE_STARTED,
            SWIPE_FINISHED
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a {
            public static void a(@NotNull OnItemStateChangeListener onItemStateChangeListener, @NotNull StateChangeType stateChangeType, @NotNull RecyclerView.a0 a0Var) {
                f0.p(stateChangeType, "newState");
                f0.p(a0Var, "viewHolder");
            }
        }

        void a(@NotNull StateChangeType stateChangeType, @NotNull RecyclerView.a0 a0Var);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&¨\u0006\n"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$a;", "", "", "previousPosition", "newPosition", "Lkotlin/d1;", "b", "initialPosition", "finalPosition", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(int i10, int i11);

        void b(int i10, int i11);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$b;", "", "", "position", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnItemSwipeListener$SwipeDirection;", "direction", "Lkotlin/d1;", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(int i10, @NotNull OnItemSwipeListener.SwipeDirection swipeDirection);
    }

    public DragDropSwipeTouchHelper(@NotNull a aVar, @NotNull b bVar, @NotNull OnItemStateChangeListener onItemStateChangeListener, @NotNull OnItemLayoutPositionChangeListener onItemLayoutPositionChangeListener, @Nullable DragDropSwipeRecyclerView dragDropSwipeRecyclerView) {
        f0.p(aVar, "itemDragListener");
        f0.p(bVar, "itemSwipeListener");
        f0.p(onItemStateChangeListener, "itemStateChangeListener");
        f0.p(onItemLayoutPositionChangeListener, "itemLayoutPositionChangeListener");
        this.f53891i = aVar;
        this.f53892j = bVar;
        this.f53893k = onItemStateChangeListener;
        this.f53894l = onItemLayoutPositionChangeListener;
        this.f53895m = dragDropSwipeRecyclerView;
    }

    private final DragDropSwipeRecyclerView.ListOrientation G() {
        DragDropSwipeRecyclerView.ListOrientation listOrientation = this.f53896n;
        if (listOrientation != null) {
            return listOrientation;
        }
        throw new NullPointerException("The orientation of the DragDropSwipeRecyclerView is not defined.");
    }

    private final void J(Canvas canvas, Canvas canvas2, RecyclerView.a0 a0Var, float f10, float f11, int i10, boolean z10) {
        OnItemLayoutPositionChangeListener.Action action = i10 != 1 ? i10 != 2 ? null : OnItemLayoutPositionChangeListener.Action.DRAGGING : OnItemLayoutPositionChangeListener.Action.SWIPING;
        if (action != null) {
            this.f53894l.a(action, a0Var, (int) f10, (int) f11, canvas, canvas2, z10);
        }
    }

    private final void K(RecyclerView.a0 a0Var) {
        int i10 = this.f53901s;
        int k10 = a0Var.k();
        this.f53899q = false;
        this.f53901s = -1;
        this.f53891i.a(i10, k10);
        this.f53893k.a(OnItemStateChangeListener.StateChangeType.DRAG_FINISHED, a0Var);
    }

    private final void L(RecyclerView.a0 a0Var) {
        if (this.f53899q) {
            K(a0Var);
        }
        if (this.f53900r) {
            M(a0Var);
        }
    }

    private final void M(RecyclerView.a0 a0Var) {
        this.f53900r = false;
        this.f53893k.a(OnItemStateChangeListener.StateChangeType.SWIPE_FINISHED, a0Var);
    }

    private final void N(RecyclerView.a0 a0Var) {
        this.f53899q = true;
        this.f53901s = a0Var.k();
        this.f53893k.a(OnItemStateChangeListener.StateChangeType.DRAG_STARTED, a0Var);
    }

    private final void O(RecyclerView.a0 a0Var) {
        this.f53900r = true;
        this.f53893k.a(OnItemStateChangeListener.StateChangeType.SWIPE_STARTED, a0Var);
    }

    public boolean A(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.a0 a0Var, @NotNull RecyclerView.a0 a0Var2) {
        f0.p(recyclerView, "recyclerView");
        f0.p(a0Var, "viewHolder");
        f0.p(a0Var2, v.a.M);
        this.f53891i.b(a0Var.k(), a0Var2.k());
        return true;
    }

    public void C(@Nullable RecyclerView.a0 a0Var, int i10) {
        super.C(a0Var, i10);
        if (a0Var == null) {
            return;
        }
        if (i10 == 1) {
            O(a0Var);
        } else if (i10 == 2) {
            N(a0Var);
        }
    }

    public void D(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "viewHolder");
        this.f53892j.a(a0Var.k(), i10 != 1 ? i10 != 4 ? i10 != 8 ? OnItemSwipeListener.SwipeDirection.UP_TO_DOWN : OnItemSwipeListener.SwipeDirection.LEFT_TO_RIGHT : OnItemSwipeListener.SwipeDirection.RIGHT_TO_LEFT : OnItemSwipeListener.SwipeDirection.DOWN_TO_UP);
    }

    public final int E() {
        return this.f53897o;
    }

    public final int F() {
        return this.f53898p;
    }

    @Nullable
    public final DragDropSwipeRecyclerView.ListOrientation H() {
        return this.f53896n;
    }

    @Nullable
    public final DragDropSwipeRecyclerView I() {
        return this.f53895m;
    }

    public final void P(int i10) {
        this.f53897o = i10;
    }

    public final void Q(int i10) {
        this.f53898p = i10;
    }

    public final void R(@Nullable DragDropSwipeRecyclerView.ListOrientation listOrientation) {
        this.f53896n = listOrientation;
    }

    public final void S(@Nullable DragDropSwipeRecyclerView dragDropSwipeRecyclerView) {
        this.f53895m = dragDropSwipeRecyclerView;
    }

    public boolean a(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.a0 a0Var, @NotNull RecyclerView.a0 a0Var2) {
        gm.a<Boolean> V;
        f0.p(recyclerView, "recyclerView");
        f0.p(a0Var, "current");
        f0.p(a0Var2, v.a.M);
        DragDropSwipeAdapter.a aVar = a0Var2 instanceof DragDropSwipeAdapter.a ? (DragDropSwipeAdapter.a) a0Var2 : null;
        return (aVar == null || (V = aVar.V()) == null || !V.invoke().booleanValue()) ? false : true;
    }

    public void c(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.a0 a0Var) {
        f0.p(recyclerView, "recyclerView");
        f0.p(a0Var, "viewHolder");
        super.c(recyclerView, a0Var);
        L(a0Var);
    }

    public int l(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.a0 a0Var) {
        f0.p(recyclerView, "recyclerView");
        f0.p(a0Var, "viewHolder");
        int i10 = 0;
        if (!(a0Var instanceof DragDropSwipeAdapter.a)) {
            return 0;
        }
        DragDropSwipeAdapter.a aVar = (DragDropSwipeAdapter.a) a0Var;
        gm.a<Boolean> U = aVar.U();
        boolean z10 = true;
        int dragFlagsValue$libNetworkToolsBox_release = U != null && U.invoke().booleanValue() ? G().getDragFlagsValue$libNetworkToolsBox_release() ^ this.f53897o : 0;
        gm.a<Boolean> W = aVar.W();
        if (W == null || !W.invoke().booleanValue()) {
            z10 = false;
        }
        if (z10) {
            i10 = this.f53898p ^ G().getSwipeFlagsValue$libNetworkToolsBox_release();
        }
        return n.f.v(dragFlagsValue$libNetworkToolsBox_release, i10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x006a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public float n(@org.jetbrains.annotations.NotNull androidx.recyclerview.widget.RecyclerView.a0 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.f0.p(r8, r0)
            float r0 = super.n(r8)
            com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView r1 = r7.f53895m
            r2 = 0
            if (r1 == 0) goto L_0x0017
            int r1 = r1.getMeasuredWidth()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x0018
        L_0x0017:
            r1 = r2
        L_0x0018:
            com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView r3 = r7.f53895m
            if (r3 == 0) goto L_0x0024
            int r2 = r3.getMeasuredHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L_0x0024:
            android.view.View r3 = r8.f13134a
            int r3 = r3.getMeasuredWidth()
            android.view.View r8 = r8.f13134a
            int r8 = r8.getMeasuredHeight()
            if (r1 == 0) goto L_0x0072
            if (r2 == 0) goto L_0x0072
            com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation r4 = r7.G()
            int r4 = r4.getSwipeFlagsValue$libNetworkToolsBox_release()
            com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation$DirectionFlag r5 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView.ListOrientation.DirectionFlag.RIGHT
            int r6 = r5.getValue$libNetworkToolsBox_release()
            r4 = r4 & r6
            int r5 = r5.getValue$libNetworkToolsBox_release()
            if (r4 == r5) goto L_0x0061
            com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation r4 = r7.G()
            int r4 = r4.getSwipeFlagsValue$libNetworkToolsBox_release()
            com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation$DirectionFlag r5 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView.ListOrientation.DirectionFlag.LEFT
            int r6 = r5.getValue$libNetworkToolsBox_release()
            r4 = r4 & r6
            int r5 = r5.getValue$libNetworkToolsBox_release()
            if (r4 != r5) goto L_0x005f
            goto L_0x0061
        L_0x005f:
            r4 = 0
            goto L_0x0062
        L_0x0061:
            r4 = 1
        L_0x0062:
            if (r4 == 0) goto L_0x006a
            float r8 = (float) r3
            int r1 = r1.intValue()
            goto L_0x006f
        L_0x006a:
            float r8 = (float) r8
            int r1 = r2.intValue()
        L_0x006f:
            float r1 = (float) r1
            float r8 = r8 / r1
            float r0 = r0 * r8
        L_0x0072:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper.n(androidx.recyclerview.widget.RecyclerView$a0):float");
    }

    public boolean s() {
        return true;
    }

    public boolean t() {
        return false;
    }

    public void w(@NotNull Canvas canvas, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.a0 a0Var, float f10, float f11, int i10, boolean z10) {
        f0.p(canvas, "c");
        RecyclerView recyclerView2 = recyclerView;
        f0.p(recyclerView, "recyclerView");
        f0.p(a0Var, "viewHolder");
        super.w(canvas, recyclerView, a0Var, f10, f11, i10, z10);
        J(canvas, (Canvas) null, a0Var, f10, f11, i10, z10);
    }

    public void x(@NotNull Canvas canvas, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.a0 a0Var, float f10, float f11, int i10, boolean z10) {
        f0.p(canvas, "c");
        RecyclerView recyclerView2 = recyclerView;
        f0.p(recyclerView, "recyclerView");
        f0.p(a0Var, "viewHolder");
        super.x(canvas, recyclerView, a0Var, f10, f11, i10, z10);
        J((Canvas) null, canvas, a0Var, f10, f11, i10, z10);
    }
}
