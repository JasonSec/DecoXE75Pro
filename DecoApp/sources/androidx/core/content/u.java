package androidx.core.content;

import android.content.ComponentName;
import androidx.core.util.x;

public final /* synthetic */ class u implements x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f8844a;

    public /* synthetic */ u(String str) {
        this.f8844a = str;
    }

    public final boolean test(Object obj) {
        return this.f8844a.equals(((ComponentName) obj).getPackageName());
    }
}
