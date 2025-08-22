package qo;

import java.io.OutputStream;
import java.security.KeyStore;
import org.bouncycastle.jcajce.c;

public class b extends c {
    public b(OutputStream outputStream, KeyStore.ProtectionParameter protectionParameter) {
        super(outputStream, protectionParameter, false);
    }

    public b(OutputStream outputStream, KeyStore.ProtectionParameter protectionParameter, boolean z10) {
        super(outputStream, protectionParameter, z10);
    }

    public b(OutputStream outputStream, char[] cArr) {
        super(outputStream, cArr, false);
    }

    public b(OutputStream outputStream, char[] cArr, boolean z10) {
        super(outputStream, (KeyStore.ProtectionParameter) new KeyStore.PasswordProtection(cArr), z10);
    }
}
