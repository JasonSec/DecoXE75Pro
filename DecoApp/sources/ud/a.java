package ud;

import android.util.Base64;
import com.tplink.libtputility.security.PlainEncryptKeyDelegate;
import com.tplink.libtputility.security.c;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import qd.b;

public class a {

    /* renamed from: e  reason: collision with root package name */
    private static final String f68102e = "AES/ECB/PKCS7Padding";

    /* renamed from: f  reason: collision with root package name */
    private static volatile com.tplink.libtputility.security.a f68103f = new com.tplink.libtputility.security.a(f68102e);

    /* renamed from: g  reason: collision with root package name */
    private static final c f68104g = new c.b().d(PlainEncryptKeyDelegate.e()).a();

    /* renamed from: a  reason: collision with root package name */
    private String f68105a;

    /* renamed from: b  reason: collision with root package name */
    private String f68106b;

    /* renamed from: c  reason: collision with root package name */
    private int f68107c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f68108d;

    public a(String str) throws Exception {
        this.f68108d = b(xd.a.n(str.getBytes("UTF-8")));
        this.f68106b = c(f68103f.h());
        byte[] bArr = this.f68108d;
        if (bArr != null) {
            this.f68107c = bArr.length;
        }
        this.f68105a = "block_" + System.currentTimeMillis() + ".dat";
    }

    public a(String str, String str2, int i10, byte[] bArr) {
        this.f68105a = str;
        this.f68106b = str2;
        this.f68107c = i10;
        this.f68108d = bArr;
    }

    private static int a(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        return (bArr[3] & 255) | ((bArr[0] << 32) & -16777216) | ((bArr[1] << 16) & 16711680) | ((bArr[2] << 8) & 65280);
    }

    private byte[] b(byte[] bArr) throws Exception {
        if (f68103f == null) {
            return null;
        }
        f68103f.k(f68103f.g());
        return f68103f.f(bArr);
    }

    private String c(byte[] bArr) throws Exception {
        c cVar = f68104g;
        return cVar != null ? new String(Base64.encode(cVar.j(bArr), 2), "UTF-8") : "";
    }

    public static a d(File file) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[((int) file.length())];
            byte[] bArr2 = new byte[1024];
            int i10 = 0;
            while (true) {
                int read = fileInputStream.read(bArr2);
                if (read != -1) {
                    System.arraycopy(bArr2, 0, bArr, i10, read);
                    i10 += read;
                } else {
                    fileInputStream.close();
                    byte[] bArr3 = new byte[4];
                    System.arraycopy(bArr, 0, bArr3, 0, 4);
                    int a10 = a(bArr3);
                    byte[] bArr4 = new byte[a10];
                    System.arraycopy(bArr, 4, bArr4, 0, a10);
                    String str = new String(bArr4, "UTF-8");
                    int length = (int) ((file.length() - ((long) a10)) - 4);
                    byte[] bArr5 = new byte[length];
                    System.arraycopy(bArr, a10 + 4, bArr5, 0, length);
                    a aVar = new a(file.getName(), str, length, bArr5);
                    fileInputStream.close();
                    return aVar;
                }
            }
        } catch (Exception unused) {
            return null;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    private static byte[] i(int i10) {
        return new byte[]{(byte) ((i10 >> 32) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 8) & 255), (byte) (i10 & 255)};
    }

    public String e() {
        return this.f68106b;
    }

    public String f() {
        return this.f68105a;
    }

    public int g() {
        return this.f68107c;
    }

    public byte[] h() {
        return this.f68108d;
    }

    public void j(String str) {
        this.f68106b = str;
    }

    public void k(String str) {
        this.f68105a = str;
    }

    public void l(int i10) {
        this.f68107c = i10;
    }

    public void m(byte[] bArr) {
        this.f68108d = bArr;
    }

    public void n(String str) {
        FileOutputStream fileOutputStream;
        b.f(str);
        try {
            fileOutputStream = new FileOutputStream(new File(str, this.f68105a));
            byte[] bytes = this.f68106b.getBytes("UTF-8");
            int length = bytes.length;
            int length2 = this.f68108d.length;
            int i10 = length + 4;
            byte[] bArr = new byte[(i10 + length2)];
            System.arraycopy(i(length), 0, bArr, 0, 4);
            System.arraycopy(bytes, 0, bArr, 4, length);
            System.arraycopy(this.f68108d, 0, bArr, i10, length2);
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
            fileOutputStream.close();
            return;
        } catch (Exception unused) {
            return;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }
}
