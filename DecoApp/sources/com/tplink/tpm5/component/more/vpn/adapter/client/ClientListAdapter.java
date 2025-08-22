package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import gk.ei;
import gk.fi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0016\u0018\u001bB\u0015\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0014\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u000e8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u000e8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019¨\u0006 "}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ClientListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "", "position", "getItemViewType", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "holder", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "Landroid/view/View$OnClickListener;", "listener", "e", "f", "", "Lcom/tplink/tpm5/component/more/vpn/bean/a;", "clientList", "g", "a", "Ljava/util/List;", "b", "Landroid/view/View$OnClickListener;", "addListener", "c", "dataListener", "<init>", "(Ljava/util/List;)V", "d", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class ClientListAdapter extends RecyclerView.Adapter<RecyclerView.a0> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final c f69268d = new c((u) null);

    /* renamed from: e  reason: collision with root package name */
    private static final int f69269e = 0;

    /* renamed from: f  reason: collision with root package name */
    private static final int f69270f = 1;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private List<com.tplink.tpm5.component.more.vpn.bean.a> f69271a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f69272b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f69273c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ClientListAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lgk/ei;", "I", "Lgk/ei;", "S", "()Lgk/ei;", "binding", "view", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/adapter/client/ClientListAdapter;Lgk/ei;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class a extends RecyclerView.a0 {
        @NotNull
        private final ei I;
        final /* synthetic */ ClientListAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull ClientListAdapter clientListAdapter, ei eiVar) {
            super(eiVar.getRoot());
            f0.p(eiVar, "view");
            this.J = clientListAdapter;
            this.I = eiVar;
        }

        @NotNull
        public final ei S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ClientListAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lgk/fi;", "I", "Lgk/fi;", "S", "()Lgk/fi;", "binding", "view", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/adapter/client/ClientListAdapter;Lgk/fi;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class b extends RecyclerView.a0 {
        @NotNull
        private final fi I;
        final /* synthetic */ ClientListAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull ClientListAdapter clientListAdapter, fi fiVar) {
            super(fiVar.getRoot());
            f0.p(fiVar, "view");
            this.J = clientListAdapter;
            this.I = fiVar;
        }

        @NotNull
        public final fi S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ClientListAdapter$c;", "", "", "TYPE_ADD", "I", "TYPE_CLIENT", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(u uVar) {
            this();
        }
    }

    public ClientListAdapter(@NotNull List<com.tplink.tpm5.component.more.vpn.bean.a> list) {
        f0.p(list, v6.a.f35153u);
        this.f69271a = list;
    }

    public final void e(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69272b = onClickListener;
    }

    public final void f(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69273c = onClickListener;
    }

    public final void g(@NotNull List<com.tplink.tpm5.component.more.vpn.bean.a> list) {
        f0.p(list, v6.a.f35153u);
        this.f69271a = list;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f69271a.size() + 1;
    }

    public int getItemViewType(int i10) {
        return i10 == 0 ? 0 : 1;
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        View.OnClickListener onClickListener = null;
        if (a0Var.o() == 0) {
            a aVar = (a) a0Var;
            View.OnClickListener onClickListener2 = this.f69272b;
            if (onClickListener2 != null) {
                View view = a0Var.f13134a;
                if (onClickListener2 == null) {
                    f0.S("addListener");
                } else {
                    onClickListener = onClickListener2;
                }
                view.setOnClickListener(onClickListener);
            }
            View view2 = a0Var.f13134a;
            f0.o(view2, "holder.itemView");
            g.g(view2).g().r(new ClientListAdapter$onBindViewHolder$2(a0Var));
            return;
        }
        b bVar = (b) a0Var;
        View.OnClickListener onClickListener3 = this.f69273c;
        if (onClickListener3 != null) {
            View view3 = a0Var.f13134a;
            if (onClickListener3 == null) {
                f0.S("dataListener");
            } else {
                onClickListener = onClickListener3;
            }
            view3.setOnClickListener(onClickListener);
        }
        com.tplink.tpm5.component.more.vpn.bean.a aVar2 = this.f69271a.get(i10 - 1);
        bVar.S().f81897b.setImageResource(aVar2.j() ? com.tplink.tpm5.util.extensions.b.q(aVar2.e()) : com.tplink.tpm5.util.extensions.b.r(aVar2.e()));
        TextView textView = bVar.S().f81898c;
        ClientBean clientBean = new ClientBean(aVar2.getName(), aVar2.e());
        Context context = a0Var.f13134a.getContext();
        f0.o(context, "holder.itemView.context");
        textView.setText(com.tplink.tpm5.util.extensions.b.n(clientBean, context));
        View view4 = a0Var.f13134a;
        f0.o(view4, "holder.itemView");
        d g10 = g.g(view4);
        String name = ViewGroup.class.getName();
        f0.o(name, "ViewGroup::class.java.name");
        g10.n(name).r(new ClientListAdapter$onBindViewHolder$4(aVar2, a0Var));
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (i10 == 0) {
            ei d10 = ei.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            f0.o(d10, "inflate(\n               …rent, false\n            )");
            return new a(this, d10);
        }
        fi d11 = fi.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d11, "inflate(\n               …rent, false\n            )");
        return new b(this, d11);
    }
}
