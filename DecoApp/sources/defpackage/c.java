package defpackage;

import java.io.IOException;
import java.io.PrintStream;
import net.posick.mdns.ServiceInstance;
import org.xbill.DNS.Message;

/* renamed from: c  reason: default package */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f15493a = "mdnsjava: 2.1.7";

    /* renamed from: b  reason: collision with root package name */
    private static final String f15494b = "------------------------------------------------------------------------------\n| Command Line: dnssd <option> [parameters]                                  |\n------------------------------------------------------------------------------\ndnssd -E                         (Enumerate recommended registration domains)\ndnssd -F                             (Enumerate recommended browsing domains)\ndnssd -B        <Type> [<Domain>]             (Browse for services instances)\ndnssd -L <Name> <Type> [<Domain>]                (Look up a service instance)\ndnssd -R <Name> <Type> <Domain> <Port> <Host> [<TXT>...] (Register a service)\ndnssd -Q <FQDN> <rrtype> <rrclass>        (Generic query for any record type)\ndnssd -G v4/v6/v4v6 <Hostname>         (Get address information for hostname)\ndnssd -V           (Get version of currently running daemon / system service)\n------------------------------------------------------------------------------";

    /* renamed from: c$a */
    static class a implements net.posick.mdns.c {
        a() {
        }

        public void a(Object obj, ServiceInstance serviceInstance) {
            PrintStream printStream = System.out;
            printStream.println("Service Discovered - " + serviceInstance);
        }

        public void b(Object obj, ServiceInstance serviceInstance) {
            PrintStream printStream = System.out;
            printStream.println("Service Removed - " + serviceInstance);
        }

        public void handleException(Object obj, Exception exc) {
            if (!(exc instanceof IOException) || !"no route to host".equalsIgnoreCase(exc.getMessage())) {
                PrintStream printStream = System.err;
                printStream.println("Exception: " + exc.getMessage());
                exc.printStackTrace(System.err);
            }
        }

        public void receiveMessage(Object obj, Message message) {
        }
    }

    protected c() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0243, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0244, code lost:
        r2 = r0;
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0248, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x02c5, code lost:
        if (r6.length == 0) goto L_0x02c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x0407, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x0408, code lost:
        r1 = r0;
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x040c, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x04c2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:0x04c3, code lost:
        r1 = r0;
        r6.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x04c7, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x0592, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x0593, code lost:
        r2 = r0;
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x0597, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:0x05f9, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x05fa, code lost:
        r1 = r0;
        r6.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x05fe, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0053, code lost:
        if (r7.length() == 3) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0063, code lost:
        if (r7.startsWith("--") != false) goto L_0x0065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00b5, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00b6, code lost:
        r1 = r0;
        r6 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00bb, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00bc, code lost:
        r1 = r0;
        r6 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0189, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x018a, code lost:
        r2 = r0;
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x018e, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01f3, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01f4, code lost:
        r2 = r0;
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01f8, code lost:
        throw r2;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:46:0x009a, B:77:0x015b, B:87:0x01b5, B:96:0x0209, B:151:0x0396, B:174:0x048f, B:204:0x055e, B:226:0x05c6] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(java.lang.String[] r26) throws java.lang.Exception {
        /*
            r1 = r26
            java.lang.String r2 = "\nTotal "
            java.lang.String r3 = " - took "
            java.lang.String r4 = " seconds."
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r6 = 0
            int r7 = r1.length     // Catch:{ IllegalArgumentException -> 0x0737, all -> 0x0733 }
            if (r7 <= 0) goto L_0x0729
            java.lang.String r7 = "Execution of \"dnssd "
            r5.append(r7)     // Catch:{ IllegalArgumentException -> 0x0737, all -> 0x0733 }
            int r7 = r1.length     // Catch:{ IllegalArgumentException -> 0x0737, all -> 0x0733 }
            r9 = r6
        L_0x0018:
            if (r9 >= r7) goto L_0x0031
            r10 = r1[r9]     // Catch:{ IllegalArgumentException -> 0x002c, all -> 0x0027 }
            r5.append(r10)     // Catch:{ IllegalArgumentException -> 0x002c, all -> 0x0027 }
            java.lang.String r10 = " "
            r5.append(r10)     // Catch:{ IllegalArgumentException -> 0x002c, all -> 0x0027 }
            int r9 = r9 + 1
            goto L_0x0018
        L_0x0027:
            r0 = move-exception
            r1 = r0
            r6 = r2
            goto L_0x076f
        L_0x002c:
            r0 = move-exception
            r1 = r0
            r6 = r2
            goto L_0x073a
        L_0x0031:
            int r7 = r5.length()     // Catch:{ IllegalArgumentException -> 0x0737, all -> 0x0733 }
            r9 = 1
            int r7 = r7 - r9
            r5.setLength(r7)     // Catch:{ IllegalArgumentException -> 0x0737, all -> 0x0733 }
            java.lang.String r7 = "\""
            r5.append(r7)     // Catch:{ IllegalArgumentException -> 0x0737, all -> 0x0733 }
            r7 = r1[r6]     // Catch:{ IllegalArgumentException -> 0x0737, all -> 0x0733 }
            java.lang.String r10 = "\" specified!"
            java.lang.String r11 = "Invalid option \""
            if (r7 == 0) goto L_0x070d
            int r12 = r7.length()     // Catch:{ IllegalArgumentException -> 0x0737, all -> 0x0733 }
            r13 = 3
            r14 = 2
            if (r12 == r14) goto L_0x0055
            int r12 = r7.length()     // Catch:{ IllegalArgumentException -> 0x002c, all -> 0x0027 }
            if (r12 != r13) goto L_0x070d
        L_0x0055:
            java.lang.String r12 = "-"
            boolean r12 = r7.startsWith(r12)     // Catch:{ IllegalArgumentException -> 0x0737, all -> 0x0733 }
            if (r12 != 0) goto L_0x0065
            java.lang.String r12 = "--"
            boolean r12 = r7.startsWith(r12)     // Catch:{ IllegalArgumentException -> 0x002c, all -> 0x0027 }
            if (r12 == 0) goto L_0x070d
        L_0x0065:
            int r12 = r7.length()     // Catch:{ IllegalArgumentException -> 0x0737, all -> 0x0733 }
            int r12 = r12 - r9
            char r7 = r7.charAt(r12)     // Catch:{ IllegalArgumentException -> 0x0737, all -> 0x0733 }
            net.posick.mdns.utils.a.a()     // Catch:{ IllegalArgumentException -> 0x0737, all -> 0x0733 }
            r12 = 66
            java.lang.String r15 = "lb._dns-sd._udp"
            java.lang.String r8 = "b._dns-sd._udp"
            java.lang.String r13 = "db._dns-sd._udp"
            java.lang.String r9 = "\n"
            java.lang.String r16 = "\t%s\n"
            java.lang.String r14 = "."
            if (r7 == r12) goto L_0x05a0
            r12 = 76
            if (r7 == r12) goto L_0x0469
            r12 = 86
            if (r7 == r12) goto L_0x0461
            r12 = 81
            java.lang.String r6 = "Too few arguments for -"
            r17 = r2
            java.lang.String r2 = "\" specified."
            if (r7 == r12) goto L_0x036a
            r12 = 82
            if (r7 == r12) goto L_0x0249
            switch(r7) {
                case 69: goto L_0x01f9;
                case 70: goto L_0x01a9;
                case 71: goto L_0x00c1;
                default: goto L_0x009a;
            }
        L_0x009a:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.append(r11)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7 = 0
            r1 = r1[r7]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.append(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.append(r10)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r1 = r6.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r2     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x00b5:
            r0 = move-exception
            r1 = r0
            r6 = r17
            goto L_0x076f
        L_0x00bb:
            r0 = move-exception
            r1 = r0
            r6 = r17
            goto L_0x073a
        L_0x00c1:
            int r8 = r1.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r9 = 2
            if (r8 < r9) goto L_0x018f
            int r6 = r1.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7 = 255(0xff, float:3.57E-43)
            if (r6 <= r9) goto L_0x00f1
            r6 = r1[r9]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8 = 1
            int r6 = org.xbill.DNS.Type.value(r6, r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r6 < 0) goto L_0x00d4
            goto L_0x00f2
        L_0x00d4:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r8 = "Invalid Type \""
            r7.append(r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8 = 2
            r1 = r1[r8]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r1 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.<init>(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r6     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x00f1:
            r6 = r7
        L_0x00f2:
            int r8 = r1.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r9 = 3
            if (r8 <= r9) goto L_0x011c
            r7 = r1[r9]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            int r7 = org.xbill.DNS.DClass.value(r7)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r7 < 0) goto L_0x00ff
            goto L_0x011c
        L_0x00ff:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r8 = "Invalid DClass \""
            r7.append(r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8 = 3
            r1 = r1[r8]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r1 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.<init>(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r6     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x011c:
            org.xbill.DNS.Name r2 = new org.xbill.DNS.Name     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8 = 1
            r9 = r1[r8]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>((java.lang.String) r9)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            boolean r9 = r2.isAbsolute()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r9 != 0) goto L_0x0150
            int r9 = r2.labels()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r9 <= r8) goto L_0x0150
            r9 = 2
            org.xbill.DNS.Name[] r9 = new org.xbill.DNS.Name[r9]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r10 = 0
            r9[r10] = r2     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            org.xbill.DNS.Name r2 = new org.xbill.DNS.Name     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r10.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r1 = r1[r8]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r10.append(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r10.append(r14)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r1 = r10.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>((java.lang.String) r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r1 = 1
            r9[r1] = r2     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            goto L_0x0156
        L_0x0150:
            r1 = r8
            org.xbill.DNS.Name[] r9 = new org.xbill.DNS.Name[r1]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r1 = 0
            r9[r1] = r2     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x0156:
            net.posick.mdns.d r1 = new net.posick.mdns.d     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r1.<init>((org.xbill.DNS.Name[]) r9, (int) r6, (int) r7)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            org.xbill.DNS.Record[] r2 = r1.O()     // Catch:{ all -> 0x0189 }
            r1.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.io.PrintStream r6 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r7 = "Lookup Names:"
            r6.println(r7)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            org.xbill.DNS.Name[] r1 = r1.r()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String[] r6 = new java.lang.String[]{r16}     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            b(r1, r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r1.println()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r6 = "Resource Records Found:"
            r1.println(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String[] r1 = new java.lang.String[]{r16}     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            b(r2, r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            goto L_0x06f1
        L_0x0189:
            r0 = move-exception
            r2 = r0
            r1.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r2     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x018f:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r7)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r6 = " option"
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = r2.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r1.<init>(r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r1     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x01a9:
            net.posick.mdns.utils.a.a()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            net.posick.mdns.d r1 = new net.posick.mdns.d     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String[] r2 = new java.lang.String[]{r13, r8, r15}     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r1.<init>((java.lang.String[]) r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            net.posick.mdns.d$d[] r2 = r1.N()     // Catch:{ all -> 0x01f3 }
            r1.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r6 = "Browse Domains:"
            r1.println(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String[] r1 = new java.lang.String[]{r16}     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            b(r2, r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r9)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r6 = r5.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r3)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            double r6 = net.posick.mdns.utils.a.b(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r4)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = r2.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x01ee:
            r1.println(r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            goto L_0x06f1
        L_0x01f3:
            r0 = move-exception
            r2 = r0
            r1.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r2     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x01f9:
            net.posick.mdns.utils.a.a()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            net.posick.mdns.d r1 = new net.posick.mdns.d     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = "dr._dns-sd._udp"
            java.lang.String r6 = "r._dns-sd._udp"
            java.lang.String[] r2 = new java.lang.String[]{r2, r6}     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r1.<init>((java.lang.String[]) r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            net.posick.mdns.d$d[] r2 = r1.N()     // Catch:{ all -> 0x0243 }
            r1.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r6 = "Registration Domains:"
            r1.println(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String[] r1 = new java.lang.String[]{r16}     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            b(r2, r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r9)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r6 = r5.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r3)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            double r6 = net.posick.mdns.utils.a.b(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r4)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = r2.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            goto L_0x01ee
        L_0x0243:
            r0 = move-exception
            r2 = r0
            r1.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r2     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x0249:
            int r2 = r1.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6 = 5
            if (r2 < r6) goto L_0x0362
            int r2 = r1.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7 = 6
            int r2 = r2 - r7
            java.lang.String[] r8 = new java.lang.String[r2]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            int r10 = r1.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r10 <= r7) goto L_0x0259
            r10 = 0
            java.lang.System.arraycopy(r1, r7, r8, r10, r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x0259:
            net.posick.mdns.ServiceName r2 = new net.posick.mdns.ServiceName     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r10 = 1
            r10 = r1[r10]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r10)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r14)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r10 = 2
            r10 = r1[r10]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r10)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r14)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r10 = 3
            r10 = r1[r10]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r10)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r7 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>((java.lang.String) r7)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6 = r1[r6]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7 = 4
            r1 = r1[r7]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            int r22 = java.lang.Integer.parseInt(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r6 == 0) goto L_0x0290
            int r1 = r6.length()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r1 != 0) goto L_0x02b3
        L_0x0290:
            java.lang.String r1 = org.xbill.DNS.MulticastDNSUtils.getMachineName()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r1 != 0) goto L_0x029b
            java.lang.String r6 = org.xbill.DNS.MulticastDNSUtils.getHostName()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            goto L_0x02b3
        L_0x029b:
            boolean r6 = r1.endsWith(r14)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r6 == 0) goto L_0x02a3
        L_0x02a1:
            r6 = r1
            goto L_0x02b3
        L_0x02a3:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.append(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.append(r14)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r1 = r6.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            goto L_0x02a1
        L_0x02b3:
            org.xbill.DNS.Name r1 = new org.xbill.DNS.Name     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r1.<init>((java.lang.String) r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r6 = r1.toString()     // Catch:{ UnknownHostException -> 0x02c1 }
            java.net.InetAddress[] r6 = java.net.InetAddress.getAllByName(r6)     // Catch:{ UnknownHostException -> 0x02c1 }
            goto L_0x02c2
        L_0x02c1:
            r6 = 0
        L_0x02c2:
            if (r6 == 0) goto L_0x02c7
            int r7 = r6.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r7 != 0) goto L_0x02cb
        L_0x02c7:
            java.net.InetAddress[] r6 = org.xbill.DNS.MulticastDNSUtils.getLocalAddresses()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x02cb:
            r24 = r6
            net.posick.mdns.utils.a.a()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            net.posick.mdns.i r6 = new net.posick.mdns.i     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            net.posick.mdns.ServiceInstance r7 = new net.posick.mdns.ServiceInstance     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r20 = 0
            r21 = 0
            r18 = r7
            r19 = r2
            r23 = r1
            r25 = r8
            r18.<init>((net.posick.mdns.ServiceName) r19, (int) r20, (int) r21, (int) r22, (org.xbill.DNS.Name) r23, (java.net.InetAddress[]) r24, (java.lang.String[]) r25)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            net.posick.mdns.ServiceInstance r1 = r6.D0(r7)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r1 == 0) goto L_0x0303
            java.io.PrintStream r2 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r10 = "Services Successfully Registered: \n\t"
            r8.append(r10)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8.append(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r8 = r8.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x02ff:
            r2.println(r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            goto L_0x0308
        L_0x0303:
            java.io.PrintStream r2 = java.lang.System.err     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r8 = "Services Registration Failed!"
            goto L_0x02ff
        L_0x0308:
            r10 = 10
            java.lang.Thread.sleep(r10)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.io.InputStream r2 = java.lang.System.in     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            int r2 = r2.read()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8 = 113(0x71, float:1.58E-43)
            if (r2 != r8) goto L_0x0308
            boolean r1 = r6.a1(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r1 == 0) goto L_0x0334
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r8 = "Services Successfully Unregistered: \n\t"
            r2.append(r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r7)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = r2.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x0330:
            r1.println(r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            goto L_0x0339
        L_0x0334:
            java.io.PrintStream r1 = java.lang.System.err     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = "Services Unregistration Failed!"
            goto L_0x0330
        L_0x0339:
            r6.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r9)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r6 = r5.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r3)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            double r6 = net.posick.mdns.utils.a.b(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r4)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = r2.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            goto L_0x01ee
        L_0x0362:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = "Too few arguments for -R option"
            r1.<init>(r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r1     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x036a:
            int r8 = r1.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r10 = 4
            if (r8 < r10) goto L_0x0447
            r8 = 2
            r6 = r1[r8]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7 = 1
            int r6 = org.xbill.DNS.Type.value(r6, r7)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r6 < 0) goto L_0x042a
            r7 = 3
            r8 = r1[r7]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            int r7 = org.xbill.DNS.DClass.value(r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r7 < 0) goto L_0x040d
            net.posick.mdns.utils.a.a()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            net.posick.mdns.d r2 = new net.posick.mdns.d     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8 = 1
            org.xbill.DNS.Name[] r10 = new org.xbill.DNS.Name[r8]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            org.xbill.DNS.Name r11 = new org.xbill.DNS.Name     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r12 = r1[r8]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r11.<init>((java.lang.String) r12)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8 = 0
            r10[r8] = r11     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>((org.xbill.DNS.Name[]) r10, (int) r6, (int) r7)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            org.xbill.DNS.Record[] r8 = r2.O()     // Catch:{ all -> 0x0407 }
            java.io.PrintStream r10 = java.lang.System.out     // Catch:{ all -> 0x0407 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x0407 }
            r11.<init>()     // Catch:{ all -> 0x0407 }
            java.lang.String r12 = "Query Resource Records :\n\tName: "
            r11.append(r12)     // Catch:{ all -> 0x0407 }
            r12 = 1
            r1 = r1[r12]     // Catch:{ all -> 0x0407 }
            r11.append(r1)     // Catch:{ all -> 0x0407 }
            java.lang.String r1 = ", Type: "
            r11.append(r1)     // Catch:{ all -> 0x0407 }
            java.lang.String r1 = org.xbill.DNS.Type.string(r6)     // Catch:{ all -> 0x0407 }
            r11.append(r1)     // Catch:{ all -> 0x0407 }
            java.lang.String r1 = ", DClass: "
            r11.append(r1)     // Catch:{ all -> 0x0407 }
            java.lang.String r1 = org.xbill.DNS.DClass.string(r7)     // Catch:{ all -> 0x0407 }
            r11.append(r1)     // Catch:{ all -> 0x0407 }
            java.lang.String r1 = r11.toString()     // Catch:{ all -> 0x0407 }
            r10.println(r1)     // Catch:{ all -> 0x0407 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ all -> 0x0407 }
            r1.println()     // Catch:{ all -> 0x0407 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ all -> 0x0407 }
            java.lang.String r6 = "Resource Records Found:"
            r1.println(r6)     // Catch:{ all -> 0x0407 }
            java.lang.String[] r1 = new java.lang.String[]{r16}     // Catch:{ all -> 0x0407 }
            b(r8, r1)     // Catch:{ all -> 0x0407 }
            r2.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r9)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r6 = r5.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r3)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            double r6 = net.posick.mdns.utils.a.b(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r4)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = r2.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            goto L_0x01ee
        L_0x0407:
            r0 = move-exception
            r1 = r0
            r2.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r1     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x040d:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r8 = "Invalid DClass \""
            r7.append(r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8 = 3
            r1 = r1[r8]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r1 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.<init>(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r6     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x042a:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r8 = "Invalid Type \""
            r7.append(r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8 = 2
            r1 = r1[r8]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r1 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.<init>(r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r6     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x0447:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r7)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r6 = " option"
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = r2.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r1.<init>(r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r1     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x0461:
            r17 = r2
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = "\nmdnsjava: 2.1.7"
            goto L_0x01ee
        L_0x0469:
            r17 = r2
            int r2 = r1.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6 = 3
            if (r2 < r6) goto L_0x0598
            r2 = 2
            r6 = r1[r2]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r6 == 0) goto L_0x0598
            int r2 = r6.length()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r2 == 0) goto L_0x0598
            net.posick.mdns.utils.a.a()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            int r2 = r1.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6 = 3
            if (r2 != r6) goto L_0x04c8
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            net.posick.mdns.d r6 = new net.posick.mdns.d     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String[] r7 = new java.lang.String[]{r13, r8, r15}     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.<init>((java.lang.String[]) r7)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            net.posick.mdns.d$d[] r7 = r6.N()     // Catch:{ all -> 0x04c2 }
            r6.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r7 == 0) goto L_0x04b5
            int r6 = r7.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r6 <= 0) goto L_0x04b5
            r6 = 0
        L_0x049c:
            int r8 = r7.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r6 >= r8) goto L_0x04b5
            r8 = r7[r6]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r8 == 0) goto L_0x04b2
            boolean r8 = r2.contains(r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r8 != 0) goto L_0x04b2
            r8 = r7[r6]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            org.xbill.DNS.Name r8 = r8.a()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.add(r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x04b2:
            int r6 = r6 + 1
            goto L_0x049c
        L_0x04b5:
            int r6 = r2.size()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            org.xbill.DNS.Name[] r6 = new org.xbill.DNS.Name[r6]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.Object[] r2 = r2.toArray(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            org.xbill.DNS.Name[] r2 = (org.xbill.DNS.Name[]) r2     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            goto L_0x04f2
        L_0x04c2:
            r0 = move-exception
            r1 = r0
            r6.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r1     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x04c8:
            r2 = 1
            org.xbill.DNS.Name[] r6 = new org.xbill.DNS.Name[r2]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            org.xbill.DNS.Name r2 = new org.xbill.DNS.Name     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8 = 3
            r10 = r1[r8]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r10)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8 = r1[r8]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            boolean r8 = r8.endsWith(r14)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r8 == 0) goto L_0x04e3
            java.lang.String r8 = ""
            goto L_0x04e4
        L_0x04e3:
            r8 = r14
        L_0x04e4:
            r7.append(r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r7 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>((java.lang.String) r7)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7 = 0
            r6[r7] = r2     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2 = r6
        L_0x04f2:
            java.io.PrintStream r6 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r8 = "\nSearching for Browse Domains - took "
            r7.append(r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            double r10 = net.posick.mdns.utils.a.b(r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r10)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7.append(r4)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r7 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.println(r7)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            int r6 = r2.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            org.xbill.DNS.Name[] r6 = new org.xbill.DNS.Name[r6]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r7 = 0
        L_0x0515:
            int r8 = r2.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r7 >= r8) goto L_0x053c
            org.xbill.DNS.Name r8 = new org.xbill.DNS.Name     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r10.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r11 = 1
            r12 = r1[r11]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r10.append(r12)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r10.append(r14)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r11 = 2
            r12 = r1[r11]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r10.append(r12)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r10 = r10.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r11 = r2[r7]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8.<init>((java.lang.String) r10, (org.xbill.DNS.Name) r11)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6[r7] = r8     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            int r7 = r7 + 1
            goto L_0x0515
        L_0x053c:
            net.posick.mdns.utils.a.a()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = "Lookup Service :"
            r1.println(r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String[] r1 = new java.lang.String[]{r16}     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            b(r6, r1)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r1.println()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = "Services Found:"
            r1.println(r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            net.posick.mdns.d r1 = new net.posick.mdns.d     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r1.<init>((org.xbill.DNS.Name[]) r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            net.posick.mdns.ServiceInstance[] r2 = r1.E0()     // Catch:{ all -> 0x0592 }
            java.lang.String[] r6 = new java.lang.String[]{r16}     // Catch:{ all -> 0x0592 }
            b(r2, r6)     // Catch:{ all -> 0x0592 }
            r1.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r9)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r6 = r5.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r3)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            double r6 = net.posick.mdns.utils.a.b(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.append(r4)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = r2.toString()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            goto L_0x01ee
        L_0x0592:
            r0 = move-exception
            r2 = r0
            r1.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r2     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x0598:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String r2 = "Too few arguments for -L option"
            r1.<init>(r2)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r1     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x05a0:
            r17 = r2
            int r2 = r1.length     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r6 = 2
            if (r2 < r6) goto L_0x06fb
            r2 = 1
            r6 = r1[r2]     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            if (r6 == 0) goto L_0x06fb
            int r2 = r6.length()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            if (r2 == 0) goto L_0x06fb
            net.posick.mdns.utils.a.a()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            int r2 = r1.length     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r6 = 2
            if (r2 != r6) goto L_0x05ff
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.<init>()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            net.posick.mdns.d r6 = new net.posick.mdns.d     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.String[] r7 = new java.lang.String[]{r13, r8, r15}     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6.<init>((java.lang.String[]) r7)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            net.posick.mdns.d$d[] r7 = r6.N()     // Catch:{ all -> 0x05f9 }
            r6.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r7 == 0) goto L_0x05ec
            int r6 = r7.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r6 <= 0) goto L_0x05ec
            r6 = 0
        L_0x05d3:
            int r8 = r7.length     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r6 >= r8) goto L_0x05ec
            r8 = r7[r6]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r8 == 0) goto L_0x05e9
            boolean r8 = r2.contains(r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            if (r8 != 0) goto L_0x05e9
            r8 = r7[r6]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            org.xbill.DNS.Name r8 = r8.a()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r2.add(r8)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x05e9:
            int r6 = r6 + 1
            goto L_0x05d3
        L_0x05ec:
            int r6 = r2.size()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            org.xbill.DNS.Name[] r6 = new org.xbill.DNS.Name[r6]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            java.lang.Object[] r2 = r2.toArray(r6)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            org.xbill.DNS.Name[] r2 = (org.xbill.DNS.Name[]) r2     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            goto L_0x0627
        L_0x05f9:
            r0 = move-exception
            r1 = r0
            r6.close()     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            throw r1     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
        L_0x05ff:
            r2 = 1
            org.xbill.DNS.Name[] r6 = new org.xbill.DNS.Name[r2]     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            org.xbill.DNS.Name r2 = new org.xbill.DNS.Name     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r8 = 2
            r10 = r1[r8]     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r7.append(r10)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r8 = r1[r8]     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            boolean r8 = r8.endsWith(r14)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            if (r8 == 0) goto L_0x0619
            java.lang.String r14 = ""
        L_0x0619:
            r7.append(r14)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.String r7 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r2.<init>((java.lang.String) r7)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r7 = 0
            r6[r7] = r2     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r2 = r6
        L_0x0627:
            java.io.PrintStream r6 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.String r8 = "Searching for Browse Domains - took "
            r7.append(r8)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            double r10 = net.posick.mdns.utils.a.b(r8)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r7.append(r10)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r7.append(r4)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.String r7 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r6.println(r7)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            int r6 = r2.length     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            org.xbill.DNS.Name[] r6 = new org.xbill.DNS.Name[r6]     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r7 = 0
        L_0x064a:
            int r8 = r2.length     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            if (r7 >= r8) goto L_0x065c
            org.xbill.DNS.Name r8 = new org.xbill.DNS.Name     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r10 = 1
            r11 = r1[r10]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r12 = r2[r7]     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r8.<init>((java.lang.String) r11, (org.xbill.DNS.Name) r12)     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            r6[r7] = r8     // Catch:{ IllegalArgumentException -> 0x00bb, all -> 0x00b5 }
            int r7 = r7 + 1
            goto L_0x064a
        L_0x065c:
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.String r2 = "Browsing for Services of the following types:"
            r1.println(r2)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.String[] r1 = new java.lang.String[]{r16}     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            b(r6, r1)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r1.println()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.String r2 = "Services Found:"
            r1.println(r2)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            net.posick.mdns.utils.a.a()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            net.posick.mdns.i r1 = new net.posick.mdns.i     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r1.<init>()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            net.posick.mdns.a r2 = new net.posick.mdns.a     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r2.<init>((org.xbill.DNS.Name[]) r6)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            c$a r6 = new c$a     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r6.<init>()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.Object r2 = r1.E0(r2, r6)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.io.PrintStream r6 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.String r8 = "\nStarting Browse for "
            r7.append(r8)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.String r8 = r5.toString()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r7.append(r8)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r7.append(r3)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            double r10 = net.posick.mdns.utils.a.b(r8)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r7.append(r10)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r7.append(r4)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.String r7 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r6.println(r7)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
        L_0x06b5:
            r6 = 10
            java.lang.Thread.sleep(r6)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.io.InputStream r6 = java.lang.System.in     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            int r6 = r6.read()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r7 = 113(0x71, float:1.58E-43)
            if (r6 != r7) goto L_0x06b5
            r1.L0(r2)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r1.close()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.io.PrintStream r1 = java.lang.System.out     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r2.<init>()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r2.append(r9)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.String r6 = r5.toString()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r2.append(r3)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            double r6 = net.posick.mdns.utils.a.b(r6)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r2.append(r6)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r2.append(r4)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            java.lang.String r2 = r2.toString()     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
            r1.println(r2)     // Catch:{ IllegalArgumentException -> 0x0709, all -> 0x0705 }
        L_0x06f1:
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r6 = r17
            goto L_0x0748
        L_0x06fb:
            r6 = r17
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x0731 }
            java.lang.String r2 = "Too few arguments for -B option"
            r1.<init>(r2)     // Catch:{ IllegalArgumentException -> 0x0731 }
            throw r1     // Catch:{ IllegalArgumentException -> 0x0731 }
        L_0x0705:
            r0 = move-exception
            r6 = r17
            goto L_0x0735
        L_0x0709:
            r0 = move-exception
            r6 = r17
            goto L_0x0739
        L_0x070d:
            r6 = r2
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x0731 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x0731 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x0731 }
            r7.append(r11)     // Catch:{ IllegalArgumentException -> 0x0731 }
            r8 = 0
            r1 = r1[r8]     // Catch:{ IllegalArgumentException -> 0x0731 }
            r7.append(r1)     // Catch:{ IllegalArgumentException -> 0x0731 }
            r7.append(r10)     // Catch:{ IllegalArgumentException -> 0x0731 }
            java.lang.String r1 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x0731 }
            r2.<init>(r1)     // Catch:{ IllegalArgumentException -> 0x0731 }
            throw r2     // Catch:{ IllegalArgumentException -> 0x0731 }
        L_0x0729:
            r6 = r2
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x0731 }
            r2 = 0
            r1.<init>(r2)     // Catch:{ IllegalArgumentException -> 0x0731 }
            throw r1     // Catch:{ IllegalArgumentException -> 0x0731 }
        L_0x0731:
            r0 = move-exception
            goto L_0x0739
        L_0x0733:
            r0 = move-exception
            r6 = r2
        L_0x0735:
            r1 = r0
            goto L_0x076f
        L_0x0737:
            r0 = move-exception
            r6 = r2
        L_0x0739:
            r1 = r0
        L_0x073a:
            java.lang.String r1 = r1.getMessage()     // Catch:{ all -> 0x076d }
            c(r1)     // Catch:{ all -> 0x076d }
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
        L_0x0748:
            r2.append(r6)
            java.lang.String r5 = r5.toString()
            r2.append(r5)
            r2.append(r3)
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS
            double r5 = net.posick.mdns.utils.a.b(r3)
            r2.append(r5)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r1.println(r2)
            r1 = 0
            java.lang.System.exit(r1)
            return
        L_0x076d:
            r0 = move-exception
            goto L_0x0735
        L_0x076f:
            java.io.PrintStream r2 = java.lang.System.out
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r6)
            java.lang.String r5 = r5.toString()
            r7.append(r5)
            r7.append(r3)
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS
            double r5 = net.posick.mdns.utils.a.b(r3)
            r7.append(r5)
            r7.append(r4)
            java.lang.String r3 = r7.toString()
            r2.println(r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.a(java.lang.String[]):void");
    }

    private static void b(Object[] objArr, String... strArr) {
        int i10;
        int i11;
        if (objArr != null && strArr != null && objArr.length > 0 && strArr.length > 0) {
            int length = strArr.length - 1;
            if (strArr.length > 1) {
                i10 = 0;
                while (i10 < length && !strArr[i10].contains("%")) {
                    System.out.print(strArr[i10]);
                    i10++;
                }
            } else {
                i10 = 0;
            }
            if (strArr.length > 1) {
                while (length > i10 && !strArr[length].contains("%")) {
                    length--;
                }
            }
            int i12 = length - i10 > 0 ? length - 1 : length;
            int i13 = i10;
            int i14 = 0;
            while (i14 < objArr.length - 1) {
                while (!strArr[i11].contains("%")) {
                    int i15 = i11 + 1;
                    System.out.print(strArr[i11]);
                    i11 = i15 > i12 ? i10 : i15;
                }
                int i16 = i11 + 1;
                int i17 = i14 + 1;
                System.out.printf(strArr[i11], new Object[]{objArr[i14]});
                i13 = i16 > i12 ? i10 : i16;
                i14 = i17;
            }
            while (!strArr[i11].contains("%")) {
                int i18 = i11 + 1;
                System.out.print(strArr[i11]);
                i11 = i18 > i12 ? i10 : i18;
            }
            if (i14 < objArr.length) {
                System.out.printf(strArr[length], new Object[]{objArr[i14]});
            }
            for (int i19 = length + 1; i19 < strArr.length; i19++) {
                System.out.print(strArr[i19]);
            }
        }
    }

    private static void c(String str) {
        if (str != null && str.length() > 0) {
            PrintStream printStream = System.out;
            printStream.println("\n==>>" + str + "<<==\n");
        }
        System.out.println(f15494b);
    }
}
