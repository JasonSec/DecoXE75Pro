package com.tplink.lib.networktoolsbox.common.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u00020\u00050\u0004:\u0001\u001aB\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\"\u0010#J\u0014\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0018\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH%J+\u0010\u0017\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0016\u001a\u00028\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H$¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010!\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u001dj\b\u0012\u0004\u0012\u00028\u0000`\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/a;", "M", "Landroidx/databinding/ViewDataBinding;", "B", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "", "items", "Lkotlin/d1;", "h", "", "getItemCount", "Landroid/view/ViewGroup;", "parent", "viewType", "Lcom/tplink/lib/networktoolsbox/common/adapter/a$a;", "g", "holder", "position", "onBindViewHolder", "e", "binding", "item", "f", "(Landroidx/databinding/ViewDataBinding;Ljava/lang/Object;Landroidx/recyclerview/widget/RecyclerView$a0;)V", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "list", "<init>", "(Landroid/content/Context;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public abstract class a<M, B extends ViewDataBinding> extends RecyclerView.Adapter<RecyclerView.a0> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Context f53832a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<M> f53833b = new ArrayList<>();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/a$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.lib.networktoolsbox.common.adapter.a$a  reason: collision with other inner class name */
    public static final class C0433a extends RecyclerView.a0 {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0433a(@Nullable View view) {
            super(view);
            f0.m(view);
        }
    }

    public a(@NotNull Context context) {
        f0.p(context, "context");
        this.f53832a = context;
    }

    /* access modifiers changed from: protected */
    @LayoutRes
    public abstract int e(int i10);

    /* access modifiers changed from: protected */
    public abstract void f(@Nullable B b10, M m10, @Nullable RecyclerView.a0 a0Var);

    @NotNull
    /* renamed from: g */
    public C0433a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        ViewDataBinding j10 = g.j(LayoutInflater.from(this.f53832a), e(i10), viewGroup, false);
        f0.m(j10);
        return new C0433a(j10.getRoot());
    }

    public int getItemCount() {
        ArrayList<M> arrayList = this.f53833b;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final void h(@NotNull List<? extends M> list) {
        f0.p(list, "items");
        this.f53833b.clear();
        this.f53833b.addAll(list);
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        ViewDataBinding h10 = g.h(a0Var.f13134a);
        ArrayList<M> arrayList = this.f53833b;
        f0.m(arrayList);
        f(h10, arrayList.get(i10), a0Var);
        if (h10 != null) {
            h10.v();
        }
    }
}
