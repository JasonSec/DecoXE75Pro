package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.k;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.bumptech.glide.request.h;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.libtputility.platform.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import ub.b;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B_\u0012\u0018\b\u0002\u00103\u001a\u0012\u0012\u0004\u0012\u00020\u00020,j\b\u0012\u0004\u0012\u00020\u0002`-\u0012\u0018\b\u0002\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u000e0,j\b\u0012\u0004\u0012\u00020\u000e`-\u0012\u0018\b\u0002\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u000e0,j\b\u0012\u0004\u0012\u00020\u000e`-\u0012\b\b\u0002\u0010)\u001a\u00020\u0012¢\u0006\u0004\b4\u00105J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0002J*\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\fH\u0016J\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\fH\u0016J\b\u0010\u001c\u001a\u00020\fH\u0016J\u0010\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ\"\u0010#\u001a\u00020\u00062\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0 J\u0014\u0010%\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020 J0\u0010&\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0 R\u0014\u0010)\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R$\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\u00020,j\b\u0012\u0004\u0012\u00020\u0002`-8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010.R$\u00100\u001a\u0012\u0012\u0004\u0012\u00020\u000e0,j\b\u0012\u0004\u0012\u00020\u000e`-8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010.R$\u00102\u001a\u0012\u0012\u0004\u0012\u00020\u000e0,j\b\u0012\u0004\u0012\u00020\u000e`-8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010.¨\u00066"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/q;", "Lub/b;", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "Lcom/tplink/design/list/TPTwoLineItemView;", "itemView", "bean", "Lkotlin/d1;", "n", "Landroid/content/Context;", "context", "Landroid/widget/ImageView;", "imageView", "", "defaultId", "", "url", "p", "q", "", "m", "Landroid/view/ViewGroup;", "parent", "viewType", "Lub/c;", "i", "holder", "position", "h", "getItemCount", "Landroid/view/View$OnClickListener;", "onItemClickListener", "o", "", "categoryList", "appList", "t", "sortedList", "s", "r", "f", "Z", "isCategorySearch", "g", "Landroid/view/View$OnClickListener;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "mAppBlockSortedList", "mCategoryList", "j", "mAppList", "appBlockSortedList", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Z)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class q extends b<SceneAppMetadata> {

    /* renamed from: f  reason: collision with root package name */
    private final boolean f38359f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private View.OnClickListener f38360g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final ArrayList<SceneAppMetadata> f38361h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final ArrayList<String> f38362i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final ArrayList<String> f38363j;

    public q() {
        this((ArrayList) null, (ArrayList) null, (ArrayList) null, false, 15, (u) null);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q(@NotNull ArrayList<SceneAppMetadata> arrayList, @NotNull ArrayList<String> arrayList2, @NotNull ArrayList<String> arrayList3, boolean z10) {
        super(arrayList, (b.c) null);
        f0.p(arrayList, "appBlockSortedList");
        f0.p(arrayList2, "categoryList");
        f0.p(arrayList3, "appList");
        this.f38359f = z10;
        ArrayList<SceneAppMetadata> arrayList4 = new ArrayList<>();
        this.f38361h = arrayList4;
        ArrayList<String> arrayList5 = new ArrayList<>();
        this.f38362i = arrayList5;
        ArrayList<String> arrayList6 = new ArrayList<>();
        this.f38363j = arrayList6;
        arrayList4.addAll(arrayList);
        arrayList5.addAll(arrayList2);
        arrayList6.addAll(arrayList3);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z10, int i10, u uVar) {
        this((i10 & 1) != 0 ? new ArrayList() : arrayList, (i10 & 2) != 0 ? new ArrayList() : arrayList2, (i10 & 4) != 0 ? new ArrayList() : arrayList3, (i10 & 8) != 0 ? false : z10);
    }

    private final boolean m(SceneAppMetadata sceneAppMetadata) {
        if (sceneAppMetadata != null) {
            return this.f38362i.contains(sceneAppMetadata.getCategoryId()) || this.f38363j.contains(sceneAppMetadata.getAppId());
        }
        return false;
    }

    private final void n(TPTwoLineItemView tPTwoLineItemView, SceneAppMetadata sceneAppMetadata) {
        Context context = tPTwoLineItemView.getContext();
        String appIcon = sceneAppMetadata.getAppIcon();
        int i10 = c.b.svg_app_sample;
        tPTwoLineItemView.getStartIcon().setVisibility(0);
        f0.o(context, "context");
        p(context, tPTwoLineItemView.getStartIcon(), i10, appIcon);
    }

    private final void p(Context context, ImageView imageView, int i10, String str) {
        h Y0 = h.Y0(new h0(context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_6)));
        f0.o(Y0, "bitmapTransform(\n       …)\n            )\n        )");
        ((k) ((k) com.bumptech.glide.c.E(context).r(str).B0(i10)).z(i10)).a(Y0).u1(imageView);
    }

    private final void q(Context context, ImageView imageView) {
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        bVar.width = a.b(context, 44.0f);
        bVar.height = a.b(context, 44.0f);
        imageView.setLayoutParams(bVar);
    }

    public int getItemCount() {
        return this.f38361h.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull ub.c cVar, int i10) {
        String str;
        f0.p(cVar, "holder");
        k8.f0 a10 = k8.f0.a(cVar.f13134a);
        f0.o(a10, "bind(holder.itemView)");
        SceneAppMetadata sceneAppMetadata = this.f38361h.get(i10);
        f0.o(sceneAppMetadata, "mAppBlockSortedList[position]");
        SceneAppMetadata sceneAppMetadata2 = sceneAppMetadata;
        a10.getRoot().getTitle().setText(sceneAppMetadata2.getLocalizeAppName());
        TPTwoLineItemView b10 = a10.getRoot();
        if (this.f38359f) {
            Context context = a10.getRoot().getContext();
            f0.o(context, "itemBinding.root.context");
            str = sceneAppMetadata2.getCategoryName(context);
        } else {
            str = "";
        }
        b10.setContentText(str);
        a10.getRoot().setTag(sceneAppMetadata2);
        a10.getRoot().setActionMode(2);
        boolean z10 = false;
        a10.getRoot().getActionCheckbox().setClickable(false);
        a10.getRoot().getActionCheckbox().setChecked(m(sceneAppMetadata2));
        a10.getRoot().setOnClickListener(this.f38360g);
        TPTwoLineItemView b11 = a10.getRoot();
        f0.o(b11, "itemBinding.root");
        n(b11, sceneAppMetadata2);
        TPTwoLineItemView b12 = a10.getRoot();
        if (i10 != getItemCount() - 1) {
            z10 = true;
        }
        b12.K(z10);
        Context context2 = a10.getRoot().getContext();
        f0.o(context2, "itemBinding.root.context");
        q(context2, a10.getRoot().getStartIcon());
    }

    @NotNull
    /* renamed from: i */
    public ub.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        ub.c S = ub.c.S(LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_dpi_search_app, viewGroup, false));
        f0.o(S, "getCommonViewHolder(view)");
        return S;
    }

    public final void o(@Nullable View.OnClickListener onClickListener) {
        this.f38360g = onClickListener;
    }

    public final void r(@NotNull List<SceneAppMetadata> list, @NotNull List<String> list2, @NotNull List<String> list3) {
        f0.p(list, "sortedList");
        f0.p(list2, "categoryList");
        f0.p(list3, "appList");
        this.f38361h.clear();
        this.f38361h.addAll(list);
        this.f38362i.clear();
        this.f38362i.addAll(list2);
        this.f38363j.clear();
        this.f38363j.addAll(list3);
        notifyDataSetChanged();
    }

    public final void s(@NotNull List<SceneAppMetadata> list) {
        f0.p(list, "sortedList");
        this.f38361h.clear();
        this.f38361h.addAll(list);
        notifyDataSetChanged();
    }

    public final void t(@NotNull List<String> list, @NotNull List<String> list2) {
        f0.p(list, "categoryList");
        f0.p(list2, "appList");
        this.f38362i.clear();
        this.f38362i.addAll(list);
        this.f38363j.clear();
        this.f38363j.addAll(list2);
        notifyDataSetChanged();
    }
}
