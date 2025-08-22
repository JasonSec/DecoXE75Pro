package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.c0;
import okhttp3.x;
import okio.c;
import retrofit2.f;

final class b<T> implements f<T, c0> {

    /* renamed from: c  reason: collision with root package name */
    private static final x f103704c = x.c("application/json; charset=UTF-8");

    /* renamed from: d  reason: collision with root package name */
    private static final Charset f103705d = Charset.forName("UTF-8");

    /* renamed from: a  reason: collision with root package name */
    private final Gson f103706a;

    /* renamed from: b  reason: collision with root package name */
    private final TypeAdapter<T> f103707b;

    b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f103706a = gson;
        this.f103707b = typeAdapter;
    }

    /* renamed from: a */
    public c0 convert(T t10) throws IOException {
        c cVar = new c();
        com.google.gson.stream.c w10 = this.f103706a.w(new OutputStreamWriter(cVar.outputStream(), f103705d));
        this.f103707b.write(w10, t10);
        w10.close();
        return c0.e(f103704c, cVar.a3());
    }
}
