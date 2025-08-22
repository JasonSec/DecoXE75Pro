package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e0;

public abstract class f0<T2> extends e0.b<T2> {

    /* renamed from: a  reason: collision with root package name */
    final RecyclerView.Adapter f13426a;

    public f0(RecyclerView.Adapter adapter) {
        this.f13426a = adapter;
    }

    public void a(int i10, int i11) {
        this.f13426a.notifyItemRangeInserted(i10, i11);
    }

    public void b(int i10, int i11) {
        this.f13426a.notifyItemRangeRemoved(i10, i11);
    }

    public void c(int i10, int i11, Object obj) {
        this.f13426a.notifyItemRangeChanged(i10, i11, obj);
    }

    public void d(int i10, int i11) {
        this.f13426a.notifyItemMoved(i10, i11);
    }

    public void h(int i10, int i11) {
        this.f13426a.notifyItemRangeChanged(i10, i11);
    }
}
