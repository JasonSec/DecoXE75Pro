package org.junit.runner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.internal.a;
import org.junit.runner.FilterFactory;
import org.junit.runners.model.InitializationError;

class JUnitCommandLineParseResult {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f103397a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<Class<?>> f103398b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final List<Throwable> f103399c = new ArrayList();

    public static class CommandLineParserError extends Exception {
        private static final long serialVersionUID = 1;

        public CommandLineParserError(String str) {
            super(str);
        }
    }

    JUnitCommandLineParseResult() {
    }

    private f a(f fVar) {
        try {
            for (String e10 : this.f103397a) {
                fVar = fVar.g(c.e(fVar, e10));
            }
            return fVar;
        } catch (FilterFactory.FilterNotCreatedException e11) {
            return d(e11);
        }
    }

    private String[] b(String[] strArr, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        while (i10 != i11) {
            arrayList.add(strArr[i10]);
            i10++;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private f d(Throwable th2) {
        return f.e(JUnitCommandLineParseResult.class, th2);
    }

    public static JUnitCommandLineParseResult g(String[] strArr) {
        JUnitCommandLineParseResult jUnitCommandLineParseResult = new JUnitCommandLineParseResult();
        jUnitCommandLineParseResult.h(strArr);
        return jUnitCommandLineParseResult;
    }

    private void h(String[] strArr) {
        j(i(strArr));
    }

    public f c(a aVar) {
        if (!this.f103399c.isEmpty()) {
            return d(new InitializationError(this.f103399c));
        }
        List<Class<?>> list = this.f103398b;
        return a(f.c(aVar, (Class[]) list.toArray(new Class[list.size()])));
    }

    public List<Class<?>> e() {
        return Collections.unmodifiableList(this.f103398b);
    }

    public List<String> f() {
        return Collections.unmodifiableList(this.f103397a);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0090, code lost:
        return new java.lang.String[0];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String[] i(java.lang.String... r8) {
        /*
            r7 = this;
            r0 = 0
            r1 = r0
        L_0x0002:
            int r2 = r8.length
            if (r1 == r2) goto L_0x008e
            r2 = r8[r1]
            java.lang.String r3 = "--"
            boolean r4 = r2.equals(r3)
            if (r4 == 0) goto L_0x0017
            int r1 = r1 + 1
        L_0x0011:
            int r0 = r8.length
            java.lang.String[] r8 = r7.b(r8, r1, r0)
            return r8
        L_0x0017:
            boolean r3 = r2.startsWith(r3)
            if (r3 == 0) goto L_0x0011
            java.lang.String r3 = "--filter="
            boolean r3 = r2.startsWith(r3)
            java.lang.String r4 = "--filter"
            if (r3 != 0) goto L_0x004f
            boolean r3 = r2.equals(r4)
            if (r3 == 0) goto L_0x002e
            goto L_0x004f
        L_0x002e:
            java.util.List<java.lang.Throwable> r3 = r7.f103399c
            org.junit.runner.JUnitCommandLineParseResult$CommandLineParserError r4 = new org.junit.runner.JUnitCommandLineParseResult$CommandLineParserError
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "JUnit knows nothing about the "
            r5.append(r6)
            r5.append(r2)
            java.lang.String r2 = " option"
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            r4.<init>(r2)
            r3.add(r4)
            goto L_0x008a
        L_0x004f:
            boolean r3 = r2.equals(r4)
            if (r3 == 0) goto L_0x0079
            int r1 = r1 + 1
            int r3 = r8.length
            if (r1 >= r3) goto L_0x005d
            r2 = r8[r1]
            goto L_0x0085
        L_0x005d:
            java.util.List<java.lang.Throwable> r8 = r7.f103399c
            org.junit.runner.JUnitCommandLineParseResult$CommandLineParserError r1 = new org.junit.runner.JUnitCommandLineParseResult$CommandLineParserError
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " value not specified"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r1.<init>(r2)
            r8.add(r1)
            goto L_0x008e
        L_0x0079:
            r3 = 61
            int r3 = r2.indexOf(r3)
            int r3 = r3 + 1
            java.lang.String r2 = r2.substring(r3)
        L_0x0085:
            java.util.List<java.lang.String> r3 = r7.f103397a
            r3.add(r2)
        L_0x008a:
            int r1 = r1 + 1
            goto L_0x0002
        L_0x008e:
            java.lang.String[] r8 = new java.lang.String[r0]
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.junit.runner.JUnitCommandLineParseResult.i(java.lang.String[]):java.lang.String[]");
    }

    /* access modifiers changed from: package-private */
    public void j(String[] strArr) {
        for (String str : strArr) {
            try {
                this.f103398b.add(a.a(str));
            } catch (ClassNotFoundException e10) {
                this.f103399c.add(new IllegalArgumentException("Could not find class [" + str + "]", e10));
            }
        }
    }
}
