package kc;

import gm.l;
import java.util.ArrayList;
import java.util.Iterator;
import kc.c;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B3\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010\r¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0006j\b\u0012\u0004\u0012\u00028\u0000`\u0007J\r\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\"\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR$\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0006j\b\u0012\u0004\u0012\u00028\u0000`\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R$\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0006j\b\u0012\u0004\u0012\u00028\u0000`\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0017"}, d2 = {"Lkc/d;", "Lkc/c;", "T", "", "e", "()Lkc/c;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "d", "Lkotlin/d1;", "a", "b", "Lkotlin/Function1;", "", "Lgm/l;", "isAlive", "aliveBlk", "Ljava/util/ArrayList;", "mLivingList", "mDeadList", "<init>", "(Lgm/l;Lgm/l;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public abstract class d<T extends c> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final l<T, Boolean> f67154a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final l<T, d1> f67155b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<T> f67156c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final ArrayList<T> f67157d;

    public d(@NotNull l<? super T, Boolean> lVar, @Nullable l<? super T, d1> lVar2) {
        f0.p(lVar, "isAlive");
        this.f67154a = lVar;
        this.f67155b = lVar2;
        this.f67156c = new ArrayList<>();
        this.f67157d = new ArrayList<>();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(l lVar, l lVar2, int i10, u uVar) {
        this(lVar, (i10 & 2) != 0 ? null : lVar2);
    }

    public final void a() {
        Iterator<T> it2 = this.f67156c.iterator();
        f0.o(it2, "mLivingList.iterator()");
        while (it2.hasNext()) {
            T next = it2.next();
            f0.o(next, "iterator.next()");
            c cVar = (c) next;
            if (this.f67154a.invoke(cVar).booleanValue()) {
                l<T, d1> lVar = this.f67155b;
                if (lVar != null) {
                    lVar.invoke(cVar);
                }
            } else {
                it2.remove();
                this.f67157d.add(cVar);
            }
        }
    }

    public final void b() {
        this.f67156c.clear();
        this.f67157d.clear();
    }

    @NotNull
    public final ArrayList<T> c() {
        return this.f67156c;
    }

    @NotNull
    public final T d() {
        T t10;
        if (this.f67157d.isEmpty()) {
            t10 = e();
        } else {
            t10 = (c) CollectionsKt___CollectionsKt.k3(this.f67157d);
            this.f67157d.remove(t10);
            t10.a();
        }
        this.f67156c.add(0, t10);
        return t10;
    }

    @NotNull
    public abstract T e();
}
