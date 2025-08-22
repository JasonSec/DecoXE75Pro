package com.tplink.tpm5.component.more.vpn.adapter.server;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import gk.ji;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0018B\u0015\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b!\u0010\"J\u001c\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u001c\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rJ\u0014\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014R\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00148\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00148\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006#"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/server/c;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/tpm5/component/more/vpn/adapter/server/c$a;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "f", "getItemCount", "holder", "position", "Lkotlin/d1;", "e", "", "enable", "i", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "peerList", "j", "Landroid/view/View$OnClickListener;", "listener", "g", "h", "a", "Ljava/util/List;", "b", "Z", "c", "Landroid/view/View$OnClickListener;", "editListener", "d", "shareListener", "<init>", "(Ljava/util/List;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends RecyclerView.Adapter<a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private List<AccountBean> f69389a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f69390b = true;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f69391c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f69392d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/server/c$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lgk/ji;", "I", "Lgk/ji;", "S", "()Lgk/ji;", "binding", "view", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/adapter/server/c;Lgk/ji;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class a extends RecyclerView.a0 {
        @NotNull
        private final ji I;
        final /* synthetic */ c J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull c cVar, ji jiVar) {
            super(jiVar.getRoot());
            f0.p(jiVar, "view");
            this.J = cVar;
            this.I = jiVar;
        }

        @NotNull
        public final ji S() {
            return this.I;
        }
    }

    public c(@NotNull List<AccountBean> list) {
        f0.p(list, "peerList");
        this.f69389a = list;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0033  */
    /* renamed from: e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull com.tplink.tpm5.component.more.vpn.adapter.server.c.a r4, int r5) {
        /*
            r3 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.f0.p(r4, r0)
            java.util.List<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean> r0 = r3.f69389a
            java.lang.Object r5 = r0.get(r5)
            com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean r5 = (com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean) r5
            gk.ji r0 = r4.S()
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82971b
            r0.setTag(r5)
            java.lang.String r1 = r5.getUsername()
            r0.setTitleText((java.lang.String) r1)
            android.view.View$OnClickListener r1 = r3.f69391c
            r2 = 0
            if (r1 == 0) goto L_0x0029
            if (r1 != 0) goto L_0x002a
            java.lang.String r1 = "editListener"
            kotlin.jvm.internal.f0.S(r1)
        L_0x0029:
            r1 = r2
        L_0x002a:
            r0.setOnClickListener(r1)
            java.lang.String r1 = r5.getClientAddress()
            if (r1 == 0) goto L_0x0041
            android.widget.ImageView r1 = r0.getEndIcon()
            r1.setTag(r5)
            java.lang.String r5 = r5.getClientAddress()
            r0.setContentText((java.lang.String) r5)
        L_0x0041:
            boolean r5 = r3.f69390b
            r0.setEnabled(r5)
            android.widget.TextView r5 = r0.getContent()
            boolean r1 = r3.f69390b
            r5.setEnabled(r1)
            android.widget.TextView r5 = r0.getTitle()
            boolean r0 = r3.f69390b
            r5.setEnabled(r0)
            boolean r5 = r3.f69390b
            if (r5 == 0) goto L_0x0083
            gk.ji r5 = r4.S()
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f82971b
            r0 = 2131234009(0x7f080cd9, float:1.8084172E38)
            r5.setEndIcon((int) r0)
            gk.ji r5 = r4.S()
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f82971b
            android.widget.ImageView r5 = r5.getEndIcon()
            android.view.View$OnClickListener r0 = r3.f69392d
            if (r0 == 0) goto L_0x007f
            if (r0 != 0) goto L_0x007e
            java.lang.String r0 = "shareListener"
            kotlin.jvm.internal.f0.S(r0)
            goto L_0x007f
        L_0x007e:
            r2 = r0
        L_0x007f:
            r5.setOnClickListener(r2)
            goto L_0x00aa
        L_0x0083:
            gk.ji r5 = r4.S()
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f82971b
            r0 = 2131234008(0x7f080cd8, float:1.808417E38)
            r5.setEndIcon((int) r0)
            gk.ji r5 = r4.S()
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f82971b
            android.widget.ImageView r5 = r5.getEndIcon()
            r5.setOnClickListener(r2)
            gk.ji r5 = r4.S()
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f82971b
            android.widget.ImageView r5 = r5.getEndIcon()
            r0 = 0
            r5.setClickable(r0)
        L_0x00aa:
            gk.ji r5 = r4.S()
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f82971b
            android.widget.ImageView r5 = r5.getEndIcon()
            gk.ji r4 = r4.S()
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f82971b
            android.content.Context r4 = r4.getContext()
            r0 = 2131960962(0x7f132482, float:1.9558607E38)
            java.lang.String r4 = r4.getString(r0)
            r5.setContentDescription(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.adapter.server.c.onBindViewHolder(com.tplink.tpm5.component.more.vpn.adapter.server.c$a, int):void");
    }

    @NotNull
    /* renamed from: f */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        ji d10 = ji.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(LayoutInflater.f….context), parent, false)");
        return new a(this, d10);
    }

    public final void g(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69391c = onClickListener;
    }

    public int getItemCount() {
        return this.f69389a.size();
    }

    public final void h(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69392d = onClickListener;
    }

    public final void i(boolean z10) {
        this.f69390b = z10;
        notifyDataSetChanged();
    }

    public final void j(@NotNull List<AccountBean> list) {
        f0.p(list, "peerList");
        this.f69389a = list;
        notifyDataSetChanged();
    }
}
