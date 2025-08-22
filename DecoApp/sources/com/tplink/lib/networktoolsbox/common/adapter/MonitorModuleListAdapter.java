package com.tplink.lib.networktoolsbox.common.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.DragDropSwipeAdapter;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ModuleItem;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001(Be\u0012\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020$\u0012%\b\u0002\u0010!\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001c\u0012%\b\u0002\u0010#\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001c¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0014J \u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0014J\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0014J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0014JF\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0014JF\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0014J\u0018\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0014J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0003H\u0014R1\u0010!\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R1\u0010#\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010 ¨\u0006)"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/MonitorModuleListAdapter;", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ModuleItem;", "Lcom/tplink/lib/networktoolsbox/common/adapter/MonitorModuleListAdapter$a;", "Landroid/view/View;", "itemView", "p0", "item", "viewHolder", "", "position", "Lkotlin/d1;", "r0", "Landroidx/appcompat/widget/AppCompatImageView;", "q0", "t0", "x0", "offsetX", "offsetY", "Landroid/graphics/Canvas;", "canvasUnder", "canvasOver", "", "isUserControlled", "u0", "v0", "s0", "w0", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "k", "Lgm/l;", "dragStartBlock", "l", "clickBlock", "", "dataSet", "<init>", "(Ljava/util/List;Lgm/l;Lgm/l;)V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class MonitorModuleListAdapter extends DragDropSwipeAdapter<ModuleItem, a> {
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private final l<ModuleItem, d1> f53830k;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    public final l<ModuleItem, d1> f53831l;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/MonitorModuleListAdapter$a;", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;", "Landroid/widget/TextView;", "S", "Landroid/widget/TextView;", "h0", "()Landroid/widget/TextView;", "contentTv", "Landroidx/appcompat/widget/AppCompatImageView;", "W", "Landroidx/appcompat/widget/AppCompatImageView;", "i0", "()Landroidx/appcompat/widget/AppCompatImageView;", "dragIcon", "X", "g0", "backImg", "Landroid/view/View;", "rootLayout", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends DragDropSwipeAdapter.a {
        @NotNull
        private final TextView S;
        @NotNull
        private final AppCompatImageView W;
        @NotNull
        private final AppCompatImageView X;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            f0.p(view, "rootLayout");
            View findViewById = this.f13134a.findViewById(c.i.content_tv);
            f0.o(findViewById, "itemView.findViewById(R.id.content_tv)");
            this.S = (TextView) findViewById;
            View findViewById2 = this.f13134a.findViewById(c.i.drag_icon);
            f0.o(findViewById2, "itemView.findViewById(R.id.drag_icon)");
            this.W = (AppCompatImageView) findViewById2;
            View findViewById3 = this.f13134a.findViewById(c.i.back_icon);
            f0.o(findViewById3, "itemView.findViewById(R.id.back_icon)");
            this.X = (AppCompatImageView) findViewById3;
        }

        @NotNull
        public final AppCompatImageView g0() {
            return this.X;
        }

        @NotNull
        public final TextView h0() {
            return this.S;
        }

        @NotNull
        public final AppCompatImageView i0() {
            return this.W;
        }
    }

    public MonitorModuleListAdapter() {
        this((List) null, (l) null, (l) null, 7, (u) null);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MonitorModuleListAdapter(@NotNull List<ModuleItem> list, @Nullable l<? super ModuleItem, d1> lVar, @Nullable l<? super ModuleItem, d1> lVar2) {
        super(list);
        f0.p(list, "dataSet");
        this.f53830k = lVar;
        this.f53831l = lVar2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MonitorModuleListAdapter(List list, l lVar, l lVar2, int i10, u uVar) {
        this((i10 & 1) != 0 ? CollectionsKt__CollectionsKt.F() : list, (i10 & 2) != 0 ? null : lVar, (i10 & 4) != 0 ? null : lVar2);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: p0 */
    public a J(@NotNull View view) {
        f0.p(view, "itemView");
        return new a(view);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: q0 */
    public AppCompatImageView K(@NotNull ModuleItem moduleItem, @NotNull a aVar, int i10) {
        f0.p(moduleItem, "item");
        f0.p(aVar, "viewHolder");
        return aVar.i0();
    }

    /* access modifiers changed from: protected */
    /* renamed from: r0 */
    public void P(@NotNull ModuleItem moduleItem, @NotNull a aVar, int i10) {
        f0.p(moduleItem, "item");
        f0.p(aVar, "viewHolder");
        Context context = aVar.f13134a.getContext();
        aVar.i0().setVisibility(moduleItem.getShowDragIcon() ? 0 : 8);
        aVar.h0().setText(context.getResources().getString(moduleItem.getName()));
        aVar.g0().setImageResource(moduleItem.getIcon());
        View view = aVar.f13134a;
        f0.o(view, "viewHolder.itemView");
        ExtensionKt.W(view, new MonitorModuleListAdapter$onBindViewHolder$1(this, moduleItem, (kotlin.coroutines.c<? super MonitorModuleListAdapter$onBindViewHolder$1>) null));
    }

    /* access modifiers changed from: protected */
    /* renamed from: s0 */
    public void R(@NotNull ModuleItem moduleItem, @NotNull a aVar) {
        f0.p(moduleItem, "item");
        f0.p(aVar, "viewHolder");
        td.a.e("hxw", "Dragging finished on " + moduleItem.getName() + " (the item was dropped)");
    }

    /* access modifiers changed from: protected */
    /* renamed from: t0 */
    public void T(@NotNull ModuleItem moduleItem, @NotNull a aVar) {
        f0.p(moduleItem, "item");
        f0.p(aVar, "viewHolder");
        td.a.e("hxw", "Dragging started on " + moduleItem.getName());
        l<ModuleItem, d1> lVar = this.f53830k;
        if (lVar != null) {
            lVar.invoke(moduleItem);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: u0 */
    public void V(@Nullable ModuleItem moduleItem, @NotNull a aVar, int i10, int i11, @Nullable Canvas canvas, @Nullable Canvas canvas2, boolean z10) {
        f0.p(aVar, "viewHolder");
    }

    /* access modifiers changed from: protected */
    /* renamed from: v0 */
    public void X(@Nullable ModuleItem moduleItem, @NotNull a aVar, int i10, int i11, @Nullable Canvas canvas, @Nullable Canvas canvas2, boolean z10) {
        f0.p(aVar, "viewHolder");
    }

    /* access modifiers changed from: protected */
    /* renamed from: w0 */
    public void b0(@NotNull a aVar) {
        f0.p(aVar, "viewHolder");
        td.a.e("hxw", "Swiping animation finished");
    }

    /* access modifiers changed from: protected */
    /* renamed from: x0 */
    public void d0(@NotNull ModuleItem moduleItem, @NotNull a aVar) {
        f0.p(moduleItem, "item");
        f0.p(aVar, "viewHolder");
        td.a.e("d", "Swiping started on " + moduleItem.getName());
    }
}
