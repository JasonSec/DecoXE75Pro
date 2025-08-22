package org.apache.commons.codec.binary;

import java.io.OutputStream;
import org.apache.commons.codec.CodecPolicy;

public class c extends l {
    public c(OutputStream outputStream) {
        this(outputStream, true);
    }

    public c(OutputStream outputStream, boolean z10) {
        this(outputStream, z10, false);
    }

    public c(OutputStream outputStream, boolean z10, boolean z11) {
        this(outputStream, z10, z11, CodecPolicy.LENIENT);
    }

    public c(OutputStream outputStream, boolean z10, boolean z11, CodecPolicy codecPolicy) {
        super(outputStream, new a(z11, codecPolicy), z10);
    }
}
