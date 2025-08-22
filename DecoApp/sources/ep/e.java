package ep;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import org.bouncycastle.util.encoders.c;

public class e extends BufferedReader {

    /* renamed from: a  reason: collision with root package name */
    private static final String f98745a = "-----BEGIN ";

    /* renamed from: b  reason: collision with root package name */
    private static final String f98746b = "-----END ";

    public e(Reader reader) {
        super(reader);
    }

    private b a(String str) throws IOException {
        String readLine;
        String str2 = f98746b + str;
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList();
        while (true) {
            readLine = readLine();
            if (readLine == null) {
                break;
            }
            int indexOf = readLine.indexOf(58);
            if (indexOf >= 0) {
                arrayList.add(new a(readLine.substring(0, indexOf), readLine.substring(indexOf + 1).trim()));
            } else if (readLine.indexOf(str2) != -1) {
                break;
            } else {
                stringBuffer.append(readLine.trim());
            }
        }
        if (readLine != null) {
            return new b(str, arrayList, c.c(stringBuffer.toString()));
        }
        throw new IOException(str2 + " not found");
    }

    /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    public ep.b c() throws java.io.IOException {
        /*
            r4 = this;
        L_0x0000:
            java.lang.String r0 = r4.readLine()
            if (r0 == 0) goto L_0x000f
            java.lang.String r1 = "-----BEGIN "
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L_0x000f
            goto L_0x0000
        L_0x000f:
            if (r0 == 0) goto L_0x0039
            r1 = 11
            java.lang.String r0 = r0.substring(r1)
            r1 = 45
            int r1 = r0.indexOf(r1)
            if (r1 <= 0) goto L_0x0039
            java.lang.String r2 = "-----"
            boolean r2 = r0.endsWith(r2)
            if (r2 == 0) goto L_0x0039
            int r2 = r0.length()
            int r2 = r2 - r1
            r3 = 5
            if (r2 != r3) goto L_0x0039
            r2 = 0
            java.lang.String r0 = r0.substring(r2, r1)
            ep.b r0 = r4.a(r0)
            return r0
        L_0x0039:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ep.e.c():ep.b");
    }
}
