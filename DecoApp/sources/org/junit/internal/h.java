package org.junit.internal;

import java.io.PrintStream;
import java.text.NumberFormat;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

public class h extends RunListener {

    /* renamed from: a  reason: collision with root package name */
    private final PrintStream f103292a;

    public h(PrintStream printStream) {
        this.f103292a = printStream;
    }

    public h(e eVar) {
        this(eVar.b());
    }

    private PrintStream i() {
        return this.f103292a;
    }

    public void b(Failure failure) {
        this.f103292a.append('E');
    }

    public void d(Description description) {
        this.f103292a.append('I');
    }

    public void e(Result result) {
        m(result.getRunTime());
        k(result);
        l(result);
    }

    public void g(Description description) {
        this.f103292a.append('.');
    }

    /* access modifiers changed from: protected */
    public String h(long j10) {
        return NumberFormat.getInstance().format(((double) j10) / 1000.0d);
    }

    /* access modifiers changed from: protected */
    public void j(Failure failure, String str) {
        PrintStream i10 = i();
        i10.println(str + ") " + failure.getTestHeader());
        i().print(failure.getTrace());
    }

    /* access modifiers changed from: protected */
    public void k(Result result) {
        String str;
        StringBuilder sb2;
        PrintStream printStream;
        List<Failure> failures = result.getFailures();
        if (failures.size() != 0) {
            int i10 = 1;
            if (failures.size() == 1) {
                printStream = i();
                sb2 = new StringBuilder();
                sb2.append("There was ");
                sb2.append(failures.size());
                str = " failure:";
            } else {
                printStream = i();
                sb2 = new StringBuilder();
                sb2.append("There were ");
                sb2.append(failures.size());
                str = " failures:";
            }
            sb2.append(str);
            printStream.println(sb2.toString());
            for (Failure j10 : failures) {
                j(j10, "" + i10);
                i10++;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void l(Result result) {
        StringBuilder sb2;
        PrintStream printStream;
        if (result.wasSuccessful()) {
            i().println();
            i().print("OK");
            printStream = i();
            sb2 = new StringBuilder();
            sb2.append(" (");
            sb2.append(result.getRunCount());
            sb2.append(" test");
            sb2.append(result.getRunCount() == 1 ? "" : "s");
            sb2.append(")");
        } else {
            i().println();
            i().println("FAILURES!!!");
            printStream = i();
            sb2 = new StringBuilder();
            sb2.append("Tests run: ");
            sb2.append(result.getRunCount());
            sb2.append(",  Failures: ");
            sb2.append(result.getFailureCount());
        }
        printStream.println(sb2.toString());
        i().println();
    }

    /* access modifiers changed from: protected */
    public void m(long j10) {
        i().println();
        PrintStream i10 = i();
        i10.println("Time: " + h(j10));
    }
}
