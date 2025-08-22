package androidx.core.location;

import android.location.LocationManager;
import androidx.core.location.v;
import java.util.concurrent.Callable;

public final /* synthetic */ class s implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocationManager f9099a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ v.i f9100b;

    public /* synthetic */ s(LocationManager locationManager, v.i iVar) {
        this.f9099a = locationManager;
        this.f9100b = iVar;
    }

    public final Object call() {
        return Boolean.valueOf(this.f9099a.addGpsStatusListener(this.f9100b));
    }
}
