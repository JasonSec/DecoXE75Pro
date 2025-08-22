package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import g8.h1;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rJ\u0016\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\u001b\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/feature/parentalcontrols/athome/adapter/d2;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/apps/feature/parentalcontrols/athome/adapter/d2$a;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "f", "holder", "position", "Lkotlin/d1;", "e", "getItemCount", "", "boolean", "h", "Landroid/view/View$OnClickListener;", "closeListener", "billListener", "g", "a", "Landroid/view/View$OnClickListener;", "closeClickListener", "b", "billClickListener", "c", "Z", "isShowUpgradeCard", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class d2 extends RecyclerView.Adapter<a> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private View.OnClickListener f35773a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f35774b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f35775c;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/parentalcontrols/athome/adapter/d2$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lg8/h1;", "I", "Lg8/h1;", "S", "()Lg8/h1;", "upgradeGuideBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        @NotNull
        private final h1 I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            h1 a10 = h1.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final h1 S() {
            return this.I;
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        f0.p(aVar, "holder");
        aVar.S().f47300e.getEndIcon().setOnClickListener(this.f35773a);
        aVar.S().f47300e.getEndIcon().setContentDescription(aVar.S().getRoot().getContext().getString(c.k.common_close));
        aVar.S().f47297b.setOnClickListener(this.f35774b);
    }

    @NotNull
    /* renamed from: f */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.e.mp_hs_item_homecare_upgrade_guide_card, viewGroup, false);
        f0.o(inflate, "from(parent.context)\n   …uide_card, parent, false)");
        return new a(inflate);
    }

    public final void g(@NotNull View.OnClickListener onClickListener, @NotNull View.OnClickListener onClickListener2) {
        f0.p(onClickListener, "closeListener");
        f0.p(onClickListener2, "billListener");
        this.f35773a = onClickListener;
        this.f35774b = onClickListener2;
    }

    public int getItemCount() {
        return this.f35775c ? 1 : 0;
    }

    public final void h(boolean z10) {
        this.f35775c = z10;
        notifyDataSetChanged();
    }
}
