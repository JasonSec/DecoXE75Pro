package zb;

import android.app.Application;
import android.content.ContentResolver;
import android.provider.Settings;
import com.tplink.design.util.accessibility.e;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b \u0010!J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0007R*\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u0012\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR*\u0010\u0018\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00078\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001f\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lzb/a;", "", "Lkotlin/d1;", "h", "", "f", "b", "", "g", "value", "F", "d", "()F", "k", "(F)V", "fontScaleFromSystem", "c", "j", "fontScaleFromApp", "Z", "e", "()Z", "l", "(Z)V", "fontScaleIsCustomized", "Landroid/app/Application;", "Landroid/app/Application;", "a", "()Landroid/app/Application;", "i", "(Landroid/app/Application;)V", "application", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f53454a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static float f53455b = 1.0f;

    /* renamed from: c  reason: collision with root package name */
    private static float f53456c = 1.0f;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f53457d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private static Application f53458e;

    private a() {
    }

    @Nullable
    public final Application a() {
        return f53458e;
    }

    public final float b() {
        return f53457d ? f53456c : f53455b;
    }

    public final float c() {
        return f53456c;
    }

    public final float d() {
        return f53455b;
    }

    public final boolean e() {
        return f53457d;
    }

    public final float f() {
        ContentResolver contentResolver;
        Application application = f53458e;
        if (application == null) {
            return 1.0f;
        }
        if (application != null) {
            try {
                contentResolver = application.getContentResolver();
            } catch (Throwable unused) {
                return 1.0f;
            }
        } else {
            contentResolver = null;
        }
        return Settings.System.getFloat(contentResolver, "font_scale");
    }

    public final boolean g() {
        if (f53457d) {
            return false;
        }
        return !((f53455b > f() ? 1 : (f53455b == f() ? 0 : -1)) == 0);
    }

    public final void h() {
        k(f());
    }

    public final void i(@Nullable Application application) {
        f53458e = application;
    }

    public final void j(float f10) {
        f53456c = f10;
        e eVar = e.f46982a;
        eVar.p(f10);
        eVar.s(b());
    }

    public final void k(float f10) {
        f53455b = f10;
        e eVar = e.f46982a;
        eVar.q(f10);
        eVar.s(b());
    }

    public final void l(boolean z10) {
        f53457d = z10;
        e eVar = e.f46982a;
        eVar.r(z10);
        eVar.s(b());
    }
}
