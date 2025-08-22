package kotlin.ranges;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0011\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0013\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u001a"}, d2 = {"Lkotlin/ranges/q;", "Lkotlin/ranges/r;", "", "a", "b", "", "f", "value", "isEmpty", "", "other", "equals", "", "hashCode", "", "toString", "F", "_start", "_endExclusive", "e", "()Ljava/lang/Float;", "start", "d", "endExclusive", "<init>", "(FF)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class q implements r<Float> {

    /* renamed from: a  reason: collision with root package name */
    private final float f92692a;

    /* renamed from: b  reason: collision with root package name */
    private final float f92693b;

    public q(float f10, float f11) {
        this.f92692a = f10;
        this.f92693b = f11;
    }

    private final boolean f(float f10, float f11) {
        return f10 <= f11;
    }

    public boolean a(float f10) {
        return f10 >= this.f92692a && f10 < this.f92693b;
    }

    public /* bridge */ /* synthetic */ boolean b(Comparable comparable) {
        return a(((Number) comparable).floatValue());
    }

    @NotNull
    /* renamed from: d */
    public Float k() {
        return Float.valueOf(this.f92693b);
    }

    @NotNull
    /* renamed from: e */
    public Float c() {
        return Float.valueOf(this.f92692a);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        if (!isEmpty() || !((q) obj).isEmpty()) {
            q qVar = (q) obj;
            if (!(this.f92692a == qVar.f92692a)) {
                return false;
            }
            if (!(this.f92693b == qVar.f92693b)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (Float.valueOf(this.f92692a).hashCode() * 31) + Float.valueOf(this.f92693b).hashCode();
    }

    public boolean isEmpty() {
        return this.f92692a >= this.f92693b;
    }

    @NotNull
    public String toString() {
        return this.f92692a + "..<" + this.f92693b;
    }
}
