package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public final class b implements u {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RecyclerView.Adapter f13337a;

    public b(@NonNull RecyclerView.Adapter adapter) {
        this.f13337a = adapter;
    }

    public void a(int i10, int i11) {
        this.f13337a.notifyItemRangeInserted(i10, i11);
    }

    public void b(int i10, int i11) {
        this.f13337a.notifyItemRangeRemoved(i10, i11);
    }

    public void c(int i10, int i11, Object obj) {
        this.f13337a.notifyItemRangeChanged(i10, i11, obj);
    }

    public void d(int i10, int i11) {
        this.f13337a.notifyItemMoved(i10, i11);
    }
}
