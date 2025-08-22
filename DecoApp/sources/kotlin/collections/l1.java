package kotlin.collections;

import java.util.Collection;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.a1;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import kotlin.l0;
import kotlin.m0;
import kotlin.p0;
import kotlin.q0;
import kotlin.t0;
import kotlin.u0;
import kotlin.z0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0007\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001c\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001c\u0010\u000b\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\t0\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\u000f\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\r0\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001c\u0010\u0012\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001c\u0010\u0014\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\t0\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001c\u0010\u0016\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00010\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0013\u001a\u001c\u0010\u0017\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\r0\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0013\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"", "Lkotlin/l0;", "Lkotlin/m0;", "e", "(Ljava/util/Collection;)[B", "Lkotlin/p0;", "Lkotlin/q0;", "f", "(Ljava/util/Collection;)[I", "Lkotlin/t0;", "Lkotlin/u0;", "g", "(Ljava/util/Collection;)[J", "Lkotlin/z0;", "Lkotlin/a1;", "h", "(Ljava/util/Collection;)[S", "", "b", "(Ljava/lang/Iterable;)I", "c", "(Ljava/lang/Iterable;)J", "a", "d", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/collections/UCollectionsKt")
class l1 {
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    @JvmName(name = "sumOfUByte")
    public static final int a(@NotNull Iterable<l0> iterable) {
        f0.p(iterable, "<this>");
        int i10 = 0;
        for (l0 k02 : iterable) {
            i10 = p0.l(i10 + p0.l(k02.k0() & 255));
        }
        return i10;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    @JvmName(name = "sumOfUInt")
    public static final int b(@NotNull Iterable<p0> iterable) {
        f0.p(iterable, "<this>");
        int i10 = 0;
        for (p0 m02 : iterable) {
            i10 = p0.l(i10 + m02.m0());
        }
        return i10;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    @JvmName(name = "sumOfULong")
    public static final long c(@NotNull Iterable<t0> iterable) {
        f0.p(iterable, "<this>");
        long j10 = 0;
        for (t0 m02 : iterable) {
            j10 = t0.l(j10 + m02.m0());
        }
        return j10;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    @JvmName(name = "sumOfUShort")
    public static final int d(@NotNull Iterable<z0> iterable) {
        f0.p(iterable, "<this>");
        int i10 = 0;
        for (z0 k02 : iterable) {
            i10 = p0.l(i10 + p0.l(k02.k0() & z0.f92958d));
        }
        return i10;
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final byte[] e(@NotNull Collection<l0> collection) {
        f0.p(collection, "<this>");
        byte[] d10 = m0.d(collection.size());
        int i10 = 0;
        for (l0 k02 : collection) {
            m0.H(d10, i10, k02.k0());
            i10++;
        }
        return d10;
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final int[] f(@NotNull Collection<p0> collection) {
        f0.p(collection, "<this>");
        int[] d10 = q0.d(collection.size());
        int i10 = 0;
        for (p0 m02 : collection) {
            q0.H(d10, i10, m02.m0());
            i10++;
        }
        return d10;
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final long[] g(@NotNull Collection<t0> collection) {
        f0.p(collection, "<this>");
        long[] d10 = u0.d(collection.size());
        int i10 = 0;
        for (t0 m02 : collection) {
            u0.H(d10, i10, m02.m0());
            i10++;
        }
        return d10;
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final short[] h(@NotNull Collection<z0> collection) {
        f0.p(collection, "<this>");
        short[] d10 = a1.d(collection.size());
        int i10 = 0;
        for (z0 k02 : collection) {
            a1.H(d10, i10, k02.k0());
            i10++;
        }
        return d10;
    }
}
