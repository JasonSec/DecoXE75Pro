package androidx.camera.camera2.internal.compat.workaround;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.quirk.l;
import androidx.camera.camera2.internal.compat.quirk.n;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
public class d {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f3110a;

    public d(@NonNull String str) {
        this.f3110a = str;
    }

    @NonNull
    public List<Size> a(int i10) {
        n nVar = (n) l.a(n.class);
        return nVar == null ? new ArrayList() : nVar.a(this.f3110a, i10);
    }
}
