package yg;

import io.reactivex.z;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f68419a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f68420b;

    public /* synthetic */ b(int i10, long j10) {
        this.f68419a = i10;
        this.f68420b = j10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).flatMap(new e(this.f68419a, this.f68420b));
    }
}
