package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import android.graphics.DashPathEffect;
import android.graphics.Paint;
import androidx.core.content.ContextCompat;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/graphics/Paint;", "a", "()Landroid/graphics/Paint;"}, k = 3, mv = {1, 7, 1})
final class PingTestShowView$dashLinePaint$2 extends Lambda implements a<Paint> {
    final /* synthetic */ PingTestShowView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PingTestShowView$dashLinePaint$2(PingTestShowView pingTestShowView) {
        super(0);
        this.this$0 = pingTestShowView;
    }

    @NotNull
    /* renamed from: a */
    public final Paint invoke() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        paint.setColor(ContextCompat.getColor(this.this$0.getContext(), c.f.tools_textColorSecondary));
        paint.setAlpha(125);
        paint.setPathEffect(new DashPathEffect(new float[]{10.0f, 20.0f}, 1.0f));
        return paint;
    }
}
