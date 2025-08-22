package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import okio.e;

public interface j {

    /* renamed from: a  reason: collision with root package name */
    public static final j f93919a = new a();

    class a implements j {
        a() {
        }

        public void a(int i10, ErrorCode errorCode) {
        }

        public boolean b(int i10, List<a> list) {
            return true;
        }

        public boolean c(int i10, List<a> list, boolean z10) {
            return true;
        }

        public boolean d(int i10, e eVar, int i11, boolean z10) throws IOException {
            eVar.skip((long) i11);
            return true;
        }
    }

    void a(int i10, ErrorCode errorCode);

    boolean b(int i10, List<a> list);

    boolean c(int i10, List<a> list, boolean z10);

    boolean d(int i10, e eVar, int i11, boolean z10) throws IOException;
}
