package org.apache.commons.codec.binary;

import java.io.OutputStream;
import org.apache.commons.codec.CodecPolicy;

public class i extends l {
    public i(OutputStream outputStream) {
        this(outputStream, true);
    }

    public i(OutputStream outputStream, boolean z10) {
        super(outputStream, new g(false), z10);
    }

    public i(OutputStream outputStream, boolean z10, int i10, byte[] bArr) {
        super(outputStream, new g(i10, bArr), z10);
    }

    public i(OutputStream outputStream, boolean z10, int i10, byte[] bArr, CodecPolicy codecPolicy) {
        super(outputStream, new g(i10, bArr, false, codecPolicy), z10);
    }
}
