package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.c0;
import okhttp3.e0;

public interface f<F, T> {

    public static abstract class a {
        protected static Type a(int i10, ParameterizedType parameterizedType) {
            return v.h(i10, parameterizedType);
        }

        protected static Class<?> b(Type type) {
            return v.i(type);
        }

        @Nullable
        public f<?, c0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, t tVar) {
            return null;
        }

        @Nullable
        public f<e0, ?> d(Type type, Annotation[] annotationArr, t tVar) {
            return null;
        }

        @Nullable
        public f<?, String> e(Type type, Annotation[] annotationArr, t tVar) {
            return null;
        }
    }

    @Nullable
    T convert(F f10) throws IOException;
}
