package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import okhttp3.e0;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.f;

@IgnoreJRERequirement
final class k extends f.a {

    /* renamed from: a  reason: collision with root package name */
    static final f.a f103758a = new k();

    @IgnoreJRERequirement
    static final class a<T> implements f<e0, Optional<T>> {

        /* renamed from: a  reason: collision with root package name */
        final f<e0, T> f103759a;

        a(f<e0, T> fVar) {
            this.f103759a = fVar;
        }

        /* renamed from: a */
        public Optional<T> convert(e0 e0Var) throws IOException {
            return Optional.ofNullable(this.f103759a.convert(e0Var));
        }
    }

    k() {
    }

    @Nullable
    public f<e0, ?> d(Type type, Annotation[] annotationArr, t tVar) {
        if (f.a.b(type) != Optional.class) {
            return null;
        }
        return new a(tVar.o(f.a.a(0, (ParameterizedType) type), annotationArr));
    }
}
