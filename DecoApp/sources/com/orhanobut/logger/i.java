package com.orhanobut.logger;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class i implements h {

    /* renamed from: a  reason: collision with root package name */
    static final String f27783a = "NO_TAG";

    public void a(int i10, @Nullable String str, @NonNull String str2) {
        o.a(str2);
        if (str == null) {
            str = f27783a;
        }
        Log.println(i10, str, str2);
    }
}
