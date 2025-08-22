package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;

abstract class r {

    /* renamed from: a  reason: collision with root package name */
    private static final r f10741a = new a();

    static class a extends r {
        a() {
        }

        public d a(int i10) {
            return d.j(ByteBuffer.allocateDirect(i10));
        }

        public d b(int i10) {
            return d.k(new byte[i10]);
        }
    }

    r() {
    }

    public static r c() {
        return f10741a;
    }

    public abstract d a(int i10);

    public abstract d b(int i10);
}
