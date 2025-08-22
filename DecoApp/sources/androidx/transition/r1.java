package androidx.transition;

import android.os.IBinder;

class r1 implements t1 {

    /* renamed from: a  reason: collision with root package name */
    private final IBinder f14746a;

    r1(IBinder iBinder) {
        this.f14746a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof r1) && ((r1) obj).f14746a.equals(this.f14746a);
    }

    public int hashCode() {
        return this.f14746a.hashCode();
    }
}
