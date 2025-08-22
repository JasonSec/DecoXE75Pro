package kotlin.reflect;

import gm.l;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class ParameterizedTypeImpl$getTypeName$1$1 extends FunctionReferenceImpl implements l<Type, String> {

    /* renamed from: a  reason: collision with root package name */
    public static final ParameterizedTypeImpl$getTypeName$1$1 f92715a = new ParameterizedTypeImpl$getTypeName$1$1();

    ParameterizedTypeImpl$getTypeName$1$1() {
        super(1, TypesJVMKt.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);
    }

    @NotNull
    /* renamed from: i */
    public final String invoke(@NotNull Type type) {
        f0.p(type, "p0");
        return TypesJVMKt.j(type);
    }
}
