package junit.runner;

import com.alibaba.android.arouter.utils.b;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.text.NumberFormat;
import java.util.Properties;
import junit.framework.AssertionFailedError;
import junit.framework.Test;
import junit.framework.f;
import junit.framework.h;

public abstract class a implements f {

    /* renamed from: b  reason: collision with root package name */
    public static final String f92198b = "suite";

    /* renamed from: c  reason: collision with root package name */
    private static Properties f92199c = null;

    /* renamed from: d  reason: collision with root package name */
    static int f92200d = k("maxmessage", 500);

    /* renamed from: e  reason: collision with root package name */
    static boolean f92201e = true;

    /* renamed from: a  reason: collision with root package name */
    boolean f92202a = true;

    public static String B(String str) {
        if (f92200d == -1 || str.length() <= f92200d) {
            return str;
        }
        return str.substring(0, f92200d) + "...";
    }

    static boolean h(String str) {
        String[] strArr = {"junit.framework.TestCase", "junit.framework.TestResult", "junit.framework.TestSuite", "junit.framework.Assert.", "junit.swingui.TestRunner", "junit.awtui.TestRunner", "junit.textui.TestRunner", "java.lang.reflect.Method.invoke("};
        for (int i10 = 0; i10 < 8; i10++) {
            if (str.indexOf(strArr[i10]) > 0) {
                return true;
            }
        }
        return false;
    }

