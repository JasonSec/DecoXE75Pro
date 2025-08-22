package androidx.camera.core.internal.compat.workaround;

import androidx.camera.core.impl.SessionConfig;
import java.util.Comparator;

public final /* synthetic */ class b implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f4570a;

    public /* synthetic */ b(c cVar) {
        this.f4570a = cVar;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f4570a.c((SessionConfig.e) obj, (SessionConfig.e) obj2);
    }
}
