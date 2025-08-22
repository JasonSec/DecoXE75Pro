package androidx.camera.core.impl;

import android.util.ArrayMap;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Map;
import java.util.Set;

@RequiresApi(21)
public class j2 {

    /* renamed from: b  reason: collision with root package name */
    private static final j2 f4281b = new j2(new ArrayMap());

    /* renamed from: c  reason: collision with root package name */
    private static final String f4282c = "android.hardware.camera2.CaptureRequest.setTag.";

    /* renamed from: d  reason: collision with root package name */
    private static final String f4283d = "android.hardware.camera2.CaptureRequest.setTag.CX";

    /* renamed from: a  reason: collision with root package name */
    protected final Map<String, Object> f4284a;

    protected j2(@NonNull Map<String, Object> map) {
        this.f4284a = map;
    }

    @NonNull
    public static j2 a(@NonNull Pair<String, Object> pair) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        return new j2(arrayMap);
    }

    @NonNull
    public static j2 b() {
        return f4281b;
    }

    @NonNull
    public static j2 c(@NonNull j2 j2Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String next : j2Var.e()) {
            arrayMap.put(next, j2Var.d(next));
        }
        return new j2(arrayMap);
    }

    @Nullable
    public Object d(@NonNull String str) {
        return this.f4284a.get(str);
    }

    @NonNull
    public Set<String> e() {
        return this.f4284a.keySet();
    }

    @NonNull
    public final String toString() {
        return f4283d;
    }
}