    public static String i(String str) {
        if (x()) {
            return str;
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    return stringWriter.toString();
                }
                if (!h(readLine)) {
                    printWriter.println(readLine);
                }
            } catch (Exception unused) {
                return str;
            }
        }
    }

    public static String j(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return i(stringWriter.toString());
    }

    public static int k(String str, int i10) {
        String l10 = l(str);
        if (l10 == null) {
            return i10;
        }
        try {
            return Integer.parseInt(l10);
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    public static String l(String str) {
        return m().getProperty(str);
    }

    protected static Properties m() {
        if (f92199c == null) {
            Properties properties = new Properties();
            f92199c = properties;
            properties.put("loading", ok.a.f87262g);
            f92199c.put("filterstack", ok.a.f87262g);
            r();
        }
        return f92199c;
    }

    private static File n() {
        return new File(System.getProperty("user.home"), "junit.properties");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002b A[SYNTHETIC, Splitter:B:13:0x002b] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0031 A[SYNTHETIC, Splitter:B:19:0x0031] */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void r() {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch:{ IOException -> 0x002f, all -> 0x0025 }
            java.io.File r2 = n()     // Catch:{ IOException -> 0x002f, all -> 0x0025 }
            r1.<init>(r2)     // Catch:{ IOException -> 0x002f, all -> 0x0025 }
            java.util.Properties r0 = new java.util.Properties     // Catch:{ IOException -> 0x0023, all -> 0x0021 }
            java.util.Properties r2 = m()     // Catch:{ IOException -> 0x0023, all -> 0x0021 }
            r0.<init>(r2)     // Catch:{ IOException -> 0x0023, all -> 0x0021 }
            w(r0)     // Catch:{ IOException -> 0x0023, all -> 0x0021 }
            java.util.Properties r0 = m()     // Catch:{ IOException -> 0x0023, all -> 0x0021 }
            r0.load(r1)     // Catch:{ IOException -> 0x0023, all -> 0x0021 }
            r1.close()     // Catch:{ IOException -> 0x0034 }
            goto L_0x0034
        L_0x0021:
            r0 = move-exception
            goto L_0x0029
        L_0x0023:
            r0 = r1
            goto L_0x002f
        L_0x0025:
            r1 = move-exception
            r3 = r1
            r1 = r0
            r0 = r3
        L_0x0029:
            if (r1 == 0) goto L_0x002e
            r1.close()     // Catch:{ IOException -> 0x002e }
        L_0x002e:
            throw r0
        L_0x002f:
            if (r0 == 0) goto L_0x0034
            r0.close()     // Catch:{ IOException -> 0x0034 }
        L_0x0034:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: junit.runner.a.r():void");
    }

    public static void t() throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(n());
        try {
            m().store(fileOutputStream, "");
        } finally {
            fileOutputStream.close();
        }
    }

    public static void v(String str, String str2) {
        m().put(str, str2);
    }

    protected static void w(Properties properties) {
        f92199c = properties;
    }

    protected static boolean x() {
        return !l("filterstack").equals(ok.a.f87262g) || !f92201e;
    }

    public abstract void A(String str);

    /* access modifiers changed from: protected */
    public boolean C() {
        return l("loading").equals(ok.a.f87262g) && this.f92202a;
    }

    public synchronized void a(Test test, Throwable th2) {
        z(1, test, th2);
    }

    public synchronized void b(Test test, AssertionFailedError assertionFailedError) {
        z(2, test, assertionFailedError);
    }

    public synchronized void c(Test test) {
        y(test.toString());
    }

    public synchronized void d(Test test) {
        A(test.toString());
    }

    /* access modifiers changed from: protected */
    public void e() {
    }

    public String f(long j10) {
        return NumberFormat.getInstance().format(((double) j10) / 1000.0d);
    }

    public String g(String str) {
        return str.startsWith("Default package for") ? str.substring(str.lastIndexOf(b.f17338h) + 1) : str;
    }

    public Test o(String str) {
        StringBuilder sb2;
        String str2;
        String sb3;
        StringBuilder sb4;
        String th2;
        if (str.length() <= 0) {
            e();
            return null;
        }
        try {
            Class<?> p10 = p(str);
            try {
                Method method = p10.getMethod(f92198b, new Class[0]);
                if (!Modifier.isStatic(method.getModifiers())) {
                    sb3 = "Suite() method must be static";
                    s(sb3);
                    return null;
                }
                try {
                    Test test = (Test) method.invoke((Object) null, new Object[0]);
                    if (test == null) {
                        return test;
                    }
                    e();
                    return test;
                } catch (InvocationTargetException e10) {
                    sb4 = new StringBuilder();
                    sb4.append("Failed to invoke suite():");
                    th2 = e10.getTargetException().toString();
                    sb4.append(th2);
                    sb3 = sb4.toString();
                    s(sb3);
                    return null;
                } catch (IllegalAccessException e11) {
                    sb4 = new StringBuilder();
                    sb4.append("Failed to invoke suite():");
                    th2 = e11.toString();
                    sb4.append(th2);
                    sb3 = sb4.toString();
                    s(sb3);
                    return null;
                }
            } catch (Exception unused) {
                e();
                return new h(p10);
            }
        } catch (ClassNotFoundException e12) {
            String message = e12.getMessage();
            if (message != null) {
                str = message;
            }
            sb2 = new StringBuilder();
            sb2.append("Class not found \"");
            sb2.append(str);
            str2 = "\"";
            sb2.append(str2);
            sb3 = sb2.toString();
            s(sb3);
            return null;
        } catch (Exception e13) {
            sb2 = new StringBuilder();
            sb2.append("Error: ");
            str2 = e13.toString();
            sb2.append(str2);
            sb3 = sb2.toString();
            s(sb3);
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public Class<?> p(String str) throws ClassNotFoundException {
        return Class.forName(str);
    }

    /* access modifiers changed from: protected */
    public String q(String[] strArr) {
        String str = null;
        int i10 = 0;
        while (i10 < strArr.length) {
            if (strArr[i10].equals("-noloading")) {
                u(false);
            } else if (strArr[i10].equals("-nofilterstack")) {
                f92201e = false;
            } else if (strArr[i10].equals("-c")) {
                i10++;
                if (strArr.length > i10) {
                    str = g(strArr[i10]);
                } else {
                    System.out.println("Missing Test class name");
                }
            } else {
                str = strArr[i10];
            }
            i10++;
        }
        return str;
    }

    /* access modifiers changed from: protected */
    public abstract void s(String str);

    public void u(boolean z10) {
        this.f92202a = z10;
    }

    public abstract void y(String str);

    public abstract void z(int i10, Test test, Throwable th2);
}
