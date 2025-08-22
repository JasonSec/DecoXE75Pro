package androidx.core.location;

import android.location.Location;
import androidx.core.util.d;
import java.util.function.Consumer;

public final /* synthetic */ class b0 implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f9045a;

    public /* synthetic */ b0(d dVar) {
        this.f9045a = dVar;
    }

    public final void accept(Object obj) {
        this.f9045a.accept((Location) obj);
    }
}
