package com.tplink.apps.feature.nat.ipmacbinding.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingClient;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.ipmacbinding.adapter.j;
import com.tplink.apps.feature.nat.ipmacbinding.bean.SelectClientCategoryBean;
import com.tplink.design.list.TPThreeLineItemView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import ub.b;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0002J\u0014\u0010\b\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0016J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013R$\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0016j\b\u0012\u0004\u0012\u00020\u0002`\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/b;", "Lub/b;", "Lcom/tplink/apps/feature/nat/ipmacbinding/bean/SelectClientCategoryBean;", "", "clientCategoryList", "Lkotlin/d1;", "o", "categoryList", "q", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Lub/c;", "i", "holder", "position", "h", "getItemCount", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/j$a;", "listener", "p", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "f", "Ljava/util/ArrayList;", "mSelectClientCategoryList", "g", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/j$a;", "mListener", "<init>", "()V", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class b extends ub.b<SelectClientCategoryBean> {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f32569h = new a((u) null);

    /* renamed from: i  reason: collision with root package name */
    private static final float f32570i = 20.0f;

    /* renamed from: j  reason: collision with root package name */
    private static c f32571j;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final ArrayList<SelectClientCategoryBean> f32572f = new ArrayList<>();
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private j.a f32573g;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/b$a;", "", "", "MARGIN_OFFSET", "F", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public b() {
        super(CollectionsKt__CollectionsKt.F(), (b.c) null);
    }

    /* access modifiers changed from: private */
    public static final void n(b bVar, SelectClientCategoryBean selectClientCategoryBean, View view) {
        if (f32571j == null) {
            f32571j = new c();
        }
        if (!f32571j.b(d.b("com/tplink/apps/feature/nat/ipmacbinding/adapter/ClientBindingItemSearchAdapter", "onBindViewHolder$lambda$2", new Object[]{view}))) {
            f0.p(bVar, "this$0");
            f0.p(selectClientCategoryBean, "$clientCategory");
            j.a aVar = bVar.f32573g;
            if (aVar != null) {
                aVar.a(SelectClientCategoryBean.copy$default(selectClientCategoryBean, false, (IpMacBindingClient) null, 3, (Object) null));
            }
        }
    }

    private final void o(List<SelectClientCategoryBean> list) {
        this.f32572f.clear();
        for (SelectClientCategoryBean copy$default : list) {
            this.f32572f.add(SelectClientCategoryBean.copy$default(copy$default, false, (IpMacBindingClient) null, 3, (Object) null));
        }
    }

    public int getItemCount() {
        return this.f32572f.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull ub.c cVar, int i10) {
        f0.p(cVar, "holder");
        View view = cVar.f13134a;
        f0.n(view, "null cannot be cast to non-null type com.tplink.design.list.TPThreeLineItemView");
        TPThreeLineItemView tPThreeLineItemView = (TPThreeLineItemView) view;
        ViewGroup.LayoutParams layoutParams = tPThreeLineItemView.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        boolean z10 = false;
        ((RecyclerView.m) layoutParams).setMargins(com.tplink.libtputility.platform.a.b(tPThreeLineItemView.getContext(), 20.0f), 0, com.tplink.libtputility.platform.a.b(tPThreeLineItemView.getContext(), 20.0f), 0);
        SelectClientCategoryBean selectClientCategoryBean = this.f32572f.get(i10);
        f0.o(selectClientCategoryBean, "mSelectClientCategoryList[position]");
        SelectClientCategoryBean selectClientCategoryBean2 = selectClientCategoryBean;
        tPThreeLineItemView.setActionMode(1);
        tPThreeLineItemView.getActionRadio().setClickable(false);
        tPThreeLineItemView.getStartIcon().setVisibility(0);
        ImageView startIcon = tPThreeLineItemView.getStartIcon();
        IpMacBindingClient ipMacBindingClient = selectClientCategoryBean2.getIpMacBindingClient();
        String str = null;
        startIcon.setImageResource(b7.a.c(ipMacBindingClient != null ? ipMacBindingClient.getType() : null));
        tPThreeLineItemView.setActionChecked(selectClientCategoryBean2.isSelected());
        IpMacBindingClient ipMacBindingClient2 = selectClientCategoryBean2.getIpMacBindingClient();
        tPThreeLineItemView.setTitleText(ipMacBindingClient2 != null ? ipMacBindingClient2.getName() : null);
        TextView content = tPThreeLineItemView.getContent();
        Context context = cVar.f13134a.getContext();
        int i11 = c.e.mp_wl_binding_client_item_ip;
        Object[] objArr = new Object[1];
        IpMacBindingClient ipMacBindingClient3 = selectClientCategoryBean2.getIpMacBindingClient();
        objArr[0] = ipMacBindingClient3 != null ? ipMacBindingClient3.getIpAddress() : null;
        content.setText(context.getString(i11, objArr));
        TextView detail = tPThreeLineItemView.getDetail();
        Context context2 = cVar.f13134a.getContext();
        int i12 = c.e.mp_wl_binding_client_item_mac;
        Object[] objArr2 = new Object[1];
        IpMacBindingClient ipMacBindingClient4 = selectClientCategoryBean2.getIpMacBindingClient();
        if (ipMacBindingClient4 != null) {
            str = ipMacBindingClient4.getMac();
        }
        objArr2[0] = str;
        detail.setText(context2.getString(i12, objArr2));
        tPThreeLineItemView.setOnClickListener(new a(this, selectClientCategoryBean2));
        if (i10 != getItemCount() - 1) {
            z10 = true;
        }
        tPThreeLineItemView.K(z10);
        b7.a.p(cVar, i10, getItemCount(), 0, 4, (Object) null);
    }

    @NotNull
    /* renamed from: i */
    public ub.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View view = com.tplink.design.list.d.J.a(viewGroup).f13134a;
        f0.o(view, "TPThreeLineItemViewHolder.create(parent).itemView");
        ub.c S = ub.c.S(view);
        f0.o(S, "getCommonViewHolder(view)");
        return S;
    }

    public final void p(@NotNull j.a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f32573g = aVar;
    }

    public final void q(@NotNull List<SelectClientCategoryBean> list) {
        f0.p(list, "categoryList");
        ArrayList arrayList = new ArrayList();
        for (SelectClientCategoryBean copy$default : this.f32572f) {
            arrayList.add(SelectClientCategoryBean.copy$default(copy$default, false, (IpMacBindingClient) null, 3, (Object) null));
        }
        o(list);
        j.e c10 = androidx.recyclerview.widget.j.c(new j.b(arrayList, this.f32572f), false);
        f0.o(c10, "calculateDiff(\n         …       ), false\n        )");
        c10.e(this);
    }
}
