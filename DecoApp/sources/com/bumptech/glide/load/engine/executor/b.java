package com.bumptech.glide.load.engine.executor;

import android.os.StrictMode;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f18919a = "GlideRuntimeCompat";

    /* renamed from: b  reason: collision with root package name */
    private static final String f18920b = "cpu[0-9]+";

    /* renamed from: c  reason: collision with root package name */
    private static final String f18921c = "/sys/devices/system/cpu/";

    class a implements FilenameFilter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Pattern f18922a;

        a(Pattern pattern) {
            this.f18922a = pattern;
        }

        public boolean accept(File file, String str) {
            return this.f18922a.matcher(str).matches();
        }
    }

    private b() {
    }

    static int a() {
        return Runtime.getRuntime().availableProcessors();
    }

    /* JADX INFO: finally extract failed */
    private static int b() {
        File[] fileArr;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            fileArr = new File(f18921c).listFiles(new a(Pattern.compile(f18920b)));
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        } catch (Throwable th2) {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            throw th2;
        }
        return Math.max(1, fileArr != null ? fileArr.length : 0);
    }
}
