package com.tplink.lib.networktoolsbox.common.adapter.wifi_interfer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.h;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.base.util.c0;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.InterferResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;
import yb.g;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b!\u0010\"J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H\u0002J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0005H\u0017J\u0014\u0010\u0017\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\b\u0010\u0018\u001a\u00020\u0005H\u0016R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010 \u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00150\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_interfer/InterferHistoryListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/content/Context;", "context", "", "result", "", "h", "i", "attrResId", "j", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/InterferResult;", "list", "n", "getItemCount", "Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_interfer/InterferHistoryListAdapter$a;", "a", "Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_interfer/InterferHistoryListAdapter$a;", "clickListener", "Ljava/util/ArrayList;", "b", "Ljava/util/ArrayList;", "historyList", "<init>", "(Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_interfer/InterferHistoryListAdapter$a;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class InterferHistoryListAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: c  reason: collision with root package name */
    private static c f53920c;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a f53921a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<? super InterferResult> f53922b = new ArrayList<>();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J(\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_interfer/InterferHistoryListAdapter$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/InterferResult;", "item", "Lkotlin/d1;", "a", "Landroid/view/View;", "view", "", "touchX", "touchY", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull InterferResult interferResult);

        void b(@NotNull View view, float f10, float f11, @NotNull InterferResult interferResult);
    }

    public InterferHistoryListAdapter(@NotNull a aVar) {
        f0.p(aVar, "clickListener");
        this.f53921a = aVar;
    }

    private final String h(Context context, int i10) {
        String str;
        String str2;
        if (i10 == 0) {
            str2 = context.getString(c.r.tools_ap_test_good);
            str = "context.getString(R.string.tools_ap_test_good)";
        } else if (i10 == 1 || i10 != 2) {
            String string = context.getString(c.r.tools_ap_test_normal);
            f0.o(string, "context.getString(R.string.tools_ap_test_normal)");
            return string;
        } else {
            str2 = context.getString(c.r.tools_ap_test_bad);
            str = "context.getString(R.string.tools_ap_test_bad)";
        }
        f0.o(str2, str);
        return str2;
    }

    private final int i(Context context, int i10) {
        int i11;
        Resources resources;
        int i12;
        if (i10 != 0) {
            if (i10 != 2) {
                if (g.f53357a.f()) {
                    i12 = c.d.colorSecondaryVariant;
                } else {
                    resources = context.getResources();
                    i11 = c.f.tools_wifi_interfer_normal;
                    return h.e(resources, i11, (Resources.Theme) null);
                }
            } else if (g.f53357a.f()) {
                i12 = c.d.colorError;
            } else {
                resources = context.getResources();
                i11 = c.f.tools_wifi_interfer_bad;
                return h.e(resources, i11, (Resources.Theme) null);
            }
        } else if (g.f53357a.f()) {
            i12 = c.d.colorOnSuccessContainer;
        } else {
            resources = context.getResources();
            i11 = c.f.tools_wifi_interfer_good;
            return h.e(resources, i11, (Resources.Theme) null);
        }
        return ContextCompat.getColor(context, j(context, i12));
    }

    private final int j(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    /* access modifiers changed from: private */
    public static final void k(InterferHistoryListAdapter interferHistoryListAdapter, ApTestResult apTestResult, View view) {
        if (f53920c == null) {
            f53920c = new sb.c();
        }
        if (!f53920c.b(d.b("com/tplink/lib/networktoolsbox/common/adapter/wifi_interfer/InterferHistoryListAdapter", "onBindViewHolder$lambda$3$lambda$0", new Object[]{view}))) {
            f0.p(interferHistoryListAdapter, "this$0");
            f0.p(apTestResult, "$result");
            interferHistoryListAdapter.f53921a.a(apTestResult);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean l(InterferHistoryListAdapter interferHistoryListAdapter, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ApTestResult apTestResult, View view) {
        f0.p(interferHistoryListAdapter, "this$0");
        f0.p(floatRef, "$currentTouchX");
        f0.p(floatRef2, "$currentTouchY");
        f0.p(apTestResult, "$result");
        a aVar = interferHistoryListAdapter.f53921a;
        f0.o(view, "it");
        aVar.b(view, floatRef.element, floatRef2.element, apTestResult);
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean m(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, View view, MotionEvent motionEvent) {
        f0.p(floatRef, "$currentTouchX");
        f0.p(floatRef2, "$currentTouchY");
        floatRef.element = motionEvent.getX();
        floatRef2.element = motionEvent.getY();
        return false;
    }

    public int getItemCount() {
        return this.f53922b.size();
    }

    public final void n(@NotNull List<? extends InterferResult> list) {
        f0.p(list, "list");
        Collection collection = list;
        if (!collection.isEmpty()) {
            this.f53922b.clear();
            this.f53922b.addAll(collection);
        }
        notifyDataSetChanged();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        Ref.FloatRef floatRef = new Ref.FloatRef();
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        Object obj = this.f53922b.get(i10);
        f0.n(obj, "null cannot be cast to non-null type com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult");
        ApTestResult apTestResult = (ApTestResult) obj;
        View view = a0Var.f13134a;
        f0.n(view, "null cannot be cast to non-null type com.tplink.design.list.TPTwoLineItemView");
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) view;
        tPTwoLineItemView.setTitleText(apTestResult.getSsid());
        tPTwoLineItemView.setContentText(c0.i(tPTwoLineItemView.getContext(), apTestResult.getTime()));
        Context context = tPTwoLineItemView.getContext();
        f0.o(context, "it.context");
        tPTwoLineItemView.setTagText(h(context, apTestResult.getLevel()));
        TextView tag = tPTwoLineItemView.getTag();
        Context context2 = tPTwoLineItemView.getContext();
        f0.o(context2, "it.context");
        tag.setTextColor(i(context2, apTestResult.getLevel()));
        tPTwoLineItemView.setOnClickListener(new a(this, apTestResult));
        tPTwoLineItemView.setOnLongClickListener(new b(this, floatRef, floatRef2, apTestResult));
        tPTwoLineItemView.setOnTouchListener(new c(floatRef, floatRef2));
        com.tplink.design.util.accessibility.g.g(tPTwoLineItemView).r(new InterferHistoryListAdapter$onBindViewHolder$1$4(tPTwoLineItemView, apTestResult));
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }
}
