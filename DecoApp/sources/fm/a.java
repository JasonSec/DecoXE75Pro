package fm;

import androidx.constraintlayout.core.motion.utils.v;
import androidx.exifinterface.media.ExifInterface;
import java.lang.annotation.Annotation;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.r;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0010\u0010\n\u0002\b\u0007\u001a!\u0010\u0004\u001a\u00020\u0003\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005\"-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00068G¢\u0006\f\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t\"-\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00068F¢\u0006\u0006\u001a\u0004\b\r\u0010\t\"+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00068F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\t\"+\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00078G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"&\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00008Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\";\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00068Ç\u0002X\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0017\u0010\t\"'\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0019*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"5\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u000e\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u00028\u00000\u001d*\u00028\u00008Æ\u0002X\u0004¢\u0006\f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"", "T", "", "", "l", "([Ljava/lang/Object;)Z", "Lkotlin/reflect/d;", "Ljava/lang/Class;", "e", "(Lkotlin/reflect/d;)Ljava/lang/Class;", "getJavaClass$annotations", "(Lkotlin/reflect/d;)V", "java", "h", "javaPrimitiveType", "g", "javaObjectType", "i", "(Ljava/lang/Class;)Lkotlin/reflect/d;", "kotlin", "d", "(Ljava/lang/Object;)Ljava/lang/Class;", "javaClass", "j", "getRuntimeClassOfKClassInstance$annotations", "", "a", "(Ljava/lang/annotation/Annotation;)Lkotlin/reflect/d;", "annotationClass", "", "E", "b", "(Ljava/lang/Enum;)Ljava/lang/Class;", "getDeclaringJavaClass$annotations", "(Ljava/lang/Enum;)V", "declaringJavaClass", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
@JvmName(name = "JvmClassMappingKt")
public final class a {
    @NotNull
    public static final <T extends Annotation> d<? extends T> a(@NotNull T t10) {
        f0.p(t10, "<this>");
        Class<? extends Annotation> annotationType = t10.annotationType();
        f0.o(annotationType, "this as java.lang.annota…otation).annotationType()");
        d<? extends T> i10 = i(annotationType);
        f0.n(i10, "null cannot be cast to non-null type kotlin.reflect.KClass<out T of kotlin.jvm.JvmClassMappingKt.<get-annotationClass>>");
        return i10;
    }

    private static final <E extends Enum<E>> Class<E> b(E e10) {
        f0.p(e10, "<this>");
        Class<E> declaringClass = e10.getDeclaringClass();
        f0.o(declaringClass, "this as java.lang.Enum<E>).declaringClass");
        return declaringClass;
    }

    @SinceKotlin(version = "1.7")
    @InlineOnly
    public static /* synthetic */ void c(Enum enumR) {
    }

    @NotNull
    public static final <T> Class<T> d(@NotNull T t10) {
        f0.p(t10, "<this>");
        Class<?> cls = t10.getClass();
        f0.n(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaClass>>");
        return cls;
    }

    @NotNull
    @JvmName(name = "getJavaClass")
    public static final <T> Class<T> e(@NotNull d<T> dVar) {
        f0.p(dVar, "<this>");
        Class<?> p10 = ((r) dVar).p();
        f0.n(p10, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return p10;
    }

    public static /* synthetic */ void f(d dVar) {
    }

    @NotNull
    public static final <T> Class<T> g(@NotNull d<T> dVar) {
        f0.p(dVar, "<this>");
        Class p10 = ((r) dVar).p();
        if (!p10.isPrimitive()) {
            f0.n(p10, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return p10;
        }
        String name = p10.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    p10 = Double.class;
                    break;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    p10 = Integer.class;
                    break;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    p10 = Byte.class;
                    break;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    p10 = Character.class;
                    break;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    p10 = Long.class;
                    break;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    p10 = Void.class;
                    break;
                }
                break;
            case 64711720:
                if (name.equals(v.b.f6154f)) {
                    p10 = Boolean.class;
                    break;
                }
                break;
            case 97526364:
                if (name.equals(v.b.f6151c)) {
                    p10 = Float.class;
                    break;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    p10 = Short.class;
                    break;
                }
                break;
        }
        f0.n(p10, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return p10;
    }

    @Nullable
    public static final <T> Class<T> h(@NotNull d<T> dVar) {
        f0.p(dVar, "<this>");
        Class<?> p10 = ((r) dVar).p();
        if (p10.isPrimitive()) {
            f0.n(p10, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaPrimitiveType>>");
            return p10;
        }
        String name = p10.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                break;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                break;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                break;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                break;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                break;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                break;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                break;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                break;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                break;
        }
        return null;
    }

    @NotNull
    @JvmName(name = "getKotlinClass")
    public static final <T> d<T> i(@NotNull Class<T> cls) {
        f0.p(cls, "<this>");
        return n0.d(cls);
    }

    @NotNull
    @JvmName(name = "getRuntimeClassOfKClassInstance")
    public static final <T> Class<d<T>> j(@NotNull d<T> dVar) {
        f0.p(dVar, "<this>");
        Class<?> cls = dVar.getClass();
        f0.n(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.reflect.KClass<T of kotlin.jvm.JvmClassMappingKt.<get-javaClass>>>");
        return cls;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use 'java' property to get Java class corresponding to this Kotlin class or cast this instance to Any if you really want to get the runtime Java class of this implementation of KClass.", replaceWith = @ReplaceWith(expression = "(this as Any).javaClass", imports = {}))
    public static /* synthetic */ void k(d dVar) {
    }

    public static final /* synthetic */ boolean l(Object[] objArr) {
        f0.p(objArr, "<this>");
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return Object.class.isAssignableFrom(objArr.getClass().getComponentType());
    }
}
