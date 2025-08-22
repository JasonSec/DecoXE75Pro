package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import androidx.core.content.ContextCompat;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/graphics/Paint;", "a", "()Landroid/graphics/Paint;"}, k = 3, mv = {1, 7, 1})
final class SpeedTestShowView$shadowPaint$2 extends Lambda implements a<Paint> {
    final /* synthetic */ SpeedTestShowView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestShowView$shadowPaint$2(SpeedTestShowView speedTestShowView) {
        super(0);
        this.this$0 = speedTestShowView;
    }

    @NotNull
    /* renamed from: a */
    public final Paint invoke() {
        Paint paint = new Paint(1);
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, (float) this.this$0.getHeight(), ContextCompat.getColor(this.this$0.getContext(), c.f.tools_speed_test_gradient_start_color), ContextCompat.getColor(this.this$0.getContext(), c.f.tools_speed_test_gradient_end_color), Shader.TileMode.CLAMP));
        return paint;
    }
}
