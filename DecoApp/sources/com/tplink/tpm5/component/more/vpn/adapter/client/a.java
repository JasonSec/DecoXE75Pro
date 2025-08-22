package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b \u0010!J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u0006\""}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/a;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/e;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "f", "holder", "position", "Lkotlin/d1;", "e", "getItemCount", "", "getItemId", "", "option", "g", "Landroid/view/View$OnClickListener;", "listener", "h", "a", "Ljava/lang/String;", "", "b", "Ljava/util/List;", "keyList", "c", "titleList", "d", "contentList", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends RecyclerView.Adapter<e> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f69338a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f69339b = CollectionsKt__CollectionsKt.M("all", "list");
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<Integer> f69340c = CollectionsKt__CollectionsKt.M(Integer.valueOf(R.string.vpn_client_all_clients), Integer.valueOf(R.string.vpn_client_client_list));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<Integer> f69341d = CollectionsKt__CollectionsKt.M(Integer.valueOf(R.string.vpn_client_all_clients_content), Integer.valueOf(R.string.vpn_client_client_list_content));

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f69342e;

    public a(@NotNull String str) {
        f0.p(str, "option");
        this.f69338a = str;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NotNull e eVar, int i10) {
        f0.p(eVar, "holder");
        String str = this.f69339b.get(i10);
        TPTwoLineItemView T = eVar.T();
        T.setTag(str);
        boolean z10 = true;
        T.setActionMode(1);
        T.getActionRadio().setClickable(false);
        T.setActionChecked(f0.g(str, this.f69338a));
        T.setTitleText(this.f69340c.get(i10).intValue());
        T.setContentText(this.f69341d.get(i10).intValue());
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        eVar.T().getContent().setSingleLine(false);
        View.OnClickListener onClickListener = this.f69342e;
        if (onClickListener != null) {
            if (onClickListener == null) {
                f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                onClickListener = null;
            }
            T.setOnClickListener(onClickListener);
        }
    }

    @NotNull
    /* renamed from: f */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }

    public final void g(@NotNull String str) {
        f0.p(str, "option");
        this.f69338a = str;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f69340c.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public final void h(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69342e = onClickListener;
    }
}
