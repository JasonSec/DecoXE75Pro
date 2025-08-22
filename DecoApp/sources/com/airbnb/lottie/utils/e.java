package com.airbnb.lottie.utils;

import android.util.Log;
import com.airbnb.lottie.j;
import java.util.HashSet;
import java.util.Set;

public class e implements j {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f17205a = new HashSet();

    public void a(String str) {
        b(str, (Throwable) null);
    }

    public void b(String str, Throwable th2) {
        Set<String> set = f17205a;
        if (!set.contains(str)) {
            Log.w(com.airbnb.lottie.e.f16782b, str, th2);
            set.add(str);
        }
    }

    public void debug(String str) {
        debug(str, (Throwable) null);
    }

    public void debug(String str, Throwable th2) {
        if (com.airbnb.lottie.e.f16781a) {
            Log.d(com.airbnb.lottie.e.f16782b, str, th2);
        }
    }

    public void error(String str, Throwable th2) {
        if (com.airbnb.lottie.e.f16781a) {
            Log.d(com.airbnb.lottie.e.f16782b, str, th2);
        }
    }
}
