package androidx.paging;

import androidx.annotation.NonNull;
import androidx.paging.l;
import java.util.ArrayList;
import java.util.List;

class e<T> extends l<T> {

    /* renamed from: c  reason: collision with root package name */
    private final List<T> f12870c;

    public e(List<T> list) {
        this.f12870c = new ArrayList(list);
    }

    public void n(@NonNull l.d dVar, @NonNull l.b<T> bVar) {
        int size = this.f12870c.size();
        int j10 = l.j(dVar, size);
        bVar.b(this.f12870c.subList(j10, l.k(dVar, j10, size) + j10), j10, size);
    }

    public void o(@NonNull l.g gVar, @NonNull l.e<T> eVar) {
        List<T> list = this.f12870c;
        int i10 = gVar.f12968a;
        eVar.a(list.subList(i10, gVar.f12969b + i10));
    }
}
