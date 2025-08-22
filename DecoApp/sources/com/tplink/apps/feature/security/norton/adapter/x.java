package com.tplink.apps.feature.security.norton.adapter;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.security.norton.model.g;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.list.TPSingleLineItemView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0017J\b\u0010\f\u001a\u00020\u0005H\u0016J&\u0010\u0012\u001a\u00020\n2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013R$\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/x;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/security/norton/model/g;", "Lkotlin/collections/ArrayList;", "list", "maxSize", "i", "Lcom/tplink/apps/feature/security/norton/adapter/x$a;", "listener", "j", "a", "Ljava/util/ArrayList;", "recordList", "b", "Lcom/tplink/apps/feature/security/norton/adapter/x$a;", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class x extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: c  reason: collision with root package name */
    private static c f39709c;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<g> f39710a = new ArrayList<>();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private a f39711b;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/x$a;", "", "", "hostName", "Lkotlin/d1;", "a", "Landroid/view/View;", "view", "b", "norton_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull String str);

        void b(@NotNull View view, @NotNull String str);
    }

    /* access modifiers changed from: private */
    public static final void g(x xVar, g gVar, View view) {
        if (f39709c == null) {
            f39709c = new c();
        }
        if (!f39709c.b(d.b("com/tplink/apps/feature/security/norton/adapter/PortCheckerRecentHistoryAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(xVar, "this$0");
            f0.p(gVar, "$item");
            a aVar = xVar.f39711b;
            if (aVar != null) {
                aVar.a(gVar.f());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean h(x xVar, g gVar, View view) {
        f0.p(xVar, "this$0");
        f0.p(gVar, "$item");
        a aVar = xVar.f39711b;
        if (aVar == null) {
            return true;
        }
        f0.o(view, "it");
        aVar.b(view, gVar.f());
        return true;
    }

    public int getItemCount() {
        return this.f39710a.size();
    }

    public final void i(@NotNull ArrayList<g> arrayList, int i10) {
        f0.p(arrayList, "list");
        if (arrayList.size() > i10) {
            arrayList.subList(0, i10);
        }
        this.f39710a.clear();
        this.f39710a.addAll(arrayList);
        notifyDataSetChanged();
    }

    public final void j(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f39711b = aVar;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        g gVar = this.f39710a.get(i10);
        f0.o(gVar, "recordList[position]");
        g gVar2 = gVar;
        a0Var.f13134a.setOnClickListener(new v(this, gVar2));
        a0Var.f13134a.setOnLongClickListener(new w(this, gVar2));
        View view = a0Var.f13134a;
        f0.n(view, "null cannot be cast to non-null type com.tplink.design.list.TPSingleLineItemView");
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) view;
        tPSingleLineItemView.setTitleText(gVar2.f());
        tPSingleLineItemView.setStartIcon(c.b.mp_hs_security_norton_svg_history_test);
        if (i10 == this.f39710a.size() - 1) {
            tPSingleLineItemView.K(false);
        } else {
            tPSingleLineItemView.K(true);
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.c.J.a(viewGroup);
    }
}
