package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f11254a;

    /* renamed from: b  reason: collision with root package name */
    private int f11255b;

    /* renamed from: c  reason: collision with root package name */
    private int f11256c;

    /* renamed from: d  reason: collision with root package name */
    protected ByteBuffer f11257d;

    /* access modifiers changed from: protected */
    public int a(int i10) {
        return this.f11254a + (i10 * this.f11256c);
    }

    /* access modifiers changed from: protected */
    public void b(int i10, int i11, ByteBuffer byteBuffer) {
        this.f11257d = byteBuffer;
        if (byteBuffer != null) {
            this.f11254a = i10;
            this.f11255b = byteBuffer.getInt(i10 - 4);
            this.f11256c = i11;
            return;
        }
        this.f11254a = 0;
        this.f11255b = 0;
        this.f11256c = 0;
    }

    /* access modifiers changed from: protected */
    public int c() {
        return this.f11254a;
    }

    public int d() {
        return this.f11255b;
    }

    public void e() {
        b(0, 0, (ByteBuffer) null);
    }
}
