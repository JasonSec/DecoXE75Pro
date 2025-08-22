package okhttp3;

import java.io.IOException;
import okio.z;

public interface e extends Cloneable {

    public interface a {
        e a(b0 b0Var);
    }

    void Q5(f fVar);

    boolean b0();

    void cancel();

    e clone();

    d0 execute() throws IOException;

    b0 m();

    z timeout();

    boolean v1();
}
