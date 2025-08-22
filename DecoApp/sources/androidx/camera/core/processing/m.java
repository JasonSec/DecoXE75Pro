package androidx.camera.core.processing;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.p1;
import androidx.camera.core.q1;
import java.util.List;

@RequiresApi(api = 21)
public class m implements p1.a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final List<q1> f4812a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4813b;

    public m(@NonNull List<q1> list, int i10) {
        this.f4812a = list;
        this.f4813b = i10;
    }

    @NonNull
    public List<q1> a() {
        return this.f4812a;
    }

    public int b() {
        return this.f4813b;
    }
}
