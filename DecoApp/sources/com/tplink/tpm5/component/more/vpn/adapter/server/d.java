package com.tplink.tpm5.component.more.vpn.adapter.server;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.more.vpn.bean.b;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/server/d;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "f", "holder", "position", "Lkotlin/d1;", "e", "getItemCount", "Landroid/view/View$OnClickListener;", "listener", "g", "", "Lcom/tplink/tpm5/component/more/vpn/bean/b;", "a", "Ljava/util/List;", "optionList", "", "b", "Ljava/lang/String;", "currentKey", "c", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends RecyclerView.Adapter<c> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<b> f69393a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f69394b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f69395c;

    public d(@NotNull List<b> list, @NotNull String str) {
        f0.p(list, "optionList");
        f0.p(str, "currentKey");
        this.f69393a = list;
        this.f69394b = str;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        f0.p(cVar, "holder");
        b bVar = this.f69393a.get(i10);
        TPSingleLineItemView T = cVar.T();
        T.setTag(bVar);
        T.setTitleText(bVar.f());
        T.K(i10 + 1 < getItemCount());
        T.setActionMode(1);
        T.getActionRadio().setClickable(false);
        View.OnClickListener onClickListener = this.f69395c;
        if (onClickListener == null) {
            f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            onClickListener = null;
        }
        T.setOnClickListener(onClickListener);
        if (f0.g(bVar.e(), this.f69394b)) {
            cVar.T().setActionChecked(true);
        } else {
            cVar.T().setActionChecked(false);
        }
        ExtensionsKt.U(cVar, i10, getItemCount(), 0);
    }

    @NotNull
    /* renamed from: f */
    public c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return c.J.a(viewGroup);
    }

    public final void g(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69395c = onClickListener;
    }

    public int getItemCount() {
        return this.f69393a.size();
    }
}
