package org.libpag;

import android.graphics.Bitmap;
import org.extra.tools.a;

public class PAGDecoder {
    private long nativeContext;

    static {
        a.e("pag");
        nativeInit();
    }

    private PAGDecoder(long j10) {
        this.nativeContext = j10;
    }

    public static PAGDecoder Make(PAGComposition pAGComposition) {
        return Make(pAGComposition, pAGComposition.frameRate(), 1.0f);
    }

    public static PAGDecoder Make(PAGComposition pAGComposition, float f10, float f11) {
        long MakeFrom = MakeFrom(pAGComposition, f10, f11);
        if (MakeFrom == 0) {
            return null;
        }
        return new PAGDecoder(MakeFrom);
    }

    private static native long MakeFrom(PAGComposition pAGComposition, float f10, float f11);

    private native void nativeFinalize();

    private static native void nativeInit();

    private native void nativeRelease();

    /* access modifiers changed from: package-private */
    public native boolean checkFrameChanged(int i10);

    public native boolean copyFrameTo(Bitmap bitmap, int i10);

    /* access modifiers changed from: protected */
    public void finalize() {
        nativeFinalize();
    }

    public Bitmap frameAtIndex(int i10) {
        Bitmap a10 = a.a(width(), height());
        if (a10 != null && copyFrameTo(a10, i10)) {
            return a10;
        }
        return null;
    }

    public native float frameRate();

    public native int height();

    public native int numFrames();

    public void release() {
        nativeRelease();
    }

    public native int width();
}
