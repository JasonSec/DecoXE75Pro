package com.zyyoona7.wheel.adapter;

import com.zyyoona7.wheel.formatter.c;
import gm.l;
import gm.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001JB\u001b\b\u0007\u0012\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0017¢\u0006\u0004\bH\u0010IJ\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0010¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u000f\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007J\u001d\u0010\u0012\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00102\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010\u0014\u001a\u00020\u0007J\u0015\u0010\u0015\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0014\u0010\u0018\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0017\"\u0004\b\u0001\u0010\u0010R$\u0010\u001f\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR2\u0010'\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010 8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00106\u001a\u00020\u00078\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R<\u0010F\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010?8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006K"}, d2 = {"Lcom/zyyoona7/wheel/adapter/a;", "T", "Lcom/zyyoona7/wheel/adapter/BaseWheelAdapter;", "", "item", "", "isCompareFormatText", "", "z", "", "d", "(Ljava/lang/Object;)Ljava/lang/String;", "index", "e", "(I)Ljava/lang/String;", "x", "V", "position", "p", "(I)Ljava/lang/Object;", "u", "s", "()Ljava/lang/Object;", "", "m", "Lcom/zyyoona7/wheel/formatter/c;", "Lcom/zyyoona7/wheel/formatter/c;", "v", "()Lcom/zyyoona7/wheel/formatter/c;", "F", "(Lcom/zyyoona7/wheel/formatter/c;)V", "textFormatter", "Lkotlin/Function1;", "f", "Lgm/l;", "o", "()Lgm/l;", "B", "(Lgm/l;)V", "formatterBlock", "Lcom/zyyoona7/wheel/adapter/a$a;", "g", "Lcom/zyyoona7/wheel/adapter/a$a;", "n", "()Lcom/zyyoona7/wheel/adapter/a$a;", "A", "(Lcom/zyyoona7/wheel/adapter/a$a;)V", "finishScrollCallback", "h", "I", "t", "()I", "E", "(I)V", "selectedItemPosition", "Lcom/zyyoona7/wheel/adapter/b;", "i", "Lcom/zyyoona7/wheel/adapter/b;", "q", "()Lcom/zyyoona7/wheel/adapter/b;", "C", "(Lcom/zyyoona7/wheel/adapter/b;)V", "itemIndexer", "Lkotlin/Function2;", "j", "Lgm/p;", "r", "()Lgm/p;", "D", "(Lgm/p;)V", "itemIndexerBlock", "data", "<init>", "(Ljava/util/List;)V", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class a<T> extends BaseWheelAdapter<T> {
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private c f80198e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private l<Object, String> f80199f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private C0528a f80200g;

    /* renamed from: h  reason: collision with root package name */
    private int f80201h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private b f80202i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private p<? super a<?>, Object, Integer> f80203j;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/zyyoona7/wheel/adapter/a$a;", "", "Lkotlin/d1;", "onFinishScroll", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.zyyoona7.wheel.adapter.a$a  reason: collision with other inner class name */
    public interface C0528a {
        void onFinishScroll();
    }

    @JvmOverloads
    public a() {
        this((List) null, 1, (u) null);
    }

    @JvmOverloads
    public a(@Nullable List<? extends T> list) {
        super(list);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list);
    }

    public static /* synthetic */ int y(a aVar, Object obj, boolean z10, int i10, Object obj2) {
        if (obj2 == null) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return aVar.x(obj, z10);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
    }

    private final int z(Object obj, boolean z10) {
        int size = a().size();
        for (int i10 = 0; i10 < size; i10++) {
            if (z10) {
                if (f0.g(e(i10), obj)) {
                    return i10;
                }
            } else if (f0.g(a().get(i10), obj)) {
                return i10;
            }
        }
        return -1;
    }

    public final void A(@Nullable C0528a aVar) {
        this.f80200g = aVar;
    }

    public final void B(@Nullable l<Object, String> lVar) {
        this.f80199f = lVar;
    }

    public final void C(@Nullable b bVar) {
        this.f80202i = bVar;
    }

    public final void D(@Nullable p<? super a<?>, Object, Integer> pVar) {
        this.f80203j = pVar;
    }

    public final void E(int i10) {
        this.f80201h = i10;
    }

    public final void F(@Nullable c cVar) {
        this.f80198e = cVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0018, code lost:
        r0 = r2.toString();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String d(@org.jetbrains.annotations.Nullable java.lang.Object r2) {
        /*
            r1 = this;
            com.zyyoona7.wheel.formatter.c r0 = r1.f80198e
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.a(r2)
            if (r0 != 0) goto L_0x0020
        L_0x000a:
            gm.l<java.lang.Object, java.lang.String> r0 = r1.f80199f
            if (r0 == 0) goto L_0x0016
            java.lang.Object r0 = r0.invoke(r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x0020
        L_0x0016:
            if (r2 == 0) goto L_0x001e
            java.lang.String r0 = r2.toString()
            if (r0 != 0) goto L_0x0020
        L_0x001e:
            java.lang.String r0 = ""
        L_0x0020:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zyyoona7.wheel.adapter.a.d(java.lang.Object):java.lang.String");
    }

    @NotNull
    public String e(int i10) {
        int b10 = b();
        if (b10 == 0) {
            return "";
        }
        if (i()) {
            i10 %= b10;
            if (i10 < 0) {
                i10 += b10;
            }
        } else {
            boolean z10 = false;
            if (i10 >= 0 && i10 < b10) {
                z10 = true;
            }
            if (!z10) {
                return "";
            }
        }
        return d(c(i10));
    }

    @Nullable
    public final <V> List<V> m() {
        List<V> a10 = a();
        if (a10 instanceof List) {
            return a10;
        }
        return null;
    }

    @Nullable
    public final C0528a n() {
        return this.f80200g;
    }

    @Nullable
    public final l<Object, String> o() {
        return this.f80199f;
    }

    @Nullable
    public final <V> V p(int i10) {
        V c10 = c(i10);
        if (c10 == null) {
            return null;
        }
        return c10;
    }

    @Nullable
    public final b q() {
        return this.f80202i;
    }

    @Nullable
    public final p<a<?>, Object, Integer> r() {
        return this.f80203j;
    }

    @Nullable
    public final <V> V s() {
        C0528a aVar = this.f80200g;
        if (aVar != null) {
            aVar.onFinishScroll();
        }
        return p(this.f80201h);
    }

    public final int t() {
        return this.f80201h;
    }

    public final int u() {
        C0528a aVar = this.f80200g;
        if (aVar != null) {
            aVar.onFinishScroll();
        }
        return this.f80201h;
    }

    @Nullable
    public final c v() {
        return this.f80198e;
    }

    @JvmOverloads
    public final int w(@Nullable Object obj) {
        return y(this, obj, false, 2, (Object) null);
    }

    @JvmOverloads
    public final int x(@Nullable Object obj, boolean z10) {
        b bVar = this.f80202i;
        if (bVar != null) {
            return bVar.a(this, obj);
        }
        p<? super a<?>, Object, Integer> pVar = this.f80203j;
        return pVar != null ? pVar.invoke(this, obj).intValue() : z(obj, z10);
    }
}
