package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.datatransport.runtime.time.a;
import com.google.auto.value.AutoValue;

@AutoValue
public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    private static final String f21102a = "cct";

    public static h a(Context context, a aVar, a aVar2) {
        return new c(context, aVar, aVar2, f21102a);
    }

    public static h b(Context context, a aVar, a aVar2, String str) {
        return new c(context, aVar, aVar2, str);
    }

    public abstract Context c();

    @NonNull
    public abstract String d();

    public abstract a e();

    public abstract a f();
}
