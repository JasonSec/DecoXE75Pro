package c3;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.core.graphics.a2;
import androidx.core.view.animation.b;
import com.amazon.identity.auth.device.dataobject.AppInfo;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f22442a = "cubic-bezier";

    /* renamed from: b  reason: collision with root package name */
    private static final String f22443b = "path";

    /* renamed from: c  reason: collision with root package name */
    private static final String f22444c = "(";

    /* renamed from: d  reason: collision with root package name */
    private static final String f22445d = ")";

    private a() {
    }

    private static float a(String[] strArr, int i10) {
        float parseFloat = Float.parseFloat(strArr[i10]);
        if (parseFloat >= 0.0f && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    private static String b(String str, String str2) {
        return str.substring(str2.length() + 1, str.length() - 1);
    }

    private static TimeInterpolator c(String str) {
        if (e(str, f22442a)) {
            String[] split = b(str, f22442a).split(AppInfo.f17638o);
            if (split.length == 4) {
                return b.b(a(split, 0), a(split, 1), a(split, 2), a(split, 3));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
        } else if (e(str, f22443b)) {
            return b.c(a2.e(b(str, f22443b)));
        } else {
            throw new IllegalArgumentException("Invalid motion easing type: " + str);
        }
    }

    private static boolean d(String str) {
        return e(str, f22442a) || e(str, f22443b);
    }

    private static boolean e(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append(f22444c);
        return str.startsWith(sb2.toString()) && str.endsWith(f22445d);
    }

    public static int f(@NonNull Context context, @AttrRes int i10, int i11) {
        return com.google.android.material.resources.b.e(context, i10, i11);
    }

    @NonNull
    public static TimeInterpolator g(@NonNull Context context, @AttrRes int i10, @NonNull TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type == 3) {
            String valueOf = String.valueOf(typedValue.string);
            return d(valueOf) ? c(valueOf) : AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
    }
}
