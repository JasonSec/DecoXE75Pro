package com.zyyoona7.wheel.adapter;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u000f\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n¢\u0006\u0004\b)\u0010*J\u0006\u0010\u0004\u001a\u00020\u0003J\u000f\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0007\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nJ\u0016\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\nJ\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0004J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H ¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0003H ¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\"\u0010$\u001a\u00020\u00138\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001e\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R!\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010%\u001a\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/zyyoona7/wheel/adapter/BaseWheelAdapter;", "T", "", "", "b", "g", "()I", "position", "c", "(I)Ljava/lang/Object;", "", "data", "Lkotlin/d1;", "k", "min", "max", "l", "a", "dataList", "", "h", "item", "", "d", "(Ljava/lang/Object;)Ljava/lang/String;", "index", "e", "(I)Ljava/lang/String;", "", "Ljava/util/List;", "Z", "isRangeData", "i", "()Z", "j", "(Z)V", "isCyclic", "Lkotlin/p;", "f", "()Ljava/util/List;", "rangeDataList", "<init>", "(Ljava/util/List;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public abstract class BaseWheelAdapter<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<T> f80193a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f80194b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f80195c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f80196d;

    public BaseWheelAdapter() {
        this((List) null, 1, (u) null);
    }

    public BaseWheelAdapter(@Nullable List<? extends T> list) {
        this.f80193a = new ArrayList();
        this.f80196d = r.a(BaseWheelAdapter$rangeDataList$2.f80197a);
        if (list != null) {
            k(list);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BaseWheelAdapter(List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list);
    }

    private final List<T> f() {
        return (List) this.f80196d.getValue();
    }

    @NotNull
    public final List<T> a() {
        return (this.f80195c || !this.f80194b) ? this.f80193a : f();
    }

    public final int b() {
        return ((this.f80195c || !this.f80194b) ? this.f80193a : f()).size();
    }

    @Nullable
    public final T c(int i10) {
        List<T> list;
        if (this.f80195c || !this.f80194b) {
            if (!h(i10, this.f80193a)) {
                return null;
            }
            list = this.f80193a;
        } else if (!h(i10, f())) {
            return null;
        } else {
            list = f();
        }
        return list.get(i10);
    }

    @NotNull
    public abstract String d(@Nullable Object obj);

    @NotNull
    public abstract String e(int i10);

    public final int g() {
        return this.f80193a.size();
    }

    /* access modifiers changed from: protected */
    public final boolean h(int i10, @NotNull List<? extends T> list) {
        f0.p(list, "dataList");
        if (!list.isEmpty()) {
            if (i10 >= 0 && i10 < list.size()) {
                return true;
            }
        }
        return false;
    }

    public final boolean i() {
        return this.f80195c;
    }

    public final void j(boolean z10) {
        this.f80195c = z10;
    }

    public final void k(@NotNull List<? extends T> list) {
        f0.p(list, "data");
        this.f80193a.clear();
        this.f80193a.addAll(list);
    }

    public final void l(int i10, int i11) {
        if (i10 < 0 || i11 < 0 || i10 > i11 || !h(i10, this.f80193a) || !h(i11, this.f80193a)) {
            this.f80194b = false;
            f().clear();
            return;
        }
        this.f80194b = true;
        f().clear();
        if (i10 <= i11) {
            while (true) {
                f().add(this.f80193a.get(i10));
                if (i10 != i11) {
                    i10++;
                } else {
                    return;
                }
            }
        }
    }
}
