package androidx.datastore.preferences;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.datastore.migrations.SharedPreferencesMigration;
import androidx.datastore.migrations.b;
import androidx.datastore.preferences.core.a;
import gm.p;
import gm.q;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007\u001a.\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007\u001a4\u0010\u0011\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a<\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00132\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\" \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lkotlin/Function0;", "Landroid/content/SharedPreferences;", "produceSharedPreferences", "", "", "keysToMigrate", "Landroidx/datastore/migrations/SharedPreferencesMigration;", "Landroidx/datastore/preferences/core/a;", "d", "Landroid/content/Context;", "context", "sharedPreferencesName", "b", "Lkotlin/Function3;", "Landroidx/datastore/migrations/b;", "Lkotlin/coroutines/c;", "", "h", "()Lgm/q;", "Lkotlin/Function2;", "", "i", "(Ljava/util/Set;)Lgm/p;", "a", "Ljava/util/Set;", "g", "()Ljava/util/Set;", "MIGRATE_ALL_KEYS", "datastore-preferences_release"}, k = 2, mv = {1, 5, 1})
public final class SharedPreferencesMigrationKt {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f10421a = new LinkedHashSet();

    @NotNull
    @JvmOverloads
    public static final SharedPreferencesMigration<a> a(@NotNull Context context, @NotNull String str) {
        f0.p(context, "context");
        f0.p(str, "sharedPreferencesName");
        return e(context, str, (Set) null, 4, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public static final SharedPreferencesMigration<a> b(@NotNull Context context, @NotNull String str, @NotNull Set<String> set) {
        f0.p(context, "context");
        f0.p(str, "sharedPreferencesName");
        f0.p(set, "keysToMigrate");
        if (set == f10421a) {
            return new SharedPreferencesMigration(context, str, (Set) null, i(set), h(), 4, (u) null);
        }
        return new SharedPreferencesMigration<>(context, str, set, i(set), h());
    }

    @NotNull
    @JvmOverloads
    public static final SharedPreferencesMigration<a> c(@NotNull gm.a<? extends SharedPreferences> aVar) {
        f0.p(aVar, "produceSharedPreferences");
        return f(aVar, (Set) null, 2, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public static final SharedPreferencesMigration<a> d(@NotNull gm.a<? extends SharedPreferences> aVar, @NotNull Set<String> set) {
        f0.p(aVar, "produceSharedPreferences");
        f0.p(set, "keysToMigrate");
        if (set != f10421a) {
            return new SharedPreferencesMigration<>(aVar, set, i(set), h());
        }
        return new SharedPreferencesMigration((gm.a) aVar, (Set) null, (p) i(set), (q) h(), 2, (u) null);
    }

    public static /* synthetic */ SharedPreferencesMigration e(Context context, String str, Set<String> set, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            set = f10421a;
        }
        return b(context, str, set);
    }

    public static /* synthetic */ SharedPreferencesMigration f(gm.a aVar, Set<String> set, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            set = f10421a;
        }
        return d(aVar, set);
    }

    @NotNull
    public static final Set<String> g() {
        return f10421a;
    }

    private static final q<b, a, c<? super a>, Object> h() {
        return new SharedPreferencesMigrationKt$getMigrationFunction$1((c<? super SharedPreferencesMigrationKt$getMigrationFunction$1>) null);
    }

    private static final p<a, c<? super Boolean>, Object> i(Set<String> set) {
        return new SharedPreferencesMigrationKt$getShouldRunMigration$1(set, (c<? super SharedPreferencesMigrationKt$getShouldRunMigration$1>) null);
    }
}
