package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.client.model.LinkedDeviceSampleModel;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import k8.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001c\u001fB\u0015\u0012\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\u0004\b%\u0010&J \u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u0010\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018R$\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u001aj\b\u0012\u0004\u0012\u00020\u0005`\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00050\u001aj\b\u0012\u0004\u0012\u00020\u0005`\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0018\u0010#\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006'"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/ClientSelectAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lcom/tplink/design/list/TPTwoLineItemView;", "itemView", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "bean", "Landroid/content/Context;", "context", "Lkotlin/d1;", "i", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "viewHolder", "position", "onBindViewHolder", "getItemCount", "getItemViewType", "Lcom/tplink/apps/feature/qos/dpi/adapter/ClientSelectAdapter$a;", "l", "h", "", "f", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "mClientList", "b", "mSelectedClients", "c", "Lcom/tplink/apps/feature/qos/dpi/adapter/ClientSelectAdapter$a;", "mOnClientSelectedChangeListener", "clients", "<init>", "(Ljava/util/List;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class ClientSelectAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: d  reason: collision with root package name */
    private static c f38277d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<ClientSampleModel> f38278a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<ClientSampleModel> f38279b = new ArrayList<>();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private a f38280c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/ClientSelectAdapter$a;", "", "", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        boolean a();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/ClientSelectAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/v;", "I", "Lk8/v;", "S", "()Lk8/v;", "blankBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        private final v I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            v a10 = v.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final v S() {
            return this.I;
        }
    }

    public ClientSelectAdapter(@NotNull List<ClientSampleModel> list) {
        f0.p(list, "clients");
        ArrayList<ClientSampleModel> arrayList = new ArrayList<>();
        this.f38278a = arrayList;
        arrayList.addAll(list);
    }

    /* access modifiers changed from: private */
    public static final void g(TPTwoLineItemView tPTwoLineItemView, ClientSelectAdapter clientSelectAdapter, ClientSampleModel clientSampleModel, View view) {
        if (f38277d == null) {
            f38277d = new c();
        }
        boolean z10 = false;
        if (!f38277d.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/ClientSelectAdapter", "onBindViewHolder$lambda$1$lambda$0", new Object[]{view}))) {
            f0.p(tPTwoLineItemView, "$this_with");
            f0.p(clientSelectAdapter, "this$0");
            f0.p(clientSampleModel, "$bean");
            tPTwoLineItemView.setActionChecked(!tPTwoLineItemView.I());
            if (tPTwoLineItemView.I()) {
                clientSelectAdapter.f38279b.add(clientSampleModel);
            } else {
                clientSelectAdapter.f38279b.remove(clientSampleModel);
            }
            a aVar = clientSelectAdapter.f38280c;
            if (aVar != null && !aVar.a()) {
                z10 = true;
            }
            if (z10) {
                tPTwoLineItemView.setActionChecked(!tPTwoLineItemView.I());
            }
        }
    }

    private final void i(TPTwoLineItemView tPTwoLineItemView, ClientSampleModel clientSampleModel, Context context) {
        T t10;
        TPTwoLineItemView tPTwoLineItemView2 = tPTwoLineItemView;
        Context context2 = context;
        tPTwoLineItemView2.setStartIcon(b7.a.d(clientSampleModel.c0(), clientSampleModel.X()));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String[] strArr = new String[2];
        String V = clientSampleModel.V();
        if (V == null) {
            V = "";
        }
        strArr[0] = V;
        int i10 = c.g.mp_qos_dpi_mac_address;
        Object[] objArr = new Object[1];
        String T = clientSampleModel.T();
        objArr[0] = u.k2(T == null ? "" : T, "-", "", false, 4, (Object) null);
        String string = context2.getString(i10, objArr);
        f0.o(string, "context.getString(R.stri…c ?: \"\").replace(\"-\",\"\"))");
        strArr[1] = string;
        objectRef.element = g.u(strArr, (Boolean) null, 2, (Object) null);
        if (clientSampleModel.J() != null) {
            Integer J = clientSampleModel.J();
            f0.m(J);
            tPTwoLineItemView2.setStartIcon((Drawable) new tb.a(tPTwoLineItemView.getStartIcon().getDrawable(), e.a.b(context2, J.intValue()), com.tplink.libtputility.platform.a.b(context2, 24.0f)));
        }
        if (f0.g(clientSampleModel.H(), Boolean.TRUE)) {
            tPTwoLineItemView2.setLabelText(c.k.common_me);
        } else {
            tPTwoLineItemView2.setLabelText((String) null);
        }
        if (clientSampleModel.X()) {
            String string2 = context2.getString(c.k.common_online);
            f0.o(string2, "context.getString(com.tp…n.R.string.common_online)");
            objectRef.element = g.u(new String[]{(String) objectRef.element, string2}, (Boolean) null, 2, (Object) null);
            if (clientSampleModel.L() != null) {
                if (clientSampleModel.Q() != null) {
                    tPTwoLineItemView2.setEndIcon((Drawable) null);
                    tPTwoLineItemView.getEndIcon().setVisibility(8);
                    tPTwoLineItemView.getTag().setVisibility(0);
                    Integer Q = clientSampleModel.Q();
                    f0.m(Q);
                    tPTwoLineItemView2.setTagText(Q.intValue());
                    TextView tag = tPTwoLineItemView.getTag();
                    Integer L = clientSampleModel.L();
                    f0.m(L);
                    tag.setCompoundDrawablesRelativeWithIntrinsicBounds(L.intValue(), 0, 0, 0);
                    String[] strArr2 = new String[3];
                    strArr2[0] = (String) objectRef.element;
                    int i11 = c.g.mp_qos_dpi_connect_network_type;
                    Integer Q2 = clientSampleModel.Q();
                    f0.m(Q2);
                    String string3 = context2.getString(i11, new Object[]{context2.getString(Q2.intValue())});
                    f0.o(string3, "context.getString(R.stri…ring(bean.linkTextRes!!))");
                    strArr2[1] = string3;
                    int i12 = c.g.mp_qos_dpi_signal_strength;
                    Object[] objArr2 = new Object[1];
                    LinkedDeviceSampleModel S = clientSampleModel.S();
                    objArr2[0] = Integer.valueOf(S != null ? S.k() : 0);
                    String string4 = context2.getString(i12, objArr2);
                    f0.o(string4, "context.getString(R.stri…getPrioritySignal() ?: 0)");
                    strArr2[2] = string4;
                    t10 = g.u(strArr2, (Boolean) null, 2, (Object) null);
                } else {
                    tPTwoLineItemView.getEndIcon().setVisibility(0);
                    ImageView endIcon = tPTwoLineItemView.getEndIcon();
                    Integer L2 = clientSampleModel.L();
                    f0.m(L2);
                    endIcon.setImageResource(L2.intValue());
                    tPTwoLineItemView2.setTagText((String) null);
                    tPTwoLineItemView.getTag().setVisibility(8);
                    String[] strArr3 = new String[2];
                    strArr3[0] = (String) objectRef.element;
                    int i13 = c.g.mp_qos_dpi_signal_strength;
                    Object[] objArr3 = new Object[1];
                    LinkedDeviceSampleModel S2 = clientSampleModel.S();
                    objArr3[0] = Integer.valueOf(S2 != null ? S2.k() : 0);
                    String string5 = context2.getString(i13, objArr3);
                    f0.o(string5, "context.getString(R.stri…getPrioritySignal() ?: 0)");
                    strArr3[1] = string5;
                    t10 = g.u(strArr3, (Boolean) null, 2, (Object) null);
                }
            }
            g.g(tPTwoLineItemView).g().r(new ClientSelectAdapter$setupUIFeature$1(objectRef)).f(new ClientSelectAdapter$setupUIFeature$2(tPTwoLineItemView2));
        }
        tPTwoLineItemView2.setEndIcon((Drawable) null);
        tPTwoLineItemView.getEndIcon().setVisibility(8);
        tPTwoLineItemView2.setTagText((String) null);
        tPTwoLineItemView.getTag().setVisibility(8);
        if (clientSampleModel.X()) {
            String string6 = context2.getString(c.k.common_online);
            f0.o(string6, "context.getString(com.tp…n.R.string.common_online)");
            t10 = g.u(new String[]{(String) objectRef.element, string6}, (Boolean) null, 2, (Object) null);
        } else {
            String string7 = context2.getString(c.k.common_offline);
            f0.o(string7, "context.getString(com.tp….R.string.common_offline)");
            t10 = g.u(new String[]{(String) objectRef.element, string7}, (Boolean) null, 2, (Object) null);
        }
        objectRef.element = t10;
        g.g(tPTwoLineItemView).g().r(new ClientSelectAdapter$setupUIFeature$1(objectRef)).f(new ClientSelectAdapter$setupUIFeature$2(tPTwoLineItemView2));
    }

    @NotNull
    public final List<ClientSampleModel> f() {
        return this.f38279b;
    }

    public int getItemCount() {
        if (this.f38278a.isEmpty()) {
            return 1;
        }
        return this.f38278a.size();
    }

    public int getItemViewType(int i10) {
        if (this.f38278a.isEmpty()) {
            return -1;
        }
        return super.getItemViewType(i10);
    }

    public final void h(@Nullable a aVar) {
        this.f38280c = aVar;
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "viewHolder");
        if (getItemViewType(i10) != -1) {
            e eVar = (e) a0Var;
            ClientSampleModel clientSampleModel = this.f38278a.get(i10);
            f0.o(clientSampleModel, "mClientList[position]");
            ClientSampleModel clientSampleModel2 = clientSampleModel;
            Context context = eVar.f13134a.getContext();
            TPTwoLineItemView T = eVar.T();
            f0.o(context, "context");
            i(T, clientSampleModel2, context);
            T.setTitleText(b7.a.b(context, clientSampleModel2.V(), clientSampleModel2.c0()));
            T.setContentText(clientSampleModel2.T());
            boolean z10 = true;
            if (i10 == getItemCount() - 1) {
                z10 = false;
            }
            T.K(z10);
            T.setActionChecked(false);
            T.getActionCheckbox().setClickable(false);
            T.setOnClickListener(new c(T, this, clientSampleModel2));
            b7.a.p(eVar, i10, getItemCount(), 0, 4, (Object) null);
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (i10 == -1) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_blank_view, viewGroup, false);
            f0.o(inflate, "from(parent.context).inf…lank_view, parent, false)");
            return new b(inflate);
        }
        e a10 = e.J.a(viewGroup);
        a10.T().setActionMode(2);
        return a10;
    }
}
