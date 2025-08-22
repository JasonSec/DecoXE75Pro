package org.apache.commons.codec.binary;

import io.netty.handler.codec.http.HttpConstants;
import java.io.InputStream;
import org.apache.commons.codec.CodecPolicy;

public class e extends k {
    public e(InputStream inputStream) {
        this(inputStream, false);
    }

    public e(InputStream inputStream, boolean z10) {
        super(inputStream, new d(false), z10);
    }

    public e(InputStream inputStream, boolean z10, int i10, byte[] bArr) {
        super(inputStream, new d(i10, bArr), z10);
    }

    public e(InputStream inputStream, boolean z10, int i10, byte[] bArr, CodecPolicy codecPolicy) {
        super(inputStream, new d(i10, bArr, false, HttpConstants.EQUALS, codecPolicy), z10);
    }
}
