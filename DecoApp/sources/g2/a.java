package g2;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.e;
import java.nio.ByteBuffer;

public class a implements e<ByteBuffer> {

    /* renamed from: a  reason: collision with root package name */
    private final ByteBuffer f21679a;

    /* renamed from: g2.a$a  reason: collision with other inner class name */
    public static class C0247a implements e.a<ByteBuffer> {
        @NonNull
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @NonNull
        /* renamed from: c */
        public e<ByteBuffer> b(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f21679a = byteBuffer;
    }

    public void b() {
    }

    @NonNull
    /* renamed from: c */
    public ByteBuffer a() {
        this.f21679a.position(0);
        return this.f21679a;
    }
}
