package kotlin.reflect;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class TypesJVMKt$typeToString$unwrap$1 extends FunctionReferenceImpl implements l<Class<?>, Class<?>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TypesJVMKt$typeToString$unwrap$1 f92717a = new TypesJVMKt$typeToString$unwrap$1();

    TypesJVMKt$typeToString$unwrap$1() {
        super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
    }

    /* renamed from: i */
    public final Class<?> invoke(@NotNull Class<?> cls) {
        f0.p(cls, "p0");
        return cls.getComponentType();
    }
}
