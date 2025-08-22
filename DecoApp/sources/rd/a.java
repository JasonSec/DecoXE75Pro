package rd;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class a implements ParameterizedType {

    /* renamed from: a  reason: collision with root package name */
    private final Class f67965a;

    /* renamed from: b  reason: collision with root package name */
    private final Type[] f67966b;

    /* renamed from: c  reason: collision with root package name */
    private final Type f67967c;

    public a(Class cls, Type[] typeArr, Type type) {
        this.f67965a = cls;
        this.f67966b = typeArr;
        this.f67967c = type;
    }

    public Type[] getActualTypeArguments() {
        return this.f67966b;
    }

    public Type getOwnerType() {
        return this.f67967c;
    }

    public Type getRawType() {
        return this.f67965a;
    }
}
