package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.bitmap_recycle.f;
import com.bumptech.glide.load.engine.s;
import java.util.concurrent.locks.Lock;

final class v {

    /* renamed from: a  reason: collision with root package name */
    private static final String f19414a = "DrawableToBitmap";

    /* renamed from: b  reason: collision with root package name */
    private static final e f19415b = new a();

    class a extends f {
        a() {
        }

        public void d(Bitmap bitmap) {
        }
    }

    private v() {
    }

    @Nullable
    static s<Bitmap> a(e eVar, Drawable drawable, int i10, int i11) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z10 = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (!(current instanceof Animatable)) {
            bitmap = b(eVar, current, i10, i11);
            z10 = true;
        } else {
            bitmap = null;
        }
        if (!z10) {
            eVar = f19415b;
        }
        return g.f(bitmap, eVar);
    }

    @Nullable
    private static Bitmap b(e eVar, Drawable drawable, int i10, int i11) {
        if (i10 == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            if (Log.isLoggable(f19414a, 5)) {
                Log.w(f19414a, "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            return null;
        } else if (i11 != Integer.MIN_VALUE || drawable.getIntrinsicHeight() > 0) {
            if (drawable.getIntrinsicWidth() > 0) {
                i10 = drawable.getIntrinsicWidth();
            }
            if (drawable.getIntrinsicHeight() > 0) {
                i11 = drawable.getIntrinsicHeight();
            }
            Lock i12 = j0.i();
            i12.lock();
            Bitmap e10 = eVar.e(i10, i11, Bitmap.Config.ARGB_8888);
            try {
                Canvas canvas = new Canvas(e10);
                drawable.setBounds(0, 0, i10, i11);
                drawable.draw(canvas);
                canvas.setBitmap((Bitmap) null);
                return e10;
            } finally {
                i12.unlock();
            }
        } else {
            if (Log.isLoggable(f19414a, 5)) {
                Log.w(f19414a, "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
            }
            return null;
        }
    }
}
