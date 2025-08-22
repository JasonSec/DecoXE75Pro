package androidx.camera.core.internal.compat.quirk;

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
        if (c.d()) {
            arrayList.add(new c());
        }
        if (f.a()) {
            arrayList.add(new f());
        }
        return arrayList;
    }
}
