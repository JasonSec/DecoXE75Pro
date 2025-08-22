package androidx.multidex;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.zip.ZipFile;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    static final String f12433a = "MultiDex";

    /* renamed from: b  reason: collision with root package name */
    private static final String f12434b = "secondary-dexes";

    /* renamed from: c  reason: collision with root package name */
    private static final String f12435c = "code_cache";

    /* renamed from: d  reason: collision with root package name */
    private static final String f12436d = "secondary-dexes";

    /* renamed from: e  reason: collision with root package name */
    private static final int f12437e = 20;

    /* renamed from: f  reason: collision with root package name */
    private static final int f12438f = 4;

    /* renamed from: g  reason: collision with root package name */
    private static final int f12439g = 2;

    /* renamed from: h  reason: collision with root package name */
    private static final int f12440h = 1;

    /* renamed from: i  reason: collision with root package name */
    private static final String f12441i = "";

    /* renamed from: j  reason: collision with root package name */
    private static final Set<File> f12442j = new HashSet();

    /* renamed from: k  reason: collision with root package name */
    private static final boolean f12443k = o(System.getProperty("java.vm.version"));

    private static final class a {

        /* renamed from: b  reason: collision with root package name */
        private static final int f12444b = 4;

        /* renamed from: a  reason: collision with root package name */
        private final C0112a f12445a;

        /* renamed from: androidx.multidex.b$a$a  reason: collision with other inner class name */
        private interface C0112a {
            Object a(File file, DexFile dexFile) throws IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException, IOException;
        }

        /* renamed from: androidx.multidex.b$a$b  reason: collision with other inner class name */
        private static class C0113b implements C0112a {

            /* renamed from: a  reason: collision with root package name */
            private final Constructor<?> f12446a;

            C0113b(Class<?> cls) throws SecurityException, NoSuchMethodException {
                Constructor<?> constructor = cls.getConstructor(new Class[]{File.class, ZipFile.class, DexFile.class});
                this.f12446a = constructor;
                constructor.setAccessible(true);
            }

            public Object a(File file, DexFile dexFile) throws IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException, IOException {
                return this.f12446a.newInstance(new Object[]{file, new ZipFile(file), dexFile});
            }
        }

        private static class c implements C0112a {

            /* renamed from: a  reason: collision with root package name */
            private final Constructor<?> f12447a;

            c(Class<?> cls) throws SecurityException, NoSuchMethodException {
                Class<File> cls2 = File.class;
                Constructor<?> constructor = cls.getConstructor(new Class[]{cls2, cls2, DexFile.class});
                this.f12447a = constructor;
                constructor.setAccessible(true);
            }

            public Object a(File file, DexFile dexFile) throws IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException {
                return this.f12447a.newInstance(new Object[]{file, file, dexFile});
            }
        }

        private static class d implements C0112a {

            /* renamed from: a  reason: collision with root package name */
            private final Constructor<?> f12448a;

            d(Class<?> cls) throws SecurityException, NoSuchMethodException {
                Class<File> cls2 = File.class;
                Constructor<?> constructor = cls.getConstructor(new Class[]{cls2, Boolean.TYPE, cls2, DexFile.class});
                this.f12448a = constructor;
                constructor.setAccessible(true);
            }

            public Object a(File file, DexFile dexFile) throws IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException {
                return this.f12448a.newInstance(new Object[]{file, Boolean.FALSE, file, dexFile});
            }
        }

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x000f */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private a() throws java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.NoSuchMethodException {
            /*
                r2 = this;
                r2.<init>()
                java.lang.String r0 = "dalvik.system.DexPathList$Element"
                java.lang.Class r0 = java.lang.Class.forName(r0)
                androidx.multidex.b$a$b r1 = new androidx.multidex.b$a$b     // Catch:{ NoSuchMethodException -> 0x000f }
                r1.<init>(r0)     // Catch:{ NoSuchMethodException -> 0x000f }
                goto L_0x001a
            L_0x000f:
                androidx.multidex.b$a$c r1 = new androidx.multidex.b$a$c     // Catch:{ NoSuchMethodException -> 0x0015 }
                r1.<init>(r0)     // Catch:{ NoSuchMethodException -> 0x0015 }
                goto L_0x001a
            L_0x0015:
                androidx.multidex.b$a$d r1 = new androidx.multidex.b$a$d
                r1.<init>(r0)
            L_0x001a:
                r2.f12445a = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.b.a.<init>():void");
        }

        static void a(ClassLoader classLoader, List<? extends File> list) throws IOException, SecurityException, IllegalArgumentException, ClassNotFoundException, NoSuchMethodException, InstantiationException, IllegalAccessException, InvocationTargetException, NoSuchFieldException {
            Object obj = b.g(classLoader, "pathList").get(classLoader);
            Object[] b10 = new a().b(list);
            try {
                b.f(obj, "dexElements", b10);
            } catch (NoSuchFieldException e10) {
                Log.w(b.f12433a, "Failed find field 'dexElements' attempting 'pathElements'", e10);
                b.f(obj, "pathElements", b10);
            }
        }

        private Object[] b(List<? extends File> list) throws IOException, SecurityException, IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException {
            int size = list.size();
            Object[] objArr = new Object[size];
            for (int i10 = 0; i10 < size; i10++) {
                File file = (File) list.get(i10);
                objArr[i10] = this.f12445a.a(file, DexFile.loadDex(file.getPath(), c(file), 0));
            }
            return objArr;
        }

        private static String c(File file) {
            File parentFile = file.getParentFile();
            String name = file.getName();
            return new File(parentFile, name.substring(0, name.length() - f12444b) + ".dex").getPath();
        }
    }

    /* renamed from: androidx.multidex.b$b  reason: collision with other inner class name */
    private static final class C0114b {
        private C0114b() {
        }

        static void a(ClassLoader classLoader, List<? extends File> list, File file) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException, IOException {
            IOException[] iOExceptionArr;
            Object obj = b.g(classLoader, "pathList").get(classLoader);
            ArrayList arrayList = new ArrayList();
            b.f(obj, "dexElements", b(obj, new ArrayList(list), file, arrayList));
            if (arrayList.size() > 0) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Log.w(b.f12433a, "Exception in makeDexElement", (IOException) it2.next());
                }
                Field a10 = b.g(obj, "dexElementsSuppressedExceptions");
                IOException[] iOExceptionArr2 = (IOException[]) a10.get(obj);
                if (iOExceptionArr2 == null) {
                    iOExceptionArr = (IOException[]) arrayList.toArray(new IOException[arrayList.size()]);
                } else {
                    IOException[] iOExceptionArr3 = new IOException[(arrayList.size() + iOExceptionArr2.length)];
                    arrayList.toArray(iOExceptionArr3);
                    System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList.size(), iOExceptionArr2.length);
                    iOExceptionArr = iOExceptionArr3;
                }
                a10.set(obj, iOExceptionArr);
                IOException iOException = new IOException("I/O exception during makeDexElement");
                iOException.initCause((Throwable) arrayList.get(0));
                throw iOException;
            }
        }

        private static Object[] b(Object obj, ArrayList<File> arrayList, File file, ArrayList<IOException> arrayList2) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
            Class<ArrayList> cls = ArrayList.class;
            return (Object[]) b.h(obj, "makeDexElements", cls, File.class, cls).invoke(obj, new Object[]{arrayList, file, arrayList2});
        }
    }

    private static final class c {
        private c() {
        }

        static void a(ClassLoader classLoader, List<? extends File> list) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, IOException {
            int size = list.size();
            Field a10 = b.g(classLoader, "path");
            StringBuilder sb2 = new StringBuilder((String) a10.get(classLoader));
            String[] strArr = new String[size];
            File[] fileArr = new File[size];
            ZipFile[] zipFileArr = new ZipFile[size];
            DexFile[] dexFileArr = new DexFile[size];
            ListIterator<? extends File> listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                File file = (File) listIterator.next();
                String absolutePath = file.getAbsolutePath();
                sb2.append(':');
                sb2.append(absolutePath);
                int previousIndex = listIterator.previousIndex();
                strArr[previousIndex] = absolutePath;
                fileArr[previousIndex] = file;
                zipFileArr[previousIndex] = new ZipFile(file);
                dexFileArr[previousIndex] = DexFile.loadDex(absolutePath, absolutePath + ".dex", 0);
            }
            a10.set(classLoader, sb2.toString());
            b.f(classLoader, "mPaths", strArr);
            b.f(classLoader, "mFiles", fileArr);
            b.f(classLoader, "mZips", zipFileArr);
            b.f(classLoader, "mDexs", dexFileArr);
        }
    }

    private b() {
    }

    private static void d(Context context) throws Exception {
        File file = new File(context.getFilesDir(), "secondary-dexes");
        if (file.isDirectory()) {
            Log.i(f12433a, "Clearing old secondary dex dir (" + file.getPath() + ").");
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                Log.w(f12433a, "Failed to list secondary dex dir content (" + file.getPath() + ").");
                return;
            }
            for (File file2 : listFiles) {
                Log.i(f12433a, "Trying to delete old file " + file2.getPath() + " of size " + file2.length());
                if (!file2.delete()) {
                    Log.w(f12433a, "Failed to delete old file " + file2.getPath());
                } else {
                    Log.i(f12433a, "Deleted old file " + file2.getPath());
                }
            }
            if (!file.delete()) {
                Log.w(f12433a, "Failed to delete secondary dex dir " + file.getPath());
                return;
            }
            Log.i(f12433a, "Deleted old secondary dex dir " + file.getPath());
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:39|40|41|42|43) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:42:0x0095 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void e(android.content.Context r5, java.io.File r6, java.io.File r7, java.lang.String r8, java.lang.String r9, boolean r10) throws java.io.IOException, java.lang.IllegalArgumentException, java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.reflect.InvocationTargetException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.InstantiationException {
        /*
            java.util.Set<java.io.File> r0 = f12442j
            monitor-enter(r0)
            boolean r1 = r0.contains(r6)     // Catch:{ all -> 0x0096 }
            if (r1 == 0) goto L_0x000b
            monitor-exit(r0)     // Catch:{ all -> 0x0096 }
            return
        L_0x000b:
            r0.add(r6)     // Catch:{ all -> 0x0096 }
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0096 }
            java.lang.String r2 = "MultiDex"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0096 }
            r3.<init>()     // Catch:{ all -> 0x0096 }
            java.lang.String r4 = "MultiDex is not guaranteed to work in SDK version "
            r3.append(r4)     // Catch:{ all -> 0x0096 }
            r3.append(r1)     // Catch:{ all -> 0x0096 }
            java.lang.String r1 = ": SDK version higher than "
            r3.append(r1)     // Catch:{ all -> 0x0096 }
            r1 = 20
            r3.append(r1)     // Catch:{ all -> 0x0096 }
            java.lang.String r1 = " should be backed by "
            r3.append(r1)     // Catch:{ all -> 0x0096 }
            java.lang.String r1 = "runtime with built-in multidex capabilty but it's not the "
            r3.append(r1)     // Catch:{ all -> 0x0096 }
            java.lang.String r1 = "case here: java.vm.version=\""
            r3.append(r1)     // Catch:{ all -> 0x0096 }
            java.lang.String r1 = "java.vm.version"
            java.lang.String r1 = java.lang.System.getProperty(r1)     // Catch:{ all -> 0x0096 }
            r3.append(r1)     // Catch:{ all -> 0x0096 }
            java.lang.String r1 = "\""
            r3.append(r1)     // Catch:{ all -> 0x0096 }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x0096 }
            android.util.Log.w(r2, r1)     // Catch:{ all -> 0x0096 }
            java.lang.ClassLoader r1 = j(r5)     // Catch:{ all -> 0x0096 }
            if (r1 != 0) goto L_0x0055
            monitor-exit(r0)     // Catch:{ all -> 0x0096 }
            return
        L_0x0055:
            d(r5)     // Catch:{ all -> 0x0059 }
            goto L_0x0061
        L_0x0059:
            r2 = move-exception
            java.lang.String r3 = "MultiDex"
            java.lang.String r4 = "Something went wrong when trying to clear old MultiDex extraction, continuing without cleaning."
            android.util.Log.w(r3, r4, r2)     // Catch:{ all -> 0x0096 }
        L_0x0061:
            java.io.File r7 = k(r5, r7, r8)     // Catch:{ all -> 0x0096 }
            androidx.multidex.MultiDexExtractor r8 = new androidx.multidex.MultiDexExtractor     // Catch:{ all -> 0x0096 }
            r8.<init>(r6, r7)     // Catch:{ all -> 0x0096 }
            r6 = 0
            java.util.List r6 = r8.m(r5, r9, r6)     // Catch:{ all -> 0x0091 }
            n(r1, r7, r6)     // Catch:{ IOException -> 0x0073 }
            goto L_0x0085
        L_0x0073:
            r6 = move-exception
            if (r10 == 0) goto L_0x0090
            java.lang.String r10 = "MultiDex"
            java.lang.String r2 = "Failed to install extracted secondary dex files, retrying with forced extraction"
            android.util.Log.w(r10, r2, r6)     // Catch:{ all -> 0x0091 }
            r6 = 1
            java.util.List r5 = r8.m(r5, r9, r6)     // Catch:{ all -> 0x0091 }
            n(r1, r7, r5)     // Catch:{ all -> 0x0091 }
        L_0x0085:
            r8.close()     // Catch:{ IOException -> 0x008a }
            r5 = 0
            goto L_0x008b
        L_0x008a:
            r5 = move-exception
        L_0x008b:
            if (r5 != 0) goto L_0x008f
            monitor-exit(r0)     // Catch:{ all -> 0x0096 }
            return
        L_0x008f:
            throw r5     // Catch:{ all -> 0x0096 }
        L_0x0090:
            throw r6     // Catch:{ all -> 0x0091 }
        L_0x0091:
            r5 = move-exception
            r8.close()     // Catch:{ IOException -> 0x0095 }
        L_0x0095:
            throw r5     // Catch:{ all -> 0x0096 }
        L_0x0096:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0096 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.b.e(android.content.Context, java.io.File, java.io.File, java.lang.String, java.lang.String, boolean):void");
    }

    /* access modifiers changed from: private */
    public static void f(Object obj, String str, Object[] objArr) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        Field g10 = g(obj, str);
        Object[] objArr2 = (Object[]) g10.get(obj);
        Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
        System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
        g10.set(obj, objArr3);
    }

    /* access modifiers changed from: private */
    public static Field g(Object obj, String str) throws NoSuchFieldException {
        Class cls = obj.getClass();
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
        }
        throw new NoSuchFieldException("Field " + str + " not found in " + obj.getClass());
    }

    /* access modifiers changed from: private */
    public static Method h(Object obj, String str, Class<?>... clsArr) throws NoSuchMethodException {
        Class cls = obj.getClass();
        while (cls != null) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod;
            } catch (NoSuchMethodException unused) {
                cls = cls.getSuperclass();
            }
        }
        throw new NoSuchMethodException("Method " + str + " with parameters " + Arrays.asList(clsArr) + " not found in " + obj.getClass());
    }

    private static ApplicationInfo i(Context context) {
        try {
            return context.getApplicationInfo();
        } catch (RuntimeException e10) {
            Log.w(f12433a, "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching.", e10);
            return null;
        }
    }

    private static ClassLoader j(Context context) {
        try {
            ClassLoader classLoader = context.getClassLoader();
            if (classLoader instanceof BaseDexClassLoader) {
                return classLoader;
            }
            Log.e(f12433a, "Context class loader is null or not dex-capable. Must be running in test mode. Skip patching.");
            return null;
        } catch (RuntimeException e10) {
            Log.w(f12433a, "Failure while trying to obtain Context class loader. Must be running in test mode. Skip patching.", e10);
            return null;
        }
    }

    private static File k(Context context, File file, String str) throws IOException {
        File file2 = new File(file, f12435c);
        try {
            p(file2);
        } catch (IOException unused) {
            file2 = new File(context.getFilesDir(), f12435c);
            p(file2);
        }
        File file3 = new File(file2, str);
        p(file3);
        return file3;
    }

    public static void l(Context context) {
        String str;
        Log.i(f12433a, "Installing application");
        if (f12443k) {
            str = "VM has multidex support, MultiDex support library is disabled.";
        } else {
            try {
                ApplicationInfo i10 = i(context);
                if (i10 == null) {
                    Log.i(f12433a, "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");
                    return;
                }
                e(context, new File(i10.sourceDir), new File(i10.dataDir), "secondary-dexes", "", true);
                str = "install done";
            } catch (Exception e10) {
                Log.e(f12433a, "MultiDex installation failure", e10);
                throw new RuntimeException("MultiDex installation failed (" + e10.getMessage() + ").");
            }
        }
        Log.i(f12433a, str);
    }

    public static void m(Context context, Context context2) {
        String str;
        Log.i(f12433a, "Installing instrumentation");
        if (f12443k) {
            str = "VM has multidex support, MultiDex support library is disabled.";
        } else {
            try {
                ApplicationInfo i10 = i(context);
                if (i10 == null) {
                    Log.i(f12433a, "No ApplicationInfo available for instrumentation, i.e. running on a test Context: MultiDex support library is disabled.");
                    return;
                }
                ApplicationInfo i11 = i(context2);
                if (i11 == null) {
                    Log.i(f12433a, "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");
                    return;
                }
                String str2 = context.getPackageName() + com.alibaba.android.arouter.utils.b.f17338h;
                File file = new File(i11.dataDir);
                e(context2, new File(i10.sourceDir), file, str2 + "secondary-dexes", str2, false);
                e(context2, new File(i11.sourceDir), file, "secondary-dexes", "", false);
                str = "Installation done";
            } catch (Exception e10) {
                Log.e(f12433a, "MultiDex installation failure", e10);
                throw new RuntimeException("MultiDex installation failed (" + e10.getMessage() + ").");
            }
        }
        Log.i(f12433a, str);
    }

    private static void n(ClassLoader classLoader, File file, List<? extends File> list) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException, IOException, SecurityException, ClassNotFoundException, InstantiationException {
        if (!list.isEmpty()) {
            C0114b.a(classLoader, list, file);
        }
    }

    static boolean o(String str) {
        boolean z10 = false;
        if (str != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, com.alibaba.android.arouter.utils.b.f17338h);
            String str2 = null;
            String nextToken = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
            if (stringTokenizer.hasMoreTokens()) {
                str2 = stringTokenizer.nextToken();
            }
            if (!(nextToken == null || str2 == null)) {
                try {
                    int parseInt = Integer.parseInt(nextToken);
                    int parseInt2 = Integer.parseInt(str2);
                    if (parseInt > 2 || (parseInt == 2 && parseInt2 >= 1)) {
                        z10 = true;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("VM with version ");
        sb2.append(str);
        sb2.append(z10 ? " has multidex support" : " does not have multidex support");
        Log.i(f12433a, sb2.toString());
        return z10;
    }

    private static void p(File file) throws IOException {
        String str;
        file.mkdir();
        if (!file.isDirectory()) {
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                str = "Failed to create dir " + file.getPath() + ". Parent file is null.";
            } else {
                str = "Failed to create dir " + file.getPath() + ". parent file is a dir " + parentFile.isDirectory() + ", a file " + parentFile.isFile() + ", exists " + parentFile.exists() + ", readable " + parentFile.canRead() + ", writable " + parentFile.canWrite();
            }
            Log.e(f12433a, str);
            throw new IOException("Failed to create directory " + file.getPath());
        }
    }
}
