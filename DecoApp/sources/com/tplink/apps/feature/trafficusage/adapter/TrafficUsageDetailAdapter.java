package com.tplink.apps.feature.trafficusage.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.t;
import com.tplink.apps.data.trafficusage.model.TrafficUsageBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.resource.FlowUnitUtils;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.apps.feature.trafficusage.helper.a;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import u9.g;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002#$B\u0007¢\u0006\u0004\b!\u0010\"J\u0016\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0002J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010J&\u0010\u0017\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0015R\u0014\u0010\u001a\u001a\u00020\u00158\u0002XD¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010\u0019¨\u0006%"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageDetailAdapter;", "Landroidx/recyclerview/widget/t;", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "", "list", "Lkotlin/d1;", "n", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "onBindViewHolder", "Landroid/view/View$OnClickListener;", "l", "m", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;", "totalTrafficUsageBean", "", "countType", "o", "c", "Ljava/lang/String;", "percentTextFormat", "d", "Landroid/view/View$OnClickListener;", "listener", "e", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;", "f", "<init>", "()V", "ItemViewHolder", "a", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
public final class TrafficUsageDetailAdapter extends t<TrafficUsageClientBean, RecyclerView.a0> {

    /* renamed from: g  reason: collision with root package name */
    private static c f43206g;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f43207c = "%d%%";
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f43208d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private TrafficUsageBean f43209e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public String f43210f = "all";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageDetailAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lu9/g;", "I", "Lkotlin/p;", "S", "()Lu9/g;", "itemBinding", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class ItemViewHolder extends RecyclerView.a0 {
        @NotNull
        private final p I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(@NotNull View view) {
            super(view);
            f0.p(view, "view");
            this.I = r.a(new TrafficUsageDetailAdapter$ItemViewHolder$itemBinding$2(view));
        }

