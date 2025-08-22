package com.alibaba.android.arouter.utils;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.facade.template.ILogger;

public class c implements ILogger {

    /* renamed from: b  reason: collision with root package name */
    private static boolean f17344b = false;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f17345c = false;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f17346d = false;

    /* renamed from: a  reason: collision with root package name */
    private String f17347a;

    public c() {
        this.f17347a = b.f17331a;
    }

    public c(String str) {
        this.f17347a = str;
    }

    public static String a(StackTraceElement stackTraceElement) {
        StringBuilder sb2 = new StringBuilder("[");
        if (f17345c) {
            String name = Thread.currentThread().getName();
            String fileName = stackTraceElement.getFileName();
            String className = stackTraceElement.getClassName();
            String methodName = stackTraceElement.getMethodName();
            long id2 = Thread.currentThread().getId();
            int lineNumber = stackTraceElement.getLineNumber();
            sb2.append("ThreadId=");
            sb2.append(id2);
            sb2.append(" & ");
            sb2.append("ThreadName=");
            sb2.append(name);
            sb2.append(" & ");
            sb2.append("FileName=");
            sb2.append(fileName);
            sb2.append(" & ");
            sb2.append("ClassName=");
            sb2.append(className);
            sb2.append(" & ");
            sb2.append("MethodName=");
            sb2.append(methodName);
            sb2.append(" & ");
            sb2.append("LineNumber=");
            sb2.append(lineNumber);
        }
        sb2.append(" ] ");
        return sb2.toString();
    }

    public void b(boolean z10) {
        f17346d = z10;
    }

    public void debug(String str, String str2) {
        if (f17344b) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.d(str, str2 + a(stackTraceElement));
        }
    }

    public void error(String str, String str2) {
        if (f17344b) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.e(str, str2 + a(stackTraceElement));
        }
    }

    public void error(String str, String str2, Throwable th2) {
        if (f17344b) {
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.e(str, str2, th2);
        }
    }

    public String getDefaultTag() {
        return this.f17347a;
    }

    public void info(String str, String str2) {
        if (f17344b) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.i(str, str2 + a(stackTraceElement));
        }
    }

    public boolean isMonitorMode() {
        return f17346d;
    }

    public void monitor(String str) {
        if (f17344b && isMonitorMode()) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            Log.d(this.f17347a + "::monitor", str + a(stackTraceElement));
        }
    }

    public void showLog(boolean z10) {
        f17344b = z10;
    }

    public void showStackTrace(boolean z10) {
        f17345c = z10;
    }

    public void warning(String str, String str2) {
        if (f17344b) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.w(str, str2 + a(stackTraceElement));
        }
    }
}
