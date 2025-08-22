package ho;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.asn1.eac.a;
import org.bouncycastle.asn1.eac.l;
import org.bouncycastle.asn1.j;
import org.bouncycastle.eac.EACException;
import org.bouncycastle.eac.EACIOException;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private a f86998a;

    public b(a aVar) {
        this.f86998a = aVar;
    }

    public b(byte[] bArr) throws IOException {
        this(c(bArr));
    }

    private static a c(byte[] bArr) throws IOException {
        try {
            return a.Y(bArr);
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
        return this.f86998a.K().X();
    }

    public boolean b(io.a aVar) throws EACException {
        try {
            OutputStream outputStream = aVar.getOutputStream();
            outputStream.write(this.f86998a.K().G(j.f96487a));
            outputStream.close();
            return aVar.verify(this.f86998a.a0());
        } catch (Exception e10) {
            throw new EACException("unable to process signature: " + e10.getMessage(), e10);
        }
    }

    public a d() {
        return this.f86998a;
    }
}
