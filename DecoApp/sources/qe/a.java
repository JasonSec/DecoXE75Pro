package qe;

import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class a implements o {
    public final Object apply(Object obj) {
        return z.timer((long) ((Integer) obj).intValue(), TimeUnit.MILLISECONDS, b.i());
    }
}
