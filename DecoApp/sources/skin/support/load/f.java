package skin.support.load;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import hq.d;
import java.io.File;
import skin.support.content.res.e;

public abstract class f extends a {
    public f(e eVar) {
        super(eVar);
    }

    private String g(Context context, String str) {
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 1);
        if (packageArchiveInfo != null) {
            return packageArchiveInfo.packageName;
        }
        return null;
    }

    @Nullable
    private Resources i(Context context, String str) {
        try {
            PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 0);
            if (packageArchiveInfo == null) {
                return null;
            }
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            applicationInfo.sourceDir = str;
            applicationInfo.publicSourceDir = str;
            Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageArchiveInfo.applicationInfo);
            Resources resources = context.getResources();
            return new Resources(resourcesForApplication.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        } catch (Exception e10) {
            d.a("", e10);
            return null;
        }
    }

    public Drawable a(Context context, String str, int i10) {
        return null;
    }

    public String b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String h10 = h(context, str);
        if (TextUtils.isEmpty(h10) || !new File(h10).exists()) {
            return null;
        }
        String g10 = g(context, h10);
        Resources i10 = i(context, h10);
        if (i10 == null || TextUtils.isEmpty(g10)) {
            return null;
        }
        this.f104099a.C(context, i10, g10, str, this);
        return str;
    }

    public String c(Context context, String str, int i10) {
        return null;
    }

    public ColorStateList e(Context context, String str, int i10) {
        return null;
    }

    public ColorStateList f(Context context, String str, int i10) {
        return null;
    }

    /* access modifiers changed from: protected */
    public abstract String h(Context context, String str);
}
