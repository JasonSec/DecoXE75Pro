package junit.textui;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.android.arouter.utils.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.PrintStream;
import java.text.NumberFormat;
import java.util.Enumeration;
import junit.framework.AssertionFailedError;
import junit.framework.Test;
import junit.framework.e;
import junit.framework.f;
import junit.framework.g;

public class a implements f {

    /* renamed from: a  reason: collision with root package name */
    PrintStream f92205a;

    /* renamed from: b  reason: collision with root package name */
    int f92206b = 0;

    public a(PrintStream printStream) {
        this.f92205a = printStream;
    }

    public void a(Test test, Throwable th2) {
        f().print(ExifInterface.LONGITUDE_EAST);
    }

    public void b(Test test, AssertionFailedError assertionFailedError) {
        f().print("F");
    }

    public void c(Test test) {
    }

    public void d(Test test) {
        f().print(b.f17338h);
        int i10 = this.f92206b;
        this.f92206b = i10 + 1;
        if (i10 >= 40) {
            f().println();
            this.f92206b = 0;
        }
    }

    /* access modifiers changed from: protected */
    public String e(long j10) {
        return NumberFormat.getInstance().format(((double) j10) / 1000.0d);
    }

    public PrintStream f() {
        return this.f92205a;
    }

    /* access modifiers changed from: package-private */
    public synchronized void g(g gVar, long j10) {
        o(j10);
        l(gVar);
        m(gVar);
        n(gVar);
    }

    public void h(e eVar, int i10) {
        i(eVar, i10);
        j(eVar);
    }

    /* access modifiers changed from: protected */
    public void i(e eVar, int i10) {
        PrintStream f10 = f();
        f10.print(i10 + ") " + eVar.b());
    }

    /* access modifiers changed from: protected */
    public void j(e eVar) {
        f().print(junit.runner.a.i(eVar.e()));
    }

    /* access modifiers changed from: protected */
    public void k(Enumeration<e> enumeration, int i10, String str) {
        StringBuilder sb2;
        String str2;
        if (i10 != 0) {
            PrintStream f10 = f();
            if (i10 == 1) {
                sb2.append("There was ");
                sb2.append(i10);
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb2.append(str);
                str2 = ":";
            } else {
                sb2 = new StringBuilder();
                sb2.append("There were ");
                sb2.append(i10);
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb2.append(str);
                str2 = "s:";
            }
            sb2.append(str2);
            f10.println(sb2.toString());
            int i11 = 1;
            while (enumeration.hasMoreElements()) {
                h(enumeration.nextElement(), i11);
                i11++;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void l(g gVar) {
        k(gVar.g(), gVar.f(), "error");
    }

    /* access modifiers changed from: protected */
    public void m(g gVar) {
        k(gVar.i(), gVar.h(), "failure");
    }

    /* access modifiers changed from: protected */
    public void n(g gVar) {
        StringBuilder sb2;
        PrintStream printStream;
        if (gVar.q()) {
            f().println();
            f().print("OK");
            printStream = f();
            sb2 = new StringBuilder();
            sb2.append(" (");
            sb2.append(gVar.l());
            sb2.append(" test");
            sb2.append(gVar.l() == 1 ? "" : "s");
            sb2.append(")");
        } else {
            f().println();
            f().println("FAILURES!!!");
            printStream = f();
            sb2 = new StringBuilder();
            sb2.append("Tests run: ");
            sb2.append(gVar.l());
            sb2.append(",  Failures: ");
            sb2.append(gVar.h());
            sb2.append(",  Errors: ");
            sb2.append(gVar.f());
        }
        printStream.println(sb2.toString());
        f().println();
    }

    /* access modifiers changed from: protected */
    public void o(long j10) {
        f().println();
        PrintStream f10 = f();
        f10.println("Time: " + e(j10));
    }

    /* access modifiers changed from: package-private */
    public void p() {
        f().println();
        f().println("<RETURN> to continue");
    }
}
