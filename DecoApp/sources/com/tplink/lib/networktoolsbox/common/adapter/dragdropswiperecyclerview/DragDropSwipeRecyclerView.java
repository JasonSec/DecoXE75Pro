package com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cc.b;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.listener.OnItemSwipeListener;
import com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 ¦\u00012\u00020\u0001:\u0004§\u0001¨\u0001B.\b\u0007\u0012\b\u0010 \u0001\u001a\u00030\u0001\u0012\f\b\u0002\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u0001\u0012\t\b\u0002\u0010£\u0001\u001a\u000204¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\tJ\n\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0012\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012H\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0017R.\u0010 \u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198@@BX\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010#\u001a\u0004\u0018\u00010\u00198@@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR$\u0010'\u001a\u0004\u0018\u00010\u00198@@\u0000X\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001d\"\u0004\b&\u0010\u001fR$\u0010/\u001a\u0004\u0018\u00010(8@@\u0000X\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u00103\u001a\u0004\u0018\u00010(8@@\u0000X\u000e¢\u0006\u0012\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R\"\u0010;\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R.\u0010B\u001a\u0004\u0018\u0001042\b\u0010\u001a\u001a\u0004\u0018\u0001048\u0006@FX\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR.\u0010F\u001a\u0004\u0018\u0001042\b\u0010\u001a\u001a\u0004\u0018\u0001048\u0006@FX\u000e¢\u0006\u0012\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?\"\u0004\bE\u0010AR.\u0010J\u001a\u0004\u0018\u0001042\b\u0010\u001a\u001a\u0004\u0018\u0001048\u0006@FX\u000e¢\u0006\u0012\n\u0004\bG\u0010=\u001a\u0004\bH\u0010?\"\u0004\bI\u0010AR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010^\u001a\u0004\u0018\u0001048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b[\u0010=\u001a\u0004\b\\\u0010?\"\u0004\b]\u0010AR$\u0010b\u001a\u0004\u0018\u0001048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b_\u0010=\u001a\u0004\b`\u0010?\"\u0004\ba\u0010AR.\u0010f\u001a\u0004\u0018\u0001042\b\u0010\u001a\u001a\u0004\u0018\u0001048\u0006@FX\u000e¢\u0006\u0012\n\u0004\bc\u0010=\u001a\u0004\bd\u0010?\"\u0004\be\u0010AR.\u0010j\u001a\u0004\u0018\u0001042\b\u0010\u001a\u001a\u0004\u0018\u0001048\u0006@FX\u000e¢\u0006\u0012\n\u0004\bg\u0010=\u001a\u0004\bh\u0010?\"\u0004\bi\u0010AR\"\u0010n\u001a\u00020S8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bk\u0010U\u001a\u0004\bl\u0010W\"\u0004\bm\u0010YR\"\u0010r\u001a\u00020S8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bo\u0010U\u001a\u0004\bp\u0010W\"\u0004\bq\u0010YR\"\u0010v\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bs\u00106\u001a\u0004\bt\u00108\"\u0004\bu\u0010:R\"\u0010z\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bw\u00106\u001a\u0004\bx\u00108\"\u0004\by\u0010:R9\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010{2\f\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010{8\u0006@FX\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\"\u0006\b\u0001\u0010\u0001R?\u0010\u0001\u001a\t\u0012\u0002\b\u0003\u0018\u00010\u00012\r\u0010\u001a\u001a\t\u0012\u0002\b\u0003\u0018\u00010\u00018\u0006@FX\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001RE\u0010\u0003\u001a\r\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00012\u0011\u0010\u001a\u001a\r\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00018\u0006@FX\u000e¢\u0006\u0017\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0005\b\u0005\u0010\u0001R7\u0010\u0001\u001a\u0005\u0018\u00010\u00012\t\u0010\u001a\u001a\u0005\u0018\u00010\u00018\u0006@FX\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R'\u0010\u0001\u001a\u0002042\u0006\u0010\u001a\u001a\u0002048\u0002@BX\u000e¢\u0006\u000e\n\u0005\b\u0001\u00106\"\u0005\b\u0001\u0010:R'\u0010\u0001\u001a\u0002042\u0006\u0010\u001a\u001a\u0002048\u0002@BX\u000e¢\u0006\u000e\n\u0005\b\u0001\u00106\"\u0005\b\u0001\u0010:¨\u0006©\u0001"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView;", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/ScrollAwareRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "adapter", "Lkotlin/d1;", "setAdapter", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "layoutManager", "setLayoutManager", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$ListOrientation$DirectionFlag;", "dragDirectionToDisable", "b", "swipeDirectionToDisable", "c", "dragDirectionToAllow", "d", "swipeDirectionToAllow", "e", "Landroid/os/Parcelable;", "onSaveInstanceState", "state", "onRestoreInstanceState", "Lcc/b;", "Lcc/b;", "itemDecoration", "Landroid/graphics/drawable/Drawable;", "value", "Landroid/graphics/drawable/Drawable;", "getDividerDrawable$libNetworkToolsBox_release", "()Landroid/graphics/drawable/Drawable;", "setDividerDrawable", "(Landroid/graphics/drawable/Drawable;)V", "dividerDrawable", "getBehindSwipedItemIconDrawable$libNetworkToolsBox_release", "setBehindSwipedItemIconDrawable$libNetworkToolsBox_release", "behindSwipedItemIconDrawable", "f", "getBehindSwipedItemIconSecondaryDrawable$libNetworkToolsBox_release", "setBehindSwipedItemIconSecondaryDrawable$libNetworkToolsBox_release", "behindSwipedItemIconSecondaryDrawable", "Landroid/view/View;", "g", "Landroid/view/View;", "getBehindSwipedItemSecondaryLayout$libNetworkToolsBox_release", "()Landroid/view/View;", "setBehindSwipedItemSecondaryLayout$libNetworkToolsBox_release", "(Landroid/view/View;)V", "behindSwipedItemSecondaryLayout", "h", "getBehindSwipedItemLayout$libNetworkToolsBox_release", "setBehindSwipedItemLayout$libNetworkToolsBox_release", "behindSwipedItemLayout", "", "i", "I", "getItemLayoutId", "()I", "setItemLayoutId", "(I)V", "itemLayoutId", "j", "Ljava/lang/Integer;", "getDividerDrawableId", "()Ljava/lang/Integer;", "setDividerDrawableId", "(Ljava/lang/Integer;)V", "dividerDrawableId", "k", "getBehindSwipedItemIconDrawableId", "setBehindSwipedItemIconDrawableId", "behindSwipedItemIconDrawableId", "l", "getBehindSwipedItemIconSecondaryDrawableId", "setBehindSwipedItemIconSecondaryDrawableId", "behindSwipedItemIconSecondaryDrawableId", "", "m", "F", "getBehindSwipedItemIconMargin", "()F", "setBehindSwipedItemIconMargin", "(F)V", "behindSwipedItemIconMargin", "", "n", "Z", "getBehindSwipedItemCenterIcon", "()Z", "setBehindSwipedItemCenterIcon", "(Z)V", "behindSwipedItemCenterIcon", "o", "getBehindSwipedItemBackgroundColor", "setBehindSwipedItemBackgroundColor", "behindSwipedItemBackgroundColor", "p", "getBehindSwipedItemBackgroundSecondaryColor", "setBehindSwipedItemBackgroundSecondaryColor", "behindSwipedItemBackgroundSecondaryColor", "q", "getBehindSwipedItemLayoutId", "setBehindSwipedItemLayoutId", "behindSwipedItemLayoutId", "r", "getBehindSwipedItemSecondaryLayoutId", "setBehindSwipedItemSecondaryLayoutId", "behindSwipedItemSecondaryLayoutId", "s", "getReduceItemAlphaOnSwiping", "setReduceItemAlphaOnSwiping", "reduceItemAlphaOnSwiping", "t", "getLongPressToStartDragging", "setLongPressToStartDragging", "longPressToStartDragging", "u", "getNumOfColumnsPerRowInGridList", "setNumOfColumnsPerRowInGridList", "numOfColumnsPerRowInGridList", "v", "getNumOfRowsPerColumnInGridList", "setNumOfRowsPerColumnInGridList", "numOfRowsPerColumnInGridList", "Lbc/a;", "w", "Lbc/a;", "getDragListener", "()Lbc/a;", "setDragListener", "(Lbc/a;)V", "dragListener", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnItemSwipeListener;", "x", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnItemSwipeListener;", "getSwipeListener", "()Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnItemSwipeListener;", "setSwipeListener", "(Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnItemSwipeListener;)V", "swipeListener", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter;", "y", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter;", "getAdapter", "()Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter;", "(Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter;)V", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$ListOrientation;", "z", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$ListOrientation;", "getOrientation", "()Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$ListOrientation;", "setOrientation", "(Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$ListOrientation;)V", "orientation", "A", "setDisabledDragFlagsValue", "disabledDragFlagsValue", "B", "setDisabledSwipeFlagsValue", "disabledSwipeFlagsValue", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "C", "a", "ListOrientation", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public class DragDropSwipeRecyclerView extends ScrollAwareRecyclerView {
    @NotNull
    public static final a C = new a((u) null);
    @NotNull
    public static final String D = "super_state";
    @NotNull
    public static final String E = "item_layout_id";
    @NotNull
    public static final String F = "divider_drawable_id";
    @NotNull
    public static final String G = "behind_swiped_item_icon_drawable_id";
    @NotNull
    public static final String H = "behind_swiped_item_icon_secondary_drawable_id";
    @NotNull
    public static final String I = "behind_swiped_item_icon_margin";
    @NotNull
    public static final String J = "behind_swiped_item_center_icon";
    @NotNull
    public static final String K = "behind_swiped_item_background_color";
    @NotNull
    public static final String L = "behind_swiped_item_background_secondary_color";
    @NotNull
    public static final String M = "behind_swiped_item_layout_id";
    @NotNull
    public static final String P = "behind_swiped_item_secondary_layout_id";
    @NotNull
    public static final String Q = "reduce_item_alpha_on_swiping";
    @NotNull
    public static final String S = "long_press_to_start_dragging";
    @NotNull
    public static final String W = "num_of_columns_per_row_in_grid_list";
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    public static final String f53856b1 = "num_of_rows_per_column_in_grid_list";
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    public static final String f53857i1 = "orientation_name";
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    public static final String f53858v1 = "disabled_drag_flags_value";
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    public static final String f53859x1 = "disabled_swipe_flags_value";
    private int A;
    private int B;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private b f53860c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Drawable f53861d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Drawable f53862e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Drawable f53863f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private View f53864g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private View f53865h;

    /* renamed from: i  reason: collision with root package name */
    private int f53866i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private Integer f53867j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private Integer f53868k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private Integer f53869l;

    /* renamed from: m  reason: collision with root package name */
    private float f53870m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f53871n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private Integer f53872o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private Integer f53873p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private Integer f53874q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private Integer f53875r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f53876s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f53877t;

    /* renamed from: u  reason: collision with root package name */
    private int f53878u;

    /* renamed from: v  reason: collision with root package name */
    private int f53879v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private bc.a<?> f53880w;
    @Nullable

    /* renamed from: x  reason: collision with root package name */
    private OnItemSwipeListener<?> f53881x;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private DragDropSwipeAdapter<?, ?> f53882y;
    @Nullable

    /* renamed from: z  reason: collision with root package name */
    private ListOrientation f53883z;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000ej\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u001a"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$ListOrientation;", "", "dragFlagsValue", "", "swipeFlagsValue", "(Ljava/lang/String;III)V", "dragDirectionFlags", "", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$ListOrientation$DirectionFlag;", "getDragDirectionFlags", "()Ljava/util/List;", "getDragFlagsValue$libNetworkToolsBox_release", "()I", "setDragFlagsValue$libNetworkToolsBox_release", "(I)V", "swipeDirectionFlags", "getSwipeDirectionFlags", "getSwipeFlagsValue$libNetworkToolsBox_release", "setSwipeFlagsValue$libNetworkToolsBox_release", "VERTICAL_LIST_WITH_VERTICAL_DRAGGING", "VERTICAL_LIST_WITH_UNCONSTRAINED_DRAGGING", "HORIZONTAL_LIST_WITH_HORIZONTAL_DRAGGING", "HORIZONTAL_LIST_WITH_UNCONSTRAINED_DRAGGING", "GRID_LIST_WITH_HORIZONTAL_SWIPING", "GRID_LIST_WITH_VERTICAL_SWIPING", "DirectionFlag", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ListOrientation {
        VERTICAL_LIST_WITH_VERTICAL_DRAGGING(r2, r5 | r6.getValue$libNetworkToolsBox_release()),
        VERTICAL_LIST_WITH_UNCONSTRAINED_DRAGGING(r4.getValue$libNetworkToolsBox_release() | r6.getValue$libNetworkToolsBox_release() | r1.getValue$libNetworkToolsBox_release() | r3.getValue$libNetworkToolsBox_release(), r4.getValue$libNetworkToolsBox_release() | r6.getValue$libNetworkToolsBox_release()),
        HORIZONTAL_LIST_WITH_HORIZONTAL_DRAGGING(r4.getValue$libNetworkToolsBox_release() | r6.getValue$libNetworkToolsBox_release(), r1.getValue$libNetworkToolsBox_release() | r3.getValue$libNetworkToolsBox_release()),
        HORIZONTAL_LIST_WITH_UNCONSTRAINED_DRAGGING(r4.getValue$libNetworkToolsBox_release() | r6.getValue$libNetworkToolsBox_release() | r1.getValue$libNetworkToolsBox_release() | r3.getValue$libNetworkToolsBox_release(), r1.getValue$libNetworkToolsBox_release() | r3.getValue$libNetworkToolsBox_release()),
        GRID_LIST_WITH_HORIZONTAL_SWIPING(r1.getValue$libNetworkToolsBox_release() | r4.getValue$libNetworkToolsBox_release() | r6.getValue$libNetworkToolsBox_release() | r3.getValue$libNetworkToolsBox_release(), r4.getValue$libNetworkToolsBox_release() | r6.getValue$libNetworkToolsBox_release()),
        GRID_LIST_WITH_VERTICAL_SWIPING(15, 3);
        
        private int dragFlagsValue;
        private int swipeFlagsValue;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$ListOrientation$DirectionFlag;", "", "value", "", "(Ljava/lang/String;II)V", "getValue$libNetworkToolsBox_release", "()I", "UP", "DOWN", "LEFT", "RIGHT", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public enum DirectionFlag {
            UP(1),
            DOWN(2),
            LEFT(4),
            RIGHT(8);
            
            private final int value;

            private DirectionFlag(int i10) {
                this.value = i10;
            }

            public final int getValue$libNetworkToolsBox_release() {
                return this.value;
            }
        }

        private ListOrientation(int i10, int i11) {
            this.dragFlagsValue = i10;
            this.swipeFlagsValue = i11;
        }

        @NotNull
        public final List<DirectionFlag> getDragDirectionFlags() {
            ArrayList arrayList = new ArrayList();
            int i10 = this.dragFlagsValue;
            DirectionFlag directionFlag = DirectionFlag.UP;
            if ((i10 & directionFlag.getValue$libNetworkToolsBox_release()) == directionFlag.getValue$libNetworkToolsBox_release()) {
                arrayList.add(directionFlag);
            }
            int i11 = this.dragFlagsValue;
            DirectionFlag directionFlag2 = DirectionFlag.DOWN;
            if ((i11 & directionFlag2.getValue$libNetworkToolsBox_release()) == directionFlag2.getValue$libNetworkToolsBox_release()) {
                arrayList.add(directionFlag2);
            }
            int i12 = this.dragFlagsValue;
            DirectionFlag directionFlag3 = DirectionFlag.LEFT;
            if ((i12 & directionFlag3.getValue$libNetworkToolsBox_release()) == directionFlag3.getValue$libNetworkToolsBox_release()) {
                arrayList.add(directionFlag3);
            }
            int i13 = this.dragFlagsValue;
            DirectionFlag directionFlag4 = DirectionFlag.RIGHT;
            if ((i13 & directionFlag4.getValue$libNetworkToolsBox_release()) == directionFlag4.getValue$libNetworkToolsBox_release()) {
                arrayList.add(directionFlag4);
            }
            return arrayList;
        }

        public final int getDragFlagsValue$libNetworkToolsBox_release() {
            return this.dragFlagsValue;
        }

        @NotNull
        public final List<DirectionFlag> getSwipeDirectionFlags() {
            ArrayList arrayList = new ArrayList();
            int i10 = this.swipeFlagsValue;
            DirectionFlag directionFlag = DirectionFlag.UP;
            if ((i10 & directionFlag.getValue$libNetworkToolsBox_release()) == directionFlag.getValue$libNetworkToolsBox_release()) {
                arrayList.add(directionFlag);
            }
            int i11 = this.swipeFlagsValue;
            DirectionFlag directionFlag2 = DirectionFlag.DOWN;
            if ((i11 & directionFlag2.getValue$libNetworkToolsBox_release()) == directionFlag2.getValue$libNetworkToolsBox_release()) {
                arrayList.add(directionFlag2);
            }
            int i12 = this.swipeFlagsValue;
            DirectionFlag directionFlag3 = DirectionFlag.LEFT;
            if ((i12 & directionFlag3.getValue$libNetworkToolsBox_release()) == directionFlag3.getValue$libNetworkToolsBox_release()) {
                arrayList.add(directionFlag3);
            }
            int i13 = this.swipeFlagsValue;
            DirectionFlag directionFlag4 = DirectionFlag.RIGHT;
            if ((i13 & directionFlag4.getValue$libNetworkToolsBox_release()) == directionFlag4.getValue$libNetworkToolsBox_release()) {
                arrayList.add(directionFlag4);
            }
            return arrayList;
        }

        public final int getSwipeFlagsValue$libNetworkToolsBox_release() {
            return this.swipeFlagsValue;
        }

        public final void setDragFlagsValue$libNetworkToolsBox_release(int i10) {
            this.dragFlagsValue = i10;
        }

        public final void setSwipeFlagsValue$libNetworkToolsBox_release(int i10) {
            this.swipeFlagsValue = i10;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004¨\u0006\u0018"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$a;", "", "", "BEHIND_SWIPED_ITEM_BACKGROUND_COLOR_KEY", "Ljava/lang/String;", "BEHIND_SWIPED_ITEM_BACKGROUND_SECONDARY_COLOR_KEY", "BEHIND_SWIPED_ITEM_CENTER_ICON_KEY", "BEHIND_SWIPED_ITEM_ICON_DRAWABLE_ID_KEY", "BEHIND_SWIPED_ITEM_ICON_MARGIN_KEY", "BEHIND_SWIPED_ITEM_ICON_SECONDARY_DRAWABLE_ID_KEY", "BEHIND_SWIPED_ITEM_LAYOUT_ID_KEY", "BEHIND_SWIPED_ITEM_SECONDARY_LAYOUT_ID_KEY", "DISABLED_DRAG_FLAGS_VALUE_KEY", "DISABLED_SWIPE_FLAGS_VALUE_KEY", "DIVIDER_DRAWABLE_ID_KEY", "ITEM_LAYOUT_ID_KEY", "LONG_PRESS_TO_START_DRAGGING_KEY", "NUM_OF_COLUMNS_PER_ROW_IN_GRID_LIST_KEY", "NUM_OF_ROWS_PER_COLUMN_IN_GRID_LIST_KEY", "ORIENTATION_NAME_KEY", "REDUCE_ITEM_ALPHA_ON_SWIPING_KEY", "SUPER_STATE_KEY", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DragDropSwipeRecyclerView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DragDropSwipeRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DragDropSwipeRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f53878u = 1;
        this.f53879v = 1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, c.t.DragDropSwipeRecyclerView, i10, 0);
            f0.o(obtainStyledAttributes, "context.theme.obtainStyl…r,\n                    0)");
            try {
                this.f53866i = obtainStyledAttributes.getResourceId(c.t.DragDropSwipeRecyclerView_item_layout, 0);
                setDividerDrawableId(Integer.valueOf(obtainStyledAttributes.getResourceId(c.t.DragDropSwipeRecyclerView_divider, 0)));
                setBehindSwipedItemIconDrawableId(Integer.valueOf(obtainStyledAttributes.getResourceId(c.t.DragDropSwipeRecyclerView_behind_swiped_item_icon, 0)));
                setBehindSwipedItemIconSecondaryDrawableId(Integer.valueOf(obtainStyledAttributes.getResourceId(c.t.DragDropSwipeRecyclerView_behind_swiped_item_icon_secondary, 0)));
                this.f53870m = obtainStyledAttributes.getDimension(c.t.DragDropSwipeRecyclerView_behind_swiped_item_icon_margin, 0.0f);
                this.f53871n = obtainStyledAttributes.getBoolean(c.t.DragDropSwipeRecyclerView_behind_swiped_item_icon_centered, false);
                this.f53872o = Integer.valueOf(obtainStyledAttributes.getColor(c.t.DragDropSwipeRecyclerView_behind_swiped_item_bg_color, 0));
                this.f53873p = Integer.valueOf(obtainStyledAttributes.getColor(c.t.DragDropSwipeRecyclerView_behind_swiped_item_bg_color_secondary, 0));
                setBehindSwipedItemLayoutId(Integer.valueOf(obtainStyledAttributes.getResourceId(c.t.DragDropSwipeRecyclerView_behind_swiped_item_custom_layout, 0)));
                setBehindSwipedItemSecondaryLayoutId(Integer.valueOf(obtainStyledAttributes.getResourceId(c.t.DragDropSwipeRecyclerView_behind_swiped_item_custom_layout_secondary, 0)));
                this.f53876s = obtainStyledAttributes.getBoolean(c.t.DragDropSwipeRecyclerView_swiped_item_opacity_fades_on_swiping, false);
                this.f53877t = obtainStyledAttributes.getBoolean(c.t.DragDropSwipeRecyclerView_long_press_to_start_dragging, false);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DragDropSwipeRecyclerView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void setDisabledDragFlagsValue(int i10) {
        if (i10 != this.A) {
            this.A = i10;
            DragDropSwipeAdapter<?, ?> dragDropSwipeAdapter = this.f53882y;
            DragDropSwipeTouchHelper I2 = dragDropSwipeAdapter != null ? dragDropSwipeAdapter.I() : null;
            if (I2 != null) {
                I2.P(i10);
            }
        }
    }

    private final void setDisabledSwipeFlagsValue(int i10) {
        if (i10 != this.B) {
            this.B = i10;
            DragDropSwipeAdapter<?, ?> dragDropSwipeAdapter = this.f53882y;
            DragDropSwipeTouchHelper I2 = dragDropSwipeAdapter != null ? dragDropSwipeAdapter.I() : null;
            if (I2 != null) {
                I2.Q(i10);
            }
        }
    }

    private final void setDividerDrawable(Drawable drawable) {
        if (!f0.g(drawable, this.f53861d)) {
            this.f53861d = drawable;
            b bVar = this.f53860c;
            if (bVar == null) {
                if (drawable != null) {
                    b bVar2 = new b(drawable);
                    this.f53860c = bVar2;
                    addItemDecoration(bVar2, 0);
                }
            } else if (drawable == null) {
                if (bVar != null) {
                    removeItemDecoration(bVar);
                }
                this.f53860c = null;
            } else if (bVar != null) {
                bVar.l(drawable);
            }
        }
    }

    public final void b(@NotNull ListOrientation.DirectionFlag directionFlag) {
        List<ListOrientation.DirectionFlag> dragDirectionFlags;
        boolean z10;
        boolean z11;
        f0.p(directionFlag, "dragDirectionToDisable");
        int value$libNetworkToolsBox_release = directionFlag.getValue$libNetworkToolsBox_release();
        ListOrientation listOrientation = this.f53883z;
        boolean z12 = false;
        if (!(listOrientation == null || (dragDirectionFlags = listOrientation.getDragDirectionFlags()) == null)) {
            Iterable iterable = dragDirectionFlags;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if ((((ListOrientation.DirectionFlag) it2.next()).getValue$libNetworkToolsBox_release() & value$libNetworkToolsBox_release) == value$libNetworkToolsBox_release) {
                        z11 = true;
                        continue;
                    } else {
                        z11 = false;
                        continue;
                    }
                    if (z11) {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
            if (z10) {
                z12 = true;
            }
        }
        if (z12) {
            setDisabledDragFlagsValue(value$libNetworkToolsBox_release | this.A);
        }
    }

    public final void c(@NotNull ListOrientation.DirectionFlag directionFlag) {
        List<ListOrientation.DirectionFlag> swipeDirectionFlags;
        boolean z10;
        boolean z11;
        f0.p(directionFlag, "swipeDirectionToDisable");
        int value$libNetworkToolsBox_release = directionFlag.getValue$libNetworkToolsBox_release();
        ListOrientation listOrientation = this.f53883z;
        boolean z12 = false;
        if (!(listOrientation == null || (swipeDirectionFlags = listOrientation.getSwipeDirectionFlags()) == null)) {
            Iterable iterable = swipeDirectionFlags;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if ((((ListOrientation.DirectionFlag) it2.next()).getValue$libNetworkToolsBox_release() & value$libNetworkToolsBox_release) == value$libNetworkToolsBox_release) {
                        z11 = true;
                        continue;
                    } else {
                        z11 = false;
                        continue;
                    }
                    if (z11) {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
            if (z10) {
                z12 = true;
            }
        }
        if (z12) {
            setDisabledSwipeFlagsValue(value$libNetworkToolsBox_release | this.B);
        }
    }

    public final void d(@NotNull ListOrientation.DirectionFlag directionFlag) {
        List<ListOrientation.DirectionFlag> dragDirectionFlags;
        boolean z10;
        boolean z11;
        f0.p(directionFlag, "dragDirectionToAllow");
        int value$libNetworkToolsBox_release = directionFlag.getValue$libNetworkToolsBox_release();
        ListOrientation listOrientation = this.f53883z;
        boolean z12 = false;
        if (!(listOrientation == null || (dragDirectionFlags = listOrientation.getDragDirectionFlags()) == null)) {
            Iterable iterable = dragDirectionFlags;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if ((((ListOrientation.DirectionFlag) it2.next()).getValue$libNetworkToolsBox_release() & value$libNetworkToolsBox_release) == value$libNetworkToolsBox_release) {
                        z11 = true;
                        continue;
                    } else {
                        z11 = false;
                        continue;
                    }
                    if (z11) {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
            if (z10) {
                z12 = true;
            }
        }
        if (z12) {
            int i10 = this.A;
            int i11 = value$libNetworkToolsBox_release ^ i10;
            if (i11 < i10) {
                i10 = i11;
            }
            setDisabledDragFlagsValue(i10);
        }
    }

    public final void e(@NotNull ListOrientation.DirectionFlag directionFlag) {
        List<ListOrientation.DirectionFlag> swipeDirectionFlags;
        boolean z10;
        boolean z11;
        f0.p(directionFlag, "swipeDirectionToAllow");
        int value$libNetworkToolsBox_release = directionFlag.getValue$libNetworkToolsBox_release();
        ListOrientation listOrientation = this.f53883z;
        boolean z12 = false;
        if (!(listOrientation == null || (swipeDirectionFlags = listOrientation.getSwipeDirectionFlags()) == null)) {
            Iterable iterable = swipeDirectionFlags;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if ((((ListOrientation.DirectionFlag) it2.next()).getValue$libNetworkToolsBox_release() & value$libNetworkToolsBox_release) == value$libNetworkToolsBox_release) {
                        z11 = true;
                        continue;
                    } else {
                        z11 = false;
                        continue;
                    }
                    if (z11) {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
            if (z10) {
                z12 = true;
            }
        }
        if (z12) {
            int i10 = this.B;
            int i11 = value$libNetworkToolsBox_release ^ i10;
            if (i11 < i10) {
                i10 = i11;
            }
            setDisabledSwipeFlagsValue(i10);
        }
    }

    @Nullable
    public final DragDropSwipeAdapter<?, ?> getAdapter() {
        return this.f53882y;
    }

    @Nullable
    public final Integer getBehindSwipedItemBackgroundColor() {
        return this.f53872o;
    }

    @Nullable
    public final Integer getBehindSwipedItemBackgroundSecondaryColor() {
        return this.f53873p;
    }

    public final boolean getBehindSwipedItemCenterIcon() {
        return this.f53871n;
    }

    @Nullable
    public final Drawable getBehindSwipedItemIconDrawable$libNetworkToolsBox_release() {
        Drawable drawable;
        Integer num = this.f53868k;
        if (this.f53862e != null || num == null || num.intValue() == 0) {
            if (num == null || num.intValue() == 0) {
                drawable = null;
            }
            return this.f53862e;
        }
        drawable = e.a.b(getContext(), num.intValue());
        this.f53862e = drawable;
        return this.f53862e;
    }

    @Nullable
    public final Integer getBehindSwipedItemIconDrawableId() {
        return this.f53868k;
    }

    public final float getBehindSwipedItemIconMargin() {
        return this.f53870m;
    }

    @Nullable
    public final Drawable getBehindSwipedItemIconSecondaryDrawable$libNetworkToolsBox_release() {
        Drawable drawable;
        Integer num = this.f53869l;
        if (this.f53863f != null || num == null || num.intValue() == 0) {
            if (num == null || num.intValue() == 0) {
                drawable = null;
            }
            return this.f53863f;
        }
        drawable = e.a.b(getContext(), num.intValue());
        this.f53863f = drawable;
        return this.f53863f;
    }

    @Nullable
    public final Integer getBehindSwipedItemIconSecondaryDrawableId() {
        return this.f53869l;
    }

    @Nullable
    public final View getBehindSwipedItemLayout$libNetworkToolsBox_release() {
        Integer num = this.f53874q;
        if (this.f53865h == null && num != null && num.intValue() != 0) {
            this.f53865h = LayoutInflater.from(getContext()).inflate(num.intValue(), (ViewGroup) null, false);
        } else if (num == null || num.intValue() == 0) {
            this.f53865h = null;
        }
        return this.f53865h;
    }

    @Nullable
    public final Integer getBehindSwipedItemLayoutId() {
        return this.f53874q;
    }

    @Nullable
    public final View getBehindSwipedItemSecondaryLayout$libNetworkToolsBox_release() {
        Integer num = this.f53875r;
        if (this.f53864g == null && num != null && num.intValue() != 0) {
            this.f53864g = LayoutInflater.from(getContext()).inflate(num.intValue(), (ViewGroup) null, false);
        } else if (num == null || num.intValue() == 0) {
            this.f53864g = null;
        }
        return this.f53864g;
    }

    @Nullable
    public final Integer getBehindSwipedItemSecondaryLayoutId() {
        return this.f53875r;
    }

    @Nullable
    public final Drawable getDividerDrawable$libNetworkToolsBox_release() {
        Drawable drawable;
        b bVar;
        Drawable drawable2;
        Integer num = this.f53867j;
        if (this.f53861d != null || num == null || num.intValue() == 0) {
            if (num == null || num.intValue() == 0) {
                drawable2 = null;
            }
            drawable = this.f53861d;
            if (!(drawable == null || (bVar = this.f53860c) == null)) {
                bVar.l(drawable);
            }
            return this.f53861d;
        }
        drawable2 = e.a.b(getContext(), num.intValue());
        this.f53861d = drawable2;
        drawable = this.f53861d;
        bVar.l(drawable);
        return this.f53861d;
    }

    @Nullable
    public final Integer getDividerDrawableId() {
        return this.f53867j;
    }

    @Nullable
    public final bc.a<?> getDragListener() {
        return this.f53880w;
    }

    public final int getItemLayoutId() {
        return this.f53866i;
    }

    public final boolean getLongPressToStartDragging() {
        return this.f53877t;
    }

    public final int getNumOfColumnsPerRowInGridList() {
        return this.f53878u;
    }

    public final int getNumOfRowsPerColumnInGridList() {
        return this.f53879v;
    }

    @Nullable
    public final ListOrientation getOrientation() {
        return this.f53883z;
    }

    public final boolean getReduceItemAlphaOnSwiping() {
        return this.f53876s;
    }

    @Nullable
    public final OnItemSwipeListener<?> getSwipeListener() {
        return this.f53881x;
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(@Nullable Parcelable parcelable) {
        if (isSaveEnabled() && (parcelable instanceof Bundle)) {
            Bundle bundle = (Bundle) parcelable;
            Parcelable parcelable2 = bundle.getParcelable(D);
            this.f53866i = bundle.getInt(E, 0);
            setDividerDrawableId(Integer.valueOf(bundle.getInt(F, 0)));
            setBehindSwipedItemIconDrawableId(Integer.valueOf(bundle.getInt(G, 0)));
            setBehindSwipedItemIconSecondaryDrawableId(Integer.valueOf(bundle.getInt(H, 0)));
            this.f53870m = bundle.getFloat(I, 0.0f);
            this.f53871n = bundle.getBoolean(J, false);
            this.f53872o = Integer.valueOf(bundle.getInt(K, 0));
            this.f53873p = Integer.valueOf(bundle.getInt(L, 0));
            setBehindSwipedItemLayoutId(Integer.valueOf(bundle.getInt(M, 0)));
            setBehindSwipedItemSecondaryLayoutId(Integer.valueOf(bundle.getInt(P, 0)));
            this.f53876s = bundle.getBoolean(Q, false);
            this.f53877t = bundle.getBoolean(S, false);
            boolean z10 = true;
            this.f53878u = bundle.getInt(W, 1);
            this.f53879v = bundle.getInt(f53856b1, 1);
            String string = bundle.getString(f53857i1, (String) null);
            if (string != null) {
                if (string.length() <= 0) {
                    z10 = false;
                }
                if (z10) {
                    setOrientation(ListOrientation.valueOf(string));
                }
            }
            setDisabledDragFlagsValue(bundle.getInt(f53858v1, 0));
            setDisabledSwipeFlagsValue(bundle.getInt(f53859x1, 0));
            parcelable = parcelable2;
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (!isSaveEnabled()) {
            return onSaveInstanceState;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(D, onSaveInstanceState);
        bundle.putInt(E, this.f53866i);
        Integer num = this.f53867j;
        int i10 = 0;
        bundle.putInt(F, num != null ? num.intValue() : 0);
        Integer num2 = this.f53868k;
        bundle.putInt(G, num2 != null ? num2.intValue() : 0);
        Integer num3 = this.f53869l;
        bundle.putInt(H, num3 != null ? num3.intValue() : 0);
        bundle.putFloat(I, this.f53870m);
        bundle.putBoolean(J, this.f53871n);
        Integer num4 = this.f53872o;
        bundle.putInt(K, num4 != null ? num4.intValue() : 0);
        Integer num5 = this.f53873p;
        bundle.putInt(L, num5 != null ? num5.intValue() : 0);
        Integer num6 = this.f53874q;
        bundle.putInt(M, num6 != null ? num6.intValue() : 0);
        Integer num7 = this.f53875r;
        if (num7 != null) {
            i10 = num7.intValue();
        }
        bundle.putInt(P, i10);
        bundle.putBoolean(Q, this.f53876s);
        bundle.putBoolean(S, this.f53877t);
        bundle.putInt(W, this.f53878u);
        bundle.putInt(f53856b1, this.f53879v);
        ListOrientation listOrientation = this.f53883z;
        bundle.putString(f53857i1, listOrientation != null ? listOrientation.name() : null);
        bundle.putInt(f53858v1, this.A);
        bundle.putInt(f53859x1, this.B);
        return bundle;
    }

    public void setAdapter(@Nullable RecyclerView.Adapter<?> adapter) {
        if (adapter == null ? true : adapter instanceof DragDropSwipeAdapter) {
            setAdapter((DragDropSwipeAdapter<?, ?>) (DragDropSwipeAdapter) adapter);
            return;
        }
        throw new TypeCastException("The adapter must be an extension of DragDropSwipeAdapter.");
    }

    public final void setAdapter(@Nullable DragDropSwipeAdapter<?, ?> dragDropSwipeAdapter) {
        if (dragDropSwipeAdapter == null) {
            throw new IllegalArgumentException("A null adapter cannot be set.");
        } else if (!f0.g(dragDropSwipeAdapter, this.f53882y)) {
            this.f53882y = dragDropSwipeAdapter;
            dragDropSwipeAdapter.h0(this.f53880w);
            dragDropSwipeAdapter.i0(this.f53881x);
            dragDropSwipeAdapter.I().R(this.f53883z);
            dragDropSwipeAdapter.I().P(this.A);
            dragDropSwipeAdapter.I().Q(this.B);
            super.setAdapter(dragDropSwipeAdapter);
        }
    }

    public final void setBehindSwipedItemBackgroundColor(@Nullable Integer num) {
        this.f53872o = num;
    }

    public final void setBehindSwipedItemBackgroundSecondaryColor(@Nullable Integer num) {
        this.f53873p = num;
    }

    public final void setBehindSwipedItemCenterIcon(boolean z10) {
        this.f53871n = z10;
    }

    public final void setBehindSwipedItemIconDrawable$libNetworkToolsBox_release(@Nullable Drawable drawable) {
        this.f53862e = drawable;
    }

    public final void setBehindSwipedItemIconDrawableId(@Nullable Integer num) {
        Drawable drawable;
        if (!f0.g(num, this.f53868k)) {
            this.f53868k = num;
            if (num == null || num.intValue() == 0) {
                drawable = null;
            } else {
                drawable = e.a.b(getContext(), num.intValue());
                if (drawable == null) {
                    return;
                }
            }
            this.f53862e = drawable;
        }
    }

    public final void setBehindSwipedItemIconMargin(float f10) {
        this.f53870m = f10;
    }

    public final void setBehindSwipedItemIconSecondaryDrawable$libNetworkToolsBox_release(@Nullable Drawable drawable) {
        this.f53863f = drawable;
    }

    public final void setBehindSwipedItemIconSecondaryDrawableId(@Nullable Integer num) {
        Drawable drawable;
        if (!f0.g(num, this.f53869l)) {
            this.f53869l = num;
            if (num == null || num.intValue() == 0) {
                drawable = null;
            } else {
                drawable = e.a.b(getContext(), num.intValue());
                if (drawable == null) {
                    return;
                }
            }
            this.f53863f = drawable;
        }
    }

    public final void setBehindSwipedItemLayout$libNetworkToolsBox_release(@Nullable View view) {
        this.f53865h = view;
    }

    public final void setBehindSwipedItemLayoutId(@Nullable Integer num) {
        if (!f0.g(num, this.f53874q)) {
            this.f53874q = num;
            if (num == null || num.intValue() == 0) {
                this.f53865h = null;
                return;
            }
            View inflate = LayoutInflater.from(getContext()).inflate(num.intValue(), (ViewGroup) null, false);
            if (inflate != null) {
                this.f53865h = inflate;
            }
        }
    }

    public final void setBehindSwipedItemSecondaryLayout$libNetworkToolsBox_release(@Nullable View view) {
        this.f53864g = view;
    }

    public final void setBehindSwipedItemSecondaryLayoutId(@Nullable Integer num) {
        if (!f0.g(num, this.f53875r)) {
            this.f53875r = num;
            if (num == null || num.intValue() == 0) {
                this.f53864g = null;
                return;
            }
            View inflate = LayoutInflater.from(getContext()).inflate(num.intValue(), (ViewGroup) null, false);
            if (inflate != null) {
                this.f53864g = inflate;
            }
        }
    }

    public final void setDividerDrawableId(@Nullable Integer num) {
        Drawable drawable;
        if (!f0.g(num, this.f53867j)) {
            this.f53867j = num;
            if (num == null || num.intValue() == 0) {
                drawable = null;
            } else {
                drawable = e.a.b(getContext(), num.intValue());
                if (drawable == null) {
                    return;
                }
            }
            setDividerDrawable(drawable);
        }
    }

    public final void setDragListener(@Nullable bc.a<?> aVar) {
        if (!f0.g(aVar, this.f53880w)) {
            this.f53880w = aVar;
            DragDropSwipeAdapter<?, ?> dragDropSwipeAdapter = this.f53882y;
            if (dragDropSwipeAdapter != null) {
                dragDropSwipeAdapter.h0(aVar);
            }
        }
    }

    public final void setItemLayoutId(int i10) {
        this.f53866i = i10;
    }

    public void setLayoutManager(@Nullable RecyclerView.LayoutManager layoutManager) {
        ListOrientation listOrientation;
        super.setLayoutManager(layoutManager);
        if (this.f53883z == null) {
            if (layoutManager instanceof LinearLayoutManager) {
                int orientation = ((LinearLayoutManager) layoutManager).getOrientation();
                if (orientation == 0) {
                    listOrientation = ListOrientation.HORIZONTAL_LIST_WITH_UNCONSTRAINED_DRAGGING;
                } else if (orientation == 1) {
                    listOrientation = ListOrientation.VERTICAL_LIST_WITH_VERTICAL_DRAGGING;
                }
                setOrientation(listOrientation);
            } else if (layoutManager instanceof GridLayoutManager) {
                int orientation2 = ((GridLayoutManager) layoutManager).getOrientation();
                if (orientation2 == 0) {
                    listOrientation = ListOrientation.GRID_LIST_WITH_VERTICAL_SWIPING;
                } else if (orientation2 == 1) {
                    listOrientation = ListOrientation.GRID_LIST_WITH_HORIZONTAL_SWIPING;
                }
                setOrientation(listOrientation);
            } else {
                return;
            }
            listOrientation = this.f53883z;
            setOrientation(listOrientation);
        }
    }

    public final void setLongPressToStartDragging(boolean z10) {
        this.f53877t = z10;
    }

    public final void setNumOfColumnsPerRowInGridList(int i10) {
        this.f53878u = i10;
    }

    public final void setNumOfRowsPerColumnInGridList(int i10) {
        this.f53879v = i10;
    }

    public final void setOrientation(@Nullable ListOrientation listOrientation) {
        if (listOrientation != this.f53883z) {
            this.f53883z = listOrientation;
            setDisabledDragFlagsValue(0);
            setDisabledSwipeFlagsValue(0);
            DragDropSwipeAdapter<?, ?> dragDropSwipeAdapter = this.f53882y;
            DragDropSwipeTouchHelper I2 = dragDropSwipeAdapter != null ? dragDropSwipeAdapter.I() : null;
            if (I2 != null) {
                I2.R(listOrientation);
            }
        }
    }

    public final void setReduceItemAlphaOnSwiping(boolean z10) {
        this.f53876s = z10;
    }

    public final void setSwipeListener(@Nullable OnItemSwipeListener<?> onItemSwipeListener) {
        if (!f0.g(onItemSwipeListener, this.f53881x)) {
            this.f53881x = onItemSwipeListener;
            DragDropSwipeAdapter<?, ?> dragDropSwipeAdapter = this.f53882y;
            if (dragDropSwipeAdapter != null) {
                dragDropSwipeAdapter.i0(onItemSwipeListener);
            }
        }
    }
}
