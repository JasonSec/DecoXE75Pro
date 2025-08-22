package com.tplink.lib.networktoolsbox.ui.speedTest;

import android.widget.ImageView;
import androidx.lifecycle.x;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/SpeedDashboardHelper;", "", "<init>", "()V", "a", "Companion", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class SpeedDashboardHelper {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final Companion f54634a = new Companion((u) null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\t\u001a\u00020\b¨\u0006\u000e"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/SpeedDashboardHelper$Companion;", "", "", "speed", "e", "Landroid/widget/ImageView;", "pointer", "Landroidx/lifecycle/f0;", "Landroidx/lifecycle/x;", "lifecycleOwner", "Lkotlin/d1;", "c", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }

        /* access modifiers changed from: private */
        public static final void d(l lVar, Object obj) {
            f0.p(lVar, "$tmp0");
            lVar.invoke(obj);
        }

        /* access modifiers changed from: private */
        public final float e(float f10) {
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            boolean z10 = true;
            if (0.0f <= f10 && f10 <= 1.0f) {
                return (((float) 0) * 33.75f) + (((f10 - 0.0f) / 1.0f) * 33.75f);
            }
            float f18 = 5.0f;
            if (1.0f <= f10 && f10 <= 5.0f) {
                f15 = ((float) 1) * 33.75f;
                f16 = f10 - 1.0f;
                f18 = 4.0f;
            } else {
                if (5.0f <= f10 && f10 <= 10.0f) {
                    f15 = ((float) 2) * 33.75f;
                    f16 = f10 - 5.0f;
                } else {
                    f18 = 20.0f;
                    if (10.0f <= f10 && f10 <= 20.0f) {
                        f13 = ((float) 3) * 33.75f;
                        f17 = f10 - 10.0f;
                    } else {
                        if (20.0f <= f10 && f10 <= 30.0f) {
                            f13 = ((float) 4) * 33.75f;
                            f17 = f10 - 20.0f;
                        } else {
                            if (30.0f <= f10 && f10 <= 50.0f) {
                                f15 = ((float) 5) * 33.75f;
                                f16 = f10 - 30.0f;
                            } else {
                                if (50.0f <= f10 && f10 <= 75.0f) {
                                    f11 = ((float) 6) * 33.75f;
                                    f12 = f10 - 50.0f;
                                } else {
                                    if (75.0f > f10 || f10 > 100.0f) {
                                        z10 = false;
                                    }
                                    if (!z10) {
                                        return 270.0f;
                                    }
                                    f11 = ((float) 7) * 33.75f;
                                    f12 = f10 - 75.0f;
                                }
                                f14 = f12 / 25.0f;
                                return f13 + (f14 * 33.75f);
                            }
                        }
                    }
                    f14 = f17 / 10.0f;
                    return f13 + (f14 * 33.75f);
                }
            }
            f14 = f16 / f18;
            return f13 + (f14 * 33.75f);
        }

        public final void c(@NotNull ImageView imageView, @NotNull androidx.lifecycle.f0<Float> f0Var, @NotNull x xVar) {
            f0.p(imageView, "pointer");
            f0.p(f0Var, ModuleType.MODULE_TYPE.SPEED_TEST);
            f0.p(xVar, "lifecycleOwner");
            f0Var.j(xVar, new a(new SpeedDashboardHelper$Companion$connectPointerWithData$1(imageView)));
        }
    }
}
