package com.tplink.lib.networktoolsbox.common.utils.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import com.tplink.lib.networktoolsbox.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001a\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u0006R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/ui/TpGradientView;", "Landroid/view/View;", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/d1;", "draw", "", "startColor", "endColor", "setColor", "a", "I", "b", "Landroid/graphics/Paint;", "c", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", "setPaint", "(Landroid/graphics/Paint;)V", "paint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class TpGradientView extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f54154a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f54155b = -1;

    /* renamed from: c  reason: collision with root package name */
    public Paint f54156c;

    public TpGradientView(@Nullable Context context, @Nullable @androidx.annotation.Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        f0.m(context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.t.ToolsTPGradientView);
        f0.o(obtainStyledAttributes, "context!!.obtainStyledAt…able.ToolsTPGradientView)");
        this.f54154a = obtainStyledAttributes.getColor(c.t.ToolsTPGradientView_tools_gradient_start_color, ContextCompat.getColor(context, c.f.tools_ap_interfer_good_gradient_start));
        this.f54155b = obtainStyledAttributes.getColor(c.t.ToolsTPGradientView_tools_gradient_end_color, ContextCompat.getColor(context, c.f.tools_ap_interfer_good_gradient_end));
        obtainStyledAttributes.recycle();
    }

    public void draw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.draw(canvas);
        Rect clipBounds = canvas.getClipBounds();
        f0.o(clipBounds, "canvas.clipBounds");
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, (float) canvas.getHeight(), this.f54154a, this.f54155b, Shader.TileMode.CLAMP);
        setPaint(new Paint());
        getPaint().setStyle(Paint.Style.FILL);
        getPaint().setShader(linearGradient);
        canvas.drawRect(clipBounds, getPaint());
    }

    @NotNull
    public final Paint getPaint() {
        Paint paint = this.f54156c;
        if (paint != null) {
            return paint;
        }
        f0.S("paint");
        return null;
    }

    public final void setColor(@ColorInt int i10, @ColorInt int i11) {
        this.f54154a = i10;
        this.f54155b = i11;
        invalidate();
    }

    public final void setPaint(@NotNull Paint paint) {
        f0.p(paint, "<set-?>");
        this.f54156c = paint;
    }
}
