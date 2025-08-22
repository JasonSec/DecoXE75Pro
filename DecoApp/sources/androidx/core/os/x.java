package androidx.core.os;

import android.os.PersistableBundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@RequiresApi(21)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0007¨\u0006\u000e"}, d2 = {"Landroidx/core/os/x;", "", "", "capacity", "Landroid/os/PersistableBundle;", "a", "persistableBundle", "", "key", "value", "Lkotlin/d1;", "b", "<init>", "()V", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
final class x {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final x f9192a = new x();

    private x() {
    }

    @JvmStatic
    @NotNull
    @DoNotInline
    public static final PersistableBundle a(int i10) {
        return new PersistableBundle(i10);
    }

    @JvmStatic
    @DoNotInline
    public static final void b(@NotNull PersistableBundle persistableBundle, @Nullable String str, @Nullable Object obj) {
        String str2;
        f0.p(persistableBundle, "persistableBundle");
        if (obj == null) {
            str2 = null;
        } else if (obj instanceof Boolean) {
            y.a(persistableBundle, str, ((Boolean) obj).booleanValue());
            return;
        } else if (obj instanceof Double) {
            persistableBundle.putDouble(str, ((Number) obj).doubleValue());
            return;
        } else if (obj instanceof Integer) {
            persistableBundle.putInt(str, ((Number) obj).intValue());
            return;
        } else if (obj instanceof Long) {
            persistableBundle.putLong(str, ((Number) obj).longValue());
            return;
        } else if (obj instanceof String) {
            str2 = (String) obj;
        } else if (obj instanceof boolean[]) {
            y.b(persistableBundle, str, (boolean[]) obj);
            return;
        } else if (obj instanceof double[]) {
            persistableBundle.putDoubleArray(str, (double[]) obj);
            return;
        } else if (obj instanceof int[]) {
            persistableBundle.putIntArray(str, (int[]) obj);
            return;
        } else if (obj instanceof long[]) {
            persistableBundle.putLongArray(str, (long[]) obj);
            return;
        } else if (obj instanceof Object[]) {
            Class<?> componentType = obj.getClass().getComponentType();
            f0.m(componentType);
            if (String.class.isAssignableFrom(componentType)) {
                f0.n(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                persistableBundle.putStringArray(str, (String[]) obj);
                return;
            }
            String canonicalName = componentType.getCanonicalName();
            throw new IllegalArgumentException("Illegal value array type " + canonicalName + " for key \"" + str + '\"');
        } else {
            String canonicalName2 = obj.getClass().getCanonicalName();
            throw new IllegalArgumentException("Illegal value type " + canonicalName2 + " for key \"" + str + '\"');
        }
        persistableBundle.putString(str, str2);
    }
}
