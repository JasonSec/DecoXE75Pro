package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.k;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.bumptech.glide.request.h;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.libtputility.platform.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050+\u0012\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0+\u0012\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0+¢\u0006\u0004\b4\u00105J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J*\u0010\u0011\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0018\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\rH\u0016J\u0018\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\rH\u0016J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\rH\u0016J\b\u0010\u001e\u001a\u00020\rH\u0016J\u0010\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fJ\"\u0010%\u001a\u00020\u00072\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\"J\u0014\u0010'\u001a\u00020\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\"J0\u0010(\u001a\u00020\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\"R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050+8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u000f0+8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f0+8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010-¨\u00066"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/p;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Lcom/tplink/design/list/TPSingleLineItemView;", "itemView", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "bean", "Lkotlin/d1;", "h", "Landroid/content/Context;", "context", "Landroid/widget/ImageView;", "imageView", "", "defaultId", "", "url", "j", "k", "", "e", "Landroid/view/ViewGroup;", "parent", "viewType", "g", "holder", "position", "f", "", "getItemId", "getItemCount", "Landroid/view/View$OnClickListener;", "onItemClickListener", "i", "", "categoryList", "appList", "n", "sortedList", "m", "l", "a", "Landroid/view/View$OnClickListener;", "", "b", "Ljava/util/List;", "mAppBlockList", "c", "mCategoryList", "d", "mAppList", "appBlockList", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class p extends RecyclerView.Adapter<c> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private View.OnClickListener f38355a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<SceneAppMetadata> f38356b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f38357c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f38358d;

    public p() {
        this((List) null, (List) null, (List) null, 7, (u) null);
    }

    public p(@NotNull List<SceneAppMetadata> list, @NotNull List<String> list2, @NotNull List<String> list3) {
        f0.p(list, "appBlockList");
        f0.p(list2, "categoryList");
        f0.p(list3, "appList");
        ArrayList arrayList = new ArrayList();
        this.f38356b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f38357c = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f38358d = arrayList3;
        arrayList.addAll(list);
        arrayList2.addAll(list2);
        arrayList3.addAll(list3);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(List list, List list2, List list3, int i10, u uVar) {
        this((i10 & 1) != 0 ? new ArrayList() : list, (i10 & 2) != 0 ? new ArrayList() : list2, (i10 & 4) != 0 ? new ArrayList() : list3);
    }

    private final boolean e(SceneAppMetadata sceneAppMetadata) {
        if (sceneAppMetadata != null) {
            return this.f38357c.contains(sceneAppMetadata.getCategoryId()) || this.f38358d.contains(sceneAppMetadata.getAppId());
        }
        return false;
    }

    private final void h(TPSingleLineItemView tPSingleLineItemView, SceneAppMetadata sceneAppMetadata) {
        Context context = tPSingleLineItemView.getContext();
        String appIcon = sceneAppMetadata.getAppIcon();
        int i10 = c.b.svg_app_sample;
        tPSingleLineItemView.getStartIcon().setVisibility(0);
        f0.o(context, "context");
        j(context, tPSingleLineItemView.getStartIcon(), i10, appIcon);
    }

    private final void j(Context context, ImageView imageView, int i10, String str) {
        h Y0 = h.Y0(new h0(context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_6)));
        f0.o(Y0, "bitmapTransform(\n       …)\n            )\n        )");
        ((k) ((k) com.bumptech.glide.c.E(context).r(str).B0(i10)).z(i10)).a(Y0).u1(imageView);
    }

    private final void k(Context context, ImageView imageView) {
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        bVar.width = a.b(context, 44.0f);
        bVar.height = a.b(context, 44.0f);
        imageView.setLayoutParams(bVar);
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull com.tplink.design.list.c cVar, int i10) {
        f0.p(cVar, "holder");
        SceneAppMetadata sceneAppMetadata = this.f38356b.get(i10);
        cVar.T().setTag(sceneAppMetadata);
        cVar.T().getTitle().setText(sceneAppMetadata.getLocalizeAppName());
        cVar.T().setActionMode(2);
        cVar.T().getActionCheckbox().setTag(sceneAppMetadata);
        cVar.T().getActionCheckbox().setChecked(e(sceneAppMetadata));
        boolean z10 = false;
        cVar.T().getActionCheckbox().setClickable(false);
        cVar.T().setOnClickListener(this.f38355a);
        h(cVar.T(), sceneAppMetadata);
        Context context = cVar.T().getContext();
        f0.o(context, "holder.lineItem.context");
        k(context, cVar.T().getStartIcon());
        TPSingleLineItemView T = cVar.T();
        if (i10 != getItemCount() - 1) {
            z10 = true;
        }
        T.K(z10);
        b7.a.p(cVar, i10, getItemCount(), 0, 4, (Object) null);
    }

    @NotNull
    /* renamed from: g */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.c.J.a(viewGroup);
    }

    public int getItemCount() {
        return this.f38356b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public final void i(@Nullable View.OnClickListener onClickListener) {
        this.f38355a = onClickListener;
    }

    public final void l(@NotNull List<SceneAppMetadata> list, @NotNull List<String> list2, @NotNull List<String> list3) {
        f0.p(list, "sortedList");
        f0.p(list2, "categoryList");
        f0.p(list3, "appList");
        this.f38356b.clear();
        this.f38356b.addAll(list);
        this.f38357c.clear();
        this.f38357c.addAll(list2);
        this.f38358d.clear();
        this.f38358d.addAll(list3);
        notifyDataSetChanged();
    }

    public final void m(@NotNull List<SceneAppMetadata> list) {
        f0.p(list, "sortedList");
        this.f38356b.clear();
        this.f38356b.addAll(list);
        notifyDataSetChanged();
    }

    public final void n(@NotNull List<String> list, @NotNull List<String> list2) {
        f0.p(list, "categoryList");
        f0.p(list2, "appList");
        this.f38357c.clear();
        this.f38357c.addAll(list);
        this.f38358d.clear();
        this.f38358d.addAll(list2);
        notifyDataSetChanged();
    }
}
