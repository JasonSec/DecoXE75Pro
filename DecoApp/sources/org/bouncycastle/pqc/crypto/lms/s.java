package org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.util.g;

public abstract class s extends c implements g {
    protected s(boolean z10) {
        super(z10);
    }

    public abstract byte[] getEncoded() throws IOException;
}
