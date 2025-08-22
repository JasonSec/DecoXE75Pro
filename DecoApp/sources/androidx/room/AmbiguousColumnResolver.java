package androidx.room;

import androidx.annotation.RestrictTo;
import gm.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.m0;
import kotlin.d1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u0019\u001c\u0011B\t\b\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\bJQ\u0010\u0011\u001a\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022$\u0010\u0010\u001a \u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u000f0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JV\u0010\u0019\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u00132\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\t2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0004\u0012\u00020\u000f0\u0017H\u0002¨\u0006\u001d"}, d2 = {"Landroidx/room/AmbiguousColumnResolver;", "", "", "", "resultColumns", "mappings", "", "d", "([Ljava/lang/String;[[Ljava/lang/String;)[[I", "", "Landroidx/room/AmbiguousColumnResolver$b;", "content", "pattern", "Lkotlin/Function3;", "", "Lkotlin/d1;", "onHashMatch", "c", "(Ljava/util/List;[Ljava/lang/String;Lgm/q;)V", "T", "", "current", "depth", "Lkotlin/Function1;", "block", "a", "<init>", "()V", "b", "room-common"}, k = 1, mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class AmbiguousColumnResolver {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final AmbiguousColumnResolver f13765a = new AmbiguousColumnResolver();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\u000b¨\u0006\u000f"}, d2 = {"Landroidx/room/AmbiguousColumnResolver$a;", "", "Lkotlin/ranges/l;", "a", "Lkotlin/ranges/l;", "b", "()Lkotlin/ranges/l;", "resultRange", "", "", "Ljava/util/List;", "()Ljava/util/List;", "resultIndices", "<init>", "(Lkotlin/ranges/l;Ljava/util/List;)V", "room-common"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final l f13766a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<Integer> f13767b;

        public a(@NotNull l lVar, @NotNull List<Integer> list) {
            f0.p(lVar, "resultRange");
            f0.p(list, "resultIndices");
            this.f13766a = lVar;
            this.f13767b = list;
        }

        @NotNull
        public final List<Integer> a() {
            return this.f13767b;
        }

        @NotNull
        public final l b() {
            return this.f13766a;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Landroidx/room/AmbiguousColumnResolver$b;", "", "", "a", "", "b", "name", "index", "c", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "I", "e", "()I", "<init>", "(Ljava/lang/String;I)V", "room-common"}, k = 1, mv = {1, 7, 1})
    private static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f13768a;

        /* renamed from: b  reason: collision with root package name */
        private final int f13769b;

        public b(@NotNull String str, int i10) {
            f0.p(str, "name");
            this.f13768a = str;
            this.f13769b = i10;
        }

        public static /* synthetic */ b d(b bVar, String str, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = bVar.f13768a;
            }
            if ((i11 & 2) != 0) {
                i10 = bVar.f13769b;
            }
            return bVar.c(str, i10);
        }

        @NotNull
        public final String a() {
            return this.f13768a;
        }

        public final int b() {
            return this.f13769b;
        }

        @NotNull
        public final b c(@NotNull String str, int i10) {
            f0.p(str, "name");
            return new b(str, i10);
        }

        public final int e() {
            return this.f13769b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return f0.g(this.f13768a, bVar.f13768a) && this.f13769b == bVar.f13769b;
        }

        @NotNull
        public final String f() {
            return this.f13768a;
        }

        public int hashCode() {
            return (this.f13768a.hashCode() * 31) + Integer.hashCode(this.f13769b);
        }

        @NotNull
        public String toString() {
            return "ResultColumn(name=" + this.f13768a + ", index=" + this.f13769b + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B%\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H\u0002R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0016"}, d2 = {"Landroidx/room/AmbiguousColumnResolver$c;", "", "other", "", "c", "", "Landroidx/room/AmbiguousColumnResolver$a;", "a", "Ljava/util/List;", "g", "()Ljava/util/List;", "matches", "b", "I", "e", "()I", "coverageOffset", "h", "overlaps", "<init>", "(Ljava/util/List;II)V", "d", "room-common"}, k = 1, mv = {1, 7, 1})
    private static final class c implements Comparable<c> {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final a f13770d = new a((u) null);
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final c f13771e = new c(CollectionsKt__CollectionsKt.F(), Integer.MAX_VALUE, Integer.MAX_VALUE);
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<a> f13772a;

        /* renamed from: b  reason: collision with root package name */
        private final int f13773b;

        /* renamed from: c  reason: collision with root package name */
        private final int f13774c;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Landroidx/room/AmbiguousColumnResolver$c$a;", "", "", "Landroidx/room/AmbiguousColumnResolver$a;", "matches", "Landroidx/room/AmbiguousColumnResolver$c;", "a", "NO_SOLUTION", "Landroidx/room/AmbiguousColumnResolver$c;", "b", "()Landroidx/room/AmbiguousColumnResolver$c;", "<init>", "()V", "room-common"}, k = 1, mv = {1, 7, 1})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(u uVar) {
                this();
            }

            @NotNull
            public final c a(@NotNull List<a> list) {
                boolean z10;
                f0.p(list, "matches");
                Iterable<a> iterable = list;
                int i10 = 0;
                int i11 = 0;
                for (a aVar : iterable) {
                    i11 += ((aVar.b().n() - aVar.b().m()) + 1) - aVar.a().size();
                }
                Iterator it2 = iterable.iterator();
                if (it2.hasNext()) {
                    int m10 = ((a) it2.next()).b().m();
                    while (it2.hasNext()) {
                        int m11 = ((a) it2.next()).b().m();
                        if (m10 > m11) {
                            m10 = m11;
                        }
                    }
                    Iterator it3 = iterable.iterator();
                    if (it3.hasNext()) {
                        int n10 = ((a) it3.next()).b().n();
                        while (it3.hasNext()) {
                            int n11 = ((a) it3.next()).b().n();
                            if (n10 < n11) {
                                n10 = n11;
                            }
                        }
                        l lVar = new l(m10, n10);
                        if (!(lVar instanceof Collection) || !((Collection) lVar).isEmpty()) {
                            Iterator it4 = lVar.iterator();
                            int i12 = 0;
                            while (it4.hasNext()) {
                                int b10 = ((m0) it4).b();
                                Iterator it5 = iterable.iterator();
                                int i13 = 0;
                                while (true) {
                                    if (!it5.hasNext()) {
                                        z10 = false;
                                        break;
                                    }
                                    if (((a) it5.next()).b().t(b10)) {
                                        i13++;
                                        continue;
                                    }
                                    if (i13 > 1) {
                                        z10 = true;
                                        break;
                                    }
                                }
                                if (z10 && (i12 = i12 + 1) < 0) {
                                    CollectionsKt__CollectionsKt.W();
                                }
                            }
                            i10 = i12;
                        }
                        return new c(list, i11, i10);
                    }
                    throw new NoSuchElementException();
                }
                throw new NoSuchElementException();
            }

            @NotNull
            public final c b() {
                return c.f13771e;
            }
        }

        public c(@NotNull List<a> list, int i10, int i11) {
            f0.p(list, "matches");
            this.f13772a = list;
            this.f13773b = i10;
            this.f13774c = i11;
        }

        /* renamed from: c */
        public int compareTo(@NotNull c cVar) {
            f0.p(cVar, "other");
            int t10 = f0.t(this.f13774c, cVar.f13774c);
            return t10 != 0 ? t10 : f0.t(this.f13773b, cVar.f13773b);
        }

        public final int e() {
            return this.f13773b;
        }

        @NotNull
        public final List<a> g() {
            return this.f13772a;
        }

        public final int h() {
            return this.f13774c;
        }
    }

    private AmbiguousColumnResolver() {
    }

    private final <T> void a(List<? extends List<? extends T>> list, List<T> list2, int i10, gm.l<? super List<? extends T>, d1> lVar) {
        if (i10 == list.size()) {
            lVar.invoke(CollectionsKt___CollectionsKt.Q5(list2));
            return;
        }
        for (Object add : (Iterable) list.get(i10)) {
            list2.add(add);
            f13765a.a(list, list2, i10 + 1, lVar);
            Object unused = z.L0(list2);
        }
    }

    static /* synthetic */ void b(AmbiguousColumnResolver ambiguousColumnResolver, List list, List list2, int i10, gm.l lVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            list2 = new ArrayList();
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        ambiguousColumnResolver.a(list, list2, i10, lVar);
    }

    private final void c(List<b> list, String[] strArr, q<? super Integer, ? super Integer, ? super List<b>, d1> qVar) {
        int i10 = 0;
        int i11 = 0;
        for (String hashCode : strArr) {
            i11 += hashCode.hashCode();
        }
        int length = strArr.length;
        int i12 = 0;
        for (b f10 : list.subList(0, length)) {
            i12 += f10.f().hashCode();
        }
        while (true) {
            if (i11 == i12) {
                qVar.invoke(Integer.valueOf(i10), Integer.valueOf(length), list.subList(i10, length));
            }
            i10++;
            length++;
            if (length <= list.size()) {
                i12 = (i12 - list.get(i10 - 1).f().hashCode()) + list.get(length - 1).f().hashCode();
            } else {
                return;
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final int[][] d(@NotNull String[] strArr, @NotNull String[][] strArr2) {
        boolean z10;
        String[] strArr3 = strArr;
        String[][] strArr4 = strArr2;
        f0.p(strArr3, "resultColumns");
        f0.p(strArr4, "mappings");
        int length = strArr3.length;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            z10 = true;
            if (i11 >= length) {
                break;
            }
            String str = strArr3[i11];
            if (str.charAt(0) == '`' && str.charAt(str.length() - 1) == '`') {
                str = str.substring(1, str.length() - 1);
                f0.o(str, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            Locale locale = Locale.US;
            f0.o(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            strArr3[i11] = lowerCase;
            i11++;
        }
        int length2 = strArr4.length;
        for (int i12 = 0; i12 < length2; i12++) {
            int length3 = strArr4[i12].length;
            for (int i13 = 0; i13 < length3; i13++) {
                String[] strArr5 = strArr4[i12];
                String str2 = strArr5[i13];
                Locale locale2 = Locale.US;
                f0.o(locale2, "US");
                String lowerCase2 = str2.toLowerCase(locale2);
                f0.o(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                strArr5[i13] = lowerCase2;
            }
        }
        Set d10 = e1.d();
        for (String[] q02 : strArr4) {
            boolean unused = z.q0(d10, q02);
        }
        Set a10 = e1.a(d10);
        List j10 = u.j();
        int length4 = strArr3.length;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length4) {
            String str3 = strArr3[i14];
            int i16 = i15 + 1;
            if (a10.contains(str3)) {
                j10.add(new b(str3, i15));
            }
            i14++;
            i15 = i16;
        }
        List<b> b10 = u.b(j10);
        int length5 = strArr4.length;
        ArrayList arrayList = new ArrayList(length5);
        for (int i17 = 0; i17 < length5; i17++) {
            arrayList.add(new ArrayList());
        }
        int length6 = strArr4.length;
        int i18 = 0;
        int i19 = 0;
        while (i18 < length6) {
            String[] strArr6 = strArr4[i18];
            int i20 = i19 + 1;
            f13765a.c(b10, strArr6, new AmbiguousColumnResolver$resolve$1$1(strArr6, arrayList, i19));
            if (((List) arrayList.get(i19)).isEmpty()) {
                ArrayList arrayList2 = new ArrayList(strArr6.length);
                int length7 = strArr6.length;
                int i21 = i10;
                while (i21 < length7) {
                    String str4 = strArr6[i21];
                    List j11 = u.j();
                    for (b bVar : b10) {
                        if (f0.g(str4, bVar.f())) {
                            j11.add(Integer.valueOf(bVar.e()));
                        }
                    }
                    List b11 = u.b(j11);
                    if (!b11.isEmpty()) {
                        arrayList2.add(b11);
                        i21++;
                    } else {
                        throw new IllegalStateException(("Column " + str4 + " not found in result").toString());
                    }
                }
                b(f13765a, arrayList2, (List) null, 0, new AmbiguousColumnResolver$resolve$1$2(arrayList, i19), 6, (Object) null);
            }
            i18++;
            i19 = i20;
            i10 = 0;
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (!(!((List) it2.next()).isEmpty())) {
                        z10 = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (z10) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = c.f13770d.b();
            b(f13765a, arrayList, (List) null, 0, new AmbiguousColumnResolver$resolve$4(objectRef), 6, (Object) null);
            Iterable<a> g10 = ((c) objectRef.element).g();
            ArrayList arrayList3 = new ArrayList(v.Z(g10, 10));
            for (a a11 : g10) {
                arrayList3.add(CollectionsKt___CollectionsKt.P5(a11.a()));
            }
            Object[] array = arrayList3.toArray(new int[0][]);
            f0.n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            return (int[][]) array;
        }
        throw new IllegalStateException("Failed to find matches for all mappings".toString());
    }
}
