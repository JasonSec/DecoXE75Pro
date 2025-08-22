package com.tplink.apps.feature.ecomode.advanced.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j7.e;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u001c\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005H\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/adapter/f;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/f$a;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "f", "getItemCount", "holder", "position", "Lkotlin/d1;", "e", "<init>", "()V", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class f extends RecyclerView.Adapter<a> {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/adapter/f$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lj7/e;", "I", "Lj7/e;", "S", "()Lj7/e;", "T", "(Lj7/e;)V", "binding", "Landroid/view/View;", "bindingView", "<init>", "(Lcom/tplink/apps/feature/ecomode/advanced/adapter/f;Landroid/view/View;)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public final class a extends RecyclerView.a0 {
        @NotNull
        private e I;
        final /* synthetic */ f J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull f fVar, View view) {
            super(view);
            f0.p(view, "bindingView");
            this.J = fVar;
            e a10 = e.a(view);
            f0.o(a10, "bind(bindingView)");
            this.I = a10;
        }

        @NotNull
        public final e S() {
            return this.I;
        }

        public final void T(@NotNull e eVar) {
            f0.p(eVar, "<set-?>");
            this.I = eVar;
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        f0.p(aVar, "holder");
    }

    @NotNull
    /* renamed from: f */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        e d10 = e.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(\n            Lay…  parent, false\n        )");
        TextView b10 = d10.getRoot();
        f0.o(b10, "binding.root");
        return new a(this, b10);
    }

    public int getItemCount() {
        return 1;
    }
}
