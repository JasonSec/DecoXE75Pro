package com.tplink.apps.feature.trafficusage.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.t;
import com.bumptech.glide.k;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.bumptech.glide.request.h;
import com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean;
import com.tplink.apps.feature.trafficusage.c;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import u9.g;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002)*B\u0007¢\u0006\u0004\b'\u0010(J\u0016\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0002J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\rH\u0016J\u0018\u0010\u0015\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\rH\u0016J\u000e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016J\u001c\u0010\u001a\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0019\u001a\u00020\nJ\u0006\u0010\u0017\u001a\u00020\u0006J\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002XD¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\u0019\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010$¨\u0006+"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAppCategoryAdapter;", "Landroidx/recyclerview/widget/t;", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageAppCategoryBean;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "", "list", "Lkotlin/d1;", "r", "Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAppCategoryAdapter$ItemViewHolder;", "holder", "", "appIconUrl", "o", "", "categoryRes", "p", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "position", "onBindViewHolder", "Landroid/view/View$OnClickListener;", "l", "q", "countType", "s", "m", "", "c", "F", "ICON_WIDTH", "d", "Landroid/view/View$OnClickListener;", "listener", "e", "Ljava/lang/String;", "f", "lastSelectId", "<init>", "()V", "ItemViewHolder", "a", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
public final class TrafficUsageAppCategoryAdapter extends t<TrafficUsageAppCategoryBean, RecyclerView.a0> {

    /* renamed from: g  reason: collision with root package name */
    private static c f43200g;

    /* renamed from: c  reason: collision with root package name */
    private final float f43201c = 40.0f;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f43202d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public String f43203e = "all";
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f43204f;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAppCategoryAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lu9/g;", "I", "Lkotlin/p;", "S", "()Lu9/g;", "itemBinding", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class ItemViewHolder extends RecyclerView.a0 {
        @NotNull
        private final p I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(@NotNull View view) {
            super(view);
            f0.p(view, "view");
            this.I = r.a(new TrafficUsageAppCategoryAdapter$ItemViewHolder$itemBinding$2(view));
        }

        @NotNull
        public final g S() {
            return (g) this.I.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAppCategoryAdapter$a;", "Landroidx/recyclerview/widget/j$f;", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageAppCategoryBean;", "oldBean", "newBean", "", "e", "d", "<init>", "()V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends j.f<TrafficUsageAppCategoryBean> {
        /* renamed from: d */
        public boolean a(@NotNull TrafficUsageAppCategoryBean trafficUsageAppCategoryBean, @NotNull TrafficUsageAppCategoryBean trafficUsageAppCategoryBean2) {
            f0.p(trafficUsageAppCategoryBean, "oldBean");
            f0.p(trafficUsageAppCategoryBean2, "newBean");
            return trafficUsageAppCategoryBean.getTrafficUsageDownload() == trafficUsageAppCategoryBean2.getTrafficUsageDownload() && trafficUsageAppCategoryBean.getTrafficUsageUpload() == trafficUsageAppCategoryBean2.getTrafficUsageUpload() && f0.g(trafficUsageAppCategoryBean.getCountType(), trafficUsageAppCategoryBean2.getCountType());
        }

        /* renamed from: e */
        public boolean b(@NotNull TrafficUsageAppCategoryBean trafficUsageAppCategoryBean, @NotNull TrafficUsageAppCategoryBean trafficUsageAppCategoryBean2) {
            f0.p(trafficUsageAppCategoryBean, "oldBean");
            f0.p(trafficUsageAppCategoryBean2, "newBean");
            return f0.g(trafficUsageAppCategoryBean.getAppId(), trafficUsageAppCategoryBean2.getAppId()) || f0.g(trafficUsageAppCategoryBean.getCategoryId(), trafficUsageAppCategoryBean2.getCategoryId());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$d", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrafficUsageAppCategoryAdapter f43205a;

        public b(TrafficUsageAppCategoryAdapter trafficUsageAppCategoryAdapter) {
            this.f43205a = trafficUsageAppCategoryAdapter;
        }

        public final int compare(T t10, T t11) {
            TrafficUsageAppCategoryBean trafficUsageAppCategoryBean = (TrafficUsageAppCategoryBean) t11;
            String k10 = this.f43205a.f43203e;
            Long valueOf = Long.valueOf(f0.g(k10, "download") ? trafficUsageAppCategoryBean.getTrafficUsageDownload() : f0.g(k10, "upload") ? trafficUsageAppCategoryBean.getTrafficUsageUpload() : trafficUsageAppCategoryBean.getTrafficUsageDownload() + trafficUsageAppCategoryBean.getTrafficUsageUpload());
            TrafficUsageAppCategoryBean trafficUsageAppCategoryBean2 = (TrafficUsageAppCategoryBean) t10;
            String k11 = this.f43205a.f43203e;
            return b.g(valueOf, Long.valueOf(f0.g(k11, "download") ? trafficUsageAppCategoryBean2.getTrafficUsageDownload() : f0.g(k11, "upload") ? trafficUsageAppCategoryBean2.getTrafficUsageUpload() : trafficUsageAppCategoryBean2.getTrafficUsageDownload() + trafficUsageAppCategoryBean2.getTrafficUsageUpload()));
        }
    }

    public TrafficUsageAppCategoryAdapter() {
        super(new a());
    }

    /* access modifiers changed from: private */
    public static final void n(TrafficUsageAppCategoryAdapter trafficUsageAppCategoryAdapter, View view) {
        if (f43200g == null) {
            f43200g = new c();
        }
        boolean z10 = true;
        if (!f43200g.b(d.b("com/tplink/apps/feature/trafficusage/adapter/TrafficUsageAppCategoryAdapter", "onBindViewHolder$lambda$6", new Object[]{view}))) {
            f0.p(trafficUsageAppCategoryAdapter, "this$0");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean");
            TrafficUsageAppCategoryBean trafficUsageAppCategoryBean = (TrafficUsageAppCategoryBean) tag;
            String appId = trafficUsageAppCategoryBean.getAppId();
            if (!(appId != null && appId.equals(trafficUsageAppCategoryAdapter.f43204f))) {
                String categoryId = trafficUsageAppCategoryBean.getCategoryId();
                if (categoryId == null || !categoryId.equals(trafficUsageAppCategoryAdapter.f43204f)) {
                    z10 = false;
                }
                if (!z10) {
                    String appId2 = trafficUsageAppCategoryBean.getAppId();
                    if (appId2 == null) {
                        appId2 = trafficUsageAppCategoryBean.getCategoryId();
                    }
                    trafficUsageAppCategoryAdapter.f43204f = appId2;
                    View.OnClickListener onClickListener = trafficUsageAppCategoryAdapter.f43202d;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                    trafficUsageAppCategoryAdapter.notifyDataSetChanged();
                }
            }
        }
    }

    private final void o(ItemViewHolder itemViewHolder, String str) {
        Context context = itemViewHolder.f13134a.getContext();
        f0.o(context, "holder.itemView.context");
        h Y0 = h.Y0(new h0(context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_6)));
        f0.o(Y0, "bitmapTransform(\n       …)\n            )\n        )");
        k<Drawable> Z0 = com.bumptech.glide.c.E(context).r(str).a(Y0);
        int i10 = c.b.mp_gc_svg_traffic_usage_app_other;
        ((k) ((k) ((k) Z0.B0(i10)).z(i10)).z0(com.tplink.libtputility.platform.a.b(context, this.f43201c))).u1(itemViewHolder.S().f52058d);
    }

