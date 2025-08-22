package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.a0;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.j;
import java.util.List;

public abstract class t<T, VH extends RecyclerView.a0> extends RecyclerView.Adapter<VH> {

    /* renamed from: a  reason: collision with root package name */
    final d<T> f13716a;

    /* renamed from: b  reason: collision with root package name */
    private final d.b<T> f13717b;

    class a implements d.b<T> {
        a() {
        }

        public void a(@NonNull List<T> list, @NonNull List<T> list2) {
            t.this.g(list, list2);
        }
    }

    protected t(@NonNull c<T> cVar) {
        a aVar = new a();
        this.f13717b = aVar;
        d<T> dVar = new d<>((u) new b(this), cVar);
        this.f13716a = dVar;
        dVar.a(aVar);
    }

    protected t(@NonNull j.f<T> fVar) {
        a aVar = new a();
        this.f13717b = aVar;
        d<T> dVar = new d<>((u) new b(this), new c.a(fVar).a());
        this.f13716a = dVar;
        dVar.a(aVar);
    }

    @NonNull
    public List<T> e() {
        return this.f13716a.b();
    }

    /* access modifiers changed from: protected */
    public T f(int i10) {
        return this.f13716a.b().get(i10);
    }

    public void g(@NonNull List<T> list, @NonNull List<T> list2) {
    }

    public int getItemCount() {
        return this.f13716a.b().size();
    }

    public void h(@Nullable List<T> list) {
        this.f13716a.f(list);
    }

    public void i(@Nullable List<T> list, @Nullable Runnable runnable) {
        this.f13716a.g(list, runnable);
    }
}
