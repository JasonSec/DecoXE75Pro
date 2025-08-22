package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.a;
import java.io.IOException;
import okhttp3.e0;
import retrofit2.f;

final class c<T> implements f<e0, T> {

    /* renamed from: a  reason: collision with root package name */
    private final Gson f103708a;

    /* renamed from: b  reason: collision with root package name */
    private final TypeAdapter<T> f103709b;

    c(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f103708a = gson;
        this.f103709b = typeAdapter;
    }

    /* renamed from: a */
    public T convert(e0 e0Var) throws IOException {
        a v10 = this.f103708a.v(e0Var.e());
        try {
            T read = this.f103709b.read(v10);
            if (v10.P() == JsonToken.END_DOCUMENT) {
                return read;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            e0Var.close();
        }
    }
}
