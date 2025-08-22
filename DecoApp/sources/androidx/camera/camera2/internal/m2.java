package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import android.util.Rational;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.core.g0;

@RequiresApi(21)
class m2 implements g0 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f3285a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final b0 f3286b;
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private int f3287c;

    m2(b0 b0Var, int i10) {
        this.f3286b = b0Var;
        this.f3287c = i10;
    }

    public int a() {
        int i10;
        synchronized (this.f3285a) {
            i10 = this.f3287c;
        }
        return i10;
    }

    @NonNull
    public Rational b() {
        return !c() ? Rational.ZERO : (Rational) this.f3286b.a(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
    }

    public boolean c() {
        Range range = (Range) this.f3286b.a(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
        return (range == null || ((Integer) range.getLower()).intValue() == 0 || ((Integer) range.getUpper()).intValue() == 0) ? false : true;
    }

    @NonNull
    public Range<Integer> d() {
        return (Range) this.f3286b.a(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
    }

    /* access modifiers changed from: package-private */
    public void e(int i10) {
        synchronized (this.f3285a) {
            this.f3287c = i10;
        }
    }
}
