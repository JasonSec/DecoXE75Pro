package org.apache.commons.net;

import java.io.PrintStream;
import java.io.PrintWriter;

public class e implements f {

    /* renamed from: a  reason: collision with root package name */
    private final PrintWriter f94753a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f94754b;

    /* renamed from: c  reason: collision with root package name */
    private final char f94755c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f94756d;

    public e(PrintStream printStream) {
        this(new PrintWriter(printStream));
    }

    public e(PrintStream printStream, boolean z10) {
        this(new PrintWriter(printStream), z10);
    }

    public e(PrintStream printStream, boolean z10, char c10) {
        this(new PrintWriter(printStream), z10, c10);
    }

    public e(PrintStream printStream, boolean z10, char c10, boolean z11) {
        this(new PrintWriter(printStream), z10, c10, z11);
    }

    public e(PrintWriter printWriter) {
        this(printWriter, false);
    }

    public e(PrintWriter printWriter, boolean z10) {
        this(printWriter, z10, 0);
    }

    public e(PrintWriter printWriter, boolean z10, char c10) {
        this(printWriter, z10, c10, false);
    }

    public e(PrintWriter printWriter, boolean z10, char c10, boolean z11) {
        this.f94753a = printWriter;
        this.f94754b = z10;
        this.f94755c = c10;
        this.f94756d = z11;
    }

    private String e(String str) {
        int indexOf;
        if (this.f94755c == 0 || (indexOf = str.indexOf("\r\n")) <= 0) {
            return str;
        }
        return str.substring(0, indexOf) + this.f94755c + str.substring(indexOf);
    }

    public void a(ProtocolCommandEvent protocolCommandEvent) {
        if (this.f94756d) {
            this.f94753a.print("< ");
        }
        this.f94753a.print(protocolCommandEvent.getMessage());
        this.f94753a.flush();
    }

    public void c(ProtocolCommandEvent protocolCommandEvent) {
        if (this.f94756d) {
            this.f94753a.print("> ");
        }
        if (this.f94754b) {
            String command = protocolCommandEvent.getCommand();
            if ("PASS".equalsIgnoreCase(command) || "USER".equalsIgnoreCase(command)) {
                this.f94753a.print(command);
            } else if ("LOGIN".equalsIgnoreCase(command)) {
                String message = protocolCommandEvent.getMessage();
                this.f94753a.print(message.substring(0, message.indexOf("LOGIN") + 5));
            }
            this.f94753a.println(" *******");
            this.f94753a.flush();
        }
        this.f94753a.print(e(protocolCommandEvent.getMessage()));
        this.f94753a.flush();
    }
}
