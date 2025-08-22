package com.tplink.apps.feature.nat.ipmacbinding.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingClient;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.ipmacbinding.bean.SelectClientCategoryBean;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.list.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0016\u0019B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rJ\u0014\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010R$\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0014j\b\u0012\u0004\u0012\u00020\u0011`\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/j;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/d;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "h", "getItemCount", "holder", "position", "Lkotlin/d1;", "f", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/j$a;", "listener", "i", "", "Lcom/tplink/apps/feature/nat/ipmacbinding/bean/SelectClientCategoryBean;", "list", "j", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "mSelectClientCategoryList", "b", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/j$a;", "mListener", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class j extends RecyclerView.Adapter<d> {

    /* renamed from: c  reason: collision with root package name */
    private static c f32587c;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<SelectClientCategoryBean> f32588a = new ArrayList<>();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private a f32589b;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/j$a;", "", "Lcom/tplink/apps/feature/nat/ipmacbinding/bean/SelectClientCategoryBean;", "clientCategory", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull SelectClientCategoryBean selectClientCategoryBean);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/j$b;", "Landroidx/recyclerview/widget/j$b;", "", "e", "d", "oldItemPosition", "newItemPosition", "", "b", "a", "", "Lcom/tplink/apps/feature/nat/ipmacbinding/bean/SelectClientCategoryBean;", "Ljava/util/List;", "mOldList", "mNewList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends j.b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<SelectClientCategoryBean> f32590a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<SelectClientCategoryBean> f32591b;

        public b(@NotNull List<SelectClientCategoryBean> list, @NotNull List<SelectClientCategoryBean> list2) {
            f0.p(list, "mOldList");
            f0.p(list2, "mNewList");
            this.f32590a = list;
            this.f32591b = list2;
        }

        public boolean a(int i10, int i11) {
            SelectClientCategoryBean selectClientCategoryBean = this.f32590a.get(i10);
            SelectClientCategoryBean selectClientCategoryBean2 = this.f32591b.get(i11);
            IpMacBindingClient ipMacBindingClient = selectClientCategoryBean.getIpMacBindingClient();
            IpMacBindingClient ipMacBindingClient2 = selectClientCategoryBean2.getIpMacBindingClient();
            if (selectClientCategoryBean.isSelected() == selectClientCategoryBean2.isSelected()) {
                String str = null;
                if (f0.g(ipMacBindingClient != null ? ipMacBindingClient.getName() : null, ipMacBindingClient2 != null ? ipMacBindingClient2.getName() : null)) {
                    if (f0.g(ipMacBindingClient != null ? ipMacBindingClient.getIpAddress() : null, ipMacBindingClient2 != null ? ipMacBindingClient2.getIpAddress() : null)) {
                        String type = ipMacBindingClient != null ? ipMacBindingClient.getType() : null;
                        if (ipMacBindingClient2 != null) {
                            str = ipMacBindingClient2.getType();
                        }
                        if (f0.g(type, str)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        public boolean b(int i10, int i11) {
            IpMacBindingClient ipMacBindingClient = this.f32590a.get(i10).getIpMacBindingClient();
            IpMacBindingClient ipMacBindingClient2 = this.f32591b.get(i11).getIpMacBindingClient();
            String str = null;
            String mac = ipMacBindingClient != null ? ipMacBindingClient.getMac() : null;
            if (ipMacBindingClient2 != null) {
                str = ipMacBindingClient2.getMac();
            }
            return f0.g(mac, str);
        }

        public int d() {
            return this.f32591b.size();
        }

        public int e() {
            return this.f32590a.size();
        }
    }

    /* access modifiers changed from: private */
    public static final void g(j jVar, SelectClientCategoryBean selectClientCategoryBean, View view) {
        if (f32587c == null) {
            f32587c = new c();
        }
        if (!f32587c.b(sb.d.b("com/tplink/apps/feature/nat/ipmacbinding/adapter/SelectClientBindingItemAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(jVar, "this$0");
            f0.p(selectClientCategoryBean, "$clientCategory");
            a aVar = jVar.f32589b;
            if (aVar != null) {
                aVar.a(SelectClientCategoryBean.copy$default(selectClientCategoryBean, false, (IpMacBindingClient) null, 3, (Object) null));
            }
        }
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull d dVar, int i10) {
        f0.p(dVar, "holder");
        SelectClientCategoryBean selectClientCategoryBean = this.f32588a.get(i10);
        f0.o(selectClientCategoryBean, "mSelectClientCategoryList[position]");
        SelectClientCategoryBean selectClientCategoryBean2 = selectClientCategoryBean;
        IpMacBindingClient ipMacBindingClient = selectClientCategoryBean2.getIpMacBindingClient();
        boolean z10 = false;
        dVar.T().getStartIcon().setVisibility(0);
        String str = null;
        dVar.T().getStartIcon().setImageResource(b7.a.c(ipMacBindingClient != null ? ipMacBindingClient.getType() : null));
        dVar.T().setActionMode(1);
        dVar.T().getActionRadio().setClickable(false);
        dVar.T().setActionChecked(selectClientCategoryBean2.isSelected());
        dVar.T().setTitleText(ipMacBindingClient != null ? ipMacBindingClient.getName() : null);
        TextView content = dVar.T().getContent();
        Context context = dVar.f13134a.getContext();
        int i11 = c.e.mp_wl_binding_client_item_ip;
        Object[] objArr = new Object[1];
        objArr[0] = ipMacBindingClient != null ? ipMacBindingClient.getIpAddress() : null;
        content.setText(context.getString(i11, objArr));
        TextView detail = dVar.T().getDetail();
        Context context2 = dVar.f13134a.getContext();
        int i12 = c.e.mp_wl_binding_client_item_mac;
        Object[] objArr2 = new Object[1];
        if (ipMacBindingClient != null) {
            str = ipMacBindingClient.getMac();
        }
        objArr2[0] = str;
        detail.setText(context2.getString(i12, objArr2));
        dVar.T().setOnClickListener(new i(this, selectClientCategoryBean2));
        TPThreeLineItemView T = dVar.T();
        if (i10 != getItemCount() - 1) {
            z10 = true;
        }
        T.K(z10);
        b7.a.p(dVar, i10, getItemCount(), 0, 4, (Object) null);
    }

    public int getItemCount() {
        return this.f32588a.size();
    }

    @NotNull
    /* renamed from: h */
    public d onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return d.J.a(viewGroup);
    }

    public final void i(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f32589b = aVar;
    }

    public final void j(@NotNull List<SelectClientCategoryBean> list) {
        f0.p(list, "list");
        ArrayList arrayList = new ArrayList();
        for (SelectClientCategoryBean copy$default : this.f32588a) {
            arrayList.add(SelectClientCategoryBean.copy$default(copy$default, false, (IpMacBindingClient) null, 3, (Object) null));
        }
        this.f32588a.clear();
        for (SelectClientCategoryBean copy$default2 : list) {
            this.f32588a.add(SelectClientCategoryBean.copy$default(copy$default2, false, (IpMacBindingClient) null, 3, (Object) null));
        }
        j.e c10 = androidx.recyclerview.widget.j.c(new b(arrayList, this.f32588a), false);
        f0.o(c10, "calculateDiff(\n         …       ), false\n        )");
        c10.e(this);
    }
}
