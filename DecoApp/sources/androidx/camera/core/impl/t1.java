package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Map;

@RequiresApi(21)
public class t1 extends j2 {
    private t1(Map<String, Object> map) {
        super(map);
    }

    @NonNull
    public static t1 g() {
        return new t1(new ArrayMap());
    }

    @NonNull
    public static t1 h(@NonNull j2 j2Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String next : j2Var.e()) {
            arrayMap.put(next, j2Var.d(next));
        }
        return new t1(arrayMap);
    }

    public void f(@NonNull j2 j2Var) {
        Map<String, Object> map;
        Map<String, Object> map2 = this.f4284a;
        if (map2 != null && (map = j2Var.f4284a) != null) {
            map2.putAll(map);
        }
    }

    public void i(@NonNull String str, @NonNull Object obj) {
        this.f4284a.put(str, obj);
    }
}
