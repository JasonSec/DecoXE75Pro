package androidx.datastore.preferences.core;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.i;
import androidx.datastore.preferences.PreferencesProto;
import androidx.datastore.preferences.b;
import androidx.datastore.preferences.core.a;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J \u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002J\u001b\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00078\u0006XD¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001b\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Landroidx/datastore/preferences/core/d;", "Landroidx/datastore/core/i;", "Landroidx/datastore/preferences/core/a;", "", "value", "Landroidx/datastore/preferences/PreferencesProto$Value;", "d", "", "name", "Landroidx/datastore/preferences/core/MutablePreferences;", "mutablePreferences", "Lkotlin/d1;", "a", "Ljava/io/InputStream;", "input", "F", "(Ljava/io/InputStream;Lkotlin/coroutines/c;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", "e", "(Landroidx/datastore/preferences/core/a;Ljava/io/OutputStream;Lkotlin/coroutines/c;)Ljava/lang/Object;", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "fileExtension", "()Landroidx/datastore/preferences/core/a;", "defaultValue", "<init>", "()V", "datastore-preferences-core"}, k = 1, mv = {1, 5, 1})
public final class d implements i<a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f10431a = new d();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f10432b = "preferences_pb";

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10433a;

        static {
            int[] iArr = new int[PreferencesProto.Value.ValueCase.values().length];
            iArr[PreferencesProto.Value.ValueCase.BOOLEAN.ordinal()] = 1;
            iArr[PreferencesProto.Value.ValueCase.FLOAT.ordinal()] = 2;
            iArr[PreferencesProto.Value.ValueCase.DOUBLE.ordinal()] = 3;
            iArr[PreferencesProto.Value.ValueCase.INTEGER.ordinal()] = 4;
            iArr[PreferencesProto.Value.ValueCase.LONG.ordinal()] = 5;
            iArr[PreferencesProto.Value.ValueCase.STRING.ordinal()] = 6;
            iArr[PreferencesProto.Value.ValueCase.STRING_SET.ordinal()] = 7;
            iArr[PreferencesProto.Value.ValueCase.VALUE_NOT_SET.ordinal()] = 8;
            f10433a = iArr;
        }
    }

    private d() {
    }

    private final void a(String str, PreferencesProto.Value value, MutablePreferences mutablePreferences) {
        Object obj;
        a.C0089a aVar;
        PreferencesProto.Value.ValueCase B = value.B();
        switch (B == null ? -1 : a.f10433a[B.ordinal()]) {
            case -1:
                throw new CorruptionException("Value case is null.", (Throwable) null, 2, (u) null);
            case 1:
                aVar = c.a(str);
                obj = Boolean.valueOf(value.a0());
                break;
            case 2:
                aVar = c.c(str);
                obj = Float.valueOf(value.C());
                break;
            case 3:
                aVar = c.b(str);
                obj = Double.valueOf(value.P());
                break;
            case 4:
                aVar = c.d(str);
                obj = Integer.valueOf(value.L());
                break;
            case 5:
                aVar = c.e(str);
                obj = Long.valueOf(value.V());
                break;
            case 6:
                aVar = c.f(str);
                obj = value.getString();
                f0.o(obj, "value.string");
                break;
            case 7:
                aVar = c.g(str);
                List<String> n02 = value.M().n0();
                f0.o(n02, "value.stringSet.stringsList");
                obj = CollectionsKt___CollectionsKt.V5(n02);
                break;
            case 8:
                throw new CorruptionException("Value not set.", (Throwable) null, 2, (u) null);
            default:
                throw new NoWhenBranchMatchedException();
        }
        mutablePreferences.o(aVar, obj);
    }

    private final PreferencesProto.Value d(Object obj) {
        GeneratedMessageLite c12;
        String str;
        if (obj instanceof Boolean) {
            c12 = PreferencesProto.Value.h3().f2(((Boolean) obj).booleanValue()).c();
            str = "newBuilder().setBoolean(value).build()";
        } else if (obj instanceof Float) {
            c12 = PreferencesProto.Value.h3().h2(((Number) obj).floatValue()).c();
            str = "newBuilder().setFloat(value).build()";
        } else if (obj instanceof Double) {
            c12 = PreferencesProto.Value.h3().g2(((Number) obj).doubleValue()).c();
            str = "newBuilder().setDouble(value).build()";
        } else if (obj instanceof Integer) {
            c12 = PreferencesProto.Value.h3().i2(((Number) obj).intValue()).c();
            str = "newBuilder().setInteger(value).build()";
        } else if (obj instanceof Long) {
            c12 = PreferencesProto.Value.h3().k2(((Number) obj).longValue()).c();
            str = "newBuilder().setLong(value).build()";
        } else if (obj instanceof String) {
            c12 = PreferencesProto.Value.h3().l2((String) obj).c();
            str = "newBuilder().setString(value).build()";
        } else if (obj instanceof Set) {
            c12 = PreferencesProto.Value.h3().n2(PreferencesProto.d.Q2().V1((Set) obj)).c();
            str = "newBuilder().setStringSet(\n                    StringSet.newBuilder().addAllStrings(value as Set<String>)\n                ).build()";
        } else {
            throw new IllegalStateException(f0.C("PreferencesSerializer does not support type: ", obj.getClass().getName()));
        }
        f0.o(c12, str);
        return (PreferencesProto.Value) c12;
    }

    @Nullable
    public Object F(@NotNull InputStream inputStream, @NotNull c<? super a> cVar) throws IOException, CorruptionException {
        PreferencesProto.b a10 = b.f10422a.a(inputStream);
        MutablePreferences c10 = b.c(new a.b[0]);
        Map<String, PreferencesProto.Value> u02 = a10.u0();
        f0.o(u02, "preferencesProto.preferencesMap");
        for (Map.Entry next : u02.entrySet()) {
            String str = (String) next.getKey();
            PreferencesProto.Value value = (PreferencesProto.Value) next.getValue();
            d dVar = f10431a;
            f0.o(str, "name");
            f0.o(value, "value");
            dVar.a(str, value, c10);
        }
        return c10.e();
    }

    @NotNull
    /* renamed from: b */
    public a D() {
        return b.b();
    }

    @NotNull
    public final String c() {
        return f10432b;
    }

    @Nullable
    /* renamed from: e */
    public Object E(@NotNull a aVar, @NotNull OutputStream outputStream, @NotNull c<? super d1> cVar) throws IOException, CorruptionException {
        Map<a.C0089a<?>, Object> a10 = aVar.a();
        PreferencesProto.b.a J2 = PreferencesProto.b.J2();
        for (Map.Entry next : a10.entrySet()) {
            J2.Y1(((a.C0089a) next.getKey()).a(), d(next.getValue()));
        }
        ((PreferencesProto.b) J2.c()).d1(outputStream);
        return d1.f92397a;
    }
}
