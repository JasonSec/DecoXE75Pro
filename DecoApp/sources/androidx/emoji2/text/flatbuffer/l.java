package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

public final class l extends b {
    public l f(int i10, ByteBuffer byteBuffer) {
        b(i10, 4, byteBuffer);
        return this;
    }

    public int g(int i10) {
        return this.f11257d.getInt(a(i10));
    }

    public long h(int i10) {
        return ((long) g(i10)) & 4294967295L;
    }
}
