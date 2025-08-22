package ub;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.d;

public class b<T> extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<T> f52087a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final a<T> f52088b;

    /* renamed from: c  reason: collision with root package name */
    private c<T> f52089c;

    /* renamed from: d  reason: collision with root package name */
    private C0423b<T> f52090d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f52091e;

    public interface a<T> {
        void b(T t10, c cVar, int i10, int i11);

        int c(int i10);
    }

    /* renamed from: ub.b$b  reason: collision with other inner class name */
    public interface C0423b<T> {
        void a(View view, T t10);
    }

    public interface c<T> extends a<T> {
        int a(int i10);
    }

    public b(List<T> list, a<T> aVar) {
        l(list);
        this.f52088b = aVar;
    }

    public b(List<T> list, c<T> cVar) {
        l(list);
        this.f52088b = cVar;
        this.f52089c = cVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        C0423b<T> bVar;
        if (this.f52091e == null) {
            this.f52091e = new sb.c();
        }
        if (!this.f52091e.b(d.b("com/tplink/design/searchview/internal/adapter/SearchViewBaseAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (bVar = this.f52090d) != null) {
            bVar.a(view, view.getTag());
        }
    }

    public void f(T t10, int i10) {
        this.f52087a.add(i10, t10);
        notifyItemInserted(i10);
    }

    public int getItemCount() {
        return this.f52087a.size();
    }

    public int getItemViewType(int i10) {
        c<T> cVar = this.f52089c;
        if (cVar != null) {
            return cVar.a(i10);
        }
        return 0;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        this.f52088b.b(this.f52087a.get(i10), cVar, getItemViewType(i10), i10);
        cVar.f13134a.setTag(this.f52087a.get(i10));
        cVar.f13134a.setOnClickListener(new a(this));
    }

    @NotNull
    /* renamed from: i */
    public c onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return c.S(LayoutInflater.from(viewGroup.getContext()).inflate(this.f52088b.c(i10), viewGroup, false));
    }

    public void j(int i10) {
        this.f52087a.remove(i10);
        notifyItemRemoved(i10);
    }

    public void k(C0423b<T> bVar) {
        this.f52090d = bVar;
    }

    public void l(List<T> list) {
        this.f52087a.clear();
        this.f52087a.addAll(list);
        notifyDataSetChanged();
    }
}
