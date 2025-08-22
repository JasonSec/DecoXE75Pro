package com.tplink.tpm5.component.quicksetup.viewmodel;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.q1;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import td.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u000e\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007\u001a\u0016\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0001¨\u0006\u0007"}, d2 = {"Landroidx/camera/core/q1;", "Landroid/graphics/Bitmap;", "b", "", "angle", "bitmap", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class j {
    @NotNull
    public static final Bitmap a(int i10, @NotNull Bitmap bitmap) {
        Bitmap bitmap2;
        f0.p(bitmap, "bitmap");
        Matrix matrix = new Matrix();
        matrix.postRotate((float) i10);
        try {
            bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (OutOfMemoryError e10) {
            a.g("Camera", String.valueOf(e10.getMessage()));
            bitmap2 = null;
        }
        if (bitmap2 == null) {
            bitmap2 = bitmap;
        }
        if (!f0.g(bitmap, bitmap2)) {
            bitmap.recycle();
        }
        return bitmap2;
    }

    @Nullable
    @SuppressLint({"RestrictedApi"})
    public static final Bitmap b(@NotNull q1 q1Var) {
        byte[] bArr;
        f0.p(q1Var, "<this>");
        boolean p10 = ImageUtil.p(q1Var);
        int format = q1Var.getFormat();
        boolean z10 = true;
        if (format != 35) {
            bArr = format != 256 ? new byte[]{0} : !p10 ? ImageUtil.k(q1Var) : ImageUtil.l(q1Var, q1Var.t2(), 100);
        } else {
            bArr = ImageUtil.r(q1Var, p10 ? q1Var.t2() : null, 100);
        }
        f0.o(bArr, "if (imageFormat == Image…     byteArrayOf(0)\n    }");
        if (bArr.length != 0) {
            z10 = false;
        }
        if (z10) {
            return null;
        }
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, (BitmapFactory.Options) null);
        if (q1Var.e3().c() % 180 == 0) {
            return decodeByteArray;
        }
        int c10 = q1Var.e3().c();
        f0.o(decodeByteArray, "targetBitmap");
        return a(c10, decodeByteArray);
    }
}
