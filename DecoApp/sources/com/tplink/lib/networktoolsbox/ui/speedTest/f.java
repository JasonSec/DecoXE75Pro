package com.tplink.lib.networktoolsbox.ui.speedTest;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestServerSimpleItem;
import gm.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B6\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012%\b\u0002\u0010\u001a\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0015¢\u0006\u0004\b \u0010!J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R1\u0010\u001a\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u001bj\b\u0012\u0004\u0012\u00020\u000e`\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/f;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/model/SpeedTestServerSimpleItem;", "list", "i", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "b", "Lgm/l;", "clickBlock", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "mList", "<init>", "(Landroid/content/Context;Lgm/l;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class f extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: d  reason: collision with root package name */
    private static c f54647d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f54648a;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final l<Integer, d1> f54649b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList<SpeedTestServerSimpleItem> f54650c;

    public f(@NotNull Context context, @Nullable l<? super Integer, d1> lVar) {
        f0.p(context, "context");
        this.f54648a = context;
        this.f54649b = lVar;
        this.f54650c = new ArrayList<>();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Context context, l lVar, int i10, u uVar) {
        this(context, (i10 & 2) != 0 ? null : lVar);
    }

    /* access modifiers changed from: private */
    public static final void h(f fVar, int i10, View view) {
        if (f54647d == null) {
            f54647d = new c();
        }
        if (!f54647d.b(d.b("com/tplink/lib/networktoolsbox/ui/speedTest/SpeedTestServerListAdapter", "onBindViewHolder$lambda$2", new Object[]{view}))) {
            f0.p(fVar, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                for (SpeedTestServerSimpleItem selected : fVar.f54650c) {
                    selected.setSelected(false);
                }
                ((SpeedTestServerSimpleItem) fVar.f54650c.get(i10)).setSelected(true);
                l f10 = fVar.f54649b;
                if (f10 != null) {
                    f10.invoke(Integer.valueOf(i10));
                }
                fVar.notifyDataSetChanged();
            }
        }
    }

    public int getItemCount() {
        return this.f54650c.size();
    }

    public final void i(@NotNull List<SpeedTestServerSimpleItem> list) {
        f0.p(list, "list");
        this.f54650c.clear();
        this.f54650c.addAll(list);
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        View view = a0Var.f13134a;
        f0.n(view, "null cannot be cast to non-null type com.tplink.design.list.TPTwoLineItemView");
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) view;
        SpeedTestServerSimpleItem speedTestServerSimpleItem = this.f54650c.get(i10);
        f0.o(speedTestServerSimpleItem, "mList[position]");
        SpeedTestServerSimpleItem speedTestServerSimpleItem2 = speedTestServerSimpleItem;
        s0 s0Var = s0.f92571a;
        String format = String.format("%s", Arrays.copyOf(new Object[]{speedTestServerSimpleItem2.getServer().g()}, 1));
        f0.o(format, "format(format, *args)");
        if (a0Var.k() == 0) {
            if (format.length() > 0) {
                format = '(' + this.f54648a.getString(c.r.tools_common_auto) + ')' + format;
            }
        }
        tPTwoLineItemView.setTitleText(format);
        String format2 = String.format("%s, %s", Arrays.copyOf(new Object[]{speedTestServerSimpleItem2.getServer().f().e(), speedTestServerSimpleItem2.getServer().f().f()}, 2));
        f0.o(format2, "format(format, *args)");
        tPTwoLineItemView.setContentText(format2);
        if (speedTestServerSimpleItem2.getSelected()) {
            tPTwoLineItemView.setEndIcon(c.h.tools_select);
        } else {
            tPTwoLineItemView.setEndIcon((Drawable) null);
        }
        tPTwoLineItemView.setOnClickListener(new e(this, i10));
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }
}
