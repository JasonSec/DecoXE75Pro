package com.google.android.material.slider;

import androidx.annotation.NonNull;
import java.util.Locale;

public final class c implements d {

    /* renamed from: a  reason: collision with root package name */
    private static final long f24942a = 1000000000000L;

    /* renamed from: b  reason: collision with root package name */
    private static final int f24943b = 1000000000;

    /* renamed from: c  reason: collision with root package name */
    private static final int f24944c = 1000000;

    /* renamed from: d  reason: collision with root package name */
    private static final int f24945d = 1000;

    @NonNull
    public String f0(float f10) {
        if (f10 >= 1.0E12f) {
            return String.format(Locale.US, "%.1fT", new Object[]{Float.valueOf(f10 / 1.0E12f)});
        } else if (f10 >= 1.0E9f) {
            return String.format(Locale.US, "%.1fB", new Object[]{Float.valueOf(f10 / 1.0E9f)});
        } else if (f10 >= 1000000.0f) {
            return String.format(Locale.US, "%.1fM", new Object[]{Float.valueOf(f10 / 1000000.0f)});
        } else if (f10 >= 1000.0f) {
            return String.format(Locale.US, "%.1fK", new Object[]{Float.valueOf(f10 / 1000.0f)});
        } else {
            return String.format(Locale.US, "%.0f", new Object[]{Float.valueOf(f10)});
        }
    }
}
