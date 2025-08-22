package com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl;

import gm.l;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b,\u0010-JA\u0010\u000b\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022'\b\u0002\u0010\n\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005J\b\u0010\f\u001a\u00020\u0003H&J\u0006\u0010\r\u001a\u00020\u0003J\u0010\u0010\u000e\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0010\u001a\u00020\u000fJ\f\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0013H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0013H&R\"\u0010\u001f\u001a\u00020\u00198\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010%\u001a\u00020\u000f8\u0004@\u0004X.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b \u0010\"\"\u0004\b#\u0010$R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010&R5\u0010\n\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010'R\u0014\u0010+\u001a\u00020(8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/a;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Function0;", "Lkotlin/d1;", "successBlock", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "e", "failureBlock", "g", "n", "k", "j", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/TestControlEnum;", "a", "Landroidx/lifecycle/f0;", "d", "", "data", "f", "info", "o", "b", "", "Z", "i", "()Z", "m", "(Z)V", "isTesting", "c", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/TestControlEnum;", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/TestControlEnum;", "l", "(Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/TestControlEnum;)V", "tag", "Lgm/a;", "Lgm/l;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public abstract class a implements CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ CoroutineScope f54939a = CoroutineScopeKt.MainScope();

    /* renamed from: b  reason: collision with root package name */
    private boolean f54940b;

    /* renamed from: c  reason: collision with root package name */
    protected TestControlEnum f54941c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private gm.a<d1> f54942d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private l<? super Throwable, d1> f54943e;

    public static /* synthetic */ void h(a aVar, gm.a aVar2, l lVar, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                aVar2 = null;
            }
            if ((i10 & 2) != 0) {
                lVar = null;
            }
            aVar.g(aVar2, lVar);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
    }

    @NotNull
    public final TestControlEnum a() {
        return c();
    }

    @NotNull
    public abstract Object b();

    /* access modifiers changed from: protected */
    @NotNull
    public final TestControlEnum c() {
        TestControlEnum testControlEnum = this.f54941c;
        if (testControlEnum != null) {
            return testControlEnum;
        }
        f0.S("tag");
        return null;
    }

    @NotNull
    public abstract androidx.lifecycle.f0<?> d();

    public abstract void e(@NotNull Object obj);

    public abstract void f(@NotNull Object obj);

    public final void g(@Nullable gm.a<d1> aVar, @Nullable l<? super Throwable, d1> lVar) {
        this.f54942d = aVar;
        this.f54943e = lVar;
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f54939a.getCoroutineContext();
    }

    /* access modifiers changed from: protected */
    public final boolean i() {
        return this.f54940b;
    }

    public final void j(@Nullable Throwable th2) {
        l<? super Throwable, d1> lVar = this.f54943e;
        if (lVar != null) {
            lVar.invoke(th2);
        }
    }

    public final void k() {
        gm.a<d1> aVar = this.f54942d;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* access modifiers changed from: protected */
    public final void l(@NotNull TestControlEnum testControlEnum) {
        f0.p(testControlEnum, "<set-?>");
        this.f54941c = testControlEnum;
    }

    /* access modifiers changed from: protected */
    public final void m(boolean z10) {
        this.f54940b = z10;
    }

    public abstract void n();

    public abstract void o();
}
