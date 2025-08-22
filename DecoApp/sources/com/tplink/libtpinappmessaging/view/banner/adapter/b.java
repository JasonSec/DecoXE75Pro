package com.tplink.libtpinappmessaging.view.banner.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.a0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00042\u0012\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0005B\u0017\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0004\b+\u0010,J\u0016\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006J\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0016\u001a\u00020\nH\u0016J\u0006\u0010\u0017\u001a\u00020\nJ\u000e\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010\u001b\u001a\u00020\b2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0019J\u000f\u0010\u001c\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000e\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\nR\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00018\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/adapter/b;", "T", "Landroidx/recyclerview/widget/RecyclerView$a0;", "VH", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lfd/b;", "", "datas", "Lkotlin/d1;", "k", "", "position", "f", "(I)Ljava/lang/Object;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$a0;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$a0;", "getItemCount", "g", "h", "Lgd/b;", "listener", "m", "i", "()Landroidx/recyclerview/widget/RecyclerView$a0;", "increaseCount", "l", "a", "Ljava/util/List;", "mDatas", "b", "Lgd/b;", "mOnBannerListener", "c", "Landroidx/recyclerview/widget/RecyclerView$a0;", "mViewHolder", "d", "I", "<init>", "(Ljava/util/List;)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public abstract class b<T, VH extends RecyclerView.a0> extends RecyclerView.Adapter<VH> implements fd.b<T, VH> {

    /* renamed from: e  reason: collision with root package name */
    private static c f55842e;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private List<? extends T> f55843a = new ArrayList();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private gd.b<T> f55844b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private VH f55845c;

    /* renamed from: d  reason: collision with root package name */
    private int f55846d = 2;

    public b(@Nullable List<? extends T> list) {
        k(list);
    }

    /* access modifiers changed from: private */
    public static final void j(b bVar, int i10, View view) {
        if (f55842e == null) {
            f55842e = new c();
        }
        if (!f55842e.b(d.b("com/tplink/libtpinappmessaging/view/banner/adapter/BannerAdapter", "onBindViewHolder$lambda-0", new Object[]{view}))) {
            f0.p(bVar, "this$0");
            gd.b<T> bVar2 = bVar.f55844b;
            if (bVar2 != null) {
                bVar2.a(bVar.f55843a.get(i10), i10);
            }
        }
    }

    public final T f(int i10) {
        return this.f55843a.get(i10);
    }

    public final int g() {
        return this.f55843a.size();
    }

    public int getItemCount() {
        return g() > 1 ? g() + this.f55846d : g();
    }

    public final int h(int i10) {
        return com.tplink.libtpinappmessaging.view.banner.utils.b.b(this.f55846d == 2, i10, g());
    }

    @Nullable
    public final VH i() {
        return this.f55845c;
    }

    public final void k(@Nullable List<? extends T> list) {
        if (list == null || list.isEmpty()) {
            list = new ArrayList<>();
        }
        this.f55843a = list;
    }

    public final void l(int i10) {
        this.f55846d = i10;
    }

    public final void m(@Nullable gd.b<T> bVar) {
        this.f55844b = bVar;
    }

    public void onBindViewHolder(@NotNull VH vh2, int i10) {
        f0.p(vh2, "holder");
        this.f55845c = vh2;
        int h10 = h(i10);
        d(vh2, this.f55843a.get(h10), h10, g());
        vh2.f13134a.setOnClickListener(new a(this, h10));
    }

    @NotNull
    public VH onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        VH c10 = c(viewGroup, i10);
        f0.m(c10);
        return (RecyclerView.a0) c10;
    }
}
