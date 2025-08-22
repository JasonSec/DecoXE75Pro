package yg;

import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class c implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f68421a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f68422b;

    public /* synthetic */ c(int i10, long j10) {
        this.f68421a = i10;
        this.f68422b = j10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).delay(((long) this.f68421a) - this.f68422b, TimeUnit.SECONDS);
    }
}
