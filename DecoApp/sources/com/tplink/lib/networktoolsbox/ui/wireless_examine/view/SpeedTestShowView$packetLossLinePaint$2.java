package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.graphics.DashPathEffect;
import android.graphics.Paint;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/graphics/Paint;", "a", "()Landroid/graphics/Paint;"}, k = 3, mv = {1, 7, 1})
final class SpeedTestShowView$packetLossLinePaint$2 extends Lambda implements a<Paint> {

    /* renamed from: a  reason: collision with root package name */
    public static final SpeedTestShowView$packetLossLinePaint$2 f55078a = new SpeedTestShowView$packetLossLinePaint$2();

    SpeedTestShowView$packetLossLinePaint$2() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final Paint invoke() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(4.0f);
        paint.setColor(v.a.f16446c);
        paint.setPathEffect(new DashPathEffect(new float[]{10.0f, 20.0f}, 1.0f));
        return paint;
    }
}
