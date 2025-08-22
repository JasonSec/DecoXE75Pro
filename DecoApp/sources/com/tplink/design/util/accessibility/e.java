package com.tplink.design.util.accessibility;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b2\u00103J$\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fJ*\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002J\u0014\u0010\u0011\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002J\u0006\u0010\u0012\u001a\u00020\u0007J\u0006\u0010\u0013\u001a\u00020\u0007R*\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00058\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010!\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010$\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\"\u0010&\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001e\"\u0004\b%\u0010 R\"\u0010)\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0016\u001a\u0004\b'\u0010\u0017\"\u0004\b(\u0010\u0019R\"\u0010,\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010\u0019R\"\u0010/\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b-\u0010\u0017\"\u0004\b.\u0010\u0019R\u0018\u00101\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u00100¨\u00064"}, d2 = {"Lcom/tplink/design/util/accessibility/e;", "", "Lkotlin/Function0;", "", "getFontScaleFromSP", "", "getIsFontScaleCustomizedFromSP", "Lkotlin/d1;", "h", "Landroid/content/Context;", "context", "e", "Lcom/tplink/design/util/accessibility/e$a;", "listener", "n", "a", "getIsHighContrastFromSP", "i", "m", "l", "value", "b", "Z", "()Z", "o", "(Z)V", "currentThemeNeedBeHighContrastTheme", "c", "F", "g", "()F", "s", "(F)V", "fontScaleLatest", "d", "q", "fontScaleFromSystem", "p", "fontScaleFromApp", "f", "r", "fontScaleIsCustomized", "j", "t", "isNeedRefreshForDynamicFontScale", "k", "u", "isNeedRefreshForHighContrast", "Lcom/tplink/design/util/accessibility/e$a;", "changeListener", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e f46982a = new e();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f46983b;

    /* renamed from: c  reason: collision with root package name */
    private static float f46984c = 1.0f;

    /* renamed from: d  reason: collision with root package name */
    private static float f46985d = 1.0f;

    /* renamed from: e  reason: collision with root package name */
    private static float f46986e = 1.0f;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f46987f;

    /* renamed from: g  reason: collision with root package name */
    private static boolean f46988g = true;

    /* renamed from: h  reason: collision with root package name */
    private static boolean f46989h = true;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private static a f46990i;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/tplink/design/util/accessibility/e$a;", "", "", "fontScaleLatest", "Lkotlin/d1;", "a", "", "currentThemeNeedBeHighContrastTheme", "b", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(float f10);

        void b(boolean z10);
    }

    private e() {
    }

    private final void e(Context context) {
        f46985d = g.e(context);
    }

    private final void h(gm.a<Float> aVar, gm.a<Boolean> aVar2) {
        f46986e = aVar.invoke().floatValue();
        f46987f = aVar2.invoke().booleanValue();
    }

    public final void a(@NotNull Context context, @NotNull gm.a<Float> aVar, @NotNull gm.a<Boolean> aVar2) {
        f0.p(context, "context");
        f0.p(aVar, "getFontScaleFromSP");
        f0.p(aVar2, "getIsFontScaleCustomizedFromSP");
        if (f46988g) {
            f46988g = false;
            e(context);
            h(aVar, aVar2);
        }
    }

    public final boolean b() {
        return f46983b;
    }

    public final float c() {
        return f46986e;
    }

    public final float d() {
        return f46985d;
    }

    public final boolean f() {
        return f46987f;
    }

    public final float g() {
        return f46984c;
    }

    public final void i(@NotNull gm.a<Boolean> aVar) {
        f0.p(aVar, "getIsHighContrastFromSP");
        if (f46989h) {
            f46989h = false;
            o(aVar.invoke().booleanValue());
        }
    }

    public final boolean j() {
        return f46988g;
    }

    public final boolean k() {
        return f46989h;
    }

    public final void l() {
        f46988g = true;
    }

    public final void m() {
        f46989h = true;
    }

    public final void n(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f46990i = aVar;
    }

    public final void o(boolean z10) {
        a aVar;
        if (!(f46983b == z10 || (aVar = f46990i) == null)) {
            aVar.b(z10);
        }
        f46983b = z10;
    }

    public final void p(float f10) {
        f46986e = f10;
    }

    public final void q(float f10) {
        f46985d = f10;
    }

    public final void r(boolean z10) {
        f46987f = z10;
    }

    public final void s(float f10) {
        a aVar;
        if (!(f46984c == f10) && (aVar = f46990i) != null) {
            aVar.a(f10);
        }
        f46984c = f10;
    }

    public final void t(boolean z10) {
        f46988g = z10;
    }

    public final void u(boolean z10) {
        f46989h = z10;
    }
}
