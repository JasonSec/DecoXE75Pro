package org.bouncycastle.openssl;

import java.io.IOException;
import org.bouncycastle.operator.OperatorCreationException;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final String f100892a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f100893b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f100894c;

    /* renamed from: d  reason: collision with root package name */
    private final h f100895d;

    e(String str, byte[] bArr, byte[] bArr2, h hVar) {
        this.f100892a = str;
        this.f100893b = bArr;
        this.f100894c = bArr2;
        this.f100895d = hVar;
    }

    public g a(d dVar) throws IOException {
        try {
            return this.f100895d.a(dVar.get(this.f100892a).a(this.f100894c, this.f100893b));
        } catch (IOException e10) {
            throw e10;
        } catch (OperatorCreationException e11) {
            throw new PEMException("cannot create extraction operator: " + e11.getMessage(), e11);
        } catch (Exception e12) {
            throw new PEMException("exception processing key pair: " + e12.getMessage(), e12);
        }
    }

    public String b() {
        return this.f100892a;
    }
}
