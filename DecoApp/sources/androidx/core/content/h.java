package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;

public final class h {
    @SuppressLint({"ActionValue"})

    /* renamed from: a  reason: collision with root package name */
    public static final String f8655a = "android.intent.action.CREATE_REMINDER";

    /* renamed from: b  reason: collision with root package name */
    public static final String f8656b = "android.intent.extra.HTML_TEXT";

    /* renamed from: c  reason: collision with root package name */
    public static final String f8657c = "android.intent.extra.START_PLAYBACK";
    @SuppressLint({"ActionValue"})

    /* renamed from: d  reason: collision with root package name */
    public static final String f8658d = "android.intent.extra.TIME";

    /* renamed from: e  reason: collision with root package name */
    public static final String f8659e = "android.intent.category.LEANBACK_LAUNCHER";

    @RequiresApi(15)
    static class a {
        private a() {
        }

        @DoNotInline
        static Intent a(String str, String str2) {
            return Intent.makeMainSelectorActivity(str, str2);
        }
    }

    private h() {
    }

    @NonNull
    public static Intent a(@NonNull Context context, @NonNull String str) {
        if (PackageManagerCompat.a(context.getPackageManager())) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", str, (String) null));
            }
            Intent data = new Intent(PackageManagerCompat.f8648b).setData(Uri.fromParts("package", str, (String) null));
            return i10 >= 30 ? data : data.setPackage((String) r.l(PackageManagerCompat.b(context.getPackageManager())));
        }
        throw new UnsupportedOperationException("Unused App Restriction features are not available on this device");
    }

    @NonNull
    public static Intent b(@NonNull String str, @NonNull String str2) {
        return a.a(str, str2);
    }
}
