package com.tplink.apps.feature.qos.dpi.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import k8.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0016#B\u001f\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b!\u0010\"J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u0016\u0010\u0011\u001a\u00020\u000b2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000eJ\u0010\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0019j\b\u0012\u0004\u0012\u00020\u0002`\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneModifyAdapter;", "Lcom/tplink/apps/feature/qos/dpi/adapter/r;", "Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Landroidx/recyclerview/widget/RecyclerView$a0;", "onCreateViewHolder", "viewHolder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "", "e", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneModifyAdapter$a;", "l", "k", "sceneList", "i", "", "a", "Z", "isSelectedScene", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mSceneList", "c", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneModifyAdapter$a;", "mOnSceneModifyListener", "<init>", "(ZLjava/util/List;)V", "ViewHolder", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosSceneModifyAdapter extends r<SceneModeAdapterInfo> {

    /* renamed from: d  reason: collision with root package name */
    private static c f38310d;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f38311a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<SceneModeAdapterInfo> f38312b;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public a f38313c;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneModifyAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/j0;", "I", "Lkotlin/p;", "S", "()Lk8/j0;", "itemBing", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends RecyclerView.a0 {
        @NotNull
        private final p I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            this.I = r.a(new DpiQosSceneModifyAdapter$ViewHolder$itemBing$2(view));
        }

        @NotNull
        public final j0 S() {
            return (j0) this.I.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0007\u001a\u00020\u0006H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneModifyAdapter$a;", "", "Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "scene", "", "a", "Lkotlin/d1;", "b", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        boolean a(@NotNull SceneModeAdapterInfo sceneModeAdapterInfo);

        void b();
    }

    public DpiQosSceneModifyAdapter(boolean z10, @NotNull List<SceneModeAdapterInfo> list) {
        f0.p(list, "sceneList");
        this.f38311a = z10;
        ArrayList<SceneModeAdapterInfo> arrayList = new ArrayList<>();
        this.f38312b = arrayList;
        arrayList.addAll(list);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DpiQosSceneModifyAdapter(boolean z10, List list, int i10, u uVar) {
        this(z10, (i10 & 2) != 0 ? new ArrayList() : list);
    }

    /* access modifiers changed from: private */
    public static final void j(DpiQosSceneModifyAdapter dpiQosSceneModifyAdapter, SceneModeAdapterInfo sceneModeAdapterInfo, int i10, View view) {
        if (f38310d == null) {
            f38310d = new c();
        }
        boolean z10 = true;
        if (!f38310d.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneModifyAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(dpiQosSceneModifyAdapter, "this$0");
            f0.p(sceneModeAdapterInfo, "$scene");
            dpiQosSceneModifyAdapter.f38312b.remove(sceneModeAdapterInfo);
            a aVar = dpiQosSceneModifyAdapter.f38313c;
            if (aVar == null || !aVar.a(sceneModeAdapterInfo)) {
                z10 = false;
            }
            if (z10) {
                dpiQosSceneModifyAdapter.notifyDataSetChanged();
                return;
            }
            int size = dpiQosSceneModifyAdapter.f38312b.size();
            ArrayList<SceneModeAdapterInfo> arrayList = dpiQosSceneModifyAdapter.f38312b;
            if (i10 > size) {
                arrayList.add(sceneModeAdapterInfo);
            } else {
                arrayList.add(i10, sceneModeAdapterInfo);
            }
        }
    }

    @NotNull
    public List<SceneModeAdapterInfo> e() {
        return this.f38312b;
    }

    public int getItemCount() {
        return this.f38312b.size();
    }

    public final void i(@Nullable SceneModeAdapterInfo sceneModeAdapterInfo) {
        if (sceneModeAdapterInfo != null) {
            this.f38312b.add(sceneModeAdapterInfo);
            notifyItemRangeInserted(this.f38312b.size() - 1, this.f38312b.size());
        }
    }

    public final void k(@Nullable a aVar) {
        this.f38313c = aVar;
    }

    public final void l(@Nullable List<SceneModeAdapterInfo> list) {
        this.f38312b.clear();
        if (list != null) {
            this.f38312b.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "viewHolder");
        ViewHolder viewHolder = (ViewHolder) a0Var;
        SceneModeAdapterInfo sceneModeAdapterInfo = this.f38312b.get(i10);
        f0.o(sceneModeAdapterInfo, "mSceneList[position]");
        SceneModeAdapterInfo sceneModeAdapterInfo2 = sceneModeAdapterInfo;
        viewHolder.S().f48517b.setImageResource(this.f38311a ? c.b.svg_qos_remove : c.b.svg_add_highlight);
        if (this.f38311a) {
            TPConstraintCardView b10 = viewHolder.S().getRoot();
            f0.o(b10, "holder.itemBing.root");
            com.tplink.design.util.accessibility.d g10 = g.g(b10).r(new DpiQosSceneModifyAdapter$onBindViewHolder$1(viewHolder, sceneModeAdapterInfo2)).g();
            int i11 = c.g.mp_qos_dpi_move_down;
            String string = viewHolder.f13134a.getContext().getString(i11);
            f0.o(string, "holder.itemView.context.…ing.mp_qos_dpi_move_down)");
            com.tplink.design.util.accessibility.d q10 = g10.q(i11, string, new DpiQosSceneModifyAdapter$onBindViewHolder$2(i10, this));
            int i12 = c.g.mp_qos_dpi_move_up;
            String string2 = viewHolder.f13134a.getContext().getString(i12);
            f0.o(string2, "holder.itemView.context.…tring.mp_qos_dpi_move_up)");
            com.tplink.design.util.accessibility.d q11 = q10.q(i12, string2, new DpiQosSceneModifyAdapter$onBindViewHolder$3(i10, this));
            int i13 = c.k.common_remove;
            String string3 = viewHolder.f13134a.getContext().getString(i13);
            f0.o(string3, "holder.itemView.context.…n.R.string.common_remove)");
            q11.q(i13, string3, new DpiQosSceneModifyAdapter$onBindViewHolder$4(this, sceneModeAdapterInfo2, viewHolder, i10));
            viewHolder.S().f48518c.getEndIcon().setOnClickListener((View.OnClickListener) null);
            com.tplink.design.util.accessibility.d g11 = g.g(viewHolder.S().f48518c.getEndIcon()).r(new DpiQosSceneModifyAdapter$onBindViewHolder$5(viewHolder, sceneModeAdapterInfo2)).g();
            String string4 = viewHolder.f13134a.getContext().getString(i11);
            f0.o(string4, "holder.itemView.context.…ing.mp_qos_dpi_move_down)");
            com.tplink.design.util.accessibility.d q12 = g11.q(i11, string4, new DpiQosSceneModifyAdapter$onBindViewHolder$6(i10, this));
            String string5 = viewHolder.f13134a.getContext().getString(i12);
            f0.o(string5, "holder.itemView.context.…tring.mp_qos_dpi_move_up)");
            q12.q(i12, string5, new DpiQosSceneModifyAdapter$onBindViewHolder$7(i10, this));
        } else {
            TPConstraintCardView b11 = viewHolder.S().getRoot();
            f0.o(b11, "holder.itemBing.root");
            g.g(b11).r(new DpiQosSceneModifyAdapter$onBindViewHolder$8(viewHolder, sceneModeAdapterInfo2)).g();
        }
        viewHolder.S().getRoot().setOnClickListener(new o(this, sceneModeAdapterInfo2, i10));
        viewHolder.S().f48518c.setStartIcon(sceneModeAdapterInfo2.getSceneIconRes());
        viewHolder.S().f48518c.setTitleText(sceneModeAdapterInfo2.getSceneName());
        viewHolder.S().f48518c.setEndIcon(this.f38311a ? c.b.svg_list_drag : 0);
        viewHolder.S().f48517b.setTag(sceneModeAdapterInfo2);
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_scene_modify, viewGroup, false);
        f0.o(inflate, "from(parent.context).inf…ne_modify, parent, false)");
        return new ViewHolder(inflate);
    }
}
