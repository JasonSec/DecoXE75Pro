package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\rR\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\b¨\u0006\u0014"}, d2 = {"Lkotlin/ranges/b;", "Lkotlin/collections/r;", "", "hasNext", "", "b", "", "a", "I", "c", "()I", "step", "finalElement", "Z", "d", "next", "first", "last", "<init>", "(CCI)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class b extends r {

    /* renamed from: a  reason: collision with root package name */
    private final int f92656a;

    /* renamed from: b  reason: collision with root package name */
    private final int f92657b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f92658c;

    /* renamed from: d  reason: collision with root package name */
    private int f92659d;

    public b(char c10, char c11, int i10) {
        this.f92656a = i10;
        this.f92657b = c11;
        boolean z10 = true;
        if (i10 <= 0 ? f0.t(c10, c11) < 0 : f0.t(c10, c11) > 0) {
            z10 = false;
        }
        this.f92658c = z10;
        this.f92659d = !z10 ? c11 : c10;
    }

    public char b() {
        int i10 = this.f92659d;
        if (i10 != this.f92657b) {
            this.f92659d = this.f92656a + i10;
        } else if (this.f92658c) {
            this.f92658c = false;
        } else {
            throw new NoSuchElementException();
        }
        return (char) i10;
    }

    public final int c() {
        return this.f92656a;
    }

    public boolean hasNext() {
        return this.f92658c;
    }
}
