package androidx.lifecycle;

import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class e0 {

    /* renamed from: a  reason: collision with root package name */
    private Map<String, Integer> f11975a = new HashMap();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean a(String str, int i10) {
        Integer num = this.f11975a.get(str);
        boolean z10 = false;
        int intValue = num != null ? num.intValue() : 0;
        if ((intValue & i10) != 0) {
            z10 = true;
        }
        this.f11975a.put(str, Integer.valueOf(i10 | intValue));
        return !z10;
    }
}
