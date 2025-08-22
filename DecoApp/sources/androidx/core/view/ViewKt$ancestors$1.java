package androidx.core.view;

import android.view.ViewParent;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class ViewKt$ancestors$1 extends FunctionReferenceImpl implements l<ViewParent, ViewParent> {

    /* renamed from: a  reason: collision with root package name */
    public static final ViewKt$ancestors$1 f9555a = new ViewKt$ancestors$1();

    ViewKt$ancestors$1() {
        super(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
    }

    /* renamed from: i */
    public final ViewParent invoke(@NotNull ViewParent viewParent) {
        f0.p(viewParent, "p0");
        return viewParent.getParent();
    }
}
