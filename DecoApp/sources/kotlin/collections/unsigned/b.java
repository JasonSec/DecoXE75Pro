package kotlin.collections.unsigned;

import gm.l;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.OverloadResolutionByLambdaReturnType;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.a1;
import kotlin.e1;
import kotlin.internal.InlineOnly;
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

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\f\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0001H\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0010\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0001H\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012*\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012*\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012*\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012*\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a2\u0010\u001e\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a2\u0010 \u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a2\u0010\"\u001a\u00020\u0001*\u00020\n2\u0006\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a2\u0010$\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000f2\b\b\u0002\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a\u0018\u0010&\u001a\u0004\u0018\u00010\u0003*\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a\u0018\u0010(\u001a\u0004\u0018\u00010\u0007*\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a\u0018\u0010*\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a\u0018\u0010,\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001a@\u00102\u001a\u0004\u0018\u00010\u0003\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\u00002\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u000000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a@\u00104\u001a\u0004\u0018\u00010\u0007\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\u00062\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u000000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a@\u00106\u001a\u0004\u0018\u00010\u000b\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\n2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u000000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b6\u00107\u001a@\u00108\u001a\u0004\u0018\u00010\u000f\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\u000e2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u000000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b8\u00109\u001a4\u0010=\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00030:j\n\u0012\u0006\b\u0000\u0012\u00020\u0003`;H\u0007ø\u0001\u0000¢\u0006\u0004\b=\u0010>\u001a4\u0010?\u001a\u0004\u0018\u00010\u0007*\u00020\u00062\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00070:j\n\u0012\u0006\b\u0000\u0012\u00020\u0007`;H\u0007ø\u0001\u0000¢\u0006\u0004\b?\u0010@\u001a4\u0010A\u001a\u0004\u0018\u00010\u000b*\u00020\n2\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u000b0:j\n\u0012\u0006\b\u0000\u0012\u00020\u000b`;H\u0007ø\u0001\u0000¢\u0006\u0004\bA\u0010B\u001a4\u0010C\u001a\u0004\u0018\u00010\u000f*\u00020\u000e2\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u000f0:j\n\u0012\u0006\b\u0000\u0012\u00020\u000f`;H\u0007ø\u0001\u0000¢\u0006\u0004\bC\u0010D\u001a\u0018\u0010E\u001a\u0004\u0018\u00010\u0003*\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\bE\u0010'\u001a\u0018\u0010F\u001a\u0004\u0018\u00010\u0007*\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\bF\u0010)\u001a\u0018\u0010G\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\bG\u0010+\u001a\u0018\u0010H\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\bH\u0010-\u001a@\u0010I\u001a\u0004\u0018\u00010\u0003\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\u00002\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u000000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bI\u00103\u001a@\u0010J\u001a\u0004\u0018\u00010\u0007\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\u00062\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u000000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bJ\u00105\u001a@\u0010K\u001a\u0004\u0018\u00010\u000b\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\n2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u000000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bK\u00107\u001a@\u0010L\u001a\u0004\u0018\u00010\u000f\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\u000e2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u000000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bL\u00109\u001a4\u0010M\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00030:j\n\u0012\u0006\b\u0000\u0012\u00020\u0003`;H\u0007ø\u0001\u0000¢\u0006\u0004\bM\u0010>\u001a4\u0010N\u001a\u0004\u0018\u00010\u0007*\u00020\u00062\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00070:j\n\u0012\u0006\b\u0000\u0012\u00020\u0007`;H\u0007ø\u0001\u0000¢\u0006\u0004\bN\u0010@\u001a4\u0010O\u001a\u0004\u0018\u00010\u000b*\u00020\n2\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u000b0:j\n\u0012\u0006\b\u0000\u0012\u00020\u000b`;H\u0007ø\u0001\u0000¢\u0006\u0004\bO\u0010B\u001a4\u0010P\u001a\u0004\u0018\u00010\u000f*\u00020\u000e2\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u000f0:j\n\u0012\u0006\b\u0000\u0012\u00020\u000f`;H\u0007ø\u0001\u0000¢\u0006\u0004\bP\u0010D\u001a.\u0010R\u001a\u00020Q*\u00020\u00002\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020Q00H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bR\u0010S\u001a.\u0010T\u001a\u00020Q*\u00020\u00062\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020Q00H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bT\u0010U\u001a.\u0010V\u001a\u00020Q*\u00020\n2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020Q00H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bV\u0010W\u001a.\u0010/\u001a\u00020Q*\u00020\u000e2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020Q00H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b/\u0010X\u001a.\u0010Z\u001a\u00020Y*\u00020\u00002\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020Y00H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bZ\u0010[\u001a.\u0010\\\u001a\u00020Y*\u00020\u00062\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020Y00H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\\\u0010]\u001a.\u0010^\u001a\u00020Y*\u00020\n2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020Y00H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b^\u0010_\u001a.\u0010`\u001a\u00020Y*\u00020\u000e2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020Y00H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b`\u0010a\u0002\u000b\n\u0002\b\u0019\n\u0005\b20\u0001¨\u0006b"}, d2 = {"Lkotlin/q0;", "", "index", "Lkotlin/p0;", "o", "([II)I", "Lkotlin/u0;", "Lkotlin/t0;", "p", "([JI)J", "Lkotlin/m0;", "Lkotlin/l0;", "m", "([BI)B", "Lkotlin/a1;", "Lkotlin/z0;", "n", "([SI)S", "", "a", "([I)Ljava/util/List;", "c", "([J)Ljava/util/List;", "b", "([B)Ljava/util/List;", "d", "([S)Ljava/util/List;", "element", "fromIndex", "toIndex", "e", "([IIII)I", "i", "([JJII)I", "k", "([BBII)I", "g", "([SSII)I", "q", "([I)Lkotlin/p0;", "s", "([J)Lkotlin/t0;", "r", "([B)Lkotlin/l0;", "t", "([S)Lkotlin/z0;", "", "R", "Lkotlin/Function1;", "selector", "w", "([ILgm/l;)Lkotlin/p0;", "v", "([JLgm/l;)Lkotlin/t0;", "u", "([BLgm/l;)Lkotlin/l0;", "x", "([SLgm/l;)Lkotlin/z0;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "z", "([ILjava/util/Comparator;)Lkotlin/p0;", "B", "([JLjava/util/Comparator;)Lkotlin/t0;", "y", "([BLjava/util/Comparator;)Lkotlin/l0;", "A", "([SLjava/util/Comparator;)Lkotlin/z0;", "C", "E", "D", "F", "I", "H", "G", "J", "L", "N", "K", "M", "Ljava/math/BigDecimal;", "P", "([ILgm/l;)Ljava/math/BigDecimal;", "Q", "([JLgm/l;)Ljava/math/BigDecimal;", "O", "([BLgm/l;)Ljava/math/BigDecimal;", "([SLgm/l;)Ljava/math/BigDecimal;", "Ljava/math/BigInteger;", "T", "([ILgm/l;)Ljava/math/BigInteger;", "U", "([JLgm/l;)Ljava/math/BigInteger;", "S", "([BLgm/l;)Ljava/math/BigInteger;", "V", "([SLgm/l;)Ljava/math/BigInteger;", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, pn = "kotlin.collections", xs = "kotlin/collections/unsigned/UArraysKt")
class b {

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u001b\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\rJ\u001a\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0012\u001a\u00020\n8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\u0013"}, d2 = {"kotlin/collections/unsigned/b$a", "Lkotlin/collections/b;", "Lkotlin/p0;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "isEmpty", "element", "c", "(I)Z", "", "index", "d", "(I)I", "f", "k", "b", "()I", "size", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a extends kotlin.collections.b<p0> implements RandomAccess {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f92337b;

        a(int[] iArr) {
            this.f92337b = iArr;
        }

        public int b() {
            return q0.u(this.f92337b);
        }

        public boolean c(int i10) {
            return q0.m(this.f92337b, i10);
        }

        public final /* bridge */ boolean contains(Object obj) {
            if (!(obj instanceof p0)) {
                return false;
            }
            return c(((p0) obj).m0());
        }

        public int d(int i10) {
            return q0.s(this.f92337b, i10);
        }

        public int f(int i10) {
            return ArraysKt___ArraysKt.hg(this.f92337b, i10);
        }

        public /* bridge */ /* synthetic */ Object get(int i10) {
            return p0.c(d(i10));
        }

        public final /* bridge */ int indexOf(Object obj) {
            if (!(obj instanceof p0)) {
                return -1;
            }
            return f(((p0) obj).m0());
        }

        public boolean isEmpty() {
            return q0.E(this.f92337b);
        }

        public int k(int i10) {
            return ArraysKt___ArraysKt.li(this.f92337b, i10);
        }

        public final /* bridge */ int lastIndexOf(Object obj) {
            if (!(obj instanceof p0)) {
                return -1;
            }
            return k(((p0) obj).m0());
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u001b\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\n8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012ø\u0001\u0000\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\u0014"}, d2 = {"kotlin/collections/unsigned/b$b", "Lkotlin/collections/b;", "Lkotlin/t0;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "isEmpty", "element", "c", "(J)Z", "", "index", "d", "(I)J", "f", "(J)I", "k", "b", "()I", "size", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    /* renamed from: kotlin.collections.unsigned.b$b  reason: collision with other inner class name */
    public static final class C0571b extends kotlin.collections.b<t0> implements RandomAccess {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long[] f92338b;

        C0571b(long[] jArr) {
            this.f92338b = jArr;
        }

        public int b() {
            return u0.u(this.f92338b);
        }

        public boolean c(long j10) {
            return u0.m(this.f92338b, j10);
        }

        public final /* bridge */ boolean contains(Object obj) {
            if (!(obj instanceof t0)) {
                return false;
            }
            return c(((t0) obj).m0());
        }

        public long d(int i10) {
            return u0.s(this.f92338b, i10);
        }

        public int f(long j10) {
            return ArraysKt___ArraysKt.ig(this.f92338b, j10);
        }

        public /* bridge */ /* synthetic */ Object get(int i10) {
            return t0.c(d(i10));
        }

        public final /* bridge */ int indexOf(Object obj) {
            if (!(obj instanceof t0)) {
                return -1;
            }
            return f(((t0) obj).m0());
        }

        public boolean isEmpty() {
            return u0.E(this.f92338b);
        }

        public int k(long j10) {
            return ArraysKt___ArraysKt.mi(this.f92338b, j10);
        }

        public final /* bridge */ int lastIndexOf(Object obj) {
            if (!(obj instanceof t0)) {
                return -1;
            }
            return k(((t0) obj).m0());
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u001b\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\n8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012ø\u0001\u0000\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\u0014"}, d2 = {"kotlin/collections/unsigned/b$c", "Lkotlin/collections/b;", "Lkotlin/l0;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "isEmpty", "element", "c", "(B)Z", "", "index", "d", "(I)B", "f", "(B)I", "k", "b", "()I", "size", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class c extends kotlin.collections.b<l0> implements RandomAccess {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ byte[] f92339b;

        c(byte[] bArr) {
            this.f92339b = bArr;
        }

        public int b() {
            return m0.u(this.f92339b);
        }

        public boolean c(byte b10) {
            return m0.m(this.f92339b, b10);
        }

        public final /* bridge */ boolean contains(Object obj) {
            if (!(obj instanceof l0)) {
                return false;
            }
            return c(((l0) obj).k0());
        }

        public byte d(int i10) {
            return m0.s(this.f92339b, i10);
        }

        public int f(byte b10) {
            return ArraysKt___ArraysKt.dg(this.f92339b, b10);
        }

        public /* bridge */ /* synthetic */ Object get(int i10) {
            return l0.c(d(i10));
        }

        public final /* bridge */ int indexOf(Object obj) {
            if (!(obj instanceof l0)) {
                return -1;
            }
            return f(((l0) obj).k0());
        }

        public boolean isEmpty() {
            return m0.E(this.f92339b);
        }

        public int k(byte b10) {
            return ArraysKt___ArraysKt.hi(this.f92339b, b10);
        }

        public final /* bridge */ int lastIndexOf(Object obj) {
            if (!(obj instanceof l0)) {
                return -1;
            }
            return k(((l0) obj).k0());
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u001b\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\n8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012ø\u0001\u0000\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\u0014"}, d2 = {"kotlin/collections/unsigned/b$d", "Lkotlin/collections/b;", "Lkotlin/z0;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "isEmpty", "element", "c", "(S)Z", "", "index", "d", "(I)S", "f", "(S)I", "k", "b", "()I", "size", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class d extends kotlin.collections.b<z0> implements RandomAccess {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ short[] f92340b;

        d(short[] sArr) {
            this.f92340b = sArr;
        }

        public int b() {
            return a1.u(this.f92340b);
        }

        public boolean c(short s10) {
            return a1.m(this.f92340b, s10);
        }

        public final /* bridge */ boolean contains(Object obj) {
            if (!(obj instanceof z0)) {
                return false;
            }
            return c(((z0) obj).k0());
        }

        public short d(int i10) {
            return a1.s(this.f92340b, i10);
        }

        public int f(short s10) {
            return ArraysKt___ArraysKt.kg(this.f92340b, s10);
        }

        public /* bridge */ /* synthetic */ Object get(int i10) {
            return z0.c(d(i10));
        }

        public final /* bridge */ int indexOf(Object obj) {
            if (!(obj instanceof z0)) {
                return -1;
            }
            return f(((z0) obj).k0());
        }

        public boolean isEmpty() {
            return a1.E(this.f92340b);
        }

        public int k(short s10) {
            return ArraysKt___ArraysKt.oi(this.f92340b, s10);
        }

        public final /* bridge */ int lastIndexOf(Object obj) {
            if (!(obj instanceof z0)) {
                return -1;
            }
            return k(((z0) obj).k0());
        }
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ z0 A(short[] sArr, Comparator comparator) {
        f0.p(sArr, "$this$maxWith");
        f0.p(comparator, "comparator");
        return UArraysKt___UArraysKt.M6(sArr, comparator);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ t0 B(long[] jArr, Comparator comparator) {
        f0.p(jArr, "$this$maxWith");
        f0.p(comparator, "comparator");
        return UArraysKt___UArraysKt.N6(jArr, comparator);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use minByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minByOrNull(selector)", imports = {}))
    @InlineOnly
    private static final /* synthetic */ <R extends Comparable<? super R>> l0 G(byte[] bArr, l<? super l0, ? extends R> lVar) {
        f0.p(bArr, "$this$minBy");
        f0.p(lVar, "selector");
        if (m0.E(bArr)) {
            return null;
        }
        byte s10 = m0.s(bArr, 0);
        int Re = ArraysKt___ArraysKt.Re(bArr);
        if (Re != 0) {
            Comparable comparable = (Comparable) lVar.invoke(l0.c(s10));
            kotlin.collections.m0 p10 = new kotlin.ranges.l(1, Re).iterator();
            while (p10.hasNext()) {
                byte s11 = m0.s(bArr, p10.b());
                Comparable comparable2 = (Comparable) lVar.invoke(l0.c(s11));
                if (comparable.compareTo(comparable2) > 0) {
                    s10 = s11;
                    comparable = comparable2;
                }
            }
        }
        return l0.c(s10);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use minByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minByOrNull(selector)", imports = {}))
    @InlineOnly
    private static final /* synthetic */ <R extends Comparable<? super R>> t0 H(long[] jArr, l<? super t0, ? extends R> lVar) {
        f0.p(jArr, "$this$minBy");
        f0.p(lVar, "selector");
        if (u0.E(jArr)) {
            return null;
        }
        long s10 = u0.s(jArr, 0);
        int We = ArraysKt___ArraysKt.We(jArr);
        if (We != 0) {
            Comparable comparable = (Comparable) lVar.invoke(t0.c(s10));
            kotlin.collections.m0 p10 = new kotlin.ranges.l(1, We).iterator();
            while (p10.hasNext()) {
                long s11 = u0.s(jArr, p10.b());
                Comparable comparable2 = (Comparable) lVar.invoke(t0.c(s11));
                if (comparable.compareTo(comparable2) > 0) {
                    s10 = s11;
                    comparable = comparable2;
                }
            }
        }
        return t0.c(s10);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use minByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minByOrNull(selector)", imports = {}))
    @InlineOnly
    private static final /* synthetic */ <R extends Comparable<? super R>> p0 I(int[] iArr, l<? super p0, ? extends R> lVar) {
        f0.p(iArr, "$this$minBy");
        f0.p(lVar, "selector");
        if (q0.E(iArr)) {
            return null;
        }
        int s10 = q0.s(iArr, 0);
        int Ve = ArraysKt___ArraysKt.Ve(iArr);
        if (Ve != 0) {
            Comparable comparable = (Comparable) lVar.invoke(p0.c(s10));
            kotlin.collections.m0 p10 = new kotlin.ranges.l(1, Ve).iterator();
            while (p10.hasNext()) {
                int s11 = q0.s(iArr, p10.b());
                Comparable comparable2 = (Comparable) lVar.invoke(p0.c(s11));
                if (comparable.compareTo(comparable2) > 0) {
                    s10 = s11;
                    comparable = comparable2;
                }
            }
        }
        return p0.c(s10);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use minByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minByOrNull(selector)", imports = {}))
    @InlineOnly
    private static final /* synthetic */ <R extends Comparable<? super R>> z0 J(short[] sArr, l<? super z0, ? extends R> lVar) {
        f0.p(sArr, "$this$minBy");
        f0.p(lVar, "selector");
        if (a1.E(sArr)) {
            return null;
        }
        short s10 = a1.s(sArr, 0);
        int Ye = ArraysKt___ArraysKt.Ye(sArr);
        if (Ye != 0) {
            Comparable comparable = (Comparable) lVar.invoke(z0.c(s10));
            kotlin.collections.m0 p10 = new kotlin.ranges.l(1, Ye).iterator();
            while (p10.hasNext()) {
                short s11 = a1.s(sArr, p10.b());
                Comparable comparable2 = (Comparable) lVar.invoke(z0.c(s11));
                if (comparable.compareTo(comparable2) > 0) {
                    s10 = s11;
                    comparable = comparable2;
                }
            }
        }
        return z0.c(s10);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use minWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ l0 K(byte[] bArr, Comparator comparator) {
        f0.p(bArr, "$this$minWith");
        f0.p(comparator, "comparator");
        return UArraysKt___UArraysKt.O7(bArr, comparator);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use minWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ p0 L(int[] iArr, Comparator comparator) {
        f0.p(iArr, "$this$minWith");
        f0.p(comparator, "comparator");
        return UArraysKt___UArraysKt.P7(iArr, comparator);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use minWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ z0 M(short[] sArr, Comparator comparator) {
        f0.p(sArr, "$this$minWith");
        f0.p(comparator, "comparator");
        return UArraysKt___UArraysKt.Q7(sArr, comparator);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use minWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ t0 N(long[] jArr, Comparator comparator) {
        f0.p(jArr, "$this$minWith");
        f0.p(comparator, "comparator");
        return UArraysKt___UArraysKt.R7(jArr, comparator);
    }

    @ExperimentalUnsignedTypes
    @OverloadResolutionByLambdaReturnType
    @SinceKotlin(version = "1.4")
    @InlineOnly
    @JvmName(name = "sumOfBigDecimal")
    private static final BigDecimal O(byte[] bArr, l<? super l0, ? extends BigDecimal> lVar) {
        f0.p(bArr, "$this$sumOf");
        f0.p(lVar, "selector");
        BigDecimal valueOf = BigDecimal.valueOf(0);
        f0.o(valueOf, "valueOf(this.toLong())");
        int u10 = m0.u(bArr);
        for (int i10 = 0; i10 < u10; i10++) {
            valueOf = valueOf.add((BigDecimal) lVar.invoke(l0.c(m0.s(bArr, i10))));
            f0.o(valueOf, "this.add(other)");
        }
        return valueOf;
    }

    @ExperimentalUnsignedTypes
    @OverloadResolutionByLambdaReturnType
    @SinceKotlin(version = "1.4")
    @InlineOnly
    @JvmName(name = "sumOfBigDecimal")
    private static final BigDecimal P(int[] iArr, l<? super p0, ? extends BigDecimal> lVar) {
        f0.p(iArr, "$this$sumOf");
        f0.p(lVar, "selector");
        BigDecimal valueOf = BigDecimal.valueOf(0);
        f0.o(valueOf, "valueOf(this.toLong())");
        int u10 = q0.u(iArr);
        for (int i10 = 0; i10 < u10; i10++) {
            valueOf = valueOf.add((BigDecimal) lVar.invoke(p0.c(q0.s(iArr, i10))));
            f0.o(valueOf, "this.add(other)");
        }
        return valueOf;
    }

    @ExperimentalUnsignedTypes
    @OverloadResolutionByLambdaReturnType
    @SinceKotlin(version = "1.4")
    @InlineOnly
    @JvmName(name = "sumOfBigDecimal")
    private static final BigDecimal Q(long[] jArr, l<? super t0, ? extends BigDecimal> lVar) {
        f0.p(jArr, "$this$sumOf");
        f0.p(lVar, "selector");
        BigDecimal valueOf = BigDecimal.valueOf(0);
        f0.o(valueOf, "valueOf(this.toLong())");
        int u10 = u0.u(jArr);
        for (int i10 = 0; i10 < u10; i10++) {
            valueOf = valueOf.add((BigDecimal) lVar.invoke(t0.c(u0.s(jArr, i10))));
            f0.o(valueOf, "this.add(other)");
        }
        return valueOf;
    }

    @ExperimentalUnsignedTypes
    @OverloadResolutionByLambdaReturnType
    @SinceKotlin(version = "1.4")
    @InlineOnly
    @JvmName(name = "sumOfBigDecimal")
    private static final BigDecimal R(short[] sArr, l<? super z0, ? extends BigDecimal> lVar) {
        f0.p(sArr, "$this$sumOf");
        f0.p(lVar, "selector");
        BigDecimal valueOf = BigDecimal.valueOf(0);
        f0.o(valueOf, "valueOf(this.toLong())");
        int u10 = a1.u(sArr);
        for (int i10 = 0; i10 < u10; i10++) {
            valueOf = valueOf.add((BigDecimal) lVar.invoke(z0.c(a1.s(sArr, i10))));
            f0.o(valueOf, "this.add(other)");
        }
        return valueOf;
    }

    @ExperimentalUnsignedTypes
    @OverloadResolutionByLambdaReturnType
    @SinceKotlin(version = "1.4")
    @InlineOnly
    @JvmName(name = "sumOfBigInteger")
    private static final BigInteger S(byte[] bArr, l<? super l0, ? extends BigInteger> lVar) {
        f0.p(bArr, "$this$sumOf");
        f0.p(lVar, "selector");
        BigInteger valueOf = BigInteger.valueOf(0);
        f0.o(valueOf, "valueOf(this.toLong())");
        int u10 = m0.u(bArr);
        for (int i10 = 0; i10 < u10; i10++) {
            valueOf = valueOf.add((BigInteger) lVar.invoke(l0.c(m0.s(bArr, i10))));
            f0.o(valueOf, "this.add(other)");
        }
        return valueOf;
    }

    @ExperimentalUnsignedTypes
    @OverloadResolutionByLambdaReturnType
    @SinceKotlin(version = "1.4")
    @InlineOnly
    @JvmName(name = "sumOfBigInteger")
    private static final BigInteger T(int[] iArr, l<? super p0, ? extends BigInteger> lVar) {
        f0.p(iArr, "$this$sumOf");
        f0.p(lVar, "selector");
        BigInteger valueOf = BigInteger.valueOf(0);
        f0.o(valueOf, "valueOf(this.toLong())");
        int u10 = q0.u(iArr);
        for (int i10 = 0; i10 < u10; i10++) {
            valueOf = valueOf.add((BigInteger) lVar.invoke(p0.c(q0.s(iArr, i10))));
            f0.o(valueOf, "this.add(other)");
        }
        return valueOf;
    }

    @ExperimentalUnsignedTypes
    @OverloadResolutionByLambdaReturnType
    @SinceKotlin(version = "1.4")
    @InlineOnly
    @JvmName(name = "sumOfBigInteger")
    private static final BigInteger U(long[] jArr, l<? super t0, ? extends BigInteger> lVar) {
        f0.p(jArr, "$this$sumOf");
        f0.p(lVar, "selector");
        BigInteger valueOf = BigInteger.valueOf(0);
        f0.o(valueOf, "valueOf(this.toLong())");
        int u10 = u0.u(jArr);
        for (int i10 = 0; i10 < u10; i10++) {
            valueOf = valueOf.add((BigInteger) lVar.invoke(t0.c(u0.s(jArr, i10))));
            f0.o(valueOf, "this.add(other)");
        }
        return valueOf;
    }

    @ExperimentalUnsignedTypes
    @OverloadResolutionByLambdaReturnType
    @SinceKotlin(version = "1.4")
    @InlineOnly
    @JvmName(name = "sumOfBigInteger")
    private static final BigInteger V(short[] sArr, l<? super z0, ? extends BigInteger> lVar) {
        f0.p(sArr, "$this$sumOf");
        f0.p(lVar, "selector");
        BigInteger valueOf = BigInteger.valueOf(0);
        f0.o(valueOf, "valueOf(this.toLong())");
        int u10 = a1.u(sArr);
        for (int i10 = 0; i10 < u10; i10++) {
            valueOf = valueOf.add((BigInteger) lVar.invoke(z0.c(a1.s(sArr, i10))));
            f0.o(valueOf, "this.add(other)");
        }
        return valueOf;
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final List<p0> a(@NotNull int[] iArr) {
        f0.p(iArr, "$this$asList");
        return new a(iArr);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final List<l0> b(@NotNull byte[] bArr) {
        f0.p(bArr, "$this$asList");
        return new c(bArr);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final List<t0> c(@NotNull long[] jArr) {
        f0.p(jArr, "$this$asList");
        return new C0571b(jArr);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final List<z0> d(@NotNull short[] sArr) {
        f0.p(sArr, "$this$asList");
        return new d(sArr);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    public static final int e(@NotNull int[] iArr, int i10, int i11, int i12) {
        f0.p(iArr, "$this$binarySearch");
        kotlin.collections.b.f92281a.d(i11, i12, q0.u(iArr));
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int c10 = e1.c(iArr[i14], i10);
            if (c10 < 0) {
                i11 = i14 + 1;
            } else if (c10 <= 0) {
                return i14;
            } else {
                i13 = i14 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static /* synthetic */ int f(int[] iArr, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = q0.u(iArr);
        }
        return e(iArr, i10, i11, i12);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    public static final int g(@NotNull short[] sArr, short s10, int i10, int i11) {
        f0.p(sArr, "$this$binarySearch");
        kotlin.collections.b.f92281a.d(i10, i11, a1.u(sArr));
        short s11 = s10 & z0.f92958d;
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int c10 = e1.c(sArr[i13], s11);
            if (c10 < 0) {
                i10 = i13 + 1;
            } else if (c10 <= 0) {
                return i13;
            } else {
                i12 = i13 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static /* synthetic */ int h(short[] sArr, short s10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = a1.u(sArr);
        }
        return g(sArr, s10, i10, i11);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    public static final int i(@NotNull long[] jArr, long j10, int i10, int i11) {
        f0.p(jArr, "$this$binarySearch");
        kotlin.collections.b.f92281a.d(i10, i11, u0.u(jArr));
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int g10 = e1.g(jArr[i13], j10);
            if (g10 < 0) {
                i10 = i13 + 1;
            } else if (g10 <= 0) {
                return i13;
            } else {
                i12 = i13 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static /* synthetic */ int j(long[] jArr, long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = u0.u(jArr);
        }
        return i(jArr, j10, i10, i11);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    public static final int k(@NotNull byte[] bArr, byte b10, int i10, int i11) {
        f0.p(bArr, "$this$binarySearch");
        kotlin.collections.b.f92281a.d(i10, i11, m0.u(bArr));
        byte b11 = b10 & 255;
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int c10 = e1.c(bArr[i13], b11);
            if (c10 < 0) {
                i10 = i13 + 1;
            } else if (c10 <= 0) {
                return i13;
            } else {
                i12 = i13 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static /* synthetic */ int l(byte[] bArr, byte b10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = m0.u(bArr);
        }
        return k(bArr, b10, i10, i11);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final byte m(byte[] bArr, int i10) {
        f0.p(bArr, "$this$elementAt");
        return m0.s(bArr, i10);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final short n(short[] sArr, int i10) {
        f0.p(sArr, "$this$elementAt");
        return a1.s(sArr, i10);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final int o(int[] iArr, int i10) {
        f0.p(iArr, "$this$elementAt");
        return q0.s(iArr, i10);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final long p(long[] jArr, int i10) {
        f0.p(jArr, "$this$elementAt");
        return u0.s(jArr, i10);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use maxByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxByOrNull(selector)", imports = {}))
    @InlineOnly
    private static final /* synthetic */ <R extends Comparable<? super R>> l0 u(byte[] bArr, l<? super l0, ? extends R> lVar) {
        f0.p(bArr, "$this$maxBy");
        f0.p(lVar, "selector");
        if (m0.E(bArr)) {
            return null;
        }
        byte s10 = m0.s(bArr, 0);
        int Re = ArraysKt___ArraysKt.Re(bArr);
        if (Re != 0) {
            Comparable comparable = (Comparable) lVar.invoke(l0.c(s10));
            kotlin.collections.m0 p10 = new kotlin.ranges.l(1, Re).iterator();
            while (p10.hasNext()) {
                byte s11 = m0.s(bArr, p10.b());
                Comparable comparable2 = (Comparable) lVar.invoke(l0.c(s11));
                if (comparable.compareTo(comparable2) < 0) {
                    s10 = s11;
                    comparable = comparable2;
                }
            }
        }
        return l0.c(s10);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use maxByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxByOrNull(selector)", imports = {}))
    @InlineOnly
    private static final /* synthetic */ <R extends Comparable<? super R>> t0 v(long[] jArr, l<? super t0, ? extends R> lVar) {
        f0.p(jArr, "$this$maxBy");
        f0.p(lVar, "selector");
        if (u0.E(jArr)) {
            return null;
        }
        long s10 = u0.s(jArr, 0);
        int We = ArraysKt___ArraysKt.We(jArr);
        if (We != 0) {
            Comparable comparable = (Comparable) lVar.invoke(t0.c(s10));
            kotlin.collections.m0 p10 = new kotlin.ranges.l(1, We).iterator();
            while (p10.hasNext()) {
                long s11 = u0.s(jArr, p10.b());
                Comparable comparable2 = (Comparable) lVar.invoke(t0.c(s11));
                if (comparable.compareTo(comparable2) < 0) {
                    s10 = s11;
                    comparable = comparable2;
                }
            }
        }
        return t0.c(s10);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use maxByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxByOrNull(selector)", imports = {}))
    @InlineOnly
    private static final /* synthetic */ <R extends Comparable<? super R>> p0 w(int[] iArr, l<? super p0, ? extends R> lVar) {
        f0.p(iArr, "$this$maxBy");
        f0.p(lVar, "selector");
        if (q0.E(iArr)) {
            return null;
        }
        int s10 = q0.s(iArr, 0);
        int Ve = ArraysKt___ArraysKt.Ve(iArr);
        if (Ve != 0) {
            Comparable comparable = (Comparable) lVar.invoke(p0.c(s10));
            kotlin.collections.m0 p10 = new kotlin.ranges.l(1, Ve).iterator();
            while (p10.hasNext()) {
                int s11 = q0.s(iArr, p10.b());
                Comparable comparable2 = (Comparable) lVar.invoke(p0.c(s11));
                if (comparable.compareTo(comparable2) < 0) {
                    s10 = s11;
                    comparable = comparable2;
                }
            }
        }
        return p0.c(s10);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use maxByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxByOrNull(selector)", imports = {}))
    @InlineOnly
    private static final /* synthetic */ <R extends Comparable<? super R>> z0 x(short[] sArr, l<? super z0, ? extends R> lVar) {
        f0.p(sArr, "$this$maxBy");
        f0.p(lVar, "selector");
        if (a1.E(sArr)) {
            return null;
        }
        short s10 = a1.s(sArr, 0);
        int Ye = ArraysKt___ArraysKt.Ye(sArr);
        if (Ye != 0) {
            Comparable comparable = (Comparable) lVar.invoke(z0.c(s10));
            kotlin.collections.m0 p10 = new kotlin.ranges.l(1, Ye).iterator();
            while (p10.hasNext()) {
                short s11 = a1.s(sArr, p10.b());
                Comparable comparable2 = (Comparable) lVar.invoke(z0.c(s11));
                if (comparable.compareTo(comparable2) < 0) {
                    s10 = s11;
                    comparable = comparable2;
                }
            }
        }
        return z0.c(s10);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ l0 y(byte[] bArr, Comparator comparator) {
        f0.p(bArr, "$this$maxWith");
        f0.p(comparator, "comparator");
        return UArraysKt___UArraysKt.K6(bArr, comparator);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ p0 z(int[] iArr, Comparator comparator) {
        f0.p(iArr, "$this$maxWith");
        f0.p(comparator, "comparator");
        return UArraysKt___UArraysKt.L6(iArr, comparator);
    }
}
