package com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeAdapter.a;
import com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView;
import com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.listener.OnItemSwipeListener;
import com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper;
import com.tplink.lib.networktoolsbox.common.utils.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b*\b\u0001\u0001\u0001\u0001\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004:\u0001qB\u001b\u0012\u0010\b\u0002\u0010¡\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0006\b¢\u0001\u0010 \u0001J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005H\u0002J\u0017\u0010\u0003\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\rJ)\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0014JC\u0010\u001d\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJC\u0010\u001f\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ;\u0010 \u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\f\u001a\u00028\u00012\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\u0004\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\u0006\u0010\f\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\"\u0010#JW\u0010,\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u001bH\u0002¢\u0006\u0004\b,\u0010-Jo\u00108\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00052\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0005H\u0002¢\u0006\u0004\b8\u00109Jc\u0010;\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\f\u001a\u00028\u00012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010:\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b;\u0010<J'\u0010>\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010=\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u00122\u0006\u0010=\u001a\u00028\u0001H\u0002¢\u0006\u0004\bA\u0010BJ\u001f\u0010C\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u00122\u0006\u0010=\u001a\u00028\u0001H\u0002¢\u0006\u0004\bC\u0010BJ\u0017\u0010E\u001a\u00028\u00012\u0006\u0010D\u001a\u00020\u0012H$¢\u0006\u0004\bE\u0010FJ'\u0010G\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\u0005H$¢\u0006\u0004\bG\u0010?J)\u0010H\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\u0005H$¢\u0006\u0004\bH\u0010\u0014J'\u0010I\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\u0005H\u0014¢\u0006\u0004\bI\u0010JJ'\u0010K\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\u0005H\u0014¢\u0006\u0004\bK\u0010JJ'\u0010L\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\u0005H\u0014¢\u0006\u0004\bL\u0010JJ)\u0010M\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\u0005H\u0014¢\u0006\u0004\bM\u0010NJ)\u0010O\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\u0005H\u0014¢\u0006\u0004\bO\u0010NJ\u001f\u0010\u0001\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\u0001\u0010PJ\u001f\u0010Q\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0001H\u0014¢\u0006\u0004\bQ\u0010PJM\u0010R\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\bR\u0010SJM\u0010T\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\bT\u0010SJ\u001f\u0010U\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0001H\u0014¢\u0006\u0004\bU\u0010PJ\u0017\u0010V\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0001H\u0014¢\u0006\u0004\bV\u0010\rJ\u001d\u0010Y\u001a\u00020\b2\f\u0010X\u001a\b\u0012\u0002\b\u0003\u0018\u00010WH\u0000¢\u0006\u0004\bY\u0010ZJ\u001d\u0010\\\u001a\u00020\b2\f\u0010X\u001a\b\u0012\u0002\b\u0003\u0018\u00010[H\u0000¢\u0006\u0004\b\\\u0010]J\b\u0010^\u001a\u00020\u0005H\u0016J\u001f\u0010b\u001a\u00028\u00012\u0006\u0010`\u001a\u00020_2\u0006\u0010a\u001a\u00020\u0005H\u0016¢\u0006\u0004\bb\u0010cJ\u001f\u0010d\u001a\u00020\b2\u0006\u0010=\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\bd\u0010eJ\u0010\u0010h\u001a\u00020\b2\u0006\u0010g\u001a\u00020fH\u0016J\u0010\u0010i\u001a\u00020\b2\u0006\u0010g\u001a\u00020fH\u0016J\u0015\u0010j\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\bj\u0010kJ\u001d\u0010l\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\bl\u0010mJ\u000e\u0010n\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010o\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u001d\u0010p\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\bp\u0010mR\u0018\u0010g\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u001c\u0010v\u001a\b\u0012\u0004\u0012\u00028\u00000s8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010z\u001a\u00020w8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u001e\u0010}\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010W8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001f\u0010\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010[8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010R \u0010\u0001\u001a\u00030\u00018\u0000X\u0004¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R$\u0010\u0001\u001a\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R$\u0010\u0001\u001a\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R$\u0010\u0001\u001a\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R$\u0010\u0001\u001a\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018BX\u0004¢\u0006\b\u001a\u0006\b\u0001\u0010\u0001R8\u0010¡\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u00018F@FX\u000e¢\u0006\u0010\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010 \u0001¨\u0006£\u0001"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter;", "T", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;", "U", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "", "previousPosition", "newPosition", "Lkotlin/d1;", "Z", "position", "a0", "viewHolder", "(Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;)V", "e0", "S", "c0", "item", "Landroid/view/View;", "C", "(Ljava/lang/Object;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;I)Landroid/view/View;", "E", "offsetX", "offsetY", "Landroid/graphics/Canvas;", "canvasUnder", "canvasOver", "", "isUserControlled", "Y", "(Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;IILandroid/graphics/Canvas;Landroid/graphics/Canvas;Z)V", "W", "B", "(IILcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;Landroid/graphics/Canvas;Landroid/graphics/Canvas;)V", "A", "(Landroid/graphics/Canvas;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;)Lkotlin/d1;", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView;", "list", "left", "top", "right", "bottom", "isSwipingHorizontally", "isSecondarySwipeDirection", "z", "(Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView;Landroid/graphics/Canvas;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;IIIIZZ)V", "currentLayoutAreaLeft", "currentLayoutAreaTop", "currentLayoutAreaRight", "currentLayoutAreaBottom", "", "newItemAlpha", "originalLayoutAreaLeft", "originalLayoutAreaTop", "originalLayoutAreaRight", "originalLayoutAreaBottom", "y", "(Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView;Landroid/graphics/Canvas;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;IIIIFIIII)V", "alpha", "w", "(Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView;Landroid/graphics/Canvas;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;)V", "holder", "n0", "(Ljava/lang/Object;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;I)V", "viewToDrag", "j0", "(Landroid/view/View;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;)V", "l0", "itemView", "J", "(Landroid/view/View;)Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;", "P", "K", "t", "(Ljava/lang/Object;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;I)Z", "u", "v", "D", "(Ljava/lang/Object;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;I)Ljava/lang/Integer;", "F", "(Ljava/lang/Object;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;)V", "d0", "V", "(Ljava/lang/Object;Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;IILandroid/graphics/Canvas;Landroid/graphics/Canvas;Z)V", "X", "R", "b0", "Lbc/a;", "listener", "h0", "(Lbc/a;)V", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnItemSwipeListener;", "i0", "(Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnItemSwipeListener;)V", "getItemCount", "Landroid/view/ViewGroup;", "parent", "viewType", "Q", "(Landroid/view/ViewGroup;I)Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;", "O", "(Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;I)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "onDetachedFromRecyclerView", "s", "(Ljava/lang/Object;)V", "L", "(ILjava/lang/Object;)V", "f0", "M", "N", "a", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView;", "", "b", "Ljava/util/List;", "mutableDataSet", "Landroidx/recyclerview/widget/n;", "c", "Landroidx/recyclerview/widget/n;", "itemTouchHelper", "d", "Lbc/a;", "dragListener", "e", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnItemSwipeListener;", "swipeListener", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper;", "f", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper;", "I", "()Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper;", "swipeAndDragHelper", "com/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$c", "g", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$c;", "itemDragListener", "com/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$e", "h", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$e;", "itemSwipeListener", "com/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$g", "i", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$g;", "stateChangeListener", "com/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$d", "j", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$d;", "itemLayoutPositionListener", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$ListOrientation;", "H", "()Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeRecyclerView$ListOrientation;", "orientation", "", "value", "G", "()Ljava/util/List;", "g0", "(Ljava/util/List;)V", "dataSet", "<init>", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public abstract class DragDropSwipeAdapter<T, U extends a> extends RecyclerView.Adapter<U> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private DragDropSwipeRecyclerView f53837a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public List<T> f53838b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public n f53839c;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public bc.a<T> f53840d;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public OnItemSwipeListener<T> f53841e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final DragDropSwipeTouchHelper f53842f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final c f53843g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final e f53844h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final g f53845i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final d f53846j;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010)\u001a\u00020\u001e¢\u0006\u0004\b*\u0010#R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0005\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0005\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\tR\"\u0010\u0019\u001a\u00020\u00038\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u00038\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R$\u0010$\u001a\u0004\u0018\u00010\u001e8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b\u0014\u0010#R$\u0010(\u001a\u0004\u0018\u00010\u001e8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010#¨\u0006+"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lkotlin/Function0;", "", "I", "Lgm/a;", "U", "()Lgm/a;", "d0", "(Lgm/a;)V", "canBeDragged", "J", "V", "e0", "canBeDroppedOver", "K", "W", "f0", "canBeSwiped", "L", "Z", "X", "()Z", "b0", "(Z)V", "isBeingDragged", "M", "Y", "c0", "isBeingSwiped", "Landroid/view/View;", "P", "Landroid/view/View;", "S", "()Landroid/view/View;", "(Landroid/view/View;)V", "behindSwipedItemLayout", "Q", "T", "a0", "behindSwipedItemSecondaryLayout", "layout", "<init>", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class a extends RecyclerView.a0 {
        @Nullable
        private gm.a<Boolean> I;
        @Nullable
        private gm.a<Boolean> J;
        @Nullable
        private gm.a<Boolean> K;
        private boolean L;
        private boolean M;
        @Nullable
        private View P;
        @Nullable
        private View Q;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            f0.p(view, "layout");
        }

        @Nullable
        public final View S() {
            return this.P;
        }

        @Nullable
        public final View T() {
            return this.Q;
        }

        @Nullable
        public final gm.a<Boolean> U() {
            return this.I;
        }

        @Nullable
        public final gm.a<Boolean> V() {
            return this.J;
        }

        @Nullable
        public final gm.a<Boolean> W() {
            return this.K;
        }

        public final boolean X() {
            return this.L;
        }

        public final boolean Y() {
            return this.M;
        }

        public final void Z(@Nullable View view) {
            this.P = view;
        }

        public final void a0(@Nullable View view) {
            this.Q = view;
        }

        public final void b0(boolean z10) {
            this.L = z10;
        }

        public final void c0(boolean z10) {
            this.M = z10;
        }

        public final void d0(@Nullable gm.a<Boolean> aVar) {
            this.I = aVar;
        }

        public final void e0(@Nullable gm.a<Boolean> aVar) {
            this.J = aVar;
        }

        public final void f0(@Nullable gm.a<Boolean> aVar) {
            this.K = aVar;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f53847a;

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
                f53847a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeAdapter.b.<clinit>():void");
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$c", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$a;", "", "previousPosition", "newPosition", "Lkotlin/d1;", "b", "initialPosition", "finalPosition", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements DragDropSwipeTouchHelper.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DragDropSwipeAdapter<T, U> f53848a;

        c(DragDropSwipeAdapter<T, U> dragDropSwipeAdapter) {
            this.f53848a = dragDropSwipeAdapter;
        }

        public void a(int i10, int i11) {
            if (i11 != -1) {
                Object obj = this.f53848a.f53838b.get(i11);
                bc.a g10 = this.f53848a.f53840d;
                if (g10 != null) {
                    g10.b(i10, i11, obj);
                }
            }
        }

        public void b(int i10, int i11) {
            Object obj = this.f53848a.f53838b.get(i10);
            this.f53848a.Z(i10, i11);
            bc.a g10 = this.f53848a.f53840d;
            if (g10 != null) {
                g10.a(i10, i11, obj);
            }
        }
    }

    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JD\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\fH\u0016¨\u0006\u0010"}, d2 = {"com/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$d", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemLayoutPositionChangeListener;", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemLayoutPositionChangeListener$Action;", "action", "Landroidx/recyclerview/widget/RecyclerView$a0;", "viewHolder", "", "offsetX", "offsetY", "Landroid/graphics/Canvas;", "canvasUnder", "canvasOver", "", "isUserControlled", "Lkotlin/d1;", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements DragDropSwipeTouchHelper.OnItemLayoutPositionChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DragDropSwipeAdapter<T, U> f53849a;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f53850a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper$OnItemLayoutPositionChangeListener$Action[] r0 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper.OnItemLayoutPositionChangeListener.Action.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper$OnItemLayoutPositionChangeListener$Action r1 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper.OnItemLayoutPositionChangeListener.Action.SWIPING     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper$OnItemLayoutPositionChangeListener$Action r1 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper.OnItemLayoutPositionChangeListener.Action.DRAGGING     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    f53850a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeAdapter.d.a.<clinit>():void");
            }
        }

        d(DragDropSwipeAdapter<T, U> dragDropSwipeAdapter) {
            this.f53849a = dragDropSwipeAdapter;
        }

        public void a(@NotNull DragDropSwipeTouchHelper.OnItemLayoutPositionChangeListener.Action action, @NotNull RecyclerView.a0 a0Var, int i10, int i11, @Nullable Canvas canvas, @Nullable Canvas canvas2, boolean z10) {
            f0.p(action, h.f54092e);
            f0.p(a0Var, "viewHolder");
            a aVar = (a) a0Var;
            int i12 = a.f53850a[action.ordinal()];
            if (i12 == 1) {
                this.f53849a.Y(aVar, i10, i11, canvas, canvas2, z10);
            } else if (i12 == 2) {
                this.f53849a.W(aVar, i10, i11, canvas, canvas2, z10);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$e", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$b;", "", "position", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnItemSwipeListener$SwipeDirection;", "direction", "Lkotlin/d1;", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements DragDropSwipeTouchHelper.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DragDropSwipeAdapter<T, U> f53851a;

        e(DragDropSwipeAdapter<T, U> dragDropSwipeAdapter) {
            this.f53851a = dragDropSwipeAdapter;
        }

        public void a(int i10, @NotNull OnItemSwipeListener.SwipeDirection swipeDirection) {
            f0.p(swipeDirection, "direction");
            Object obj = this.f53851a.f53838b.get(i10);
            OnItemSwipeListener j10 = this.f53851a.f53841e;
            boolean z10 = false;
            if (j10 != null && j10.a(i10, swipeDirection, obj)) {
                z10 = true;
            }
            if (!z10) {
                this.f53851a.a0(i10);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$f", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "event", "", "onDown", "e", "Lkotlin/d1;", "onLongPress", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class f extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ U f53852a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ DragDropSwipeAdapter<T, U> f53853b;

        f(U u10, DragDropSwipeAdapter<T, U> dragDropSwipeAdapter) {
            this.f53852a = u10;
            this.f53853b = dragDropSwipeAdapter;
        }

        public boolean onDown(@NotNull MotionEvent motionEvent) {
            f0.p(motionEvent, NotificationCompat.f8192u0);
            return !this.f53852a.Y() && !this.f53852a.X();
        }

        public void onLongPress(@NotNull MotionEvent motionEvent) {
            f0.p(motionEvent, "e");
            this.f53853b.f53839c.F(this.f53852a);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$g", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemStateChangeListener;", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/util/DragDropSwipeTouchHelper$OnItemStateChangeListener$StateChangeType;", "newState", "Landroidx/recyclerview/widget/RecyclerView$a0;", "viewHolder", "Lkotlin/d1;", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class g implements DragDropSwipeTouchHelper.OnItemStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DragDropSwipeAdapter<T, U> f53854a;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f53855a;

            /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
            static {
                /*
                    com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper$OnItemStateChangeListener$StateChangeType[] r0 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper.OnItemStateChangeListener.StateChangeType.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper$OnItemStateChangeListener$StateChangeType r1 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper.OnItemStateChangeListener.StateChangeType.DRAG_STARTED     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper$OnItemStateChangeListener$StateChangeType r1 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper.OnItemStateChangeListener.StateChangeType.DRAG_FINISHED     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper$OnItemStateChangeListener$StateChangeType r1 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper.OnItemStateChangeListener.StateChangeType.SWIPE_STARTED     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper$OnItemStateChangeListener$StateChangeType r1 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.util.DragDropSwipeTouchHelper.OnItemStateChangeListener.StateChangeType.SWIPE_FINISHED     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    f53855a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeAdapter.g.a.<clinit>():void");
            }
        }

        g(DragDropSwipeAdapter<T, U> dragDropSwipeAdapter) {
            this.f53854a = dragDropSwipeAdapter;
        }

        public void a(@NotNull DragDropSwipeTouchHelper.OnItemStateChangeListener.StateChangeType stateChangeType, @NotNull RecyclerView.a0 a0Var) {
            f0.p(stateChangeType, "newState");
            f0.p(a0Var, "viewHolder");
            a aVar = (a) a0Var;
            int i10 = a.f53855a[stateChangeType.ordinal()];
            if (i10 == 1) {
                this.f53854a.U(aVar);
            } else if (i10 == 2) {
                this.f53854a.S(aVar);
            } else if (i10 == 3) {
                this.f53854a.e0(aVar);
            } else if (i10 == 4) {
                this.f53854a.c0(aVar);
            }
        }
    }

    public DragDropSwipeAdapter() {
        this((List) null, 1, (u) null);
    }

    public DragDropSwipeAdapter(@NotNull List<? extends T> list) {
        f0.p(list, "dataSet");
        this.f53838b = CollectionsKt___CollectionsKt.T5(list);
        c cVar = new c(this);
        this.f53843g = cVar;
        e eVar = new e(this);
        this.f53844h = eVar;
        g gVar = new g(this);
        this.f53845i = gVar;
        d dVar = new d(this);
        this.f53846j = dVar;
        DragDropSwipeTouchHelper dragDropSwipeTouchHelper = new DragDropSwipeTouchHelper(cVar, eVar, gVar, dVar, this.f53837a);
        this.f53842f = dragDropSwipeTouchHelper;
        this.f53839c = new n(dragDropSwipeTouchHelper);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DragDropSwipeAdapter(List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? CollectionsKt__CollectionsKt.F() : list);
    }

    private final d1 A(Canvas canvas, U u10) {
        DragDropSwipeRecyclerView dragDropSwipeRecyclerView = this.f53837a;
        if (dragDropSwipeRecyclerView == null) {
            return null;
        }
        if (canvas != null) {
            x(this, dragDropSwipeRecyclerView, canvas, u10, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Float) null, org.apache.commons.net.telnet.f.f95292i, (Object) null);
        }
        return d1.f92397a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00ee  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void B(int r18, int r19, U r20, android.graphics.Canvas r21, android.graphics.Canvas r22) {
        /*
            r17 = this;
            r3 = r20
            r13 = r17
            com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView r1 = r13.f53837a
            if (r1 == 0) goto L_0x00fe
            com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation r0 = r17.H()
            int r0 = r0.getSwipeFlagsValue$libNetworkToolsBox_release()
            com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation$DirectionFlag r2 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView.ListOrientation.DirectionFlag.RIGHT
            int r4 = r2.getValue$libNetworkToolsBox_release()
            r0 = r0 & r4
            int r2 = r2.getValue$libNetworkToolsBox_release()
            r4 = 0
            r5 = 1
            if (r0 == r2) goto L_0x0037
            com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation r0 = r17.H()
            int r0 = r0.getSwipeFlagsValue$libNetworkToolsBox_release()
            com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView$ListOrientation$DirectionFlag r2 = com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView.ListOrientation.DirectionFlag.LEFT
            int r6 = r2.getValue$libNetworkToolsBox_release()
            r0 = r0 & r6
            int r2 = r2.getValue$libNetworkToolsBox_release()
            if (r0 != r2) goto L_0x0035
            goto L_0x0037
        L_0x0035:
            r8 = r4
            goto L_0x0038
        L_0x0037:
            r8 = r5
        L_0x0038:
            if (r8 == 0) goto L_0x003c
            if (r18 > 0) goto L_0x0040
        L_0x003c:
            if (r8 != 0) goto L_0x0042
            if (r19 >= 0) goto L_0x0042
        L_0x0040:
            r9 = r5
            goto L_0x0043
        L_0x0042:
            r9 = r4
        L_0x0043:
            android.view.View r0 = r3.f13134a
            int r0 = r0.getLeft()
            android.view.View r2 = r3.f13134a
            float r2 = r2.getTranslationX()
            int r2 = (int) r2
            int r4 = r0 + r2
            android.view.View r0 = r3.f13134a
            int r0 = r0.getTop()
            android.view.View r2 = r3.f13134a
            float r2 = r2.getTranslationY()
            int r2 = (int) r2
            int r5 = r0 + r2
            android.view.View r0 = r3.f13134a
            int r0 = r0.getRight()
            android.view.View r2 = r3.f13134a
            float r2 = r2.getTranslationX()
            int r2 = (int) r2
            int r6 = r0 + r2
            android.view.View r0 = r3.f13134a
            int r0 = r0.getBottom()
            android.view.View r2 = r3.f13134a
            float r2 = r2.getTranslationY()
            int r2 = (int) r2
            int r7 = r0 + r2
            if (r8 == 0) goto L_0x0089
            android.view.View r0 = r3.f13134a
            int r0 = r0.getLeft()
            r10 = r0
            goto L_0x008a
        L_0x0089:
            r10 = r4
        L_0x008a:
            if (r8 != 0) goto L_0x0094
            android.view.View r0 = r3.f13134a
            int r0 = r0.getTop()
            r11 = r0
            goto L_0x0095
        L_0x0094:
            r11 = r5
        L_0x0095:
            if (r8 == 0) goto L_0x009f
            android.view.View r0 = r3.f13134a
            int r0 = r0.getRight()
            r12 = r0
            goto L_0x00a0
        L_0x009f:
            r12 = r6
        L_0x00a0:
            if (r8 != 0) goto L_0x00aa
            android.view.View r0 = r3.f13134a
            int r0 = r0.getBottom()
            r14 = r0
            goto L_0x00ab
        L_0x00aa:
            r14 = r7
        L_0x00ab:
            boolean r0 = r1.getReduceItemAlphaOnSwiping()
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L_0x00dd
            if (r8 == 0) goto L_0x00bd
            int r0 = java.lang.Math.abs(r18)
            float r0 = (float) r0
            int r15 = r12 - r10
            goto L_0x00c4
        L_0x00bd:
            int r0 = java.lang.Math.abs(r19)
            float r0 = (float) r0
            int r15 = r14 - r11
        L_0x00c4:
            float r15 = (float) r15
            float r0 = r0 / r15
            r15 = 1066192077(0x3f8ccccd, float:1.1)
            float r15 = r15 - r0
            r0 = 1036831949(0x3dcccccd, float:0.1)
            int r16 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r16 >= 0) goto L_0x00d2
            r15 = r0
        L_0x00d2:
            int r0 = (r15 > r2 ? 1 : (r15 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x00d7
            goto L_0x00d8
        L_0x00d7:
            r2 = r15
        L_0x00d8:
            android.view.View r0 = r3.f13134a
            r0.setAlpha(r2)
        L_0x00dd:
            r15 = r2
            if (r21 == 0) goto L_0x00ee
            r0 = r17
            r2 = r21
            r3 = r20
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r14
            r0.z(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            goto L_0x00fe
        L_0x00ee:
            if (r22 == 0) goto L_0x00fe
            r0 = r17
            r2 = r22
            r3 = r20
            r8 = r15
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r14
            r0.y(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L_0x00fe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeAdapter.B(int, int, com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeAdapter$a, android.graphics.Canvas, android.graphics.Canvas):void");
    }

    private final View C(T t10, U u10, int i10) {
        Context context;
        Integer D = D(t10, u10, i10);
        if (D == null) {
            return null;
        }
        int intValue = D.intValue();
        View S = u10.S();
        if (S != null && S.getId() == intValue) {
            return u10.S();
        }
        DragDropSwipeRecyclerView dragDropSwipeRecyclerView = this.f53837a;
        if (dragDropSwipeRecyclerView == null || (context = dragDropSwipeRecyclerView.getContext()) == null) {
            return null;
        }
        f0.o(context, "context");
        return LayoutInflater.from(context).inflate(intValue, (ViewGroup) null, false);
    }

    private final View E(T t10, U u10, int i10) {
        Context context;
        Integer F = F(t10, u10, i10);
        if (F == null) {
            return null;
        }
        int intValue = F.intValue();
        View T = u10.T();
        if (T != null && T.getId() == intValue) {
            return u10.T();
        }
        DragDropSwipeRecyclerView dragDropSwipeRecyclerView = this.f53837a;
        if (dragDropSwipeRecyclerView == null || (context = dragDropSwipeRecyclerView.getContext()) == null) {
            return null;
        }
        f0.o(context, "context");
        return LayoutInflater.from(context).inflate(intValue, (ViewGroup) null, false);
    }

    private final DragDropSwipeRecyclerView.ListOrientation H() {
        DragDropSwipeRecyclerView.ListOrientation orientation;
        DragDropSwipeRecyclerView dragDropSwipeRecyclerView = this.f53837a;
        if (dragDropSwipeRecyclerView != null && (orientation = dragDropSwipeRecyclerView.getOrientation()) != null) {
            return orientation;
        }
        throw new NullPointerException("The orientation of the DragDropSwipeRecyclerView is not defined.");
    }

    /* access modifiers changed from: private */
    public final void S(U u10) {
        u10.b0(false);
        if (u10.k() != -1) {
            R(G().get(u10.k()), u10);
        }
    }

    /* access modifiers changed from: private */
    public final void U(U u10) {
        u10.b0(true);
        if (u10.k() != -1) {
            T(G().get(u10.k()), u10);
        }
    }

    /* access modifiers changed from: private */
    public final void W(U u10, int i10, int i11, Canvas canvas, Canvas canvas2, boolean z10) {
        int k10 = u10.k();
        Object obj = k10 != -1 ? G().get(k10) : null;
        A(canvas2, u10);
        V(obj, u10, i10, i11, canvas, canvas2, z10);
    }

    /* access modifiers changed from: private */
    public final void Y(U u10, int i10, int i11, Canvas canvas, Canvas canvas2, boolean z10) {
        int k10 = u10.k();
        Object obj = k10 != -1 ? G().get(k10) : null;
        int i12 = i10;
        int i13 = i11;
        B(i12, i13, u10, canvas, canvas2);
        X(obj, u10, i12, i13, canvas, canvas2, z10);
    }

    /* access modifiers changed from: private */
    public final void Z(int i10, int i11) {
        M(i10, i11);
    }

    /* access modifiers changed from: private */
    public final void a0(int i10) {
        f0(i10);
    }

    /* access modifiers changed from: private */
    public final void c0(U u10) {
        u10.c0(false);
        b0(u10);
    }

    /* access modifiers changed from: private */
    public final void e0(U u10) {
        u10.c0(true);
        if (u10.k() != -1) {
            d0(G().get(u10.k()), u10);
        }
    }

    private final void j0(View view, U u10) {
        view.setOnTouchListener(new b(u10, this));
    }

    /* access modifiers changed from: private */
    public static final boolean k0(a aVar, DragDropSwipeAdapter dragDropSwipeAdapter, View view, MotionEvent motionEvent) {
        f0.p(aVar, "$holder");
        f0.p(dragDropSwipeAdapter, "this$0");
        gm.a<Boolean> U = aVar.U();
        if (U != null && U.invoke().booleanValue()) {
            if (motionEvent != null && motionEvent.getActionMasked() == 0) {
                dragDropSwipeAdapter.f53839c.F(aVar);
                return true;
            }
        }
        return false;
    }

    private final void l0(View view, U u10) {
        GestureDetector gestureDetector = new GestureDetector(u10.f13134a.getContext(), new f(u10, this));
        gestureDetector.setIsLongpressEnabled(true);
        view.setOnTouchListener(new a(view, gestureDetector));
    }

    /* access modifiers changed from: private */
    public static final boolean m0(View view, GestureDetector gestureDetector, View view2, MotionEvent motionEvent) {
        f0.p(view, "$viewToDrag");
        f0.p(gestureDetector, "$longPressGestureDetector");
        view.onTouchEvent(motionEvent);
        return gestureDetector.onTouchEvent(motionEvent);
    }

    private final void n0(T t10, U u10, int i10) {
        View K = K(t10, u10, i10);
        if (K == null) {
            K = u10.f13134a;
            f0.o(K, "holder.itemView");
        }
        DragDropSwipeRecyclerView dragDropSwipeRecyclerView = this.f53837a;
        boolean z10 = false;
        if (dragDropSwipeRecyclerView != null && dragDropSwipeRecyclerView.getLongPressToStartDragging()) {
            z10 = true;
        }
        if (!z10) {
            j0(K, u10);
        } else {
            l0(K, u10);
        }
    }

    private final void w(DragDropSwipeRecyclerView dragDropSwipeRecyclerView, Canvas canvas, U u10, Integer num, Integer num2, Integer num3, Integer num4, Float f10) {
        Float f11;
        Integer num5;
        Integer num6;
        Drawable drawable;
        Canvas canvas2;
        View view;
        Drawable dividerDrawable$libNetworkToolsBox_release = dragDropSwipeRecyclerView.getDividerDrawable$libNetworkToolsBox_release();
        if (dividerDrawable$libNetworkToolsBox_release != null) {
            switch (b.f53847a[H().ordinal()]) {
                case 1:
                case 2:
                    View view2 = u10.f13134a;
                    f0.o(view2, "viewHolder.itemView");
                    cc.a.a(view2, canvas, dividerDrawable$libNetworkToolsBox_release, num, num3, f10);
                    return;
                case 3:
                case 4:
                    view = u10.f13134a;
                    f0.o(view, "viewHolder.itemView");
                    canvas2 = canvas;
                    drawable = dividerDrawable$libNetworkToolsBox_release;
                    num6 = num2;
                    num5 = num4;
                    f11 = f10;
                    break;
                case 5:
                case 6:
                    View view3 = u10.f13134a;
                    f0.o(view3, "viewHolder.itemView");
                    canvas2 = canvas;
                    drawable = dividerDrawable$libNetworkToolsBox_release;
                    f11 = f10;
                    cc.a.a(view3, canvas2, drawable, num, num3, f11);
                    view = u10.f13134a;
                    f0.o(view, "viewHolder.itemView");
                    num6 = num2;
                    num5 = num4;
                    break;
                default:
                    return;
            }
            cc.a.c(view, canvas2, drawable, num6, num5, f11);
        }
    }

    static /* synthetic */ void x(DragDropSwipeAdapter dragDropSwipeAdapter, DragDropSwipeRecyclerView dragDropSwipeRecyclerView, Canvas canvas, a aVar, Integer num, Integer num2, Integer num3, Integer num4, Float f10, int i10, Object obj) {
        int i11 = i10;
        if (obj == null) {
            dragDropSwipeAdapter.w(dragDropSwipeRecyclerView, canvas, aVar, (i11 & 8) != 0 ? null : num, (i11 & 16) != 0 ? null : num2, (i11 & 32) != 0 ? null : num3, (i11 & 64) != 0 ? null : num4, (i11 & 128) != 0 ? null : f10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawDividers");
    }

    private final void y(DragDropSwipeRecyclerView dragDropSwipeRecyclerView, Canvas canvas, U u10, int i10, int i11, int i12, int i13, float f10, int i14, int i15, int i16, int i17) {
        w(dragDropSwipeRecyclerView, canvas, u10, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Float.valueOf(f10));
        if (H() != DragDropSwipeRecyclerView.ListOrientation.GRID_LIST_WITH_HORIZONTAL_SWIPING && H() != DragDropSwipeRecyclerView.ListOrientation.GRID_LIST_WITH_VERTICAL_SWIPING) {
            x(this, dragDropSwipeRecyclerView, canvas, u10, Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17), (Float) null, 128, (Object) null);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005f, code lost:
        r5 = r14.getBehindSwipedItemBackgroundSecondaryColor();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void z(com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView r14, android.graphics.Canvas r15, U r16, int r17, int r18, int r19, int r20, boolean r21, boolean r22) {
        /*
            r13 = this;
            r0 = r15
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r15.save()
            r15.clipRect(r1, r2, r3, r4)
            android.view.View r5 = r16.S()
            if (r5 != 0) goto L_0x0019
            android.view.View r5 = r14.getBehindSwipedItemLayout$libNetworkToolsBox_release()
        L_0x0019:
            android.view.View r6 = r16.T()
            if (r6 != 0) goto L_0x0023
            android.view.View r6 = r14.getBehindSwipedItemSecondaryLayout$libNetworkToolsBox_release()
        L_0x0023:
            if (r22 == 0) goto L_0x0028
            if (r6 == 0) goto L_0x0028
            r5 = r6
        L_0x0028:
            if (r5 == 0) goto L_0x0057
            int r6 = r3 - r1
            int r7 = r4 - r2
            int r8 = r5.getMeasuredWidth()
            if (r8 != r6) goto L_0x003a
            int r8 = r5.getMeasuredHeight()
            if (r8 == r7) goto L_0x0047
        L_0x003a:
            r8 = 1073741824(0x40000000, float:2.0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r8)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r8)
            r5.measure(r6, r7)
        L_0x0047:
            r5.layout(r1, r2, r3, r4)
            r15.save()
            float r1 = (float) r1
            float r2 = (float) r2
            r15.translate(r1, r2)
            r5.draw(r15)
            goto L_0x00e4
        L_0x0057:
            if (r22 == 0) goto L_0x0071
            java.lang.Integer r5 = r14.getBehindSwipedItemBackgroundSecondaryColor()
            if (r5 == 0) goto L_0x0071
            java.lang.Integer r5 = r14.getBehindSwipedItemBackgroundSecondaryColor()
            if (r5 != 0) goto L_0x0066
            goto L_0x006c
        L_0x0066:
            int r5 = r5.intValue()
            if (r5 == 0) goto L_0x0071
        L_0x006c:
            java.lang.Integer r5 = r14.getBehindSwipedItemBackgroundSecondaryColor()
            goto L_0x0075
        L_0x0071:
            java.lang.Integer r5 = r14.getBehindSwipedItemBackgroundColor()
        L_0x0075:
            if (r5 == 0) goto L_0x0084
            int r6 = r5.intValue()
            if (r6 == 0) goto L_0x0084
            int r5 = r5.intValue()
            r15.drawColor(r5)
        L_0x0084:
            if (r22 == 0) goto L_0x0091
            android.graphics.drawable.Drawable r5 = r14.getBehindSwipedItemIconSecondaryDrawable$libNetworkToolsBox_release()
            if (r5 == 0) goto L_0x0091
            android.graphics.drawable.Drawable r5 = r14.getBehindSwipedItemIconSecondaryDrawable$libNetworkToolsBox_release()
            goto L_0x0095
        L_0x0091:
            android.graphics.drawable.Drawable r5 = r14.getBehindSwipedItemIconDrawable$libNetworkToolsBox_release()
        L_0x0095:
            if (r5 == 0) goto L_0x00e4
            int r6 = r5.getIntrinsicWidth()
            int r7 = r5.getIntrinsicHeight()
            int r8 = r3 - r1
            int r8 = r8 / 2
            int r8 = r8 + r1
            int r9 = r4 - r2
            int r9 = r9 / 2
            int r9 = r9 + r2
            int r10 = r6 / 2
            int r11 = r7 / 2
            boolean r12 = r14.getBehindSwipedItemCenterIcon()
            if (r12 != 0) goto L_0x00da
            float r12 = r14.getBehindSwipedItemIconMargin()
            int r12 = (int) r12
            if (r21 == 0) goto L_0x00c0
            if (r22 == 0) goto L_0x00c0
            int r1 = r1 + r12
            int r8 = r1 + r10
            goto L_0x00da
        L_0x00c0:
            if (r21 == 0) goto L_0x00c9
            if (r22 != 0) goto L_0x00c9
            int r1 = r3 - r12
            int r8 = r1 - r10
            goto L_0x00da
        L_0x00c9:
            if (r21 != 0) goto L_0x00d2
            if (r22 == 0) goto L_0x00d2
            int r1 = r4 - r12
            int r9 = r1 - r11
            goto L_0x00da
        L_0x00d2:
            if (r21 != 0) goto L_0x00da
            if (r22 != 0) goto L_0x00da
            int r1 = r2 + r12
            int r9 = r1 + r11
        L_0x00da:
            int r8 = r8 - r10
            int r6 = r6 + r8
            int r9 = r9 - r11
            int r7 = r7 + r9
            r5.setBounds(r8, r9, r6, r7)
            r5.draw(r15)
        L_0x00e4:
            r15.restore()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeAdapter.z(com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeRecyclerView, android.graphics.Canvas, com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeAdapter$a, int, int, int, int, boolean, boolean):void");
    }

    /* access modifiers changed from: protected */
    @Nullable
    public Integer D(T t10, @NotNull U u10, int i10) {
        f0.p(u10, "viewHolder");
        return null;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public Integer F(T t10, @NotNull U u10, int i10) {
        f0.p(u10, "viewHolder");
        return null;
    }

    @NotNull
    public final List<T> G() {
        return this.f53838b;
    }

    @NotNull
    public final DragDropSwipeTouchHelper I() {
        return this.f53842f;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract U J(@NotNull View view);

    /* access modifiers changed from: protected */
    @Nullable
    public abstract View K(T t10, @NotNull U u10, int i10);

    public final void L(int i10, T t10) {
        this.f53838b.add(i10, t10);
        notifyItemInserted(i10);
    }

    public final void M(int i10, int i11) {
        T t10 = this.f53838b.get(i10);
        this.f53838b.remove(i10);
        this.f53838b.add(i11, t10);
        notifyItemMoved(i10, i11);
    }

    public final void N(int i10, T t10) {
        int indexOf = this.f53838b.indexOf(t10);
        if (indexOf != -1) {
            M(indexOf, i10);
        } else {
            L(i10, t10);
        }
    }

    /* renamed from: O */
    public void onBindViewHolder(@NotNull U u10, int i10) {
        f0.p(u10, "holder");
        T t10 = this.f53838b.get(i10);
        gm.a U = u10.U();
        if (U == null) {
            U = new DragDropSwipeAdapter$onBindViewHolder$1$1(u10, this);
        }
        u10.d0(U);
        gm.a V = u10.V();
        if (V == null) {
            V = new DragDropSwipeAdapter$onBindViewHolder$1$2(u10, this);
        }
        u10.e0(V);
        gm.a W = u10.W();
        if (W == null) {
            W = new DragDropSwipeAdapter$onBindViewHolder$1$3(u10, this);
        }
        u10.f0(W);
        u10.f13134a.setAlpha(1.0f);
        u10.Z(C(t10, u10, i10));
        u10.a0(E(t10, u10, i10));
        n0(t10, u10, i10);
        P(t10, u10, i10);
    }

    /* access modifiers changed from: protected */
    public abstract void P(T t10, @NotNull U u10, int i10);

    @NotNull
    /* renamed from: Q */
    public U onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        DragDropSwipeRecyclerView dragDropSwipeRecyclerView = this.f53837a;
        int itemLayoutId = dragDropSwipeRecyclerView != null ? dragDropSwipeRecyclerView.getItemLayoutId() : 0;
        if (itemLayoutId != 0) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(itemLayoutId, viewGroup, false);
            f0.n(inflate, "null cannot be cast to non-null type android.view.View");
            return J(inflate);
        }
        throw new NoSuchFieldException("Unless your adapter implements onCreateViewHolder(), the attribute item_layout must be provided for the DragDropSwipeRecyclerView.");
    }

    /* access modifiers changed from: protected */
    public void R(T t10, @NotNull U u10) {
        f0.p(u10, "viewHolder");
    }

    /* access modifiers changed from: protected */
    public void T(T t10, @NotNull U u10) {
        f0.p(u10, "viewHolder");
    }

    /* access modifiers changed from: protected */
    public void V(@Nullable T t10, @NotNull U u10, int i10, int i11, @Nullable Canvas canvas, @Nullable Canvas canvas2, boolean z10) {
        f0.p(u10, "viewHolder");
    }

    /* access modifiers changed from: protected */
    public void X(@Nullable T t10, @NotNull U u10, int i10, int i11, @Nullable Canvas canvas, @Nullable Canvas canvas2, boolean z10) {
        f0.p(u10, "viewHolder");
    }

    /* access modifiers changed from: protected */
    public void b0(@NotNull U u10) {
        f0.p(u10, "viewHolder");
    }

    /* access modifiers changed from: protected */
    public void d0(T t10, @NotNull U u10) {
        f0.p(u10, "viewHolder");
    }

    public final void f0(int i10) {
        this.f53838b.remove(i10);
        notifyItemRemoved(i10);
    }

    public final void g0(@NotNull List<? extends T> list) {
        f0.p(list, "value");
        this.f53838b = CollectionsKt___CollectionsKt.T5(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f53838b.size();
    }

    public final void h0(@Nullable bc.a<?> aVar) {
        if (aVar == null) {
            aVar = null;
        }
        this.f53840d = aVar;
    }

    public final void i0(@Nullable OnItemSwipeListener<?> onItemSwipeListener) {
        if (onItemSwipeListener == null) {
            onItemSwipeListener = null;
        }
        this.f53841e = onItemSwipeListener;
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        f0.p(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        if (recyclerView instanceof DragDropSwipeRecyclerView) {
            DragDropSwipeRecyclerView dragDropSwipeRecyclerView = (DragDropSwipeRecyclerView) recyclerView;
            this.f53837a = dragDropSwipeRecyclerView;
            this.f53839c.k(recyclerView);
            this.f53842f.S(dragDropSwipeRecyclerView);
            return;
        }
        throw new TypeCastException("The recycler view must be an extension of DragDropSwipeRecyclerView.");
    }

    public void onDetachedFromRecyclerView(@NotNull RecyclerView recyclerView) {
        f0.p(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        if (recyclerView instanceof DragDropSwipeRecyclerView) {
            this.f53837a = null;
            this.f53842f.S((DragDropSwipeRecyclerView) null);
            return;
        }
        throw new TypeCastException("The recycler view must be an extension of DragDropSwipeRecyclerView.");
    }

    public final void s(T t10) {
        this.f53838b.add(t10);
        notifyItemInserted(this.f53838b.indexOf(t10));
    }

    /* access modifiers changed from: protected */
    public boolean t(T t10, @NotNull U u10, int i10) {
        f0.p(u10, "viewHolder");
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean u(T t10, @NotNull U u10, int i10) {
        f0.p(u10, "viewHolder");
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean v(T t10, @NotNull U u10, int i10) {
        f0.p(u10, "viewHolder");
        return true;
    }
}
