package androidx.transition;

import android.view.View;
import android.view.WindowId;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(18)
class s1 implements t1 {

    /* renamed from: a  reason: collision with root package name */
    private final WindowId f14755a;

    s1(@NonNull View view) {
        this.f14755a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof s1) && ((s1) obj).f14755a.equals(this.f14755a);
    }

    public int hashCode() {
        return this.f14755a.hashCode();
    }
}
