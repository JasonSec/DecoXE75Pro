package androidx.camera.view.internal.compat.quirk;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.z1;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
public class b {
    private b() {
    }

    @NonNull
    static List<z1> a() {
        ArrayList arrayList = new ArrayList();
        if (d.d()) {
            arrayList.add(new d());
        }
        if (c.a()) {
            arrayList.add(new c());
        }
        return arrayList;
    }
}
