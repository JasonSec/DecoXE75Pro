package androidx.camera.camera2.internal.compat.workaround;

import android.util.Size;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.quirk.e;
import androidx.camera.core.impl.n;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@RequiresApi(21)
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final e f3108a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<Size> f3109b;

    public c(@Nullable e eVar) {
        this.f3108a = eVar;
        this.f3109b = eVar != null ? new HashSet<>(eVar.a()) : Collections.emptySet();
    }

    public boolean a() {
        return this.f3108a != null;
    }

    public boolean b(@Nullable n nVar) {
        if (nVar == null) {
            return false;
        }
        if (this.f3108a == null) {
            return true;
        }
        return this.f3109b.contains(new Size(nVar.q(), nVar.o()));
    }
}
