package com.github.florent37.runtimepermission;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

public class b {
    @TargetApi(16)
    @NonNull
    public static List<String> a(Context context) {
        PackageInfo packageInfo;
        String str;
        PackageManager packageManager = context.getPackageManager();
        try {
            packageInfo = packageManager.getPackageInfo(context.getPackageName(), 4096);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        ArrayList arrayList = new ArrayList();
        if (packageInfo != null && packageInfo.requestedPermissions != null && packageInfo.requestedPermissionsFlags != null) {
            int i10 = 0;
            while (true) {
                String[] strArr = packageInfo.requestedPermissions;
                if (i10 >= strArr.length) {
                    break;
                }
                int i11 = packageInfo.requestedPermissionsFlags[i10];
                try {
                    str = packageManager.getPermissionInfo(strArr[i10], 0).group;
                } catch (PackageManager.NameNotFoundException unused2) {
                    str = null;
                }
                if ((i11 & 2) == 0 && str != null) {
                    arrayList.add(packageInfo.requestedPermissions[i10]);
                }
                i10++;
            }
        }
        return arrayList;
    }
}
