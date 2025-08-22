package mh;

import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class m implements o {
    public final Object apply(Object obj) {
        return z.intervalRange(0, 30, 1000, 500, TimeUnit.MILLISECONDS);
    }
}
