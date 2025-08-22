package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.m1;
import androidx.camera.core.q1;
import e3.a;
import java.util.Collections;
import java.util.List;

@RequiresApi(21)
public final class f2 implements e1 {

    /* renamed from: a  reason: collision with root package name */
    private final int f4220a;

    /* renamed from: b  reason: collision with root package name */
    private final q1 f4221b;

    f2(@NonNull q1 q1Var, int i10) {
        this.f4220a = i10;
        this.f4221b = q1Var;
    }

    public f2(@NonNull q1 q1Var, @NonNull String str) {
        m1 e32 = q1Var.e3();
        if (e32 != null) {
            Integer num = (Integer) e32.b().d(str);
            if (num != null) {
                this.f4220a = num.intValue();
                this.f4221b = q1Var;
                return;
            }
            throw new IllegalArgumentException("ImageProxy has no associated tag");
        }
        throw new IllegalArgumentException("ImageProxy has no associated ImageInfo");
    }

    @NonNull
    public List<Integer> a() {
        return Collections.singletonList(Integer.valueOf(this.f4220a));
    }

    @NonNull
    public a<q1> b(int i10) {
        return i10 != this.f4220a ? f.f(new IllegalArgumentException("Capture id does not exist in the bundle")) : f.h(this.f4221b);
    }

    public void c() {
        this.f4221b.close();
    }
}
