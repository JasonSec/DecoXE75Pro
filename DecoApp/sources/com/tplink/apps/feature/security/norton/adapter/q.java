package com.tplink.apps.feature.security.norton.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.design.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0005J\u0014\u0010\u0012\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u0017j\b\u0012\u0004\u0012\u00020\u0010`\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/q;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "selectClientPosition", "h", "", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "list", "g", "Lcom/tplink/apps/feature/security/norton/adapter/q$a;", "a", "Lcom/tplink/apps/feature/security/norton/adapter/q$a;", "listener", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mList", "c", "I", "mSelectClientPosition", "<init>", "(Lcom/tplink/apps/feature/security/norton/adapter/q$a;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class q extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: d  reason: collision with root package name */
    private static c f39693d;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final a f39694a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<ClientSampleModel> f39695b;

    /* renamed from: c  reason: collision with root package name */
    private int f39696c;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/q$a;", "", "", "clientIp", "Lkotlin/d1;", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull String str);
    }

    public q() {
        this((a) null, 1, (u) null);
    }

    public q(@Nullable a aVar) {
        this.f39694a = aVar;
        this.f39695b = new ArrayList<>();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(a aVar, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : aVar);
    }

    /* access modifiers changed from: private */
    public static final void f(q qVar, ClientSampleModel clientSampleModel, View view) {
        if (f39693d == null) {
            f39693d = new c();
        }
        if (!f39693d.b(d.b("com/tplink/apps/feature/security/norton/adapter/PortCheckerClientListAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(qVar, "this$0");
            f0.p(clientSampleModel, "$item");
            a aVar = qVar.f39694a;
            if (aVar != null) {
                aVar.a(String.valueOf(clientSampleModel.K()));
            }
        }
    }

    public final void g(@NotNull List<ClientSampleModel> list) {
        f0.p(list, "list");
        this.f39695b.clear();
        this.f39695b.addAll(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f39695b.size();
    }

    public final void h(int i10) {
        int i11 = this.f39696c;
        this.f39696c = i10;
        notifyItemChanged(i11);
        notifyItemChanged(this.f39696c);
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        ClientSampleModel clientSampleModel = this.f39695b.get(i10);
        f0.o(clientSampleModel, "mList[position]");
        ClientSampleModel clientSampleModel2 = clientSampleModel;
        View view = a0Var.f13134a;
        f0.n(view, "null cannot be cast to non-null type com.tplink.design.list.TPTwoLineItemView");
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) view;
        tPTwoLineItemView.setTitleText(clientSampleModel2.V());
        tPTwoLineItemView.setContentText(clientSampleModel2.K());
        tPTwoLineItemView.setStartIcon(b7.a.d(clientSampleModel2.c0(), clientSampleModel2.X()));
        tPTwoLineItemView.setActionMode(1);
        tPTwoLineItemView.getActionRadio().setClickable(false);
        if (i10 == this.f39696c) {
            tPTwoLineItemView.setActionChecked(true);
        } else {
            tPTwoLineItemView.setActionChecked(false);
        }
        tPTwoLineItemView.setBackgroundResource((i10 == 0 && this.f39695b.size() == 1) ? c.f.mp_shape_card_background_both_corner : i10 == 0 ? c.f.mp_shape_card_background_top_corner : i10 == this.f39695b.size() - 1 ? c.f.mp_shape_card_background_bottom_corner : c.f.mp_shape_card_background_no_corner);
        tPTwoLineItemView.setOnClickListener(new p(this, clientSampleModel2));
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }
}
