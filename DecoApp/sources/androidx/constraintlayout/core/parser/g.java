package androidx.constraintlayout.core.parser;

public class g extends c {
    public g(char[] cArr) {
        super(cArr);
    }

    public static c K(char[] cArr) {
        return new g(cArr);
    }

    /* access modifiers changed from: protected */
    public String H(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        b(sb2, i10);
        sb2.append("'");
        sb2.append(c());
        sb2.append("'");
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    public String J() {
        return "'" + c() + "'";
    }
}
