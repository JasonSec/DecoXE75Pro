package fb;

import com.tplink.base.lib.c;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Random;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Random f47095a = new Random();

    /* renamed from: b  reason: collision with root package name */
    private File f47096b;

    public void a() {
        File file = this.f47096b;
        if (file != null) {
            file.delete();
        }
    }

    public byte[] b(int i10) {
        byte[] bArr = new byte[i10];
        try {
            int i11 = i10 / c.f45072r;
            int i12 = i10 % c.f45072r;
            byte[] bArr2 = new byte[c.f45072r];
            for (int i13 = 0; i13 < i11; i13++) {
                this.f47095a.nextBytes(bArr2);
                System.arraycopy(bArr2, 0, bArr, i13 * c.f45072r, c.f45072r);
            }
            if (i12 > 0) {
                byte[] bArr3 = new byte[i12];
                this.f47095a.nextBytes(bArr3);
                System.arraycopy(bArr3, 0, bArr, i11 * c.f45072r, i12);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return bArr;
    }

    public RandomAccessFile c(int i10) throws IOException {
        this.f47096b = File.createTempFile(c.f45073s, ".tmp");
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.f47096b.getAbsolutePath(), "rw");
        randomAccessFile.setLength((long) i10);
        int i11 = i10 / c.f45072r;
        int i12 = i10 % c.f45072r;
        byte[] bArr = new byte[c.f45072r];
        for (int i13 = 0; i13 < i11; i13++) {
            this.f47095a.nextBytes(bArr);
            randomAccessFile.write(bArr);
        }
        if (i12 > 0) {
            byte[] bArr2 = new byte[i12];
            this.f47095a.nextBytes(bArr2);
            randomAccessFile.write(bArr2);
        }
        return randomAccessFile;
    }
}
