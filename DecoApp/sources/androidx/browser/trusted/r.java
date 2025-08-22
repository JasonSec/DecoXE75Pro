package androidx.browser.trusted;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

final class r {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f2738a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f2739b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private List<byte[]> f2740c;

    private r(@NonNull byte[] bArr) {
        this.f2738a = bArr;
    }

    private r(@NonNull byte[] bArr, @NonNull String str, @NonNull List<byte[]> list) {
        this.f2738a = bArr;
        this.f2739b = str;
        this.f2740c = new ArrayList(list.size());
        for (byte[] next : list) {
            this.f2740c.add(Arrays.copyOf(next, next.length));
        }
    }

    /* access modifiers changed from: private */
    public static int b(byte[] bArr, byte[] bArr2) {
        if (bArr == bArr2) {
            return 0;
        }
        if (bArr == null) {
            return -1;
        }
        if (bArr2 == null) {
            return 1;
        }
        for (int i10 = 0; i10 < Math.min(bArr.length, bArr2.length); i10++) {
            byte b10 = bArr[i10];
            byte b11 = bArr2[i10];
            if (b10 != b11) {
                return b10 - b11;
            }
        }
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return 0;
    }

    @NonNull
    static r c(String str, List<byte[]> list) throws IOException {
        return new r(d(str, list), str, list);
    }

    @NonNull
    private static byte[] d(@NonNull String str, @NonNull List<byte[]> list) throws IOException {
        Collections.sort(list, new q());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeUTF(str);
        dataOutputStream.writeInt(list.size());
        for (byte[] next : list) {
            dataOutputStream.writeInt(next.length);
            dataOutputStream.write(next);
        }
        dataOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    @NonNull
    static r e(@NonNull byte[] bArr) {
        return new r(bArr);
    }

    private void i() throws IOException {
        if (this.f2739b == null) {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(this.f2738a));
            this.f2739b = dataInputStream.readUTF();
            int readInt = dataInputStream.readInt();
            this.f2740c = new ArrayList(readInt);
            int i10 = 0;
            while (i10 < readInt) {
                int readInt2 = dataInputStream.readInt();
                byte[] bArr = new byte[readInt2];
                if (dataInputStream.read(bArr) == readInt2) {
                    this.f2740c.add(bArr);
                    i10++;
                } else {
                    throw new IllegalStateException("Could not read fingerprint");
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f2738a, ((r) obj).f2738a);
    }

    @NonNull
    public byte[] f(int i10) throws IOException {
        i();
        List<byte[]> list = this.f2740c;
        if (list != null) {
            return Arrays.copyOf(list.get(i10), this.f2740c.get(i10).length);
        }
        throw new IllegalStateException();
    }

    public int g() throws IOException {
        i();
        List<byte[]> list = this.f2740c;
        if (list != null) {
            return list.size();
        }
        throw new IllegalStateException();
    }

    @NonNull
    public String h() throws IOException {
        i();
        String str = this.f2739b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException();
    }

    public int hashCode() {
        return Arrays.hashCode(this.f2738a);
    }

    @NonNull
    public byte[] j() {
        byte[] bArr = this.f2738a;
        return Arrays.copyOf(bArr, bArr.length);
    }
}
