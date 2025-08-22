package defpackage;

import java.io.IOException;
import java.io.PrintStream;
import org.xbill.DNS.Message;
import org.xbill.DNS.Name;
import org.xbill.DNS.Record;

/* renamed from: b  reason: default package */
public class b {

    /* renamed from: a  reason: collision with root package name */
    static Name f15466a = null;

    /* renamed from: b  reason: collision with root package name */
    static int f15467b = 1;

    /* renamed from: c  reason: collision with root package name */
    static int f15468c = 1;

    static void a(Message message) throws IOException {
        String str;
        PrintStream printStream;
        PrintStream printStream2 = System.out;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("; java dig 0.0 <> ");
        stringBuffer.append(f15466a);
        stringBuffer.append(" axfr");
        printStream2.println(stringBuffer.toString());
        if (message.isSigned()) {
            System.out.print(";; TSIG ");
            if (message.isVerified()) {
                printStream = System.out;
                str = "ok";
            } else {
                printStream = System.out;
                str = "failed";
            }
            printStream.println(str);
        }
        if (message.getRcode() != 0) {
            System.out.println(message);
            return;
        }
        Record[] sectionArray = message.getSectionArray(1);
        for (Record println : sectionArray) {
            System.out.println(println);
        }
        System.out.print(";; done (");
        System.out.print(message.getHeader().getCount(1));
        System.out.print(" records, ");
        System.out.print(message.getHeader().getCount(3));
        System.out.println(" additional)");
    }

