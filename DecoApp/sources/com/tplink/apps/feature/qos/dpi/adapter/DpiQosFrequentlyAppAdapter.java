package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.k;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.bumptech.glide.request.h;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import k8.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B!\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b \u0010!J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0014\u0010\u0015\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosFrequentlyAppAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "viewHolder", "position", "Lkotlin/d1;", "onBindViewHolder", "", "getItemId", "getItemCount", "Landroid/view/View$OnClickListener;", "l", "i", "", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "list", "j", "a", "Ljava/util/List;", "mAppList", "", "b", "Z", "mIsFrequentlyApp", "c", "Landroid/view/View$OnClickListener;", "mAppRemoveListener", "<init>", "(Ljava/util/List;Z)V", "ViewHolder", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosFrequentlyAppAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: d  reason: collision with root package name */
    private static c f38299d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private List<SceneAppMetadata> f38300a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f38301b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f38302c;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosFrequentlyAppAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/g0;", "I", "Lkotlin/p;", "S", "()Lk8/g0;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends RecyclerView.a0 {
        @NotNull
        private final p I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            this.I = r.a(new DpiQosFrequentlyAppAdapter$ViewHolder$itemBinding$2(view));
        }

        @NotNull
        public final g0 S() {
            return (g0) this.I.getValue();
        }
    }

    public DpiQosFrequentlyAppAdapter() {
        this((List) null, false, 3, (u) null);
    }

    public DpiQosFrequentlyAppAdapter(@NotNull List<SceneAppMetadata> list, boolean z10) {
        f0.p(list, "mAppList");
        this.f38300a = list;
        this.f38301b = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DpiQosFrequentlyAppAdapter(List list, boolean z10, int i10, u uVar) {
        this((i10 & 1) != 0 ? new ArrayList() : list, (i10 & 2) != 0 ? true : z10);
    }

    /* access modifiers changed from: private */
    public static final void g(DpiQosFrequentlyAppAdapter dpiQosFrequentlyAppAdapter, SceneAppMetadata sceneAppMetadata, ViewHolder viewHolder, View view) {
        if (f38299d == null) {
            f38299d = new c();
        }
        if (!f38299d.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/DpiQosFrequentlyAppAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(dpiQosFrequentlyAppAdapter, "this$0");
            f0.p(sceneAppMetadata, "$bean");
            f0.p(viewHolder, "$holder");
            List<SceneAppMetadata> list = dpiQosFrequentlyAppAdapter.f38300a;
            f0.n(list, "null cannot be cast to non-null type java.util.ArrayList<com.tplink.apps.data.qos.dpi.model.SceneAppMetadata>");
            ((ArrayList) list).remove(sceneAppMetadata);
            View.OnClickListener onClickListener = dpiQosFrequentlyAppAdapter.f38302c;
            if (onClickListener != null) {
                onClickListener.onClick(viewHolder.f13134a);
            }
            dpiQosFrequentlyAppAdapter.notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: private */
    public static final void h(DpiQosFrequentlyAppAdapter dpiQosFrequentlyAppAdapter, SceneAppMetadata sceneAppMetadata, ViewHolder viewHolder, View view) {
        if (f38299d == null) {
            f38299d = new c();
        }
        if (!f38299d.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/DpiQosFrequentlyAppAdapter", "onBindViewHolder$lambda$1", new Object[]{view}))) {
            f0.p(dpiQosFrequentlyAppAdapter, "this$0");
            f0.p(sceneAppMetadata, "$bean");
            f0.p(viewHolder, "$holder");
            List<SceneAppMetadata> list = dpiQosFrequentlyAppAdapter.f38300a;
            f0.n(list, "null cannot be cast to non-null type java.util.ArrayList<com.tplink.apps.data.qos.dpi.model.SceneAppMetadata>");
            ((ArrayList) list).remove(sceneAppMetadata);
            View.OnClickListener onClickListener = dpiQosFrequentlyAppAdapter.f38302c;
            if (onClickListener != null) {
                onClickListener.onClick(viewHolder.f13134a);
            }
            dpiQosFrequentlyAppAdapter.notifyDataSetChanged();
        }
    }

    public int getItemCount() {
        return this.f38300a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public final void i(@Nullable View.OnClickListener onClickListener) {
        this.f38302c = onClickListener;
    }

    public final void j(@NotNull List<SceneAppMetadata> list) {
        f0.p(list, "list");
        this.f38300a = list;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        View view;
        View.OnClickListener onClickListener;
        f0.p(a0Var, "viewHolder");
        ViewHolder viewHolder = (ViewHolder) a0Var;
        Context context = a0Var.f13134a.getContext();
        if (!this.f38301b) {
            viewHolder.S().f48443b.setCardBackgroundColor(ContextCompat.getColor(context, b.e.tpds_color_surface));
            ViewGroup.LayoutParams layoutParams = viewHolder.f13134a.getLayoutParams();
            f0.n(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.m mVar = (RecyclerView.m) layoutParams;
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_12);
            if (i10 % 3 == 0) {
                mVar.setMarginStart(dimensionPixelOffset);
                mVar.setMarginEnd(0);
            } else {
                if ((i10 + 1) % 3 == 0) {
                    mVar.setMarginStart(0);
                } else {
                    dimensionPixelOffset /= 2;
                    mVar.setMarginStart(dimensionPixelOffset);
                }
                mVar.setMarginEnd(dimensionPixelOffset);
            }
        }
        SceneAppMetadata sceneAppMetadata = this.f38300a.get(i10);
        viewHolder.f13134a.setTag(sceneAppMetadata);
        h Y0 = h.Y0(new h0(a0Var.f13134a.getContext().getResources().getDimensionPixelOffset(b.f.tpds_all_dp_6)));
        f0.o(Y0, "bitmapTransform(\n       …)\n            )\n        )");
        k<Drawable> M = com.bumptech.glide.c.E(viewHolder.f13134a.getContext()).r(sceneAppMetadata.getAppIcon());
        int i11 = c.b.svg_app_sample;
        ((k) ((k) M.B0(i11)).z(i11)).a(Y0).u1(viewHolder.S().f48444c);
        viewHolder.S().f48445d.setText(sceneAppMetadata.getLocalizeAppName());
        f0.o(context, "context");
        if (g.q(context)) {
            ConstraintLayout b10 = viewHolder.S().getRoot();
            f0.o(b10, "holder.itemBinding.root");
            g.g(b10).r(new DpiQosFrequentlyAppAdapter$onBindViewHolder$1(context, viewHolder)).g();
            view = viewHolder.S().getRoot();
            onClickListener = new m(this, sceneAppMetadata, viewHolder);
        } else {
            view = viewHolder.S().f48446e;
            onClickListener = new n(this, sceneAppMetadata, viewHolder);
        }
        view.setOnClickListener(onClickListener);
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_frequently_app, viewGroup, false);
        f0.o(inflate, "from(parent.context).inf…ently_app, parent, false)");
        return new ViewHolder(inflate);
    }
}
