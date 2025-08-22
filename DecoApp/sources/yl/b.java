package yl;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Map;
import javax.security.auth.kerberos.KerberosKey;
import jcifs.pac.PACDecodingException;
import jcifs.util.e;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class b {

    /* renamed from: e  reason: collision with root package name */
    private static final Logger f98523e = LoggerFactory.getLogger((Class<?>) b.class);

    /* renamed from: a  reason: collision with root package name */
    private g f98524a;

    /* renamed from: b  reason: collision with root package name */
    private d f98525b;

    /* renamed from: c  reason: collision with root package name */
    private j f98526c;

    /* renamed from: d  reason: collision with root package name */
    private j f98527d;

    public b(byte[] bArr, Map<Integer, KerberosKey> map) throws PACDecodingException {
        byte[] bArr2 = bArr;
        byte[] bArr3 = (byte[]) bArr.clone();
        try {
            e eVar = new e(new DataInputStream(new ByteArrayInputStream(bArr2)));
            if (bArr2.length > 8) {
                int i10 = eVar.i();
                int i11 = eVar.i();
                if (i11 == 0) {
                    int i12 = 0;
                    while (i12 < i10) {
                        int i13 = eVar.i();
                        int i14 = eVar.i();
                        long j10 = eVar.j();
                        if (j10 % 8 == 0) {
                            byte[] bArr4 = new byte[i14];
                            int i15 = (int) j10;
                            System.arraycopy(bArr2, i15, bArr4, 0, i14);
                            if (i13 != 1) {
                                if (i13 == 2) {
                                    this.f98525b = new d(bArr4);
                                } else if (i13 != 6) {
                                    if (i13 != 7) {
                                        Logger logger = f98523e;
                                        if (logger.isDebugEnabled()) {
                                            logger.debug("Found unhandled PAC buffer " + i13);
                                        }
                                    } else if (this.f98527d == null) {
                                        this.f98527d = new j(bArr4);
                                        Logger logger2 = f98523e;
                                        if (logger2.isDebugEnabled()) {
                                            logger2.debug(String.format("KDC signature is type %d @ %d len %d", new Object[]{Integer.valueOf(this.f98527d.b()), Long.valueOf(j10), Integer.valueOf(i14)}));
                                        }
                                        for (int i16 = 0; i16 < this.f98527d.a().length; i16++) {
                                            bArr3[i15 + 4 + i16] = 0;
                                        }
                                    }
                                } else if (this.f98526c == null) {
                                    this.f98526c = new j(bArr4);
                                    Logger logger3 = f98523e;
                                    if (logger3.isDebugEnabled()) {
                                        logger3.debug(String.format("Server signature is type %d @ %d len %d", new Object[]{Integer.valueOf(this.f98526c.b()), Long.valueOf(j10), Integer.valueOf(i14)}));
                                    }
                                    for (int i17 = 0; i17 < this.f98526c.a().length; i17++) {
                                        bArr3[i15 + 4 + i17] = 0;
                                    }
                                }
                            } else if (this.f98524a == null) {
                                this.f98524a = new g(bArr4);
                            }
                            i12++;
                        } else {
                            throw new PACDecodingException("Unaligned buffer " + i13);
                        }
                    }
                    if (this.f98526c == null || this.f98527d == null || this.f98524a == null) {
                        throw new PACDecodingException("Missing required buffers");
                    }
                    Logger logger4 = f98523e;
                    if (logger4.isTraceEnabled()) {
                        logger4.trace(String.format("Checksum data %s type %d signature %s", new Object[]{e.e(bArr3), Integer.valueOf(this.f98526c.b()), e.e(this.f98526c.a())}));
                    }
                    byte[] a10 = h.a(this.f98526c.b(), map, bArr3);
                    if (!MessageDigest.isEqual(this.f98526c.a(), a10)) {
                        if (logger4.isDebugEnabled()) {
                            logger4.debug(String.format("PAC signature validation failed, have: %s expected: %s type: %d len: %d", new Object[]{e.e(a10), e.e(this.f98526c.a()), Integer.valueOf(this.f98526c.b()), Integer.valueOf(bArr2.length)}));
                        }
                        if (logger4.isTraceEnabled()) {
                            logger4.trace(String.format("Checksum data %s", new Object[]{e.e(bArr3)}));
                        }
                        throw new PACDecodingException("Invalid PAC signature");
                    }
                    return;
                }
                throw new PACDecodingException("Unrecognized PAC version " + i11);
            }
            throw new PACDecodingException("Empty PAC");
        } catch (IOException e10) {
            throw new PACDecodingException("Malformed PAC", e10);
        }
    }

    public d a() {
        return this.f98525b;
    }

    public j b() {
        return this.f98527d;
    }

    public g c() {
        return this.f98524a;
    }

    public j d() {
        return this.f98526c;
    }
}
