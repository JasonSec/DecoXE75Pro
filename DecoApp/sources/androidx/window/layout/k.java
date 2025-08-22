package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;
import androidx.window.core.b;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.l;
import androidx.window.layout.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Landroidx/window/layout/k;", "", "Landroid/app/Activity;", "activity", "Landroidx/window/core/b;", "bounds", "", "c", "Landroidx/window/extensions/layout/FoldingFeature;", "oemFeature", "Landroidx/window/layout/l;", "a", "(Landroid/app/Activity;Landroidx/window/extensions/layout/FoldingFeature;)Landroidx/window/layout/l;", "Landroidx/window/extensions/layout/WindowLayoutInfo;", "info", "Landroidx/window/layout/u;", "b", "(Landroid/app/Activity;Landroidx/window/extensions/layout/WindowLayoutInfo;)Landroidx/window/layout/u;", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
public final class k {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final k f15421a = new k();

    private k() {
    }

    private final boolean c(Activity activity, b bVar) {
        Rect a10 = w.f15464b.c(activity).a();
        if (bVar.h()) {
            return false;
        }
        if (bVar.f() != a10.width() && bVar.b() != a10.height()) {
            return false;
        }
        if (bVar.f() >= a10.width() || bVar.b() >= a10.height()) {
            return (bVar.f() == a10.width() && bVar.b() == a10.height()) ? false : true;
        }
        return false;
    }

    @Nullable
    public final l a(@NotNull Activity activity, @NotNull FoldingFeature foldingFeature) {
        m.b bVar;
        l.c cVar;
        f0.p(activity, "activity");
        f0.p(foldingFeature, "oemFeature");
        int type = foldingFeature.getType();
        if (type == 1) {
            bVar = m.b.f15438b.a();
        } else if (type != 2) {
            return null;
        } else {
            bVar = m.b.f15438b.b();
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            cVar = l.c.f15431c;
        } else if (state != 2) {
            return null;
        } else {
            cVar = l.c.f15432d;
        }
        Rect bounds = foldingFeature.getBounds();
        f0.o(bounds, "oemFeature.bounds");
        if (!c(activity, new b(bounds))) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        f0.o(bounds2, "oemFeature.bounds");
        return new m(new b(bounds2), bVar, cVar);
    }

    @NotNull
    public final u b(@NotNull Activity activity, @NotNull WindowLayoutInfo windowLayoutInfo) {
        l lVar;
        f0.p(activity, "activity");
        f0.p(windowLayoutInfo, "info");
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        f0.o(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                k kVar = f15421a;
                f0.o(foldingFeature, "feature");
                lVar = kVar.a(activity, foldingFeature);
            } else {
                lVar = null;
            }
            if (lVar != null) {
                arrayList.add(lVar);
            }
        }
        return new u(arrayList);
    }
}
