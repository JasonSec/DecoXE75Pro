package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/c;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "f", "holder", "position", "Lkotlin/d1;", "e", "getItemCount", "Landroid/view/View$OnClickListener;", "listener", "g", "", "a", "Ljava/lang/String;", "current", "", "b", "Ljava/util/List;", "keyList", "c", "optionList", "d", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends RecyclerView.Adapter<com.tplink.design.list.c> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f69344a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f69345b = CollectionsKt__CollectionsKt.M("auto", "max", "none");
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<Integer> f69346c = CollectionsKt__CollectionsKt.M(Integer.valueOf(R.string.advanced_ipv6_address_type_auto), Integer.valueOf(R.string.vpn_client_max_mppe), Integer.valueOf(R.string.wireless_encryption_simple_none));

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f69347d;

    public c(@NotNull String str) {
        f0.p(str, "current");
        this.f69344a = str;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NotNull com.tplink.design.list.c cVar, int i10) {
        f0.p(cVar, "holder");
        TPSingleLineItemView T = cVar.T();
        T.setTag(this.f69346c.get(i10));
        View.OnClickListener onClickListener = this.f69347d;
        if (onClickListener == null) {
            f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            onClickListener = null;
        }
        T.setOnClickListener(onClickListener);
        boolean z10 = true;
        T.setActionMode(1);
        T.getActionRadio().setClickable(false);
        T.setTitleText(this.f69346c.get(i10).intValue());
        T.setActionChecked(f0.g(this.f69345b.get(i10), this.f69344a));
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
    }

    @NotNull
    /* renamed from: f */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.c.J.a(viewGroup);
    }

    public final void g(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69347d = onClickListener;
    }

    public int getItemCount() {
        return this.f69346c.size();
    }
}
