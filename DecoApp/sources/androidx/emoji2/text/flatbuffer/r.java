package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import kotlin.z0;

public final class r extends b {
    public r f(int i10, ByteBuffer byteBuffer) {
        b(i10, 2, byteBuffer);
        return this;
    }

    public short g(int i10) {
        return this.f11257d.getShort(a(i10));
    }

    public int h(int i10) {
        return g(i10) & z0.f92958d;
    }
}
