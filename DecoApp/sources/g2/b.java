package g2;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.util.m;

public class b implements s<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f21680a;

    public b(byte[] bArr) {
        this.f21680a = (byte[]) m.d(bArr);
    }

    public int a() {
        return this.f21680a.length;
    }

    @NonNull
    /* renamed from: b */
    public byte[] get() {
        return this.f21680a;
    }

    public void c() {
    }

    @NonNull
    public Class<byte[]> d() {
        return byte[].class;
    }
}