        @NotNull
        public final g S() {
            return (g) this.I.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageDetailAdapter$a;", "Landroidx/recyclerview/widget/j$f;", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "oldBean", "newBean", "", "e", "d", "<init>", "()V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends j.f<TrafficUsageClientBean> {
        /* renamed from: d */
        public boolean a(@NotNull TrafficUsageClientBean trafficUsageClientBean, @NotNull TrafficUsageClientBean trafficUsageClientBean2) {
            f0.p(trafficUsageClientBean, "oldBean");
            f0.p(trafficUsageClientBean2, "newBean");
            return trafficUsageClientBean.getClientTrafficUsageDownload() == trafficUsageClientBean2.getClientTrafficUsageDownload() && trafficUsageClientBean.getClientTrafficUsageUpload() == trafficUsageClientBean2.getClientTrafficUsageUpload() && f0.g(trafficUsageClientBean.getCountType(), trafficUsageClientBean2.getCountType());
        }

        /* renamed from: e */
        public boolean b(@NotNull TrafficUsageClientBean trafficUsageClientBean, @NotNull TrafficUsageClientBean trafficUsageClientBean2) {
            f0.p(trafficUsageClientBean, "oldBean");
            f0.p(trafficUsageClientBean2, "newBean");
            return f0.g(trafficUsageClientBean.getClientMac(), trafficUsageClientBean2.getClientMac());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$d", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrafficUsageDetailAdapter f43211a;

        public b(TrafficUsageDetailAdapter trafficUsageDetailAdapter) {
            this.f43211a = trafficUsageDetailAdapter;
        }

        public final int compare(T t10, T t11) {
            TrafficUsageClientBean trafficUsageClientBean = (TrafficUsageClientBean) t11;
            String k10 = this.f43211a.f43210f;
            Long valueOf = Long.valueOf(f0.g(k10, "download") ? trafficUsageClientBean.getClientTrafficUsageDownload() : f0.g(k10, "upload") ? trafficUsageClientBean.getClientTrafficUsageUpload() : trafficUsageClientBean.getClientTrafficUsageDownload() + trafficUsageClientBean.getClientTrafficUsageUpload());
            TrafficUsageClientBean trafficUsageClientBean2 = (TrafficUsageClientBean) t10;
            String k11 = this.f43211a.f43210f;
            return b.g(valueOf, Long.valueOf(f0.g(k11, "download") ? trafficUsageClientBean2.getClientTrafficUsageDownload() : f0.g(k11, "upload") ? trafficUsageClientBean2.getClientTrafficUsageUpload() : trafficUsageClientBean2.getClientTrafficUsageDownload() + trafficUsageClientBean2.getClientTrafficUsageUpload()));
        }
    }

    public TrafficUsageDetailAdapter() {
        super(new a());
    }

    /* access modifiers changed from: private */
    public static final void l(TrafficUsageDetailAdapter trafficUsageDetailAdapter, View view) {
        if (f43206g == null) {
            f43206g = new c();
        }
        if (!f43206g.b(d.b("com/tplink/apps/feature/trafficusage/adapter/TrafficUsageDetailAdapter", "onBindViewHolder$lambda$2", new Object[]{view}))) {
            f0.p(trafficUsageDetailAdapter, "this$0");
            View.OnClickListener onClickListener = trafficUsageDetailAdapter.f43208d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    private final void n(List<TrafficUsageClientBean> list) {
        h(CollectionsKt___CollectionsKt.p5(list, new b(this)));
    }

    public final void m(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, "l");
        this.f43208d = onClickListener;
    }

    public final void o(@NotNull List<TrafficUsageClientBean> list, @Nullable TrafficUsageBean trafficUsageBean, @NotNull String str) {
        f0.p(list, "list");
        f0.p(str, "countType");
        this.f43209e = trafficUsageBean;
        this.f43210f = str;
        n(list);
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        long clientTrafficUsageDownload;
        long clientTrafficUsageUpload;
        long totalTrafficUsageUpload;
        RecyclerView.a0 a0Var2 = a0Var;
        int i11 = i10;
        f0.p(a0Var2, "holder");
        if (a0Var2 instanceof ItemViewHolder) {
            TrafficUsageClientBean trafficUsageClientBean = (TrafficUsageClientBean) e().get(i11);
            ItemViewHolder itemViewHolder = (ItemViewHolder) a0Var2;
            Context context = itemViewHolder.S().getRoot().getContext();
            itemViewHolder.S().getRoot().setBackgroundResource(c.b.mp_gc_shape_card_background_both_corner);
            itemViewHolder.S().f52058d.setImageResource(b7.a.c(trafficUsageClientBean.getClientType()));
            TextView textView = itemViewHolder.S().f52059e;
            String clientName = trafficUsageClientBean.getClientName();
            if (clientName.length() == 0) {
                clientName = context.getString(c.k.unknown_client_name);
                f0.o(clientName, "context.getString(\n     …ame\n                    )");
            }
            textView.setText(clientName);
            String str = this.f43210f;
            if (f0.g(str, "download")) {
                itemViewHolder.S().f52056b.setVisibility(0);
                itemViewHolder.S().f52060f.setVisibility(8);
            } else {
                if (f0.g(str, "upload")) {
                    itemViewHolder.S().f52056b.setVisibility(8);
                } else {
                    itemViewHolder.S().f52056b.setVisibility(0);
                }
                itemViewHolder.S().f52060f.setVisibility(0);
            }
            TextView textView2 = itemViewHolder.S().f52056b;
            int f10 = FlowUnitUtils.f((double) trafficUsageClientBean.getClientTrafficUsageDownload());
            a.C0365a aVar = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            textView2.setText(context.getString(f10, new Object[]{aVar.p(trafficUsageClientBean.getClientTrafficUsageDownload())}));
            itemViewHolder.S().f52060f.setText(context.getString(FlowUnitUtils.f((double) trafficUsageClientBean.getClientTrafficUsageUpload()), new Object[]{aVar.p(trafficUsageClientBean.getClientTrafficUsageUpload())}));
            Ref.IntRef intRef = new Ref.IntRef();
            TrafficUsageBean trafficUsageBean = this.f43209e;
            if (trafficUsageBean != null) {
                String str2 = this.f43210f;
                if (f0.g(str2, "download")) {
                    if (trafficUsageBean.getTotalTrafficUsageDownload() > 0) {
                        clientTrafficUsageUpload = trafficUsageClientBean.getClientTrafficUsageDownload() * ((long) 100);
                        totalTrafficUsageUpload = trafficUsageBean.getTotalTrafficUsageDownload();
                    }
                } else if (f0.g(str2, "upload")) {
                    if (trafficUsageBean.getTotalTrafficUsageUpload() > 0) {
                        clientTrafficUsageUpload = trafficUsageClientBean.getClientTrafficUsageUpload() * ((long) 100);
                        totalTrafficUsageUpload = trafficUsageBean.getTotalTrafficUsageUpload();
                    }
                } else if (trafficUsageBean.getTotalTrafficUsageDownload() + trafficUsageBean.getTotalTrafficUsageUpload() > 0) {
                    clientTrafficUsageDownload = ((trafficUsageClientBean.getClientTrafficUsageDownload() + trafficUsageClientBean.getClientTrafficUsageUpload()) * ((long) 100)) / (trafficUsageBean.getTotalTrafficUsageDownload() + trafficUsageBean.getTotalTrafficUsageUpload());
                    intRef.element = (int) clientTrafficUsageDownload;
                }
                clientTrafficUsageDownload = clientTrafficUsageUpload / totalTrafficUsageUpload;
                intRef.element = (int) clientTrafficUsageDownload;
            }
            TextView textView3 = itemViewHolder.S().f52057c;
            s0 s0Var = s0.f92571a;
            String format = String.format(Locale.getDefault(), this.f43207c, Arrays.copyOf(new Object[]{Integer.valueOf(intRef.element)}, 1));
            f0.o(format, "format(locale, format, *args)");
            textView3.setText(format);
            a0Var2.f13134a.setTag(trafficUsageClientBean);
            a0Var2.f13134a.setOnClickListener(new c(this));
            ViewGroup.LayoutParams layoutParams = a0Var2.f13134a.getLayoutParams();
            f0.n(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.m mVar = (RecyclerView.m) layoutParams;
            int dimensionPixelSize = a0Var2.f13134a.getContext().getResources().getDimensionPixelSize(b.f.tpds_all_dp_6);
            int dimensionPixelSize2 = a0Var2.f13134a.getContext().getResources().getDimensionPixelSize(b.f.tpds_all_dp_10);
            if (i11 == 0) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (i11 != getItemCount() - 1) {
                dimensionPixelSize2 = 0;
            }
            mVar.setMargins(0, dimensionPixelSize, 0, dimensionPixelSize2);
            ConstraintLayout b10 = ((ItemViewHolder) a0Var2).S().getRoot();
            f0.o(b10, "holder.itemBinding.root");
            com.tplink.design.util.accessibility.g.g(b10).g().r(new TrafficUsageDetailAdapter$onBindViewHolder$4(a0Var2, this, context, intRef)).h(new TrafficUsageDetailAdapter$onBindViewHolder$5(context));
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.mp_gc_item_traffic_usage_info, viewGroup, false);
        f0.o(inflate, "from(parent.context)\n   …sage_info, parent, false)");
        return new ItemViewHolder(inflate);
    }
}
