package androidx.camera.camera2.internal.compat.quirk;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.z1;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
public class m {
    private m() {
    }

    @NonNull
    static List<z1> a() {
        ArrayList arrayList = new ArrayList();
        if (u.a()) {
            arrayList.add(new u());
        }
        if (o.c()) {
            arrayList.add(new o());
        }
        if (y.b()) {
            arrayList.add(new y());
        }
        if (n.l()) {
            arrayList.add(new n());
        }
        if (k.a()) {
            arrayList.add(new k());
        }
        if (a0.a()) {
            arrayList.add(new a0());
        }
        if (c0.a()) {
            arrayList.add(new c0());
        }
        if (p.g()) {
            arrayList.add(new p());
        }
        if (q.a()) {
            arrayList.add(new q());
        }
        if (b0.b()) {
            arrayList.add(new b0());
        }
        if (d0.a()) {
            arrayList.add(new d0());
        }
        if (h.a()) {
            arrayList.add(new h());
        }
        if (e0.a()) {
            arrayList.add(new e0());
        }
        return arrayList;
    }
}
