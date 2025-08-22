package com.tplink.apps.data.ecomode.advanced.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0017\b\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u000bBM\u0012\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0004\b-\u0010.J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tJ\u001d\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\tHÆ\u0003J\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010HÆ\u0003JX\u0010\u0016\u001a\u00020\u00002\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0019\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R+\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR$\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010#R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010'R*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/c;", "", "", "level1", "level2", "", "l", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/ecomode/advanced/model/d;", "Lkotlin/collections/ArrayList;", "j", "a", "b", "()Ljava/lang/Boolean;", "c", "()Ljava/lang/Integer;", "", "d", "savingPowerPeriod", "isAutoMode", "savingPowerPeriodAutoMax", "savingPowerPeriodAuto", "e", "(Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;)Lcom/tplink/apps/data/ecomode/advanced/model/c;", "", "toString", "hashCode", "other", "equals", "Ljava/util/ArrayList;", "g", "()Ljava/util/ArrayList;", "Ljava/lang/Boolean;", "k", "m", "(Ljava/lang/Boolean;)V", "Ljava/lang/Integer;", "i", "o", "(Ljava/lang/Integer;)V", "Ljava/util/List;", "h", "()Ljava/util/List;", "n", "(Ljava/util/List;)V", "<init>", "(Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f28225e = new a((u) null);

    /* renamed from: f  reason: collision with root package name */
    public static final int f28226f = 30;

    /* renamed from: g  reason: collision with root package name */
    public static final int f28227g = 48;

    /* renamed from: h  reason: collision with root package name */
    public static final int f28228h = 1;

    /* renamed from: i  reason: collision with root package name */
    public static final int f28229i = 2;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Integer> f28230a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Boolean f28231b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Integer f28232c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private List<Integer> f28233d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/c$a;", "", "", "BALANCED_LEVEL", "I", "EFFICIENT_LEVEL", "GRANULARITY", "NUM_FORTY_EIGHT", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public c(@Nullable ArrayList<Integer> arrayList, @Nullable Boolean bool, @Nullable Integer num, @Nullable List<Integer> list) {
        this.f28230a = arrayList;
        this.f28231b = bool;
        this.f28232c = num;
        this.f28233d = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(ArrayList arrayList, Boolean bool, Integer num, List list, int i10, u uVar) {
        this(arrayList, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : list);
    }

    public static /* synthetic */ c f(c cVar, ArrayList<Integer> arrayList, Boolean bool, Integer num, List<Integer> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = cVar.f28230a;
        }
        if ((i10 & 2) != 0) {
            bool = cVar.f28231b;
        }
        if ((i10 & 4) != 0) {
            num = cVar.f28232c;
        }
        if ((i10 & 8) != 0) {
            list = cVar.f28233d;
        }
        return cVar.e(arrayList, bool, num, list);
    }

    private final boolean l(int i10, int i11) {
        if (i10 == i11) {
            return true;
        }
        if (i10 == 1 && i11 == 2) {
            return true;
        }
        return i10 == 2 && i11 == 1;
    }

    @Nullable
    public final ArrayList<Integer> a() {
        return this.f28230a;
    }

    @Nullable
    public final Boolean b() {
        return this.f28231b;
    }

    @Nullable
    public final Integer c() {
        return this.f28232c;
    }

    @Nullable
    public final List<Integer> d() {
        return this.f28233d;
    }

    @NotNull
    public final c e(@Nullable ArrayList<Integer> arrayList, @Nullable Boolean bool, @Nullable Integer num, @Nullable List<Integer> list) {
        return new c(arrayList, bool, num, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return f0.g(this.f28230a, cVar.f28230a) && f0.g(this.f28231b, cVar.f28231b) && f0.g(this.f28232c, cVar.f28232c) && f0.g(this.f28233d, cVar.f28233d);
    }

    @Nullable
    public final ArrayList<Integer> g() {
        return this.f28230a;
    }

    @Nullable
    public final List<Integer> h() {
        return this.f28233d;
    }

    public int hashCode() {
        ArrayList<Integer> arrayList = this.f28230a;
        int i10 = 0;
        int hashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        Boolean bool = this.f28231b;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.f28232c;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<Integer> list = this.f28233d;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode3 + i10;
    }

    @Nullable
    public final Integer i() {
        return this.f28232c;
    }

    @NotNull
    public final ArrayList<d> j() {
        d dVar;
        ArrayList<Integer> arrayList = this.f28230a;
        int i10 = 0;
        if (arrayList == null || arrayList.isEmpty()) {
            return new ArrayList<>();
        }
        ArrayList<d> arrayList2 = new ArrayList<>();
        ArrayList<Integer> arrayList3 = this.f28230a;
        f0.m(arrayList3);
        int size = arrayList3.size() - 1;
        int i11 = 0;
        while (i10 < size) {
            ArrayList<Integer> arrayList4 = this.f28230a;
            f0.m(arrayList4);
            int i12 = i10 + 1;
            Integer num = arrayList4.get(i12);
            f0.o(num, "this.savingPowerPeriod!![i + 1]");
            int intValue = num.intValue();
            ArrayList<Integer> arrayList5 = this.f28230a;
            f0.m(arrayList5);
            Integer num2 = arrayList5.get(i10);
            f0.o(num2, "this.savingPowerPeriod!![i]");
            if (!l(intValue, num2.intValue())) {
                ArrayList<Integer> arrayList6 = this.f28230a;
                f0.m(arrayList6);
                Integer num3 = arrayList6.get(i10);
                f0.o(num3, "this.savingPowerPeriod!![i]");
                arrayList2.add(new d(i11 * 30, i12 * 30, num3.intValue()));
                i11 = i12;
            }
            i10 = i12;
        }
        ArrayList<Integer> arrayList7 = this.f28230a;
        f0.m(arrayList7);
        if (i11 == arrayList7.size() - 1) {
            ArrayList<Integer> arrayList8 = this.f28230a;
            f0.m(arrayList8);
            Integer num4 = arrayList8.get(i11);
            f0.o(num4, "this.savingPowerPeriod!![changeIndex]");
            dVar = new d(i11 * 30, (i11 + 1) * 30, num4.intValue());
        } else {
            int i13 = i11 * 30;
            ArrayList<Integer> arrayList9 = this.f28230a;
            f0.m(arrayList9);
            Integer num5 = arrayList9.get(i11);
            f0.o(num5, "this.savingPowerPeriod!![changeIndex]");
            dVar = new d(i13, 1440, num5.intValue());
        }
        arrayList2.add(dVar);
        return arrayList2;
    }

    @Nullable
    public final Boolean k() {
        return this.f28231b;
    }

    public final void m(@Nullable Boolean bool) {
        this.f28231b = bool;
    }

    public final void n(@Nullable List<Integer> list) {
        this.f28233d = list;
    }

    public final void o(@Nullable Integer num) {
        this.f28232c = num;
    }

    @NotNull
    public String toString() {
        return "SavingPowerPeriodBean(savingPowerPeriod=" + this.f28230a + ", isAutoMode=" + this.f28231b + ", savingPowerPeriodAutoMax=" + this.f28232c + ", savingPowerPeriodAuto=" + this.f28233d + ')';
    }
}