    private final void p(ItemViewHolder itemViewHolder, int i10) {
        Context context = itemViewHolder.f13134a.getContext();
        f0.o(context, "holder.itemView.context");
        ((k) com.bumptech.glide.c.E(context).p(Integer.valueOf(i10)).z0(com.tplink.libtputility.platform.a.b(context, this.f43201c))).u1(itemViewHolder.S().f52058d);
    }

    private final void r(List<TrafficUsageAppCategoryBean> list) {
        h(CollectionsKt___CollectionsKt.p5(list, new b(this)));
    }

    public final void l() {
        this.f43204f = null;
        notifyDataSetChanged();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean m() {
        /*
            r6 = this;
            java.lang.String r0 = r6.f43204f
            r1 = 0
            if (r0 == 0) goto L_0x0042
            java.util.List r0 = r6.e()
            java.lang.String r2 = "currentList"
            kotlin.jvm.internal.f0.o(r0, r2)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0014:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0040
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean r3 = (com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean) r3
            java.lang.String r4 = r3.getAppId()
            java.lang.String r5 = r6.f43204f
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r5)
            if (r4 != 0) goto L_0x003c
            java.lang.String r3 = r3.getCategoryId()
            java.lang.String r4 = r6.f43204f
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r3 = 0
            goto L_0x003d
        L_0x003c:
            r3 = 1
        L_0x003d:
            if (r3 == 0) goto L_0x0014
            r1 = r2
        L_0x0040:
            com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean r1 = (com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean) r1
        L_0x0042:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter.m():com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x01d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull androidx.recyclerview.widget.RecyclerView.a0 r13, int r14) {
        /*
            r12 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.f0.p(r13, r0)
            boolean r0 = r13 instanceof com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter.ItemViewHolder
            if (r0 == 0) goto L_0x0206
            java.util.List r0 = r12.e()
            java.lang.Object r0 = r0.get(r14)
            com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean r0 = (com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean) r0
            r1 = r13
            com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter$ItemViewHolder r1 = (com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter.ItemViewHolder) r1
            u9.g r2 = r1.S()
            androidx.constraintlayout.widget.ConstraintLayout r2 = r2.getRoot()
            android.content.Context r2 = r2.getContext()
            u9.g r3 = r1.S()
            androidx.constraintlayout.widget.ConstraintLayout r3 = r3.getRoot()
            java.lang.String r4 = r0.getAppId()
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L_0x003c
            java.lang.String r7 = r12.f43204f
            boolean r4 = r4.equals(r7)
            if (r4 != r5) goto L_0x003c
            r4 = r5
            goto L_0x003d
        L_0x003c:
            r4 = r6
        L_0x003d:
            if (r4 != 0) goto L_0x0056
            java.lang.String r4 = r0.getCategoryId()
            if (r4 == 0) goto L_0x004f
            java.lang.String r7 = r12.f43204f
            boolean r4 = r4.equals(r7)
            if (r4 != r5) goto L_0x004f
            r4 = r5
            goto L_0x0050
        L_0x004f:
            r4 = r6
        L_0x0050:
            if (r4 == 0) goto L_0x0053
            goto L_0x0056
        L_0x0053:
            int r4 = com.tplink.apps.feature.trafficusage.c.b.mp_gc_shape_card_background_both_corner
            goto L_0x0058
        L_0x0056:
            int r4 = com.tplink.apps.feature.trafficusage.c.b.mp_gc_shape_card_selected_both_corner
        L_0x0058:
            r3.setBackgroundResource(r4)
            java.lang.String r3 = r0.getAppId()
            if (r3 == 0) goto L_0x00d4
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "getDefault().toString()"
            kotlin.jvm.internal.f0.o(r3, r4)
            int r4 = r3.length()
            r7 = 5
            if (r4 < r7) goto L_0x007e
            java.lang.String r3 = r3.substring(r6, r7)
            java.lang.String r4 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.f0.o(r3, r4)
        L_0x007e:
            u9.g r4 = r1.S()
            android.widget.TextView r4 = r4.f52059e
            java.util.Map r7 = r0.getLocalizeAppNameMap()
            if (r7 == 0) goto L_0x0093
            java.lang.Object r3 = r7.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L_0x0093
            goto L_0x0099
        L_0x0093:
            int r3 = com.tplink.apps.design.c.k.common_unknown
            java.lang.String r3 = r2.getString(r3)
        L_0x0099:
            r4.setText(r3)
            java.lang.String r3 = r0.getAppIconUrl()
            if (r3 == 0) goto L_0x00a5
            r12.o(r1, r3)
        L_0x00a5:
            java.lang.String r3 = r0.getAppIconUrl()
            if (r3 != 0) goto L_0x00d4
            com.bumptech.glide.l r3 = com.bumptech.glide.c.E(r2)
            int r4 = com.tplink.apps.feature.trafficusage.c.b.mp_gc_svg_traffic_usage_app_other
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            com.bumptech.glide.k r3 = r3.p(r4)
            float r4 = r12.f43201c
            int r4 = com.tplink.libtputility.platform.a.b(r2, r4)
            com.bumptech.glide.request.a r3 = r3.z0(r4)
            com.bumptech.glide.k r3 = (com.bumptech.glide.k) r3
            u9.g r4 = r1.S()
            android.widget.ImageView r4 = r4.f52058d
            com.bumptech.glide.request.target.r r3 = r3.u1(r4)
            java.lang.String r4 = "let {\n                  …on)\n                    }"
            kotlin.jvm.internal.f0.o(r3, r4)
        L_0x00d4:
            java.lang.String r3 = r0.getCategoryId()
            if (r3 == 0) goto L_0x00fa
            java.lang.Integer r3 = r0.getCategoryNameRes()
            if (r3 == 0) goto L_0x00ed
            int r3 = r3.intValue()
            u9.g r4 = r1.S()
            android.widget.TextView r4 = r4.f52059e
            r4.setText(r3)
        L_0x00ed:
            java.lang.Integer r3 = r0.getCategoryImgRes()
            if (r3 == 0) goto L_0x00fa
            int r3 = r3.intValue()
            r12.p(r1, r3)
        L_0x00fa:
            java.lang.String r3 = r12.f43203e
            java.lang.String r4 = "download"
            boolean r4 = kotlin.jvm.internal.f0.g(r3, r4)
            r7 = 8
            if (r4 == 0) goto L_0x0119
            u9.g r3 = r1.S()
            android.widget.TextView r3 = r3.f52056b
            r3.setVisibility(r6)
            u9.g r3 = r1.S()
            android.widget.TextView r3 = r3.f52060f
            r3.setVisibility(r7)
            goto L_0x013d
        L_0x0119:
            java.lang.String r4 = "upload"
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 == 0) goto L_0x012b
            u9.g r3 = r1.S()
            android.widget.TextView r3 = r3.f52056b
            r3.setVisibility(r7)
            goto L_0x0134
        L_0x012b:
            u9.g r3 = r1.S()
            android.widget.TextView r3 = r3.f52056b
            r3.setVisibility(r6)
        L_0x0134:
            u9.g r3 = r1.S()
            android.widget.TextView r3 = r3.f52060f
            r3.setVisibility(r6)
        L_0x013d:
            u9.g r3 = r1.S()
            android.widget.TextView r3 = r3.f52056b
            long r8 = r0.getTrafficUsageDownload()
            double r8 = (double) r8
            int r4 = com.tplink.apps.design.resource.FlowUnitUtils.f(r8)
            java.lang.Object[] r8 = new java.lang.Object[r5]
            com.tplink.apps.feature.trafficusage.helper.a$a r9 = com.tplink.apps.feature.trafficusage.helper.a.f43219a
            long r10 = r0.getTrafficUsageDownload()
            java.lang.String r10 = r9.p(r10)
            r8[r6] = r10
            java.lang.String r4 = r2.getString(r4, r8)
            r3.setText(r4)
            u9.g r3 = r1.S()
            android.widget.TextView r3 = r3.f52060f
            long r10 = r0.getTrafficUsageUpload()
            double r10 = (double) r10
            int r4 = com.tplink.apps.design.resource.FlowUnitUtils.f(r10)
            java.lang.Object[] r8 = new java.lang.Object[r5]
            long r10 = r0.getTrafficUsageUpload()
            java.lang.String r9 = r9.p(r10)
            r8[r6] = r9
            java.lang.String r4 = r2.getString(r4, r8)
            r3.setText(r4)
            u9.g r1 = r1.S()
            android.widget.TextView r1 = r1.f52057c
            r1.setVisibility(r7)
            android.view.View r1 = r13.f13134a
            r1.setTag(r0)
            android.view.View r0 = r13.f13134a
            com.tplink.apps.feature.trafficusage.adapter.b r1 = new com.tplink.apps.feature.trafficusage.adapter.b
            r1.<init>(r12)
            r0.setOnClickListener(r1)
            android.view.View r0 = r13.f13134a
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams"
            kotlin.jvm.internal.f0.n(r0, r1)
            androidx.recyclerview.widget.RecyclerView$m r0 = (androidx.recyclerview.widget.RecyclerView.m) r0
            android.view.View r1 = r13.f13134a
            android.content.Context r1 = r1.getContext()
            android.content.res.Resources r1 = r1.getResources()
            int r3 = pb.b.f.tpds_all_dp_6
            int r1 = r1.getDimensionPixelSize(r3)
            android.view.View r3 = r13.f13134a
            android.content.Context r3 = r3.getContext()
            android.content.res.Resources r3 = r3.getResources()
            int r4 = pb.b.f.tpds_all_dp_10
            int r3 = r3.getDimensionPixelSize(r4)
            if (r14 != 0) goto L_0x01cb
            goto L_0x01cc
        L_0x01cb:
            r1 = r3
        L_0x01cc:
            int r4 = r12.getItemCount()
            int r4 = r4 - r5
            if (r14 != r4) goto L_0x01d4
            goto L_0x01d5
        L_0x01d4:
            r3 = r6
        L_0x01d5:
            r0.setMargins(r6, r1, r6, r3)
            android.view.View r14 = r13.f13134a
            r14.setLayoutParams(r0)
            r14 = r13
            com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter$ItemViewHolder r14 = (com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter.ItemViewHolder) r14
            u9.g r14 = r14.S()
            androidx.constraintlayout.widget.ConstraintLayout r14 = r14.getRoot()
            java.lang.String r0 = "holder.itemBinding.root"
            kotlin.jvm.internal.f0.o(r14, r0)
            com.tplink.design.util.accessibility.d r14 = com.tplink.design.util.accessibility.g.g(r14)
            com.tplink.design.util.accessibility.d r14 = r14.g()
            com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter$onBindViewHolder$4 r0 = new com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter$onBindViewHolder$4
            r0.<init>(r13, r12, r2)
            com.tplink.design.util.accessibility.d r14 = r14.r(r0)
            com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter$onBindViewHolder$5 r0 = new com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter$onBindViewHolder$5
            r0.<init>(r2, r13)
            r14.h(r0)
        L_0x0206:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$a0, int):void");
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.mp_gc_item_traffic_usage_info, viewGroup, false);
        f0.o(inflate, "from(parent.context)\n   …sage_info, parent, false)");
        return new ItemViewHolder(inflate);
    }

    public final void q(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, "l");
        this.f43202d = onClickListener;
    }

    public final void s(@NotNull List<TrafficUsageAppCategoryBean> list, @NotNull String str) {
        f0.p(list, "list");
        f0.p(str, "countType");
        this.f43203e = str;
        r(list);
    }
}
