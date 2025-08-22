package okhttp3;

import javax.annotation.Nullable;
import okio.ByteString;

public interface g0 {

    public interface a {
        g0 b(b0 b0Var, h0 h0Var);
    }

    boolean a(ByteString byteString);

    boolean b(String str);

    void cancel();

    long f();

    boolean h(int i10, @Nullable String str);

    b0 m();
}
