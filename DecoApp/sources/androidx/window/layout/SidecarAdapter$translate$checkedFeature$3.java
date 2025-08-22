package androidx.window.layout;

import androidx.window.sidecar.SidecarDisplayFeature;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/window/sidecar/SidecarDisplayFeature;", "", "a", "(Landroidx/window/sidecar/SidecarDisplayFeature;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0})
final class SidecarAdapter$translate$checkedFeature$3 extends Lambda implements l<SidecarDisplayFeature, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final SidecarAdapter$translate$checkedFeature$3 f15377a = new SidecarAdapter$translate$checkedFeature$3();

    SidecarAdapter$translate$checkedFeature$3() {
        super(1);
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull SidecarDisplayFeature sidecarDisplayFeature) {
        f0.p(sidecarDisplayFeature, "$this$require");
        boolean z10 = true;
        if (!(sidecarDisplayFeature.getType() != 1 || sidecarDisplayFeature.getRect().width() == 0 || sidecarDisplayFeature.getRect().height() == 0)) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
