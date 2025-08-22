package kotlin.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.a1;
import kotlin.internal.InlineOnly;
import kotlin.j0;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import kotlin.m0;
import kotlin.q0;
import kotlin.u0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001aI\u0010\u0007\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0005*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\n\u001a\u00020\t*\b\u0012\u0002\b\u0003\u0018\u00010\u0001H\b\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a=\u0010\u000f\u001a\u00028\u0001\"\u0010\b\u0000\u0010\f*\u0006\u0012\u0002\b\u00030\u0001*\u00028\u0001\"\u0004\b\u0001\u0010\u0005*\u00028\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0012\u001a\u00020\t\"\u0004\b\u0000\u0010\u0000*\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u00012\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0000*\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a?\u0010\u001d\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\n\u0010\u0019\u001a\u00060\u0017j\u0002`\u00182\u0010\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u0002\u0007\n\u0005\b20\u0001¨\u0006\u001f"}, d2 = {"T", "", "", "j", "([[Ljava/lang/Object;)Ljava/util/List;", "R", "Lkotlin/Pair;", "m", "([Lkotlin/Pair;)Lkotlin/Pair;", "", "l", "([Ljava/lang/Object;)Z", "C", "Lkotlin/Function0;", "defaultValue", "k", "([Ljava/lang/Object;Lgm/a;)Ljava/lang/Object;", "other", "g", "([Ljava/lang/Object;[Ljava/lang/Object;)Z", "", "h", "([Ljava/lang/Object;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "result", "", "processed", "Lkotlin/d1;", "i", "([Ljava/lang/Object;Ljava/lang/StringBuilder;Ljava/util/List;)V", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/collections/ArraysKt")
class l extends k {
    @SinceKotlin(version = "1.3")
    @PublishedApi
    @JvmName(name = "contentDeepEquals")
    public static final <T> boolean g(@Nullable T[] tArr, @Nullable T[] tArr2) {
        if (tArr == tArr2) {
            return true;
        }
        if (tArr == null || tArr2 == null || tArr.length != tArr2.length) {
            return false;
        }
        int length = tArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            T t10 = tArr[i10];
            T t11 = tArr2[i10];
            if (t10 != t11) {
                if (t10 == null || t11 == null) {
                    return false;
                }
                if (!(t10 instanceof Object[]) || !(t11 instanceof Object[])) {
                    if (!(t10 instanceof byte[]) || !(t11 instanceof byte[])) {
                        if (!(t10 instanceof short[]) || !(t11 instanceof short[])) {
                            if (!(t10 instanceof int[]) || !(t11 instanceof int[])) {
                                if (!(t10 instanceof long[]) || !(t11 instanceof long[])) {
                                    if (!(t10 instanceof float[]) || !(t11 instanceof float[])) {
                                        if (!(t10 instanceof double[]) || !(t11 instanceof double[])) {
                                            if (!(t10 instanceof char[]) || !(t11 instanceof char[])) {
                                                if (!(t10 instanceof boolean[]) || !(t11 instanceof boolean[])) {
                                                    if (!(t10 instanceof m0) || !(t11 instanceof m0)) {
                                                        if (!(t10 instanceof a1) || !(t11 instanceof a1)) {
                                                            if (!(t10 instanceof q0) || !(t11 instanceof q0)) {
                                                                if (!(t10 instanceof u0) || !(t11 instanceof u0)) {
                                                                    if (!f0.g(t10, t11)) {
                                                                        return false;
                                                                    }
                                                                } else if (!UArraysKt___UArraysKt.X0(((u0) t10).K(), ((u0) t11).K())) {
                                                                    return false;
                                                                }
                                                            } else if (!UArraysKt___UArraysKt.T0(((q0) t10).K(), ((q0) t11).K())) {
                                                                return false;
                                                            }
                                                        } else if (!UArraysKt___UArraysKt.S0(((a1) t10).K(), ((a1) t11).K())) {
                                                            return false;
                                                        }
                                                    } else if (!UArraysKt___UArraysKt.V0(((m0) t10).K(), ((m0) t11).K())) {
                                                        return false;
                                                    }
                                                } else if (!Arrays.equals((boolean[]) t10, (boolean[]) t11)) {
                                                    return false;
                                                }
                                            } else if (!Arrays.equals((char[]) t10, (char[]) t11)) {
                                                return false;
                                            }
                                        } else if (!Arrays.equals((double[]) t10, (double[]) t11)) {
                                            return false;
                                        }
                                    } else if (!Arrays.equals((float[]) t10, (float[]) t11)) {
                                        return false;
                                    }
                                } else if (!Arrays.equals((long[]) t10, (long[]) t11)) {
                                    return false;
                                }
                            } else if (!Arrays.equals((int[]) t10, (int[]) t11)) {
                                return false;
                            }
                        } else if (!Arrays.equals((short[]) t10, (short[]) t11)) {
                            return false;
                        }
                    } else if (!Arrays.equals((byte[]) t10, (byte[]) t11)) {
                        return false;
                    }
                } else if (!g((Object[]) t10, (Object[]) t11)) {
                    return false;
                }
            }
        }
        return true;
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @NotNull
    @JvmName(name = "contentDeepToString")
    public static final <T> String h(@Nullable T[] tArr) {
        if (tArr == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder((u.B(tArr.length, 429496729) * 5) + 2);
        i(tArr, sb2, new ArrayList());
        String sb3 = sb2.toString();
        f0.o(sb3, "StringBuilder(capacity).…builderAction).toString()");
        return sb3;
    }

    private static final <T> void i(T[] tArr, StringBuilder sb2, List<Object[]> list) {
        String j12;
        if (list.contains(tArr)) {
            sb2.append("[...]");
            return;
        }
        list.add(tArr);
        sb2.append('[');
        int length = tArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 != 0) {
                sb2.append(", ");
            }
            T t10 = tArr[i10];
            if (t10 == null) {
                j12 = "null";
            } else if (t10 instanceof Object[]) {
                i((Object[]) t10, sb2, list);
            } else {
                if (t10 instanceof byte[]) {
                    j12 = Arrays.toString((byte[]) t10);
                } else if (t10 instanceof short[]) {
                    j12 = Arrays.toString((short[]) t10);
                } else if (t10 instanceof int[]) {
                    j12 = Arrays.toString((int[]) t10);
                } else if (t10 instanceof long[]) {
                    j12 = Arrays.toString((long[]) t10);
                } else if (t10 instanceof float[]) {
                    j12 = Arrays.toString((float[]) t10);
                } else if (t10 instanceof double[]) {
                    j12 = Arrays.toString((double[]) t10);
                } else if (t10 instanceof char[]) {
                    j12 = Arrays.toString((char[]) t10);
                } else if (t10 instanceof boolean[]) {
                    j12 = Arrays.toString((boolean[]) t10);
                } else {
                    j12 = t10 instanceof m0 ? UArraysKt___UArraysKt.j1(((m0) t10).K()) : t10 instanceof a1 ? UArraysKt___UArraysKt.n1(((a1) t10).K()) : t10 instanceof q0 ? UArraysKt___UArraysKt.m1(((q0) t10).K()) : t10 instanceof u0 ? UArraysKt___UArraysKt.p1(((u0) t10).K()) : t10.toString();
                }
                f0.o(j12, "toString(this)");
            }
            sb2.append(j12);
        }
        sb2.append(']');
        list.remove(CollectionsKt__CollectionsKt.H(list));
    }

    @NotNull
    public static final <T> List<T> j(@NotNull T[][] tArr) {
        f0.p(tArr, "<this>");
        int i10 = 0;
        for (T[] length : tArr) {
            i10 += length.length;
        }
        ArrayList arrayList = new ArrayList(i10);
        for (T[] q02 : tArr) {
            boolean unused = z.q0(arrayList, q02);
        }
        return arrayList;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [R, C] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @kotlin.SinceKotlin(version = "1.3")
    @kotlin.internal.InlineOnly
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final <C extends java.lang.Object & R, R> R k(C r1, gm.a<? extends R> r2) {
        /*
            java.lang.String r0 = "defaultValue"
            kotlin.jvm.internal.f0.p(r2, r0)
            int r0 = r1.length
            if (r0 != 0) goto L_0x000a
            r0 = 1
            goto L_0x000b
        L_0x000a:
            r0 = 0
        L_0x000b:
            if (r0 == 0) goto L_0x0011
            java.lang.Object r1 = r2.invoke()
        L_0x0011:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.l.k(java.lang.Object[], gm.a):java.lang.Object");
    }

    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final boolean l(Object[] objArr) {
        if (objArr == null) {
            return true;
        }
        return objArr.length == 0;
    }

    @NotNull
    public static final <T, R> Pair<List<T>, List<R>> m(@NotNull Pair<? extends T, ? extends R>[] pairArr) {
        f0.p(pairArr, "<this>");
        ArrayList arrayList = new ArrayList(pairArr.length);
        ArrayList arrayList2 = new ArrayList(pairArr.length);
        for (Pair<? extends T, ? extends R> pair : pairArr) {
            arrayList.add(pair.getFirst());
            arrayList2.add(pair.getSecond());
        }
        return j0.a(arrayList, arrayList2);
    }
}
