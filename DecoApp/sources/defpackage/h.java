package defpackage;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.PrintStream;
import org.xbill.DNS.Lookup;
import org.xbill.DNS.Name;
import org.xbill.DNS.Record;
import org.xbill.DNS.Type;

/* renamed from: h  reason: default package */
public class h {
    public static void a(String[] strArr) throws Exception {
        int i10 = 1;
        int i11 = 0;
        if (strArr.length > 2 && strArr[0].equals("-t")) {
            i10 = Type.value(strArr[1]);
            if (i10 >= 0) {
                i11 = 2;
            } else {
                throw new IllegalArgumentException("invalid type");
            }
        }
        while (i11 < strArr.length) {
            Lookup lookup = new Lookup(strArr[i11], i10);
            lookup.run();
            b(strArr[i11], lookup);
            i11++;
        }
    }

    public static void b(String str, Lookup lookup) {
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(":");
        printStream.print(stringBuffer.toString());
        if (lookup.getResult() != 0) {
            PrintStream printStream2 = System.out;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            stringBuffer2.append(lookup.getErrorString());
            printStream2.print(stringBuffer2.toString());
        }
        System.out.println();
        Name[] aliases = lookup.getAliases();
        if (aliases.length > 0) {
            System.out.print("# aliases: ");
            for (int i10 = 0; i10 < aliases.length; i10++) {
                System.out.print(aliases[i10]);
                if (i10 < aliases.length - 1) {
                    System.out.print(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                }
            }
            System.out.println();
        }
        if (lookup.getResult() == 0) {
            Record[] answers = lookup.getAnswers();
            for (Record println : answers) {
                System.out.println(println);
            }
        }
    }
}
