package com.tplink.design.picker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import com.zyyoona7.wheel.WheelView;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\"\u001a\u00020!\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010B\u0012\b\b\u0002\u0010D\u001a\u00020\r¢\u0006\u0004\bE\u0010FJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002JX\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0002J\u0018\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\rH\u0014J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R*\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020\r8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00100\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00158\u0006@FX\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R*\u00106\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00158\u0006@FX\u000e¢\u0006\u0012\n\u0004\b6\u00101\u001a\u0004\b7\u00103\"\u0004\b8\u00105R*\u00109\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00158\u0006@FX\u000e¢\u0006\u0012\n\u0004\b9\u00101\u001a\u0004\b:\u00103\"\u0004\b;\u00105R*\u0010<\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00158\u0006@FX\u000e¢\u0006\u0012\n\u0004\b<\u00101\u001a\u0004\b=\u00103\"\u0004\b>\u00105R,\u0010?\u001a\u00020\r2\b\b\u0001\u0010)\u001a\u00020\r8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b?\u0010+\u001a\u0004\b@\u0010-\"\u0004\bA\u0010/¨\u0006G"}, d2 = {"Lcom/tplink/design/picker/TPWheelView;", "Lcom/zyyoona7/wheel/WheelView;", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/d1;", "drawCurtainRect", "", "getClipLeft", "getClipRight", "getSelectedItemTopLimit", "getSelectedItemBottomLimit", "", "fieldName", "", "getInternalIntFieldValue", "left", "top", "right", "bottom", "radiusX", "radiusY", "", "tl", "tr", "br", "bl", "Landroid/graphics/Path;", "buildRoundedRect", "updateCurtainPath", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "onDraw", "Landroid/content/Context;", "context", "Landroid/content/Context;", "Landroid/graphics/Paint;", "curtainPaint", "Landroid/graphics/Paint;", "curtainPath", "Landroid/graphics/Path;", "value", "curtainCornerSize", "I", "getCurtainCornerSize", "()I", "setCurtainCornerSize", "(I)V", "curtainCornerTopLeft", "Z", "getCurtainCornerTopLeft", "()Z", "setCurtainCornerTopLeft", "(Z)V", "curtainCornerTopRight", "getCurtainCornerTopRight", "setCurtainCornerTopRight", "curtainCornerBottomLeft", "getCurtainCornerBottomLeft", "setCurtainCornerBottomLeft", "curtainCornerBottomRight", "getCurtainCornerBottomRight", "setCurtainCornerBottomRight", "curtainPrimaryColor", "getCurtainPrimaryColor", "setCurtainPrimaryColor", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPWheelView extends WheelView {
    @NotNull
    private Context context;
    private boolean curtainCornerBottomLeft;
    private boolean curtainCornerBottomRight;
    private int curtainCornerSize;
    private boolean curtainCornerTopLeft;
    private boolean curtainCornerTopRight;
    @NotNull
    private final Paint curtainPaint;
    @Nullable
    private Path curtainPath;
    @ColorInt
    private int curtainPrimaryColor;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelView(@NotNull Context context2) {
        this(context2, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context2, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelView(@NotNull Context context2, @Nullable AttributeSet attributeSet) {
        this(context2, attributeSet, 0, 4, (u) null);
        f0.p(context2, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelView(@NotNull Context context2, @Nullable AttributeSet attributeSet, int i10) {
        super(context2, attributeSet, i10);
        f0.p(context2, "context");
        this.context = context2;
        boolean z10 = true;
        this.curtainPaint = new Paint(1);
        Context context3 = getContext();
        f0.o(context3, "getContext()");
        this.context = context3;
        TypedArray obtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, b.q.TPWheelView, i10, 0);
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…eelView, defStyleAttr, 0)");
        setCurtainCornerSize(obtainStyledAttributes.getDimensionPixelSize(b.q.TPWheelView_wv_curtainCornerSize, 0));
        z10 = this.curtainCornerSize <= 0 ? false : z10;
        setCurtainCornerTopLeft(obtainStyledAttributes.getBoolean(b.q.TPWheelView_wv_curtainCornerTopLeft, z10));
        setCurtainCornerTopRight(obtainStyledAttributes.getBoolean(b.q.TPWheelView_wv_curtainCornerTopRight, z10));
        setCurtainCornerBottomLeft(obtainStyledAttributes.getBoolean(b.q.TPWheelView_wv_curtainCornerBottomLeft, z10));
        setCurtainCornerBottomRight(obtainStyledAttributes.getBoolean(b.q.TPWheelView_wv_curtainCornerBottomRight, z10));
        int i11 = b.q.TPWheelView_wv_curtainColorPrimary;
        if (obtainStyledAttributes.hasValue(i11)) {
            setCurtainPrimaryColor(obtainStyledAttributes.getColor(i11, getCurtainColor()));
            setCurtainColor(0);
        } else {
            setCurtainPrimaryColor(getCurtainColor());
        }
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPWheelView(Context context2, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context2, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final Path buildRoundedRect(float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, boolean z11, boolean z12, boolean z13) {
        Path path = new Path();
        if (f14 < 0.0f) {
            f14 = 0.0f;
        }
        if (f15 < 0.0f) {
            f15 = 0.0f;
        }
        float f16 = f12 - f10;
        float f17 = f13 - f11;
        float f18 = (float) 2;
        float f19 = f16 / f18;
        if (f14 > f19) {
            f14 = f19;
        }
        float f20 = f17 / f18;
        if (f15 > f20) {
            f15 = f20;
        }
        float f21 = f16 - (f18 * f14);
        float f22 = f17 - (f18 * f15);
        path.moveTo(f12, f11 + f15);
        float f23 = -f15;
        if (z11) {
            path.rQuadTo(0.0f, f23, -f14, f23);
        } else {
            path.rLineTo(0.0f, f23);
            path.rLineTo(-f14, 0.0f);
        }
        path.rLineTo(-f21, 0.0f);
        float f24 = -f14;
        if (z10) {
            path.rQuadTo(f24, 0.0f, f24, f15);
        } else {
            path.rLineTo(f24, 0.0f);
            path.rLineTo(0.0f, f15);
        }
        path.rLineTo(0.0f, f22);
        if (z13) {
            path.rQuadTo(0.0f, f15, f14, f15);
        } else {
            path.rLineTo(0.0f, f15);
            path.rLineTo(f14, 0.0f);
        }
        path.rLineTo(f21, 0.0f);
        if (z12) {
            path.rQuadTo(f14, 0.0f, f14, -f15);
        } else {
            path.rLineTo(f14, 0.0f);
            path.rLineTo(0.0f, -f15);
        }
        path.rLineTo(0.0f, -f22);
        path.close();
        return path;
    }

    private final void drawCurtainRect(Canvas canvas) {
        if (isShowCurtain()) {
            if (this.curtainPath == null) {
                updateCurtainPath();
            }
            Path path = this.curtainPath;
            if (path != null) {
                canvas.drawPath(path, this.curtainPaint);
            }
        }
    }

    private final float getClipLeft() {
        return (float) getInternalIntFieldValue("clipLeft");
    }

    private final float getClipRight() {
        return (float) getInternalIntFieldValue("clipRight");
    }

    private final int getInternalIntFieldValue(String str) {
        Field declaredField = WheelView.class.getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField.getInt(this);
    }

    private final float getSelectedItemBottomLimit() {
        return (float) getInternalIntFieldValue("selectedItemBottomLimit");
    }

    private final float getSelectedItemTopLimit() {
        return (float) getInternalIntFieldValue("selectedItemTopLimit");
    }

    private final void updateCurtainPath() {
        float clipLeft = getClipLeft();
        float selectedItemTopLimit = getSelectedItemTopLimit();
        float clipRight = getClipRight();
        float selectedItemBottomLimit = getSelectedItemBottomLimit();
        int i10 = this.curtainCornerSize;
        this.curtainPath = buildRoundedRect(clipLeft, selectedItemTopLimit, clipRight, selectedItemBottomLimit, (float) i10, (float) i10, this.curtainCornerTopLeft, this.curtainCornerTopRight, this.curtainCornerBottomRight, this.curtainCornerBottomLeft);
    }

    public final boolean getCurtainCornerBottomLeft() {
        return this.curtainCornerBottomLeft;
    }

    public final boolean getCurtainCornerBottomRight() {
        return this.curtainCornerBottomRight;
    }

    public final int getCurtainCornerSize() {
        return this.curtainCornerSize;
    }

    public final boolean getCurtainCornerTopLeft() {
        return this.curtainCornerTopLeft;
    }

    public final boolean getCurtainCornerTopRight() {
        return this.curtainCornerTopRight;
    }

    public final int getCurtainPrimaryColor() {
        return this.curtainPrimaryColor;
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        drawCurtainRect(canvas);
        super.onDraw(canvas);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        updateCurtainPath();
    }

    public final void setCurtainCornerBottomLeft(boolean z10) {
        if (z10 != this.curtainCornerBottomLeft) {
            this.curtainCornerBottomLeft = z10;
            if (isShowCurtain()) {
                invalidate();
            }
        }
    }

    public final void setCurtainCornerBottomRight(boolean z10) {
        if (z10 != this.curtainCornerBottomRight) {
            this.curtainCornerBottomRight = z10;
            if (isShowCurtain()) {
                invalidate();
            }
        }
    }

    public final void setCurtainCornerSize(int i10) {
        if (i10 != this.curtainCornerSize) {
            this.curtainCornerSize = i10;
            if (isShowCurtain()) {
                invalidate();
            }
        }
    }

    public final void setCurtainCornerTopLeft(boolean z10) {
        if (z10 != this.curtainCornerTopLeft) {
            this.curtainCornerTopLeft = z10;
            if (isShowCurtain()) {
                invalidate();
            }
        }
    }

    public final void setCurtainCornerTopRight(boolean z10) {
        if (z10 != this.curtainCornerTopRight) {
            this.curtainCornerTopRight = z10;
            if (isShowCurtain()) {
                invalidate();
            }
        }
    }

    public final void setCurtainPrimaryColor(@ColorInt int i10) {
        if (i10 != this.curtainPrimaryColor) {
            this.curtainPrimaryColor = i10;
            this.curtainPaint.setColor(i10);
            setCurtainColor(0);
            if (isShowCurtain()) {
                invalidate();
            }
        }
    }
}
