package androidx.navigation;

import androidx.annotation.IdRes;
import androidx.navigation.h0;
import gm.l;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b!\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b6\u00104J+\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007J)\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007J\u001f\u0010\u000f\u001a\u00020\u00062\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007J\u000f\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010 \u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00168F@FX\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR*\u0010(\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028\u0006@@X\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R.\u0010/\u001a\u0004\u0018\u00010\n2\b\u0010!\u001a\u0004\u0018\u00010\n8\u0006@BX\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u00100\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0017R\u0016\u00101\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010\u0017R*\u00105\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028F@GX\u000e¢\u0006\u0012\u0012\u0004\b3\u00104\u001a\u0004\b\"\u0010%\"\u0004\b2\u0010'¨\u00067"}, d2 = {"Landroidx/navigation/NavOptionsBuilder;", "", "", "id", "Lkotlin/Function1;", "Landroidx/navigation/r0;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "popUpToBuilder", "i", "", "route", "j", "Landroidx/navigation/f;", "animBuilder", "a", "Landroidx/navigation/h0;", "b", "()Landroidx/navigation/h0;", "Landroidx/navigation/h0$a;", "Landroidx/navigation/h0$a;", "builder", "", "Z", "c", "()Z", "m", "(Z)V", "launchSingleTop", "<set-?>", "h", "q", "restoreState", "value", "d", "I", "f", "()I", "o", "(I)V", "popUpToId", "e", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "p", "(Ljava/lang/String;)V", "popUpToRoute", "inclusive", "saveState", "n", "getPopUpTo$annotations", "()V", "popUpTo", "<init>", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
@NavOptionsDsl
public final class NavOptionsBuilder {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final h0.a f12577a = new h0.a();

    /* renamed from: b  reason: collision with root package name */
    private boolean f12578b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f12579c;
    @IdRes

    /* renamed from: d  reason: collision with root package name */
    private int f12580d = -1;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f12581e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f12582f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f12583g;

    @Deprecated(message = "Use the popUpToId property.")
    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void k(NavOptionsBuilder navOptionsBuilder, int i10, l lVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            lVar = NavOptionsBuilder$popUpTo$1.f12584a;
        }
        navOptionsBuilder.i(i10, lVar);
    }

    public static /* synthetic */ void l(NavOptionsBuilder navOptionsBuilder, String str, l lVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = NavOptionsBuilder$popUpTo$2.f12585a;
        }
        navOptionsBuilder.j(str, lVar);
    }

    private final void p(String str) {
        if (str == null) {
            return;
        }
        if (!u.U1(str)) {
            this.f12581e = str;
            this.f12582f = false;
            return;
        }
        throw new IllegalArgumentException("Cannot pop up to an empty route".toString());
    }

    public final void a(@NotNull l<? super f, d1> lVar) {
        f0.p(lVar, "animBuilder");
        f fVar = new f();
        lVar.invoke(fVar);
        this.f12577a.b(fVar.a()).c(fVar.b()).e(fVar.c()).f(fVar.d());
    }

    @NotNull
    public final h0 b() {
        h0.a aVar = this.f12577a;
        aVar.d(this.f12578b);
        aVar.m(this.f12579c);
        String str = this.f12581e;
        if (str != null) {
            aVar.j(str, this.f12582f, this.f12583g);
        } else {
            aVar.h(this.f12580d, this.f12582f, this.f12583g);
        }
        return aVar.a();
    }

    public final boolean c() {
        return this.f12578b;
    }

    public final int d() {
        return this.f12580d;
    }

    public final int f() {
        return this.f12580d;
    }

    @Nullable
    public final String g() {
        return this.f12581e;
    }

    public final boolean h() {
        return this.f12579c;
    }

    public final void i(@IdRes int i10, @NotNull l<? super r0, d1> lVar) {
        f0.p(lVar, "popUpToBuilder");
        o(i10);
        p((String) null);
        r0 r0Var = new r0();
        lVar.invoke(r0Var);
        this.f12582f = r0Var.a();
        this.f12583g = r0Var.b();
    }

    public final void j(@NotNull String str, @NotNull l<? super r0, d1> lVar) {
        f0.p(str, "route");
        f0.p(lVar, "popUpToBuilder");
        p(str);
        o(-1);
        r0 r0Var = new r0();
        lVar.invoke(r0Var);
        this.f12582f = r0Var.a();
        this.f12583g = r0Var.b();
    }

    public final void m(boolean z10) {
        this.f12578b = z10;
    }

    @Deprecated(message = "Use the popUpTo function and passing in the id.")
    public final void n(int i10) {
        k(this, i10, (l) null, 2, (Object) null);
    }

    public final void o(int i10) {
        this.f12580d = i10;
        this.f12582f = false;
    }

    public final void q(boolean z10) {
        this.f12579c = z10;
    }
}
