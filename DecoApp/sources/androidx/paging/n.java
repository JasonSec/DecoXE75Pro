package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.paging.l;
import java.util.Collections;
import java.util.List;

@Deprecated
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class n<T> extends l<T> {
    /* access modifiers changed from: package-private */
    public boolean e() {
        return false;
    }

    public void n(@NonNull l.d dVar, @NonNull l.b<T> bVar) {
        int s10 = s();
        if (s10 == 0) {
            bVar.b(Collections.emptyList(), 0, 0);
            return;
        }
        int j10 = l.j(dVar, s10);
        int k10 = l.k(dVar, j10, s10);
        List t10 = t(j10, k10);
        if (t10 == null || t10.size() != k10) {
            d();
        } else {
            bVar.b(t10, j10, s10);
        }
    }

    public void o(@NonNull l.g gVar, @NonNull l.e<T> eVar) {
        List t10 = t(gVar.f12968a, gVar.f12969b);
        if (t10 != null) {
            eVar.a(t10);
        } else {
            d();
        }
    }

    @WorkerThread
    public abstract int s();

    @WorkerThread
    @Nullable
    public abstract List<T> t(int i10, int i11);
}
