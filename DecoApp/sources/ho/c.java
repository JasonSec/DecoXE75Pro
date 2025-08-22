package ho;

import io.a;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.asn1.eac.b;
import org.bouncycastle.asn1.eac.l;
import org.bouncycastle.asn1.j;
import org.bouncycastle.eac.EACException;
import org.bouncycastle.eac.EACIOException;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private b f86999a;

    public c(b bVar) {
        this.f86999a = bVar;
    }

    public c(byte[] bArr) throws IOException {
        this(c(bArr));
    }

    private static b c(byte[] bArr) throws IOException {
        try {
            return b.L(bArr);
        } catch (ClassCastException e10) {
            throw new EACIOException("malformed data: " + e10.getMessage(), e10);
        } catch (IllegalArgumentException e11) {
            throw new EACIOException("malformed data: " + e11.getMessage(), e11);
        } catch (ASN1ParsingException e12) {
            if (e12.getCause() instanceof IOException) {
                throw ((IOException) e12.getCause());
            }
            throw new EACIOException("malformed data: " + e12.getMessage(), e12);
        }
    }

    public l a() {
        return this.f86999a.S();
    }

    public boolean b(a aVar) throws EACException {
        try {
            OutputStream outputStream = aVar.getOutputStream();
            outputStream.write(this.f86999a.J().G(j.f96487a));
            outputStream.close();
            return aVar.verify(this.f86999a.K());
        } catch (Exception e10) {
            throw new EACException("unable to process signature: " + e10.getMessage(), e10);
        }
    }

    public b d() {
        return this.f86999a;
    }
}
