package androidx.room;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.room.RoomDatabase;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ.\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\b\b\u0000\u0010\u0002*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0007J8\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\b\b\u0000\u0010\u0002*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0007R\u0014\u0010\u0012\u001a\u00020\u00068\u0000XT¢\u0006\u0006\n\u0004\b\b\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011¨\u0006\u0018"}, d2 = {"Landroidx/room/q0;", "", "T", "C", "Ljava/lang/Class;", "klass", "", "suffix", "b", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "Landroidx/room/RoomDatabase;", "Landroid/content/Context;", "context", "Landroidx/room/RoomDatabase$a;", "c", "name", "a", "Ljava/lang/String;", "LOG_TAG", "MASTER_TABLE_NAME", "d", "CURSOR_CONV_SUFFIX", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class q0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final q0 f14042a = new q0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f14043b = "ROOM";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final String f14044c = "room_master_table";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f14045d = "_CursorConverter";

    private q0() {
    }

    @JvmStatic
    @NotNull
    public static final <T extends RoomDatabase> RoomDatabase.a<T> a(@NotNull Context context, @NotNull Class<T> cls, @Nullable String str) {
        f0.p(context, "context");
        f0.p(cls, "klass");
        if (true ^ (str == null || u.U1(str))) {
            return new RoomDatabase.a<>(context, cls, str);
        }
        throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder".toString());
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final <T, C> T b(@NotNull Class<C> cls, @NotNull String str) {
        String str2;
        f0.p(cls, "klass");
        f0.p(str, "suffix");
        Package packageR = cls.getPackage();
        f0.m(packageR);
        String name = packageR.getName();
        String canonicalName = cls.getCanonicalName();
        f0.m(canonicalName);
        f0.o(name, "fullPackage");
        boolean z10 = false;
        if (!(name.length() == 0)) {
            canonicalName = canonicalName.substring(name.length() + 1);
            f0.o(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String str3 = canonicalName;
        String str4 = u.j2(str3, '.', '_', false, 4, (Object) null) + str;
        try {
            if (name.length() == 0) {
                z10 = true;
            }
            if (z10) {
                str2 = str4;
            } else {
                str2 = name + '.' + str4;
            }
            Class<?> cls2 = Class.forName(str2, true, cls.getClassLoader());
            f0.n(cls2, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
            return cls2.newInstance();
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + str4 + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + cls + ".canonicalName");
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + cls + ".canonicalName");
        }
    }

    @JvmStatic
    @NotNull
    public static final <T extends RoomDatabase> RoomDatabase.a<T> c(@NotNull Context context, @NotNull Class<T> cls) {
        f0.p(context, "context");
        f0.p(cls, "klass");
        return new RoomDatabase.a<>(context, cls, (String) null);
    }
}
