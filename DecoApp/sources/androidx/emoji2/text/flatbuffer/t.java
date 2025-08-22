package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

public class t {

    /* renamed from: a  reason: collision with root package name */
    protected int f11310a;

    /* renamed from: b  reason: collision with root package name */
    protected ByteBuffer f11311b;

    public void a() {
        b(0, (ByteBuffer) null);
    }

    /* access modifiers changed from: protected */
    public void b(int i10, ByteBuffer byteBuffer) {
        this.f11311b = byteBuffer;
        if (byteBuffer == null) {
            i10 = 0;
        }
        this.f11310a = i10;
    }
}
