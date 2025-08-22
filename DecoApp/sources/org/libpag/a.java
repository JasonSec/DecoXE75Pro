package org.libpag;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import android.os.Build;

abstract class a {
    static Bitmap a(int i10, int i11) {
        Bitmap bitmap = null;
        if (i10 == 0 || i11 == 0) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            HardwareBuffer a10 = HardwareBuffer.create(i10, i11, 1, 1, 307);
            if (a10 != null) {
                try {
                    Bitmap a11 = Bitmap.wrapHardwareBuffer(a10, ColorSpace.get(ColorSpace.Named.SRGB));
                    a10.close();
                    bitmap = a11;
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            if (bitmap != null) {
                return bitmap;
            }
        }
        return Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
    }
}