    static void b(Message message, long j10) throws IOException {
        System.out.println("; java dig 0.0");
        System.out.println(message);
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(";; Query time: ");
        stringBuffer.append(j10);
        stringBuffer.append(" ms");
        printStream.println(stringBuffer.toString());
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x018f  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x01a6  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x01aa  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(java.lang.String[] r9) throws java.io.IOException {
        /*
            int r0 = r9.length
            r1 = 1
            if (r0 >= r1) goto L_0x0007
            d()
        L_0x0007:
            r0 = 0
            r2 = 0
            r3 = r9[r2]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016f }
            java.lang.String r4 = "@"
            boolean r3 = r3.startsWith(r4)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016f }
            if (r3 == 0) goto L_0x001b
            r3 = r9[r2]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016f }
            java.lang.String r3 = r3.substring(r1)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016f }
            r4 = r1
            goto L_0x001d
        L_0x001b:
            r3 = r0
            r4 = r2
        L_0x001d:
            if (r3 == 0) goto L_0x0025
            org.xbill.DNS.SimpleResolver r5 = new org.xbill.DNS.SimpleResolver     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016f }
            r5.<init>(r3)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016f }
            goto L_0x002a
        L_0x0025:
            org.xbill.DNS.SimpleResolver r5 = new org.xbill.DNS.SimpleResolver     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016f }
            r5.<init>()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016f }
        L_0x002a:
            int r3 = r4 + 1
            r4 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            java.lang.String r6 = "-x"
            boolean r6 = r4.equals(r6)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            if (r6 == 0) goto L_0x0048
            int r4 = r3 + 1
            r3 = r9[r3]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            org.xbill.DNS.Name r3 = org.xbill.DNS.ReverseMap.fromAddress((java.lang.String) r3)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            f15466a = r3     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            r3 = 12
            f15467b = r3     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            f15468c = r1     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
        L_0x0046:
            r3 = r2
            goto L_0x0070
        L_0x0048:
            org.xbill.DNS.Name r6 = org.xbill.DNS.Name.root     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            org.xbill.DNS.Name r4 = org.xbill.DNS.Name.fromString(r4, r6)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            f15466a = r4     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            r4 = r9[r3]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            int r4 = org.xbill.DNS.Type.value(r4)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            f15467b = r4     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            if (r4 >= 0) goto L_0x005d
            f15467b = r1     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            goto L_0x005f
        L_0x005d:
            int r3 = r3 + 1
        L_0x005f:
            r4 = r9[r3]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            int r4 = org.xbill.DNS.DClass.value(r4)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            f15468c = r4     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            if (r4 >= 0) goto L_0x006d
            f15468c = r1     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016e }
            r4 = r3
            goto L_0x0046
        L_0x006d:
            int r4 = r3 + 1
            goto L_0x0046
        L_0x0070:
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            java.lang.String r7 = "-"
            boolean r6 = r6.startsWith(r7)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            if (r6 == 0) goto L_0x0178
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            int r6 = r6.length()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            if (r6 <= r1) goto L_0x0178
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            char r6 = r6.charAt(r1)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            r7 = 98
            r8 = 2
            if (r6 == r7) goto L_0x0148
            r7 = 105(0x69, float:1.47E-43)
            if (r6 == r7) goto L_0x0144
            r7 = 107(0x6b, float:1.5E-43)
            if (r6 == r7) goto L_0x0129
            r7 = 116(0x74, float:1.63E-43)
            if (r6 == r7) goto L_0x0125
            r7 = 100
            if (r6 == r7) goto L_0x011e
            r7 = 101(0x65, float:1.42E-43)
            if (r6 == r7) goto L_0x00e7
            r7 = 112(0x70, float:1.57E-43)
            if (r6 == r7) goto L_0x00bc
            r7 = 113(0x71, float:1.58E-43)
            if (r6 == r7) goto L_0x00b9
            java.io.PrintStream r6 = java.lang.System.out     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            java.lang.String r7 = "Invalid option: "
            r6.print(r7)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            java.io.PrintStream r6 = java.lang.System.out     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            r7 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            r6.println(r7)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            goto L_0x0162
        L_0x00b9:
            r3 = r1
            goto L_0x0162
        L_0x00bc:
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            int r6 = r6.length()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            if (r6 <= r8) goto L_0x00cb
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            java.lang.String r6 = r6.substring(r8)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            goto L_0x00cf
        L_0x00cb:
            int r4 = r4 + 1
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
        L_0x00cf:
            int r6 = java.lang.Integer.parseInt(r6)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            if (r6 < 0) goto L_0x00df
            r7 = 65536(0x10000, float:9.18355E-41)
            if (r6 <= r7) goto L_0x00da
            goto L_0x00df
        L_0x00da:
            r5.setPort(r6)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            goto L_0x0162
        L_0x00df:
            java.io.PrintStream r9 = java.lang.System.out     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            java.lang.String r0 = "Invalid port"
            r9.println(r0)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            return
        L_0x00e7:
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            int r6 = r6.length()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            if (r6 <= r8) goto L_0x00f6
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            java.lang.String r6 = r6.substring(r8)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            goto L_0x00fa
        L_0x00f6:
            int r4 = r4 + 1
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
        L_0x00fa:
            int r6 = java.lang.Integer.parseInt(r6)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            if (r6 < 0) goto L_0x0107
            if (r6 <= r1) goto L_0x0103
            goto L_0x0107
        L_0x0103:
            r5.setEDNS(r6)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            goto L_0x0162
        L_0x0107:
            java.io.PrintStream r9 = java.lang.System.out     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            java.lang.StringBuffer r0 = new java.lang.StringBuffer     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            r0.<init>()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            java.lang.String r1 = "Unsupported EDNS level: "
            r0.append(r1)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            r0.append(r6)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            java.lang.String r0 = r0.toString()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            r9.println(r0)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            return
        L_0x011e:
            r6 = 32768(0x8000, float:4.5918E-41)
            r5.setEDNS(r2, r2, r6, r0)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            goto L_0x0162
        L_0x0125:
            r5.setTCP(r1)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            goto L_0x0162
        L_0x0129:
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            int r6 = r6.length()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            if (r6 <= r8) goto L_0x0138
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            java.lang.String r6 = r6.substring(r8)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            goto L_0x013c
        L_0x0138:
            int r4 = r4 + 1
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
        L_0x013c:
            org.xbill.DNS.TSIG r6 = org.xbill.DNS.TSIG.fromString(r6)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            r5.setTSIGKey(r6)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            goto L_0x0162
        L_0x0144:
            r5.setIgnoreTruncation(r1)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            goto L_0x0162
        L_0x0148:
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            int r6 = r6.length()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            if (r6 <= r8) goto L_0x0157
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            java.lang.String r6 = r6.substring(r8)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            goto L_0x015b
        L_0x0157:
            int r4 = r4 + 1
            r6 = r9[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
        L_0x015b:
            java.net.InetAddress r6 = java.net.InetAddress.getByName(r6)     // Catch:{ Exception -> 0x0165 }
            r5.setLocalAddress((java.net.InetAddress) r6)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
        L_0x0162:
            int r4 = r4 + r1
            goto L_0x0070
        L_0x0165:
            java.io.PrintStream r9 = java.lang.System.out     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            java.lang.String r0 = "Invalid address"
            r9.println(r0)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x016d }
            return
        L_0x016d:
            r2 = r3
        L_0x016e:
            r0 = r5
        L_0x016f:
            org.xbill.DNS.Name r9 = f15466a
            if (r9 != 0) goto L_0x0176
            d()
        L_0x0176:
            r5 = r0
            r3 = r2
        L_0x0178:
            if (r5 != 0) goto L_0x017f
            org.xbill.DNS.SimpleResolver r5 = new org.xbill.DNS.SimpleResolver
            r5.<init>()
        L_0x017f:
            org.xbill.DNS.Name r9 = f15466a
            int r0 = f15467b
            int r1 = f15468c
            org.xbill.DNS.Record r9 = org.xbill.DNS.Record.newRecord(r9, r0, r1)
            org.xbill.DNS.Message r9 = org.xbill.DNS.Message.newQuery(r9)
            if (r3 == 0) goto L_0x0194
            java.io.PrintStream r0 = java.lang.System.out
            r0.println(r9)
        L_0x0194:
            long r0 = java.lang.System.currentTimeMillis()
            org.xbill.DNS.Message r9 = r5.send(r9)
            long r2 = java.lang.System.currentTimeMillis()
            int r4 = f15467b
            r5 = 252(0xfc, float:3.53E-43)
            if (r4 != r5) goto L_0x01aa
            a(r9)
            goto L_0x01ae
        L_0x01aa:
            long r2 = r2 - r0
            b(r9, r2)
        L_0x01ae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b.c(java.lang.String[]):void");
    }

    static void d() {
        System.out.println("Usage: dig [@server] name [<type>] [<class>] [options]");
        System.exit(0);
    }
}
