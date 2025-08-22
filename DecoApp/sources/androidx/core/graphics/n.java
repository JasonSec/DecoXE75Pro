package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Point;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import androidx.annotation.RequiresApi;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a)\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004H\bø\u0001\u0000\u001a\u001d\u0010\n\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\n\u001a'\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\u0007H\n\u001a'\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\b\u001a#\u0010\u0014\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\b\u001a7\u0010\u0018\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\b\u001a\u0015\u0010\u001b\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\n\u001a\u0015\u0010\u001d\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001cH\n\u0002\u0007\n\u0005\b20\u0001¨\u0006\u001e"}, d2 = {"Landroid/graphics/Bitmap;", "Lkotlin/Function1;", "Landroid/graphics/Canvas;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "block", "a", "", "x", "y", "h", "color", "k", "width", "height", "", "filter", "i", "Landroid/graphics/Bitmap$Config;", "config", "d", "hasAlpha", "Landroid/graphics/ColorSpace;", "colorSpace", "e", "Landroid/graphics/Point;", "p", "b", "Landroid/graphics/PointF;", "c", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class n {
    @NotNull
    public static final Bitmap a(@NotNull Bitmap bitmap, @NotNull l<? super Canvas, d1> lVar) {
        f0.p(bitmap, "<this>");
        f0.p(lVar, "block");
        lVar.invoke(new Canvas(bitmap));
        return bitmap;
    }

    public static final boolean b(@NotNull Bitmap bitmap, @NotNull Point point) {
        int i10;
        f0.p(bitmap, "<this>");
        f0.p(point, "p");
        int width = bitmap.getWidth();
        int i11 = point.x;
        return (i11 >= 0 && i11 < width) && (i10 = point.y) >= 0 && i10 < bitmap.getHeight();
    }

    public static final boolean c(@NotNull Bitmap bitmap, @NotNull PointF pointF) {
        f0.p(bitmap, "<this>");
        f0.p(pointF, "p");
        float f10 = pointF.x;
        if (f10 >= 0.0f && f10 < ((float) bitmap.getWidth())) {
            float f11 = pointF.y;
            return f11 >= 0.0f && f11 < ((float) bitmap.getHeight());
        }
    }

    @NotNull
    public static final Bitmap d(int i10, int i11, @NotNull Bitmap.Config config) {
        f0.p(config, "config");
        Bitmap createBitmap = Bitmap.createBitmap(i10, i11, config);
        f0.o(createBitmap, "createBitmap(width, height, config)");
        return createBitmap;
    }

    @RequiresApi(26)
    @NotNull
    @SuppressLint({"ClassVerificationFailure"})
    public static final Bitmap e(int i10, int i11, @NotNull Bitmap.Config config, boolean z10, @NotNull ColorSpace colorSpace) {
        f0.p(config, "config");
        f0.p(colorSpace, "colorSpace");
        Bitmap a10 = Bitmap.createBitmap(i10, i11, config, z10, colorSpace);
        f0.o(a10, "createBitmap(width, heig…ig, hasAlpha, colorSpace)");
        return a10;
    }

    public static /* synthetic */ Bitmap f(int i10, int i11, Bitmap.Config config, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            config = Bitmap.Config.ARGB_8888;
        }
        f0.p(config, "config");
        Bitmap createBitmap = Bitmap.createBitmap(i10, i11, config);
        f0.o(createBitmap, "createBitmap(width, height, config)");
        return createBitmap;
    }

    public static /* synthetic */ Bitmap g(int i10, int i11, Bitmap.Config config, boolean z10, ColorSpace colorSpace, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            config = Bitmap.Config.ARGB_8888;
        }
        if ((i12 & 8) != 0) {
            z10 = true;
        }
        if ((i12 & 16) != 0) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            f0.o(colorSpace, "get(ColorSpace.Named.SRGB)");
        }
        f0.p(config, "config");
        f0.p(colorSpace, "colorSpace");
        Bitmap a10 = Bitmap.createBitmap(i10, i11, config, z10, colorSpace);
        f0.o(a10, "createBitmap(width, heig…ig, hasAlpha, colorSpace)");
        return a10;
    }

    public static final int h(@NotNull Bitmap bitmap, int i10, int i11) {
        f0.p(bitmap, "<this>");
        return bitmap.getPixel(i10, i11);
    }

    @NotNull
    public static final Bitmap i(@NotNull Bitmap bitmap, int i10, int i11, boolean z10) {
        f0.p(bitmap, "<this>");
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, z10);
        f0.o(createScaledBitmap, "createScaledBitmap(this, width, height, filter)");
        return createScaledBitmap;
    }

    public static /* synthetic */ Bitmap j(Bitmap bitmap, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z10 = true;
        }
        f0.p(bitmap, "<this>");
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, z10);
        f0.o(createScaledBitmap, "createScaledBitmap(this, width, height, filter)");
        return createScaledBitmap;
    }

    public static final void k(@NotNull Bitmap bitmap, int i10, int i11, @ColorInt int i12) {
        f0.p(bitmap, "<this>");
        bitmap.setPixel(i10, i11, i12);
    }
}
