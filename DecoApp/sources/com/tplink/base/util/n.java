package com.tplink.base.util;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import bb.d;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.tplink.tpm5.component.analysis.bean.NotificationTestAnalysisBean;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class n {

    /* renamed from: a  reason: collision with root package name */
    private static final String f45346a = "n";

    /* renamed from: b  reason: collision with root package name */
    private static final float f45347b = 1048576.0f;

    /* renamed from: c  reason: collision with root package name */
    private static final float f45348c = 1024.0f;

    private static boolean b() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static String c(Context context, Uri uri, File file) {
        String k10 = k(context, uri);
        File file2 = new File(k10);
        if (file2.exists() && file2.isFile() && file2.canRead()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(k10);
                FileOutputStream fileOutputStream = new FileOutputStream(file.getPath());
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (-1 != read) {
                        fileOutputStream.write(bArr, 0, read);
                    } else {
                        fileInputStream.close();
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file.getPath();
                    }
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public static boolean d(File file, File file2) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileInputStream.close();
                    fileOutputStream.close();
                    return true;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static boolean e(String str) {
        File file = new File(str);
        return file.exists() || file.mkdirs();
    }

    private static void f(String str) {
        File file = new File(str);
        if (!file.exists() && !file.mkdirs()) {
            String str2 = f45346a;
            Log.e(str2, "create folder failed." + str);
        }
    }

    public static String g(String str, String str2) {
        f(str);
        File file = new File(str, str2);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (Exception e10) {
                String str3 = f45346a;
                Log.e(str3, e10.getMessage() + " Create file failed." + str + File.separator + str2);
            }
        }
        return str + File.separator + str2;
    }

    public static boolean h(File file, boolean z10) {
        if (file.exists()) {
            if (file.isFile()) {
                return file.delete();
            }
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles == null || listFiles.length == 0) {
                    return z10 && file.delete();
                }
                for (File h10 : listFiles) {
                    h(h10, z10);
                }
                return true;
            }
        }
        Log.e(f45346a, "delete file failed,file is not exist.");
        return false;
    }

    public static boolean i(File file) {
        if (file.exists() && file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles.length > 100) {
                return listFiles[0].delete();
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0016, code lost:
        r0 = r1.getExternalFilesDir((java.lang.String) null);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String j(android.content.Context r1) {
        /*
            boolean r0 = b()
            if (r0 != 0) goto L_0x0016
            boolean r0 = android.os.Environment.isExternalStorageRemovable()
            if (r0 != 0) goto L_0x000d
            goto L_0x0016
        L_0x000d:
            java.io.File r1 = r1.getFilesDir()
            java.lang.String r1 = r1.getPath()
            goto L_0x0021
        L_0x0016:
            r0 = 0
            java.io.File r0 = r1.getExternalFilesDir(r0)
            if (r0 == 0) goto L_0x000d
            java.lang.String r1 = r0.getPath()
        L_0x0021:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.n.j(android.content.Context):java.lang.String");
    }

    public static String k(Context context, Uri uri) {
        int columnIndex;
        String str = null;
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if (scheme == null || "file".equals(scheme)) {
            return uri.getPath();
        }
        if (!"content".equals(scheme)) {
            return null;
        }
        if (uri.toString().startsWith("content://com.tplink.tool.fileprovider/camera_photos")) {
            return uri.toString().replace("content://com.tplink.tool.fileprovider/camera_photos", "");
        }
        Cursor query = context.getContentResolver().query(uri, new String[]{"_data"}, (String) null, (String[]) null, (String) null);
        if (query == null) {
            return null;
        }
        if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_data")) > -1) {
            str = query.getString(columnIndex);
        }
        query.close();
        return str;
    }

    public static List<File> l(String str) {
        ArrayList arrayList = new ArrayList();
        File file = new File(str);
        if (file.exists() && !file.isFile()) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles == null) {
                    return arrayList;
                }
                for (File file2 : listFiles) {
                    String name = file2.getName();
                    if (System.currentTimeMillis() - file2.lastModified() > 1000 && ((name.endsWith(".docx") || name.endsWith(".doc") || name.endsWith(".docm") || name.endsWith(".pdf") || name.endsWith(".txt") || name.endsWith(".xlsx") || name.endsWith(".xls") || name.endsWith(".xlsm")) && file2.isFile())) {
                        arrayList.add(file2);
                    }
                }
            }
            Collections.sort(arrayList, new m());
        }
        return arrayList;
    }

    public static String m() {
        return Environment.getExternalStorageDirectory() + File.separator + Environment.DIRECTORY_DCIM;
    }

    public static String n(Context context) {
        return j(context) + File.separator + context.getString(d.p.base_app_name);
    }

    public static String o(Context context) {
        return b() ? Environment.getExternalStorageDirectory().toString() : context.getFilesDir().getPath();
    }

    public static String p(long j10) {
        DecimalFormat decimalFormat = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
        double d10 = (double) (((float) j10) * 1.0f);
        if (d10 >= 1048576.0d) {
            return decimalFormat.format(d10 / 1048576.0d) + "MB";
        } else if (d10 >= 1024.0d) {
            return decimalFormat.format(d10 / 1024.0d) + "KB";
        } else if (d10 >= 1024.0d) {
            return "0KB";
        } else {
            return decimalFormat.format(d10) + NotificationTestAnalysisBean.PLAN_B;
        }
    }

    public static String q(Activity activity) {
        return n(activity) + "upload_cache";
    }

    public static boolean r(String str) {
        if (str == null) {
            return false;
        }
        return new File(str).exists();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int s(File file, File file2) {
        if (file.lastModified() > file2.lastModified()) {
            return -1;
        }
        return file.lastModified() == file2.lastModified() ? 0 : 1;
    }

    private static boolean t(String str) {
        File file = new File(str);
        return file.exists() || file.mkdirs();
    }

    private static byte[] u(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            return bArr;
        } catch (Exception e10) {
            String str2 = f45346a;
            Log.e(str2, e10.getMessage() + " Read bytes failed." + str);
            return null;
        }
    }

    public static List<String> v(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : file.listFiles()) {
            if (!file2.isDirectory()) {
                arrayList.add(w(g(str, file2.getName()), "utf-8"));
            }
        }
        return arrayList;
    }

    public static String w(String str, String str2) {
        byte[] u10 = u(str);
        if (u10 == null) {
            return null;
        }
        try {
            return new String(u10, str2);
        } catch (Exception e10) {
            String str3 = f45346a;
            Log.e(str3, e10.getMessage() + " Read String failed." + str);
            return null;
        }
    }

    private static boolean x(String str, byte[] bArr) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            fileOutputStream.write(bArr);
            fileOutputStream.close();
            return true;
        } catch (Exception e10) {
            String str2 = f45346a;
            Log.e(str2, e10.getMessage() + " Write bytes failed." + str);
            return false;
        }
    }

    public static boolean y(String str, String str2, String str3) {
        try {
            return x(str, str2.getBytes(str3));
        } catch (Exception e10) {
            String str4 = f45346a;
            Log.e(str4, e10.getMessage() + " Write String failed." + str);
            return false;
        }
    }

    public static File z(String str, String str2, String str3) {
        if (!e(str2)) {
            return null;
        }
        String str4 = str2 + File.separator + str3;
        File file = new File(str4);
        try {
            if (!file.exists()) {
                Log.d(f45346a, "Create the file:" + str4);
                file.createNewFile();
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
            randomAccessFile.seek(0);
            randomAccessFile.write(str.getBytes());
            randomAccessFile.close();
        } catch (Exception e10) {
            Log.e(f45346a, "Error on write File:" + e10);
        }
        return file;
    }
}
