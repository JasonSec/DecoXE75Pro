package org.koin.core.definition;

import gm.l;
import gm.p;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.scope.Scope;
import rp.a;
import rp.b;
import rp.c;
import rp.e;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B+\u0012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010N\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010N\u0012\n\u0010X\u001a\u0006\u0012\u0002\b\u00030\u0013¢\u0006\u0004\bY\u0010ZJ\u0006\u0010\u0004\u001a\u00020\u0003J\u0006\u0010\u0006\u001a\u00020\u0005J\u001b\u0010\t\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\f\u001a\u00020\u000bH\u0016J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0006\u0010\u0011\u001a\u00020\u0005R:\u0010\u001a\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u0012j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013`\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 RC\u0010,\u001a#\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00028\u00000\"j\b\u0012\u0004\u0012\u00028\u0000`%¢\u0006\u0002\b&8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+R\"\u00103\u001a\u00020-8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010B\u001a\u00020<8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b5\u0010?\"\u0004\b@\u0010AR>\u0010J\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010Cj\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`D8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bE\u0010G\"\u0004\bH\u0010IR>\u0010M\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010Cj\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`K8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b/\u0010F\u001a\u0004\b=\u0010G\"\u0004\bL\u0010IR\u0019\u0010S\u001a\u0004\u0018\u00010N8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0019\u0010U\u001a\u0004\u0018\u00010N8\u0006¢\u0006\f\n\u0004\b7\u0010P\u001a\u0004\bT\u0010RR\u001b\u0010X\u001a\u0006\u0012\u0002\b\u00030\u00138\u0006¢\u0006\f\n\u0004\bQ\u0010V\u001a\u0004\bO\u0010W¨\u0006["}, d2 = {"Lorg/koin/core/definition/BeanDefinition;", "T", "", "", "n", "Lkotlin/d1;", "b", "Lrp/c;", "context", "o", "(Lrp/c;)Ljava/lang/Object;", "", "toString", "other", "equals", "", "hashCode", "a", "Ljava/util/ArrayList;", "Lkotlin/reflect/d;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "m", "()Ljava/util/ArrayList;", "w", "(Ljava/util/ArrayList;)V", "secondaryTypes", "Lrp/a;", "Lrp/a;", "d", "()Lrp/a;", "q", "(Lrp/a;)V", "instance", "Lkotlin/Function2;", "Lorg/koin/core/scope/Scope;", "Ltp/a;", "Lorg/koin/core/definition/Definition;", "Lkotlin/ExtensionFunctionType;", "c", "Lgm/p;", "()Lgm/p;", "p", "(Lgm/p;)V", "definition", "Lorg/koin/core/definition/d;", "Lorg/koin/core/definition/d;", "h", "()Lorg/koin/core/definition/d;", "u", "(Lorg/koin/core/definition/d;)V", "options", "Lorg/koin/core/definition/e;", "e", "Lorg/koin/core/definition/e;", "j", "()Lorg/koin/core/definition/e;", "v", "(Lorg/koin/core/definition/e;)V", "properties", "Lorg/koin/core/definition/Kind;", "f", "Lorg/koin/core/definition/Kind;", "()Lorg/koin/core/definition/Kind;", "r", "(Lorg/koin/core/definition/Kind;)V", "kind", "Lkotlin/Function1;", "Lorg/koin/core/definition/OnReleaseCallback;", "g", "Lgm/l;", "()Lgm/l;", "t", "(Lgm/l;)V", "onRelease", "Lorg/koin/core/definition/OnCloseCallback;", "s", "onClose", "Lup/a;", "i", "Lup/a;", "k", "()Lup/a;", "qualifier", "l", "scopeName", "Lkotlin/reflect/d;", "()Lkotlin/reflect/d;", "primaryType", "<init>", "(Lup/a;Lup/a;Lkotlin/reflect/d;)V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class BeanDefinition<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<d<?>> f103500a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private a<T> f103501b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public p<? super Scope, ? super tp.a, ? extends T> f103502c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private d f103503d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private e f103504e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public Kind f103505f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private l<? super T, d1> f103506g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private l<? super T, d1> f103507h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private final up.a f103508i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private final up.a f103509j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final d<?> f103510k;

    public BeanDefinition(@Nullable up.a aVar, @Nullable up.a aVar2, @NotNull d<?> dVar) {
        f0.q(dVar, "primaryType");
        this.f103508i = aVar;
        this.f103509j = aVar2;
        this.f103510k = dVar;
        this.f103500a = new ArrayList<>();
        this.f103503d = new d(false, false, 3, (u) null);
        this.f103504e = new e((Map) null, 1, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BeanDefinition(up.a aVar, up.a aVar2, d dVar, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : aVar, (i10 & 2) != 0 ? null : aVar2, dVar);
    }

    public final void a() {
        a<T> aVar = this.f103501b;
        if (aVar != null) {
            aVar.a();
        }
        this.f103501b = null;
    }

    public final void b() {
        a<T> aVar;
        Kind kind = this.f103505f;
        if (kind == null) {
            f0.S("kind");
        }
        int i10 = a.f103512a[kind.ordinal()];
        if (i10 == 1) {
            aVar = new e<>(this);
        } else if (i10 == 2) {
            aVar = new b<>(this);
        } else if (i10 == 3) {
            aVar = new rp.d<>(this);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.f103501b = aVar;
    }

    @NotNull
    public final p<Scope, tp.a, T> c() {
        p<? super Scope, ? super tp.a, ? extends T> pVar = this.f103502c;
        if (pVar == null) {
            f0.S("definition");
        }
        return pVar;
    }

    @Nullable
    public final a<T> d() {
        return this.f103501b;
    }

    @NotNull
    public final Kind e() {
        Kind kind = this.f103505f;
        if (kind == null) {
            f0.S("kind");
        }
        return kind;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!f0.g(BeanDefinition.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj != null) {
            BeanDefinition beanDefinition = (BeanDefinition) obj;
            return !(f0.g(this.f103508i, beanDefinition.f103508i) ^ true) && !(f0.g(this.f103510k, beanDefinition.f103510k) ^ true);
        }
        throw new TypeCastException("null cannot be cast to non-null type org.koin.core.definition.BeanDefinition<*>");
    }

    @Nullable
    public final l<T, d1> f() {
        return this.f103507h;
    }

    @Nullable
    public final l<T, d1> g() {
        return this.f103506g;
    }

    @NotNull
    public final d h() {
        return this.f103503d;
    }

    public int hashCode() {
        up.a aVar = this.f103508i;
        return ((aVar != null ? aVar.hashCode() : 0) * 31) + this.f103510k.hashCode();
    }

    @NotNull
    public final d<?> i() {
        return this.f103510k;
    }

    @NotNull
    public final e j() {
        return this.f103504e;
    }

    @Nullable
    public final up.a k() {
        return this.f103508i;
    }

    @Nullable
    public final up.a l() {
        return this.f103509j;
    }

    @NotNull
    public final ArrayList<d<?>> m() {
        return this.f103500a;
    }

    public final boolean n() {
        return this.f103509j != null;
    }

    public final <T> T o(@NotNull c cVar) {
        T c10;
        f0.q(cVar, "context");
        a<T> aVar = this.f103501b;
        if (aVar != null && (c10 = aVar.c(cVar)) != null) {
            return c10;
        }
        throw new IllegalStateException(("Definition without any InstanceContext - " + this).toString());
    }

    public final void p(@NotNull p<? super Scope, ? super tp.a, ? extends T> pVar) {
        f0.q(pVar, "<set-?>");
        this.f103502c = pVar;
    }

    public final void q(@Nullable a<T> aVar) {
        this.f103501b = aVar;
    }

    public final void r(@NotNull Kind kind) {
        f0.q(kind, "<set-?>");
        this.f103505f = kind;
    }

    public final void s(@Nullable l<? super T, d1> lVar) {
        this.f103507h = lVar;
    }

    public final void t(@Nullable l<? super T, d1> lVar) {
        this.f103506g = lVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0049, code lost:
        if (r2 != null) goto L_0x004d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x002b, code lost:
        if (r1 != null) goto L_0x002f;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r15 = this;
            org.koin.core.definition.Kind r0 = r15.f103505f
            if (r0 != 0) goto L_0x0009
            java.lang.String r1 = "kind"
            kotlin.jvm.internal.f0.S(r1)
        L_0x0009:
            java.lang.String r0 = r0.toString()
            up.a r1 = r15.f103508i
            java.lang.String r2 = "', "
            java.lang.String r3 = ""
            if (r1 == 0) goto L_0x002e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "name:'"
            r1.append(r4)
            up.a r4 = r15.f103508i
            r1.append(r4)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            if (r1 == 0) goto L_0x002e
            goto L_0x002f
        L_0x002e:
            r1 = r3
        L_0x002f:
            up.a r4 = r15.f103509j
            if (r4 == 0) goto L_0x004c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "scope:'"
            r4.append(r5)
            up.a r5 = r15.f103509j
            r4.append(r5)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            if (r2 == 0) goto L_0x004c
            goto L_0x004d
        L_0x004c:
            r2 = r3
        L_0x004d:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "primary_type:'"
            r4.append(r5)
            kotlin.reflect.d<?> r5 = r15.f103510k
            java.lang.String r5 = xp.a.a(r5)
            r4.append(r5)
            r5 = 39
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.util.ArrayList<kotlin.reflect.d<?>> r5 = r15.f103500a
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ 1
            if (r5 == 0) goto L_0x0095
            java.util.ArrayList<kotlin.reflect.d<?>> r6 = r15.f103500a
            java.lang.String r7 = ","
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1 r12 = org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1.f103511a
            r13 = 30
            r14 = 0
            java.lang.String r3 = kotlin.collections.CollectionsKt___CollectionsKt.h3(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = ", secondary_type:"
            r5.append(r6)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
        L_0x0095:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "[type:"
            r5.append(r6)
            r5.append(r0)
            r0 = 44
            r5.append(r0)
            r5.append(r2)
            r5.append(r1)
            r5.append(r4)
            r5.append(r3)
            r0 = 93
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.koin.core.definition.BeanDefinition.toString():java.lang.String");
    }

    public final void u(@NotNull d dVar) {
        f0.q(dVar, "<set-?>");
        this.f103503d = dVar;
    }

    public final void v(@NotNull e eVar) {
        f0.q(eVar, "<set-?>");
        this.f103504e = eVar;
    }

    public final void w(@NotNull ArrayList<d<?>> arrayList) {
        f0.q(arrayList, "<set-?>");
        this.f103500a = arrayList;
    }
}
