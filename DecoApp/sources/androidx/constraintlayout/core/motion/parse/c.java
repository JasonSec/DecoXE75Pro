package androidx.constraintlayout.core.motion.parse;

import androidx.constraintlayout.core.motion.utils.u;
import androidx.constraintlayout.core.parser.CLParser;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.parser.d;
import androidx.constraintlayout.core.parser.f;
import java.io.PrintStream;

public class c {

    private interface a {
        int get(int i10);
    }

    private interface b {
        int get(String str);
    }

    public static void a(String[] strArr) {
        c("{frame:22,\ntarget:'widget1',\neasing:'easeIn',\ncurveFit:'spline',\nprogress:0.3,\nalpha:0.2,\nelevation:0.7,\nrotationZ:23,\nrotationX:25.0,\nrotationY:27.0,\npivotX:15,\npivotY:17,\npivotTarget:'32',\npathRotate:23,\nscaleX:0.5,\nscaleY:0.7,\ntranslationX:5,\ntranslationY:7,\ntranslationZ:11,\n}");
    }

    private static u b(String str, b bVar, a aVar) {
        PrintStream printStream;
        String str2;
        u uVar = new u();
        try {
            f d10 = CLParser.d(str);
            int size = d10.size();
            for (int i10 = 0; i10 < size; i10++) {
                d dVar = (d) d10.Q(i10);
                String c10 = dVar.c();
                androidx.constraintlayout.core.parser.c r02 = dVar.r0();
                int i11 = bVar.get(c10);
                if (i11 == -1) {
                    System.err.println("unknown type " + c10);
                } else {
                    int i12 = aVar.get(i11);
                    if (i12 != 1) {
                        if (i12 == 2) {
                            uVar.b(i11, r02.m());
                            printStream = System.out;
                            str2 = "parse " + c10 + " INT_MASK > " + r02.m();
                        } else if (i12 == 4) {
                            uVar.a(i11, r02.k());
                            printStream = System.out;
                            str2 = "parse " + c10 + " FLOAT_MASK > " + r02.k();
                        } else if (i12 == 8) {
                            uVar.c(i11, r02.c());
                            printStream = System.out;
                            str2 = "parse " + c10 + " STRING_MASK > " + r02.c();
                        }
                        printStream.println(str2);
                    } else {
                        uVar.d(i11, d10.getBoolean(i10));
                    }
                }
            }
        } catch (CLParsingException e10) {
            e10.printStackTrace();
        }
        return uVar;
    }

    public static u c(String str) {
        return b(str, new a(), new b());
    }
}
