package androidx.datastore.preferences;

import androidx.datastore.migrations.b;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.a;
import gm.q;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H@"}, d2 = {"Landroidx/datastore/migrations/b;", "sharedPrefs", "Landroidx/datastore/preferences/core/a;", "currentData", "<anonymous>"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1", f = "SharedPreferencesMigration.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SharedPreferencesMigrationKt$getMigrationFunction$1 extends SuspendLambda implements q<b, a, c<? super a>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    SharedPreferencesMigrationKt$getMigrationFunction$1(c<? super SharedPreferencesMigrationKt$getMigrationFunction$1> cVar) {
        super(3, cVar);
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull b bVar, @NotNull a aVar, @Nullable c<? super a> cVar) {
        SharedPreferencesMigrationKt$getMigrationFunction$1 sharedPreferencesMigrationKt$getMigrationFunction$1 = new SharedPreferencesMigrationKt$getMigrationFunction$1(cVar);
        sharedPreferencesMigrationKt$getMigrationFunction$1.L$0 = bVar;
        sharedPreferencesMigrationKt$getMigrationFunction$1.L$1 = aVar;
        return sharedPreferencesMigrationKt$getMigrationFunction$1.invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        a.C0089a g10;
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            b bVar = (b) this.L$0;
            a aVar = (a) this.L$1;
            Set<a.C0089a<?>> keySet = aVar.a().keySet();
            ArrayList arrayList = new ArrayList(v.Z(keySet, 10));
            for (a.C0089a a10 : keySet) {
                arrayList.add(a10.a());
            }
            Map<String, Object> c10 = bVar.c();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry next : c10.entrySet()) {
                if (kotlin.coroutines.jvm.internal.a.a(!arrayList.contains((String) next.getKey())).booleanValue()) {
                    linkedHashMap.put(next.getKey(), next.getValue());
                }
            }
            MutablePreferences d10 = aVar.d();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Boolean) {
                    g10 = androidx.datastore.preferences.core.c.a(str);
                } else if (value instanceof Float) {
                    g10 = androidx.datastore.preferences.core.c.c(str);
                } else if (value instanceof Integer) {
                    g10 = androidx.datastore.preferences.core.c.d(str);
                } else if (value instanceof Long) {
                    g10 = androidx.datastore.preferences.core.c.e(str);
                } else if (value instanceof String) {
                    g10 = androidx.datastore.preferences.core.c.f(str);
                } else if (value instanceof Set) {
                    g10 = androidx.datastore.preferences.core.c.g(str);
                    if (value != null) {
                        value = (Set) value;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    }
                } else {
                    continue;
                }
                d10.o(g10, value);
            }
            return d10.e();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
