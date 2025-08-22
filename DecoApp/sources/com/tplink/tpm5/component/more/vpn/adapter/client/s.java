package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import gk.ii;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0015\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/s;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "getItemCount", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "", "a", "Ljava/util/List;", "steps", "<init>", "(Ljava/util/List;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class s extends RecyclerView.Adapter<RecyclerView.a0> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private List<Integer> f69373a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/s$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lgk/ii;", "I", "Lgk/ii;", "S", "()Lgk/ii;", "binding", "view", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/adapter/client/s;Lgk/ii;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class a extends RecyclerView.a0 {
        @NotNull
        private final ii I;
        final /* synthetic */ s J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull s sVar, ii iiVar) {
            super(iiVar.getRoot());
            f0.p(iiVar, "view");
            this.J = sVar;
            this.I = iiVar;
        }

        @NotNull
        public final ii S() {
            return this.I;
        }
    }

    public s(@NotNull List<Integer> list) {
        f0.p(list, "steps");
        this.f69373a = list;
    }

    public int getItemCount() {
        return this.f69373a.size();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        ((a) a0Var).S().f82705b.setImageResource(this.f69373a.get(i10).intValue());
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        ii d10 = ii.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(\n            Lay…, parent, false\n        )");
        return new a(this, d10);
    }
}
