package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

public interface c<R, T> {

    public static abstract class a {
        protected static Type b(int i10, ParameterizedType parameterizedType) {
            return v.h(i10, parameterizedType);
        }

        protected static Class<?> c(Type type) {
            return v.i(type);
        }

        @Nullable
        public abstract c<?, ?> a(Type type, Annotation[] annotationArr, t tVar);
    }

    Type a();

    T b(b<R> bVar);
}
