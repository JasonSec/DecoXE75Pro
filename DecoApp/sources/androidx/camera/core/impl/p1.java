package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RequiresApi(21)
public abstract class p1<C> {

    /* renamed from: a  reason: collision with root package name */
    private Set<C> f4331a = new HashSet();

    public void a(@NonNull List<C> list) {
        this.f4331a.addAll(list);
    }

    @NonNull
    /* renamed from: b */
    public abstract p1<C> clone();

    @NonNull
    public List<C> c() {
        return Collections.unmodifiableList(new ArrayList(this.f4331a));
    }
}
