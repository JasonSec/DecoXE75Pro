package com.tplink.lib.networktoolsbox.ui.settings;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.settings.model.LicenseItem;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B.\u0012%\b\u0002\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n\u0018\u00010\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR1\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0018j\b\u0012\u0004\u0012\u00020\u000e`\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/LicenseAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "", "Lcom/tplink/lib/networktoolsbox/ui/settings/model/LicenseItem;", "list", "f", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "a", "Lgm/l;", "clickListener", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mList", "<init>", "(Lgm/l;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class LicenseAdapter extends RecyclerView.Adapter<RecyclerView.a0> {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final l<LicenseItem, d1> f54604a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<LicenseItem> f54605b;

    public LicenseAdapter() {
        this((l) null, 1, (u) null);
    }

    public LicenseAdapter(@Nullable l<? super LicenseItem, d1> lVar) {
        this.f54604a = lVar;
        this.f54605b = new ArrayList<>();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LicenseAdapter(l lVar, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : lVar);
    }

    public final void f(@NotNull List<LicenseItem> list) {
        f0.p(list, "list");
        this.f54605b.clear();
        this.f54605b.addAll(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f54605b.size();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        View view = a0Var.f13134a;
        f0.n(view, "null cannot be cast to non-null type com.tplink.design.list.TPSingleLineItemView");
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) view;
        LicenseItem licenseItem = this.f54605b.get(i10);
        f0.o(licenseItem, "mList[position]");
        LicenseItem licenseItem2 = licenseItem;
        tPSingleLineItemView.setTitleText(licenseItem2.getName());
        ExtensionKt.W(tPSingleLineItemView, new LicenseAdapter$onBindViewHolder$1(this, licenseItem2, (c<? super LicenseAdapter$onBindViewHolder$1>) null));
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.c.J.a(viewGroup);
    }
}
