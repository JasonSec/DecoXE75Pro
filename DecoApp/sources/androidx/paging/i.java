package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.a;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.a0;
import androidx.recyclerview.widget.b;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.u;

public abstract class i<T, VH extends RecyclerView.a0> extends RecyclerView.Adapter<VH> {

    /* renamed from: a  reason: collision with root package name */
    final a<T> f12937a;

    /* renamed from: b  reason: collision with root package name */
    private final a.c<T> f12938b;

    class a implements a.c<T> {
        a() {
        }

        public void a(@Nullable h<T> hVar, @Nullable h<T> hVar2) {
            i.this.g(hVar2);
            i.this.h(hVar, hVar2);
        }
    }

    protected i(@NonNull c<T> cVar) {
        a aVar = new a();
        this.f12938b = aVar;
        a<T> aVar2 = new a<>((u) new b(this), cVar);
        this.f12937a = aVar2;
        aVar2.a(aVar);
    }

    protected i(@NonNull j.f<T> fVar) {
        a aVar = new a();
        this.f12938b = aVar;
        a<T> aVar2 = new a<>((RecyclerView.Adapter) this, fVar);
        this.f12937a = aVar2;
        aVar2.a(aVar);
    }

    @Nullable
    public h<T> e() {
        return this.f12937a.b();
    }

    /* access modifiers changed from: protected */
    @Nullable
    public T f(int i10) {
        return this.f12937a.c(i10);
    }

    @Deprecated
    public void g(@Nullable h<T> hVar) {
    }

    public int getItemCount() {
        return this.f12937a.d();
    }

    public void h(@Nullable h<T> hVar, @Nullable h<T> hVar2) {
    }

    public void i(@Nullable h<T> hVar) {
        this.f12937a.h(hVar);
    }

    public void j(@Nullable h<T> hVar, @Nullable Runnable runnable) {
        this.f12937a.i(hVar, runnable);
    }
}
