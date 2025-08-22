package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002*-B'\u0012\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f0\"\u0012\u000e\b\u0002\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000f0\"¢\u0006\u0004\b<\u0010=J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0002J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH\u0016J\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\tH\u0016J\b\u0010\u0018\u001a\u00020\tH\u0016J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0016J\u0010\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aJ\u000e\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001aJ\u000e\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001fJ\u0006\u0010!\u001a\u00020\tJ&\u0010%\u001a\u00020\u00072\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"J6\u0010'\u001a\u00020\u00072\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\"2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"R$\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u000f0(j\b\u0012\u0004\u0012\u00020\u000f`)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R$\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\u000f0(j\b\u0012\u0004\u0012\u00020\u000f`)8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010+R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030/8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00104R\u0018\u00109\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006>"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosAppCategoryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lcom/tplink/apps/feature/qos/dpi/bean/CategoryAndAppBean;", "bean", "Lcom/tplink/design/list/TPTwoLineItemView;", "itemView", "Lkotlin/d1;", "p", "", "l", "Landroid/content/Context;", "context", "selectedAppCount", "maxCount", "", "j", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "viewHolder", "position", "onBindViewHolder", "getItemCount", "getItemViewType", "Landroid/view/View$OnClickListener;", "onItemClickListener", "r", "listener", "q", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosAppCategoryAdapter$a;", "o", "k", "", "selectCategoryList", "selectAppList", "t", "dpiBlockList", "s", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "mSelectCategoryIdList", "b", "mSelectAppIdList", "", "c", "Ljava/util/List;", "mDpiAppBlockList", "d", "Landroid/view/View$OnClickListener;", "e", "onCategorySelectedChangeListener", "f", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosAppCategoryAdapter$a;", "adaEditAppListener", "selectCategoryIdList", "selectAppIdList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosAppCategoryAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: g  reason: collision with root package name */
    private static sb.c f38281g;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<String> f38282a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<String> f38283b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<CategoryAndAppBean> f38284c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f38285d;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public View.OnClickListener f38286e;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public a f38287f;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosAppCategoryAdapter$a;", "", "Landroid/view/View;", "v", "Lkotlin/d1;", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull View view);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosAppCategoryAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/qos/dpi/adapter/DpiQosAppCategoryAdapter$c", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosAppCategoryAdapter f38288a;

        c(DpiQosAppCategoryAdapter dpiQosAppCategoryAdapter) {
            this.f38288a = dpiQosAppCategoryAdapter;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            View.OnClickListener i10;
            f0.p(compoundButton, a0.B);
            if (z11 && (i10 = this.f38288a.f38286e) != null) {
                i10.onClick(compoundButton);
            }
        }
    }

    public DpiQosAppCategoryAdapter() {
        this((List) null, (List) null, 3, (u) null);
    }

    public DpiQosAppCategoryAdapter(@NotNull List<String> list, @NotNull List<String> list2) {
        f0.p(list, "selectCategoryIdList");
        f0.p(list2, "selectAppIdList");
        ArrayList<String> arrayList = new ArrayList<>();
        this.f38282a = arrayList;
        ArrayList<String> arrayList2 = new ArrayList<>();
        this.f38283b = arrayList2;
        this.f38284c = new ArrayList();
        arrayList.addAll(list);
        arrayList2.addAll(list2);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DpiQosAppCategoryAdapter(List list, List list2, int i10, u uVar) {
        this((i10 & 1) != 0 ? new ArrayList() : list, (i10 & 2) != 0 ? new ArrayList() : list2);
    }

    /* access modifiers changed from: private */
    public final String j(Context context, int i10, int i11) {
        String string;
        String str;
        if (i10 == i11) {
            string = context.getString(c.g.qos_all_apps_selected);
            str = "{\n                contex…s_selected)\n            }";
        } else if (i10 == 1) {
            string = context.getString(c.g.qos_app_selected);
            str = "{\n                contex…p_selected)\n            }";
        } else {
            string = context.getString(c.g.qos_apps_selected, new Object[]{Integer.valueOf(i10)});
            str = "{\n                contex…edAppCount)\n            }";
        }
        f0.o(string, str);
        return string;
    }

    private final int l(CategoryAndAppBean categoryAndAppBean) {
        if (CollectionsKt___CollectionsKt.R1(this.f38282a, categoryAndAppBean.getCategoryId())) {
            return categoryAndAppBean.getAppList().size();
        }
        if (!(!this.f38283b.isEmpty())) {
            return 0;
        }
        ArrayList arrayList = new ArrayList(this.f38283b);
        Iterable<SceneAppMetadata> appList = categoryAndAppBean.getAppList();
        ArrayList arrayList2 = new ArrayList(v.Z(appList, 10));
        for (SceneAppMetadata appId : appList) {
            arrayList2.add(appId.getAppId());
        }
        arrayList.retainAll(arrayList2);
        return arrayList.size();
    }

    /* access modifiers changed from: private */
    public static final void m(e eVar, View view) {
        if (f38281g == null) {
            f38281g = new sb.c();
        }
        if (!f38281g.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/DpiQosAppCategoryAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(eVar, "$holder");
            eVar.T().setActionChecked(!eVar.T().getActionCheckbox().isChecked());
        }
    }

    /* access modifiers changed from: private */
    public static final void n(DpiQosAppCategoryAdapter dpiQosAppCategoryAdapter, e eVar, View view) {
        if (f38281g == null) {
            f38281g = new sb.c();
        }
        if (!f38281g.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/DpiQosAppCategoryAdapter", "onBindViewHolder$lambda$1", new Object[]{view}))) {
            f0.p(dpiQosAppCategoryAdapter, "this$0");
            f0.p(eVar, "$holder");
            View.OnClickListener onClickListener = dpiQosAppCategoryAdapter.f38286e;
            if (onClickListener != null) {
                onClickListener.onClick(eVar.T().getActionCheckbox());
            }
        }
    }

    private final void p(CategoryAndAppBean categoryAndAppBean, TPTwoLineItemView tPTwoLineItemView) {
        TextView title = tPTwoLineItemView.getTitle();
        Context context = tPTwoLineItemView.getContext();
        f0.o(context, "itemView.context");
        title.setText(categoryAndAppBean.getCategoryName(context));
    }

    public int getItemCount() {
        return this.f38284c.size();
    }

    public int getItemViewType(int i10) {
        return getItemCount() == 0 ? 0 : 1;
    }

    public final int k() {
        Iterator<String> it2 = this.f38283b.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            String next = it2.next();
            for (CategoryAndAppBean appList : this.f38284c) {
                Iterable<SceneAppMetadata> appList2 = appList.getAppList();
                ArrayList arrayList = new ArrayList(v.Z(appList2, 10));
                for (SceneAppMetadata appId : appList2) {
                    arrayList.add(appId.getAppId());
                }
                if (arrayList.contains(next)) {
                    i10++;
                }
            }
        }
        Iterator<String> it3 = this.f38282a.iterator();
        while (it3.hasNext()) {
            String next2 = it3.next();
            for (CategoryAndAppBean next3 : this.f38284c) {
                if (f0.g(next3.getCategoryId(), next2)) {
                    i10 += next3.getAppList().size();
                }
            }
        }
        return i10;
    }

    public final void o(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f38287f = aVar;
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        com.tplink.design.util.accessibility.d dVar;
        gm.a aVar;
        f0.p(a0Var, "viewHolder");
        boolean z10 = true;
        if (a0Var.o() == 1) {
            e eVar = (e) a0Var;
            CategoryAndAppBean categoryAndAppBean = this.f38284c.get(i10);
            p(categoryAndAppBean, eVar.T());
            int l10 = l(categoryAndAppBean);
            eVar.T().setActionMode(2);
            TPTwoLineItemView T = eVar.T();
            Context context = eVar.T().getContext();
            f0.o(context, "holder.lineItem.context");
            T.setContentText(j(context, l10, categoryAndAppBean.getAppList().size()));
            eVar.T().getContent().setTextColor(ContextCompat.getColorStateList(eVar.T().getContext(), c.d.mp_text_color_highlight_secondary_selector));
            eVar.T().getContent().setActivated(l10 > 0);
            eVar.T().getActionCheckbox().setChecked(l10 > 0);
            eVar.T().setTag(categoryAndAppBean);
            eVar.T().getActionCheckbox().setTag(categoryAndAppBean);
            Context context2 = eVar.T().getContext();
            f0.o(context2, "holder.lineItem.context");
            if (!g.q(context2)) {
                eVar.T().getActionCheckbox().setOnClickListener(new d(eVar));
                eVar.T().setActionCheckedChangeListener(new c(this));
                eVar.T().setOnClickListener(this.f38285d);
            }
            TPTwoLineItemView T2 = eVar.T();
            if (i10 == getItemCount() - 1) {
                z10 = false;
            }
            T2.K(z10);
            b7.a.p(eVar, i10, getItemCount(), 0, 4, (Object) null);
            Context context3 = eVar.T().getContext();
            f0.o(context3, "holder.lineItem.context");
            if (g.q(context3)) {
                com.tplink.design.util.accessibility.d g10 = g.g(eVar.T());
                int i11 = c.g.mp_qos_dpi_edit_app;
                String string = eVar.T().getContext().getString(i11);
                f0.o(string, "holder.lineItem.context.…ring.mp_qos_dpi_edit_app)");
                g10.q(i11, string, new DpiQosAppCategoryAdapter$onBindViewHolder$3(this, eVar));
                eVar.T().setOnClickListener(new e(this, eVar));
            }
            if (eVar.T().I()) {
                dVar = g.g(eVar.T());
                aVar = new DpiQosAppCategoryAdapter$onBindViewHolder$5(eVar);
            } else {
                dVar = g.g(eVar.T());
                aVar = new DpiQosAppCategoryAdapter$onBindViewHolder$6(eVar);
            }
            dVar.h(aVar);
            com.tplink.design.util.accessibility.d g11 = g.g(eVar.T());
            if (l10 == 0) {
                g11.r(new DpiQosAppCategoryAdapter$onBindViewHolder$7(eVar));
            } else {
                g11.r(new DpiQosAppCategoryAdapter$onBindViewHolder$8(eVar, this, l10, categoryAndAppBean));
            }
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (i10 != 0) {
            return e.J.a(viewGroup);
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_blank_view, viewGroup, false);
        f0.o(inflate, "from(parent.context).inf…lank_view, parent, false)");
        return new b(inflate);
    }

    public final void q(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f38286e = onClickListener;
    }

    public final void r(@Nullable View.OnClickListener onClickListener) {
        this.f38285d = onClickListener;
    }

    public final void s(@Nullable List<CategoryAndAppBean> list, @Nullable List<String> list2, @Nullable List<String> list3) {
        this.f38282a.clear();
        this.f38283b.clear();
        if (list2 != null) {
            this.f38282a.addAll(list2);
        }
        if (list3 != null) {
            this.f38283b.addAll(list3);
        }
        this.f38284c.clear();
        if (list != null) {
            this.f38284c.addAll(list);
        }
        notifyDataSetChanged();
    }

    public final void t(@Nullable List<String> list, @Nullable List<String> list2) {
        this.f38282a.clear();
        this.f38283b.clear();
        if (list != null) {
            this.f38282a.addAll(list);
        }
        if (list2 != null) {
            this.f38283b.addAll(list2);
        }
        notifyDataSetChanged();
    }
}
