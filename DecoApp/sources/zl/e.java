package zl;

import i.c;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.kerberos.KerberosKey;
import jcifs.pac.PACDecodingException;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.y1;
import org.bouncycastle.asn1.z2;
import yl.a;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private String f98609a;

    /* renamed from: b  reason: collision with root package name */
    private String f98610b;

    /* renamed from: c  reason: collision with root package name */
    private ArrayList<InetAddress> f98611c;

    /* renamed from: d  reason: collision with root package name */
    private List<b> f98612d;

    public e(byte[] bArr, Map<Integer, KerberosKey> map) throws PACDecodingException {
        InetAddress inetAddress;
        Class cls = z2.class;
        s sVar = new s((InputStream) new ByteArrayInputStream(bArr));
        try {
            s1 s1Var = (s1) a.c(s1.class, sVar);
            if (s1Var.h0()) {
                sVar.close();
                s sVar2 = new s((InputStream) new ByteArrayInputStream(s1Var.a0()));
                try {
                    z2 z2Var = (z2) a.c(cls, sVar2);
                    sVar2.close();
                    Enumeration d02 = z2Var.d0();
                    while (d02.hasMoreElements()) {
                        n0 n0Var = (n0) a.b(n0.class, d02);
                        Class cls2 = f2.class;
                        Class cls3 = t.class;
                        Class cls4 = y1.class;
                        Class cls5 = n2.class;
                        switch (n0Var.n()) {
                            case 0:
                            case 1:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                                break;
                            case 2:
                                this.f98609a = ((y1) a.d(cls4, n0Var)).getString();
                                break;
                            case 3:
                                StringBuilder sb2 = new StringBuilder();
                                Enumeration d03 = ((z2) a.d(cls, (n0) a.e(cls5, (z2) a.d(cls, n0Var), 1))).d0();
                                while (d03.hasMoreElements()) {
                                    sb2.append(((y1) a.a(cls4, d03.nextElement())).getString());
                                    if (d03.hasMoreElements()) {
                                        sb2.append(c.f16177b);
                                    }
                                }
                                this.f98610b = sb2.toString();
                                break;
                            case 9:
                                Enumeration d04 = ((z2) a.d(cls, n0Var)).d0();
                                while (d04.hasMoreElements()) {
                                    z2 z2Var2 = (z2) a.b(cls, d04);
                                    f2 f2Var = (f2) a.e(cls2, z2Var2, 1);
                                    this.f98611c = new ArrayList<>();
                                    if (((t) a.e(cls3, z2Var2, 0)).c0().intValue() == 2) {
                                        try {
                                            inetAddress = InetAddress.getByAddress(f2Var.b0());
                                        } catch (UnknownHostException unused) {
                                            inetAddress = null;
                                        }
                                        this.f98611c.add(inetAddress);
                                    }
                                }
                                break;
                            case 10:
                                this.f98612d = new ArrayList();
                                Enumeration d05 = ((z2) a.d(cls, n0Var)).d0();
                                while (d05.hasMoreElements()) {
                                    z2 z2Var3 = (z2) a.b(cls, d05);
                                    this.f98612d.addAll(b.a(((t) a.d(cls3, (n0) a.e(cls5, z2Var3, 0))).c0().intValue(), ((f2) a.d(cls2, (n0) a.e(cls5, z2Var3, 1))).b0(), map));
                                }
                                break;
                            default:
                                throw new PACDecodingException("Unknown field " + n0Var.n());
                        }
                    }
                } catch (IOException e10) {
                    throw new PACDecodingException("Malformed kerberos ticket", e10);
                }
            } else {
                throw new PACDecodingException("Malformed kerberos ticket");
            }
        } catch (IOException e11) {
            throw new PACDecodingException("Malformed kerberos ticket", e11);
        }
    }

    public static byte[] a(byte[] bArr, Key key, int i10) throws GeneralSecurityException {
        if (i10 == 3) {
            return b(bArr, key, (Cipher) null);
        }
        if (i10 == 23) {
            return c(bArr, key);
        }
        throw new GeneralSecurityException("Unsupported encryption type " + i10);
    }

    private static byte[] b(byte[] bArr, Key key, Cipher cipher) throws GeneralSecurityException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException {
        try {
            Cipher instance = Cipher.getInstance("DES/CBC/NoPadding");
            instance.init(2, new SecretKeySpec(key.getEncoded(), "DES"), new IvParameterSpec(new byte[8]));
            byte[] doFinal = instance.doFinal(bArr);
            int length = doFinal.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(doFinal, 0, bArr2, 0, doFinal.length);
            int i10 = length - 24;
            byte[] bArr3 = new byte[i10];
            System.arraycopy(bArr2, 24, bArr3, 0, i10);
            return bArr3;
        } catch (GeneralSecurityException unused) {
            throw new GeneralSecurityException("Checksum failed while decrypting.");
        }
    }

    private static byte[] c(byte[] bArr, Key key) throws GeneralSecurityException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
        byte[] bArr2 = new byte[4];
        jcifs.util.c.v(2, bArr2, 0);
        byte[] d10 = d(bArr2, key.getEncoded());
        byte[] bArr3 = new byte[16];
        System.arraycopy(bArr, 0, bArr3, 0, 16);
        SecretKeySpec secretKeySpec = new SecretKeySpec(d(bArr3, d10), c.f98604l);
        Cipher instance = Cipher.getInstance(c.f98604l);
        instance.init(2, secretKeySpec);
        byte[] doFinal = instance.doFinal(bArr, 16, bArr.length - 16);
        byte[] d11 = d(doFinal, d10);
        if (d11.length >= 16) {
            int i10 = 0;
            while (i10 < 16) {
                if (d11[i10] == bArr[i10]) {
                    i10++;
                } else {
                    throw new GeneralSecurityException("Checksum failed while decrypting.");
                }
            }
        }
        int length = doFinal.length - 8;
        byte[] bArr4 = new byte[length];
        System.arraycopy(doFinal, 8, bArr4, 0, length);
        return bArr4;
    }

    private static byte[] d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        SecretKeySpec secretKeySpec = new SecretKeySpec((byte[]) bArr2.clone(), c.f98605m);
        Mac instance = Mac.getInstance(c.f98605m);
        instance.init(secretKeySpec);
        return instance.doFinal(bArr);
    }

    public ArrayList<InetAddress> e() {
        return this.f98611c;
    }

    public List<b> f() {
        return this.f98612d;
    }

    public String g() {
        return this.f98610b;
    }

    public String h() {
        return this.f98609a;
    }
}
