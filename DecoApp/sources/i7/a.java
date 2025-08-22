package i7;

import android.app.Activity;
import android.app.Application;
import com.tplink.apps.architecture.lifecycle.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\r\u001a\u00020\u0006J\u0006\u0010\u000e\u001a\u00020\u0006J\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0002J\u0006\u0010\u0012\u001a\u00020\u0002J\u0006\u0010\u0013\u001a\u00020\tJ\u0006\u0010\u0014\u001a\u00020\u0006J\u0006\u0010\u0015\u001a\u00020\tJ\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¨\u0006\u001b"}, d2 = {"Li7/a;", "Lcom/tplink/apps/architecture/lifecycle/a$a;", "", "p", "Landroid/app/Application;", "application", "", "originFontScaleFromCache", "originFontScaleIsCustomized", "Lkotlin/d1;", "o", "customFontSize", "s", "k", "c", "n", "fontSizeIsCustomized", "t", "m", "r", "d", "q", "Landroid/app/Activity;", "activity", "i", "<init>", "()V", "accessibility_release"}, k = 1, mv = {1, 7, 1})
public final class a implements a.C0285a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f33205a = new a();

    private a() {
    }

    private final boolean p() {
        return zb.a.f53454a.g();
    }

    public final float c() {
        return zb.a.f53454a.d();
    }

    public final float d() {
        return zb.a.f53454a.b();
    }

    public void i(@NotNull Activity activity) {
        f0.p(activity, "activity");
        super.i(activity);
        if (p()) {
            r();
            q();
        }
    }

    public final float k() {
        return zb.a.f53454a.c();
    }

    public final boolean m() {
        return zb.a.f53454a.e();
    }

    public final float n() {
        return zb.a.f53454a.f();
    }

    public final void o(@NotNull Application application, float f10, boolean z10) {
        f0.p(application, "application");
        zb.a aVar = zb.a.f53454a;
        aVar.i(application);
        aVar.j(f10);
        aVar.l(z10);
        r();
        com.tplink.apps.architecture.lifecycle.a.p(this);
    }

    public final void q() {
        for (Activity recreate : com.tplink.apps.architecture.lifecycle.a.c()) {
            recreate.recreate();
        }
    }

    public final void r() {
        zb.a.f53454a.h();
    }

    public final void s(float f10) {
        zb.a.f53454a.j(f10);
    }

    public final void t(boolean z10) {
        zb.a.f53454a.l(z10);
    }
}
