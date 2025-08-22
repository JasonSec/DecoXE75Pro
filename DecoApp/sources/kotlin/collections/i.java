package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SinceKotlin(version = "1.4")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 \u0011*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001FB\u0011\b\u0016\u0012\u0006\u0010N\u001a\u00020\u0003¢\u0006\u0004\bO\u0010PB\t\b\u0016¢\u0006\u0004\bO\u0010QB\u0017\b\u0016\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\bO\u0010RJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\u0003H\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0002J\u0011\u0010\u000f\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\bJ\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0002J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0002J\u001e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0002J\u001d\u0010\u0018\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\u0015H\bJ\b\u0010\u0019\u001a\u00020\u0016H\u0016J\r\u0010\u001a\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00028\u0000¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001e\u0010\u001bJ\u0015\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00028\u0000¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00028\u0000¢\u0006\u0004\b\"\u0010!J\r\u0010#\u001a\u00028\u0000¢\u0006\u0004\b#\u0010\u001bJ\u000f\u0010\u0001\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0001\u0010\u001bJ\r\u0010$\u001a\u00028\u0000¢\u0006\u0004\b$\u0010\u001bJ\u000f\u0010%\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b%\u0010\u001bJ\u0017\u0010&\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010&\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b&\u0010(J\u0016\u0010)\u001a\u00020\u00162\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016J\u001e\u0010)\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016J\u0018\u0010*\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b*\u0010\u000bJ \u0010+\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b+\u0010,J\u0018\u0010-\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b-\u0010'J\u0017\u0010.\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b0\u0010/J\u0017\u00101\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b1\u0010'J\u0017\u00102\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b2\u0010\u000bJ\u0016\u00103\u001a\u00020\u00162\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016J\u0016\u00104\u001a\u00020\u00162\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016J\b\u00105\u001a\u00020\u0005H\u0016J)\u00109\u001a\b\u0012\u0004\u0012\u00028\u000107\"\u0004\b\u0001\u001062\f\u00108\u001a\b\u0012\u0004\u0012\u00028\u000107H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;07H\u0016¢\u0006\u0004\b9\u0010<J)\u0010=\u001a\b\u0012\u0004\u0012\u00028\u000107\"\u0004\b\u0001\u001062\f\u00108\u001a\b\u0012\u0004\u0012\u00028\u000107H\u0000¢\u0006\u0004\b=\u0010:J\u0017\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;07H\u0000¢\u0006\u0004\b>\u0010<JO\u0010D\u001a\u00020\u00052>\u0010C\u001a:\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(B\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010;07¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00050?H\u0000¢\u0006\u0004\bD\u0010ER\u0016\u0010B\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001e\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010HR$\u0010M\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\u00038\u0016@RX\u000e¢\u0006\f\n\u0004\b\b\u0010G\u001a\u0004\bK\u0010L¨\u0006S"}, d2 = {"Lkotlin/collections/i;", "E", "Lkotlin/collections/d;", "", "minCapacity", "Lkotlin/d1;", "ensureCapacity", "newCapacity", "c", "internalIndex", "o", "(I)Ljava/lang/Object;", "index", "w", "v", "p", "n", "d", "", "elements", "b", "Lkotlin/Function1;", "", "predicate", "f", "isEmpty", "k", "()Ljava/lang/Object;", "m", "t", "u", "element", "addFirst", "(Ljava/lang/Object;)V", "addLast", "removeFirst", "removeLast", "G", "add", "(Ljava/lang/Object;)Z", "(ILjava/lang/Object;)V", "addAll", "get", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "contains", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "remove", "removeAt", "removeAll", "retainAll", "clear", "T", "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "()[Ljava/lang/Object;", "J", "H", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "head", "structure", "s", "(Lgm/p;)V", "a", "I", "[Ljava/lang/Object;", "elementData", "<set-?>", "getSize", "()I", "size", "initialCapacity", "<init>", "(I)V", "()V", "(Ljava/util/Collection;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@WasExperimental(markerClass = {ExperimentalStdlibApi.class})
public final class i<E> extends d<E> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f92312d = new a((u) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Object[] f92313e = new Object[0];

    /* renamed from: f  reason: collision with root package name */
    private static final int f92314f = 2147483639;

    /* renamed from: g  reason: collision with root package name */
    private static final int f92315g = 10;

    /* renamed from: a  reason: collision with root package name */
    private int f92316a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private Object[] f92317b;

    /* renamed from: c  reason: collision with root package name */
    private int f92318c;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\b¨\u0006\u000f"}, d2 = {"Lkotlin/collections/i$a;", "", "", "oldCapacity", "minCapacity", "a", "(II)I", "defaultMinCapacity", "I", "", "emptyElementData", "[Ljava/lang/Object;", "maxArraySize", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public final int a(int i10, int i11) {
            int i12 = i10 + (i10 >> 1);
            if (i12 - i11 < 0) {
                i12 = i11;
            }
            if (i12 - i.f92314f <= 0) {
                return i12;
            }
            if (i11 > i.f92314f) {
                return Integer.MAX_VALUE;
            }
            return i.f92314f;
        }
    }

    public i() {
        this.f92317b = f92313e;
    }

    public i(int i10) {
        Object[] objArr;
        if (i10 == 0) {
            objArr = f92313e;
        } else if (i10 > 0) {
            objArr = new Object[i10];
        } else {
            throw new IllegalArgumentException("Illegal Capacity: " + i10);
        }
        this.f92317b = objArr;
    }

    public i(@NotNull Collection<? extends E> collection) {
        f0.p(collection, "elements");
        boolean z10 = false;
        Object[] array = collection.toArray(new Object[0]);
        f0.n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        this.f92317b = array;
        this.f92318c = array.length;
        if (array.length == 0 ? true : z10) {
            this.f92317b = f92313e;
        }
    }

    private final void b(int i10, Collection<? extends E> collection) {
        Iterator<? extends E> it2 = collection.iterator();
        int length = this.f92317b.length;
        while (i10 < length && it2.hasNext()) {
            this.f92317b[i10] = it2.next();
            i10++;
        }
        int i11 = this.f92316a;
        for (int i12 = 0; i12 < i11 && it2.hasNext(); i12++) {
            this.f92317b[i12] = it2.next();
        }
        this.f92318c = size() + collection.size();
    }

    private final void c(int i10) {
        Object[] objArr = new Object[i10];
        Object[] objArr2 = this.f92317b;
        Object[] unused = m.c1(objArr2, objArr, 0, this.f92316a, objArr2.length);
        Object[] objArr3 = this.f92317b;
        int length = objArr3.length;
        int i11 = this.f92316a;
        Object[] unused2 = m.c1(objArr3, objArr, length - i11, 0, i11);
        this.f92316a = 0;
        this.f92317b = objArr;
    }

    private final int d(int i10) {
        return i10 == 0 ? ArraysKt___ArraysKt.Xe(this.f92317b) : i10 - 1;
    }

    private final void ensureCapacity(int i10) {
        if (i10 >= 0) {
            Object[] objArr = this.f92317b;
            if (i10 > objArr.length) {
                if (objArr == f92313e) {
                    this.f92317b = new Object[u.u(i10, 10)];
                } else {
                    c(f92312d.a(objArr.length, i10));
                }
            }
        } else {
            throw new IllegalStateException("Deque is too big.");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v9 */
    /* JADX WARNING: type inference failed for: r1v10 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean f(gm.l<? super E, java.lang.Boolean> r12) {
        /*
            r11 = this;
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x00a0
            java.lang.Object[] r0 = r11.f92317b
            int r0 = r0.length
            r2 = 1
            if (r0 != 0) goto L_0x000f
            r0 = r2
            goto L_0x0010
        L_0x000f:
            r0 = r1
        L_0x0010:
            if (r0 == 0) goto L_0x0014
            goto L_0x00a0
        L_0x0014:
            int r0 = r11.f92316a
            int r3 = r11.size()
            int r0 = r0 + r3
            int r0 = r11.w(r0)
            int r3 = r11.f92316a
            r4 = 0
            if (r3 >= r0) goto L_0x0049
            r5 = r3
        L_0x0025:
            if (r3 >= r0) goto L_0x0043
            java.lang.Object[] r6 = r11.f92317b
            r6 = r6[r3]
            java.lang.Object r7 = r12.invoke(r6)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x003f
            java.lang.Object[] r7 = r11.f92317b
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L_0x0040
        L_0x003f:
            r1 = r2
        L_0x0040:
            int r3 = r3 + 1
            goto L_0x0025
        L_0x0043:
            java.lang.Object[] r12 = r11.f92317b
            kotlin.collections.m.n2(r12, r4, r5, r0)
            goto L_0x0095
        L_0x0049:
            java.lang.Object[] r5 = r11.f92317b
            int r5 = r5.length
            r7 = r1
            r6 = r3
        L_0x004e:
            if (r3 >= r5) goto L_0x006e
            java.lang.Object[] r8 = r11.f92317b
            r9 = r8[r3]
            r8[r3] = r4
            java.lang.Object r8 = r12.invoke(r9)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x006a
            java.lang.Object[] r8 = r11.f92317b
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L_0x006b
        L_0x006a:
            r7 = r2
        L_0x006b:
            int r3 = r3 + 1
            goto L_0x004e
        L_0x006e:
            int r3 = r11.w(r6)
            r5 = r3
        L_0x0073:
            if (r1 >= r0) goto L_0x0094
            java.lang.Object[] r3 = r11.f92317b
            r6 = r3[r1]
            r3[r1] = r4
            java.lang.Object r3 = r12.invoke(r6)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x0090
            java.lang.Object[] r3 = r11.f92317b
            r3[r5] = r6
            int r5 = r11.n(r5)
            goto L_0x0091
        L_0x0090:
            r7 = r2
        L_0x0091:
            int r1 = r1 + 1
            goto L_0x0073
        L_0x0094:
            r1 = r7
        L_0x0095:
            if (r1 == 0) goto L_0x00a0
            int r12 = r11.f92316a
            int r5 = r5 - r12
            int r12 = r11.v(r5)
            r11.f92318c = r12
        L_0x00a0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.i.f(gm.l):boolean");
    }

    private final int n(int i10) {
        if (i10 == ArraysKt___ArraysKt.Xe(this.f92317b)) {
            return 0;
        }
        return i10 + 1;
    }

    @InlineOnly
    private final E o(int i10) {
        return this.f92317b[i10];
    }

    @InlineOnly
    private final int p(int i10) {
        return w(this.f92316a + i10);
    }

    private final int v(int i10) {
        return i10 < 0 ? i10 + this.f92317b.length : i10;
    }

    private final int w(int i10) {
        Object[] objArr = this.f92317b;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    @Nullable
    public final E E() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Nullable
    public final E G() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @NotNull
    public final Object[] H() {
        return toArray();
    }

    @NotNull
    public final <T> T[] J(@NotNull T[] tArr) {
        f0.p(tArr, "array");
        return toArray(tArr);
    }

    public void add(int i10, E e10) {
        b.f92281a.c(i10, size());
        if (i10 == size()) {
            addLast(e10);
        } else if (i10 == 0) {
            addFirst(e10);
        } else {
            ensureCapacity(size() + 1);
            int w10 = w(this.f92316a + i10);
            if (i10 < ((size() + 1) >> 1)) {
                int d10 = d(w10);
                int d11 = d(this.f92316a);
                int i11 = this.f92316a;
                if (d10 >= i11) {
                    Object[] objArr = this.f92317b;
                    objArr[d11] = objArr[i11];
                    Object[] unused = m.c1(objArr, objArr, i11, i11 + 1, d10 + 1);
                } else {
                    Object[] objArr2 = this.f92317b;
                    Object[] unused2 = m.c1(objArr2, objArr2, i11 - 1, i11, objArr2.length);
                    Object[] objArr3 = this.f92317b;
                    objArr3[objArr3.length - 1] = objArr3[0];
                    Object[] unused3 = m.c1(objArr3, objArr3, 0, 1, d10 + 1);
                }
                this.f92317b[d10] = e10;
                this.f92316a = d11;
            } else {
                int w11 = w(this.f92316a + size());
                Object[] objArr4 = this.f92317b;
                if (w10 < w11) {
                    Object[] unused4 = m.c1(objArr4, objArr4, w10 + 1, w10, w11);
                } else {
                    Object[] unused5 = m.c1(objArr4, objArr4, 1, 0, w11);
                    Object[] objArr5 = this.f92317b;
                    objArr5[0] = objArr5[objArr5.length - 1];
                    Object[] unused6 = m.c1(objArr5, objArr5, w10 + 1, w10, objArr5.length - 1);
                }
                this.f92317b[w10] = e10;
            }
            this.f92318c = size() + 1;
        }
    }

    public boolean add(E e10) {
        addLast(e10);
        return true;
    }

    public boolean addAll(int i10, @NotNull Collection<? extends E> collection) {
        f0.p(collection, "elements");
        b.f92281a.c(i10, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i10 == size()) {
            return addAll(collection);
        }
        ensureCapacity(size() + collection.size());
        int w10 = w(this.f92316a + size());
        int w11 = w(this.f92316a + i10);
        int size = collection.size();
        if (i10 < ((size() + 1) >> 1)) {
            int i11 = this.f92316a;
            int i12 = i11 - size;
            if (w11 < i11) {
                Object[] objArr = this.f92317b;
                Object[] unused = m.c1(objArr, objArr, i12, i11, objArr.length);
                Object[] objArr2 = this.f92317b;
                if (size >= w11) {
                    Object[] unused2 = m.c1(objArr2, objArr2, objArr2.length - size, 0, w11);
                } else {
                    Object[] unused3 = m.c1(objArr2, objArr2, objArr2.length - size, 0, size);
                    Object[] objArr3 = this.f92317b;
                    Object[] unused4 = m.c1(objArr3, objArr3, 0, size, w11);
                }
            } else if (i12 >= 0) {
                Object[] objArr4 = this.f92317b;
                Object[] unused5 = m.c1(objArr4, objArr4, i12, i11, w11);
            } else {
                Object[] objArr5 = this.f92317b;
                i12 += objArr5.length;
                int i13 = w11 - i11;
                int length = objArr5.length - i12;
                if (length >= i13) {
                    Object[] unused6 = m.c1(objArr5, objArr5, i12, i11, w11);
                } else {
                    Object[] unused7 = m.c1(objArr5, objArr5, i12, i11, i11 + length);
                    Object[] objArr6 = this.f92317b;
                    Object[] unused8 = m.c1(objArr6, objArr6, 0, this.f92316a + length, w11);
                }
            }
            this.f92316a = i12;
            b(v(w11 - size), collection);
        } else {
            int i14 = w11 + size;
            if (w11 < w10) {
                int i15 = size + w10;
                Object[] objArr7 = this.f92317b;
                if (i15 > objArr7.length) {
                    if (i14 >= objArr7.length) {
                        i14 -= objArr7.length;
                    } else {
                        int length2 = w10 - (i15 - objArr7.length);
                        Object[] unused9 = m.c1(objArr7, objArr7, 0, length2, w10);
                        Object[] objArr8 = this.f92317b;
                        Object[] unused10 = m.c1(objArr8, objArr8, i14, w11, length2);
                    }
                }
                Object[] unused11 = m.c1(objArr7, objArr7, i14, w11, w10);
            } else {
                Object[] objArr9 = this.f92317b;
                Object[] unused12 = m.c1(objArr9, objArr9, size, 0, w10);
                Object[] objArr10 = this.f92317b;
                if (i14 >= objArr10.length) {
                    Object[] unused13 = m.c1(objArr10, objArr10, i14 - objArr10.length, w11, objArr10.length);
                } else {
                    Object[] unused14 = m.c1(objArr10, objArr10, 0, objArr10.length - size, objArr10.length);
                    Object[] objArr11 = this.f92317b;
                    Object[] unused15 = m.c1(objArr11, objArr11, i14, w11, objArr11.length - size);
                }
            }
            b(w11, collection);
        }
        return true;
    }

    public boolean addAll(@NotNull Collection<? extends E> collection) {
        f0.p(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        ensureCapacity(size() + collection.size());
        b(w(this.f92316a + size()), collection);
        return true;
    }

    public final void addFirst(E e10) {
        ensureCapacity(size() + 1);
        int d10 = d(this.f92316a);
        this.f92316a = d10;
        this.f92317b[d10] = e10;
        this.f92318c = size() + 1;
    }

    public final void addLast(E e10) {
        ensureCapacity(size() + 1);
        this.f92317b[w(this.f92316a + size())] = e10;
        this.f92318c = size() + 1;
    }

    public void clear() {
        int w10 = w(this.f92316a + size());
        int i10 = this.f92316a;
        if (i10 < w10) {
            m.n2(this.f92317b, null, i10, w10);
        } else if (!isEmpty()) {
            Object[] objArr = this.f92317b;
            m.n2(objArr, null, this.f92316a, objArr.length);
            m.n2(this.f92317b, null, 0, w10);
        }
        this.f92316a = 0;
        this.f92318c = 0;
    }

    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public E get(int i10) {
        b.f92281a.b(i10, size());
        return this.f92317b[w(this.f92316a + i10)];
    }

    public int getSize() {
        return this.f92318c;
    }

    public int indexOf(Object obj) {
        int w10 = w(this.f92316a + size());
        int i10 = this.f92316a;
        if (i10 < w10) {
            while (i10 < w10) {
                if (!f0.g(obj, this.f92317b[i10])) {
                    i10++;
                }
            }
            return -1;
        } else if (i10 < w10) {
            return -1;
        } else {
            int length = this.f92317b.length;
            while (true) {
                if (i10 >= length) {
                    int i11 = 0;
                    while (i11 < w10) {
                        if (f0.g(obj, this.f92317b[i11])) {
                            i10 = i11 + this.f92317b.length;
                        } else {
                            i11++;
                        }
                    }
                    return -1;
                } else if (f0.g(obj, this.f92317b[i10])) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        return i10 - this.f92316a;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public final E k() {
        if (!isEmpty()) {
            return this.f92317b[this.f92316a];
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public int lastIndexOf(Object obj) {
        int i10;
        int w10 = w(this.f92316a + size());
        int i11 = this.f92316a;
        if (i11 < w10) {
            i10 = w10 - 1;
            if (i11 <= i10) {
                while (!f0.g(obj, this.f92317b[i10])) {
                    if (i10 != i11) {
                        i10--;
                    }
                }
            }
            return -1;
        }
        if (i11 > w10) {
            int i12 = w10 - 1;
            while (true) {
                if (-1 >= i12) {
                    int Xe = ArraysKt___ArraysKt.Xe(this.f92317b);
                    int i13 = this.f92316a;
                    if (i13 <= Xe) {
                        while (!f0.g(obj, this.f92317b[i10])) {
                            if (i10 != i13) {
                                Xe = i10 - 1;
                            }
                        }
                    }
                } else if (f0.g(obj, this.f92317b[i12])) {
                    i10 = i12 + this.f92317b.length;
                    break;
                } else {
                    i12--;
                }
            }
        }
        return -1;
        return i10 - this.f92316a;
    }

    @Nullable
    public final E m() {
        if (isEmpty()) {
            return null;
        }
        return this.f92317b[this.f92316a];
    }

    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v9 */
    /* JADX WARNING: type inference failed for: r1v10 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean removeAll(@org.jetbrains.annotations.NotNull java.util.Collection<? extends java.lang.Object> r12) {
        /*
            r11 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.f0.p(r12, r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x0096
            java.lang.Object[] r0 = r11.f92317b
            int r0 = r0.length
            r2 = 1
            if (r0 != 0) goto L_0x0014
            r0 = r2
            goto L_0x0015
        L_0x0014:
            r0 = r1
        L_0x0015:
            if (r0 == 0) goto L_0x0019
            goto L_0x0096
        L_0x0019:
            int r0 = r11.f92316a
            int r3 = r11.size()
            int r0 = r0 + r3
            int r0 = r11.w(r0)
            int r3 = r11.f92316a
            r4 = 0
            if (r3 >= r0) goto L_0x0049
            r5 = r3
        L_0x002a:
            if (r3 >= r0) goto L_0x0043
            java.lang.Object[] r6 = r11.f92317b
            r6 = r6[r3]
            boolean r7 = r12.contains(r6)
            r7 = r7 ^ r2
            if (r7 == 0) goto L_0x003f
            java.lang.Object[] r7 = r11.f92317b
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L_0x0040
        L_0x003f:
            r1 = r2
        L_0x0040:
            int r3 = r3 + 1
            goto L_0x002a
        L_0x0043:
            java.lang.Object[] r12 = r11.f92317b
            kotlin.collections.m.n2(r12, r4, r5, r0)
            goto L_0x008b
        L_0x0049:
            java.lang.Object[] r5 = r11.f92317b
            int r5 = r5.length
            r7 = r1
            r6 = r3
        L_0x004e:
            if (r3 >= r5) goto L_0x0069
            java.lang.Object[] r8 = r11.f92317b
            r9 = r8[r3]
            r8[r3] = r4
            boolean r8 = r12.contains(r9)
            r8 = r8 ^ r2
            if (r8 == 0) goto L_0x0065
            java.lang.Object[] r8 = r11.f92317b
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L_0x0066
        L_0x0065:
            r7 = r2
        L_0x0066:
            int r3 = r3 + 1
            goto L_0x004e
        L_0x0069:
            int r3 = r11.w(r6)
            r5 = r3
        L_0x006e:
            if (r1 >= r0) goto L_0x008a
            java.lang.Object[] r3 = r11.f92317b
            r6 = r3[r1]
            r3[r1] = r4
            boolean r3 = r12.contains(r6)
            r3 = r3 ^ r2
            if (r3 == 0) goto L_0x0086
            java.lang.Object[] r3 = r11.f92317b
            r3[r5] = r6
            int r5 = r11.n(r5)
            goto L_0x0087
        L_0x0086:
            r7 = r2
        L_0x0087:
            int r1 = r1 + 1
            goto L_0x006e
        L_0x008a:
            r1 = r7
        L_0x008b:
            if (r1 == 0) goto L_0x0096
            int r12 = r11.f92316a
            int r5 = r5 - r12
            int r12 = r11.v(r5)
            r11.f92318c = r12
        L_0x0096:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.i.removeAll(java.util.Collection):boolean");
    }

    public E removeAt(int i10) {
        b.f92281a.b(i10, size());
        if (i10 == CollectionsKt__CollectionsKt.H(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        int w10 = w(this.f92316a + i10);
        E e10 = this.f92317b[w10];
        if (i10 < (size() >> 1)) {
            int i11 = this.f92316a;
            if (w10 >= i11) {
                Object[] objArr = this.f92317b;
                Object[] unused = m.c1(objArr, objArr, i11 + 1, i11, w10);
            } else {
                Object[] objArr2 = this.f92317b;
                Object[] unused2 = m.c1(objArr2, objArr2, 1, 0, w10);
                Object[] objArr3 = this.f92317b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i12 = this.f92316a;
                Object[] unused3 = m.c1(objArr3, objArr3, i12 + 1, i12, objArr3.length - 1);
            }
            Object[] objArr4 = this.f92317b;
            int i13 = this.f92316a;
            objArr4[i13] = null;
            this.f92316a = n(i13);
        } else {
            int w11 = w(this.f92316a + CollectionsKt__CollectionsKt.H(this));
            Object[] objArr5 = this.f92317b;
            if (w10 <= w11) {
                Object[] unused4 = m.c1(objArr5, objArr5, w10, w10 + 1, w11 + 1);
            } else {
                Object[] unused5 = m.c1(objArr5, objArr5, w10, w10 + 1, objArr5.length);
                Object[] objArr6 = this.f92317b;
                objArr6[objArr6.length - 1] = objArr6[0];
                Object[] unused6 = m.c1(objArr6, objArr6, 0, 1, w11 + 1);
            }
            this.f92317b[w11] = null;
        }
        this.f92318c = size() - 1;
        return e10;
    }

    public final E removeFirst() {
        if (!isEmpty()) {
            E[] eArr = this.f92317b;
            int i10 = this.f92316a;
            E e10 = eArr[i10];
            eArr[i10] = null;
            this.f92316a = n(i10);
            this.f92318c = size() - 1;
            return e10;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final E removeLast() {
        if (!isEmpty()) {
            int w10 = w(this.f92316a + CollectionsKt__CollectionsKt.H(this));
            E[] eArr = this.f92317b;
            E e10 = eArr[w10];
            eArr[w10] = null;
            this.f92318c = size() - 1;
            return e10;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v9 */
    /* JADX WARNING: type inference failed for: r1v10 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean retainAll(@org.jetbrains.annotations.NotNull java.util.Collection<? extends java.lang.Object> r12) {
        /*
            r11 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.f0.p(r12, r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x0093
            java.lang.Object[] r0 = r11.f92317b
            int r0 = r0.length
            r2 = 1
            if (r0 != 0) goto L_0x0014
            r0 = r2
            goto L_0x0015
        L_0x0014:
            r0 = r1
        L_0x0015:
            if (r0 == 0) goto L_0x0019
            goto L_0x0093
        L_0x0019:
            int r0 = r11.f92316a
            int r3 = r11.size()
            int r0 = r0 + r3
            int r0 = r11.w(r0)
            int r3 = r11.f92316a
            r4 = 0
            if (r3 >= r0) goto L_0x0048
            r5 = r3
        L_0x002a:
            if (r3 >= r0) goto L_0x0042
            java.lang.Object[] r6 = r11.f92317b
            r6 = r6[r3]
            boolean r7 = r12.contains(r6)
            if (r7 == 0) goto L_0x003e
            java.lang.Object[] r7 = r11.f92317b
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L_0x003f
        L_0x003e:
            r1 = r2
        L_0x003f:
            int r3 = r3 + 1
            goto L_0x002a
        L_0x0042:
            java.lang.Object[] r12 = r11.f92317b
            kotlin.collections.m.n2(r12, r4, r5, r0)
            goto L_0x0088
        L_0x0048:
            java.lang.Object[] r5 = r11.f92317b
            int r5 = r5.length
            r7 = r1
            r6 = r3
        L_0x004d:
            if (r3 >= r5) goto L_0x0067
            java.lang.Object[] r8 = r11.f92317b
            r9 = r8[r3]
            r8[r3] = r4
            boolean r8 = r12.contains(r9)
            if (r8 == 0) goto L_0x0063
            java.lang.Object[] r8 = r11.f92317b
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L_0x0064
        L_0x0063:
            r7 = r2
        L_0x0064:
            int r3 = r3 + 1
            goto L_0x004d
        L_0x0067:
            int r3 = r11.w(r6)
            r5 = r3
        L_0x006c:
            if (r1 >= r0) goto L_0x0087
            java.lang.Object[] r3 = r11.f92317b
            r6 = r3[r1]
            r3[r1] = r4
            boolean r3 = r12.contains(r6)
            if (r3 == 0) goto L_0x0083
            java.lang.Object[] r3 = r11.f92317b
            r3[r5] = r6
            int r5 = r11.n(r5)
            goto L_0x0084
        L_0x0083:
            r7 = r2
        L_0x0084:
            int r1 = r1 + 1
            goto L_0x006c
        L_0x0087:
            r1 = r7
        L_0x0088:
            if (r1 == 0) goto L_0x0093
            int r12 = r11.f92316a
            int r5 = r5 - r12
            int r12 = r11.v(r5)
            r11.f92318c = r12
        L_0x0093:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.i.retainAll(java.util.Collection):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0016, code lost:
        r1 = r2.f92316a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s(@org.jetbrains.annotations.NotNull gm.p<? super java.lang.Integer, ? super java.lang.Object[], kotlin.d1> r3) {
        /*
            r2 = this;
            java.lang.String r0 = "structure"
            kotlin.jvm.internal.f0.p(r3, r0)
            int r0 = r2.f92316a
            int r1 = r2.size()
            int r0 = r0 + r1
            int r0 = r2.w(r0)
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L_0x0020
            int r1 = r2.f92316a
            if (r1 >= r0) goto L_0x001b
            goto L_0x0020
        L_0x001b:
            java.lang.Object[] r0 = r2.f92317b
            int r0 = r0.length
            int r1 = r1 - r0
            goto L_0x0022
        L_0x0020:
            int r1 = r2.f92316a
        L_0x0022:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = r2.toArray()
            r3.invoke(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.i.s(gm.p):void");
    }

    public E set(int i10, E e10) {
        b.f92281a.b(i10, size());
        int w10 = w(this.f92316a + i10);
        E[] eArr = this.f92317b;
        E e11 = eArr[w10];
        eArr[w10] = e10;
        return e11;
    }

    public final E t() {
        if (!isEmpty()) {
            return this.f92317b[w(this.f92316a + CollectionsKt__CollectionsKt.H(this))];
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @NotNull
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @NotNull
    public <T> T[] toArray(@NotNull T[] tArr) {
        f0.p(tArr, "array");
        if (tArr.length < size()) {
            tArr = k.a(tArr, size());
        }
        f0.n(tArr, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        int w10 = w(this.f92316a + size());
        int i10 = this.f92316a;
        if (i10 < w10) {
            Object[] unused = m.l1(this.f92317b, tArr, 0, i10, w10, 2, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr = this.f92317b;
            Object[] unused2 = m.c1(objArr, tArr, 0, this.f92316a, objArr.length);
            Object[] objArr2 = this.f92317b;
            Object[] unused3 = m.c1(objArr2, tArr, objArr2.length - this.f92316a, 0, w10);
        }
        if (tArr.length > size()) {
            tArr[size()] = null;
        }
        return tArr;
    }

    @Nullable
    public final E u() {
        if (isEmpty()) {
            return null;
        }
        return this.f92317b[w(this.f92316a + CollectionsKt__CollectionsKt.H(this))];
    }
}
