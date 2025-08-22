package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@RequiresApi(21)
public class a2 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final List<z1> f4180a;

    public a2(@NonNull List<z1> list) {
        this.f4180a = new ArrayList(list);
    }

    public boolean a(@NonNull Class<? extends z1> cls) {
        for (z1 z1Var : this.f4180a) {
            if (cls.isAssignableFrom(z1Var.getClass())) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public <T extends z1> T b(@NonNull Class<T> cls) {
        Iterator<z1> it2 = this.f4180a.iterator();
        while (it2.hasNext()) {
            T t10 = (z1) it2.next();
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }
}
