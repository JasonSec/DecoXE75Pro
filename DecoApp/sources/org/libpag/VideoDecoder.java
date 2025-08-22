package org.libpag;

import org.extra.tools.a;

public abstract class VideoDecoder {
    static {
        a.e("pag");
    }

    public static native void RegisterSoftwareDecoderFactory(long j10);

    public static native void SetMaxHardwareDecoderCount(int i10);
}
