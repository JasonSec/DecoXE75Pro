package androidx.appsearch.localstorage.converter;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import com.google.android.icing.proto.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class g {
    private g() {
    }

    @NonNull
    public static List<v2> a(@NonNull Map<String, List<String>> map) {
        r.l(map);
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry next : map.entrySet()) {
            arrayList.add((v2) v2.L9().i9((String) next.getKey()).c9((Iterable) next.getValue()).c());
        }
        return arrayList;
    }
}
