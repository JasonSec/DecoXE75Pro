package okhttp3;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

public interface w {

    public interface a {
        int a();

        a b(int i10, TimeUnit timeUnit);

        d0 c(b0 b0Var) throws IOException;

        e call();

        @Nullable
        j connection();

        a d(int i10, TimeUnit timeUnit);

        int e();

        a f(int i10, TimeUnit timeUnit);

        int g();

        b0 m();
    }

    d0 intercept(a aVar) throws IOException;
}
