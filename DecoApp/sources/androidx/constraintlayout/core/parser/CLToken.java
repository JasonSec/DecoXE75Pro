package androidx.constraintlayout.core.parser;

public class CLToken extends c {

    /* renamed from: h  reason: collision with root package name */
    int f6327h = 0;

    /* renamed from: i  reason: collision with root package name */
    Type f6328i = Type.UNKNOWN;

    /* renamed from: j  reason: collision with root package name */
    char[] f6329j = ok.a.f87262g.toCharArray();

    /* renamed from: k  reason: collision with root package name */
    char[] f6330k = ok.a.f87261f.toCharArray();

    /* renamed from: l  reason: collision with root package name */
    char[] f6331l = "null".toCharArray();

    enum Type {
        UNKNOWN,
        TRUE,
        FALSE,
        NULL
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6332a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                androidx.constraintlayout.core.parser.CLToken$Type[] r0 = androidx.constraintlayout.core.parser.CLToken.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f6332a = r0
                androidx.constraintlayout.core.parser.CLToken$Type r1 = androidx.constraintlayout.core.parser.CLToken.Type.TRUE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f6332a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.core.parser.CLToken$Type r1 = androidx.constraintlayout.core.parser.CLToken.Type.FALSE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f6332a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.core.parser.CLToken$Type r1 = androidx.constraintlayout.core.parser.CLToken.Type.NULL     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f6332a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.constraintlayout.core.parser.CLToken$Type r1 = androidx.constraintlayout.core.parser.CLToken.Type.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLToken.a.<clinit>():void");
        }
    }

    public CLToken(char[] cArr) {
        super(cArr);
    }

    public static c K(char[] cArr) {
        return new CLToken(cArr);
    }

    /* access modifiers changed from: protected */
    public String H(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        b(sb2, i10);
        sb2.append(c());
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    public String J() {
        if (!CLParser.f6322d) {
            return c();
        }
        return "<" + c() + ">";
    }

    public boolean L() throws CLParsingException {
        Type type = this.f6328i;
        if (type == Type.TRUE) {
            return true;
        }
        if (type == Type.FALSE) {
            return false;
        }
        throw new CLParsingException("this token is not a boolean: <" + c() + ">", this);
    }

    public Type Q() {
        return this.f6328i;
    }

    public boolean S() throws CLParsingException {
        if (this.f6328i == Type.NULL) {
            return true;
        }
        throw new CLParsingException("this token is not a null: <" + c() + ">", this);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0045, code lost:
        if ((r3 + 1) == r0.length) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0058, code lost:
        if ((r3 + 1) == r0.length) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0068, code lost:
        if ((r3 + 1) == r0.length) goto L_0x0047;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean T(char r6, long r7) {
        /*
            r5 = this;
            int[] r0 = androidx.constraintlayout.core.parser.CLToken.a.f6332a
            androidx.constraintlayout.core.parser.CLToken$Type r1 = r5.f6328i
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L_0x005b
            r3 = 2
            if (r0 == r3) goto L_0x004b
            r3 = 3
            if (r0 == r3) goto L_0x0038
            r7 = 4
            if (r0 == r7) goto L_0x0018
            goto L_0x006b
        L_0x0018:
            char[] r7 = r5.f6329j
            int r8 = r5.f6327h
            char r7 = r7[r8]
            if (r7 != r6) goto L_0x0026
            androidx.constraintlayout.core.parser.CLToken$Type r6 = androidx.constraintlayout.core.parser.CLToken.Type.TRUE
        L_0x0022:
            r5.f6328i = r6
            r2 = r1
            goto L_0x006b
        L_0x0026:
            char[] r7 = r5.f6330k
            char r7 = r7[r8]
            if (r7 != r6) goto L_0x002f
            androidx.constraintlayout.core.parser.CLToken$Type r6 = androidx.constraintlayout.core.parser.CLToken.Type.FALSE
            goto L_0x0022
        L_0x002f:
            char[] r7 = r5.f6331l
            char r7 = r7[r8]
            if (r7 != r6) goto L_0x006b
            androidx.constraintlayout.core.parser.CLToken$Type r6 = androidx.constraintlayout.core.parser.CLToken.Type.NULL
            goto L_0x0022
        L_0x0038:
            char[] r0 = r5.f6331l
            int r3 = r5.f6327h
            char r4 = r0[r3]
            if (r4 != r6) goto L_0x0041
            r2 = r1
        L_0x0041:
            if (r2 == 0) goto L_0x006b
            int r3 = r3 + r1
            int r6 = r0.length
            if (r3 != r6) goto L_0x006b
        L_0x0047:
            r5.w(r7)
            goto L_0x006b
        L_0x004b:
            char[] r0 = r5.f6330k
            int r3 = r5.f6327h
            char r4 = r0[r3]
            if (r4 != r6) goto L_0x0054
            r2 = r1
        L_0x0054:
            if (r2 == 0) goto L_0x006b
            int r3 = r3 + r1
            int r6 = r0.length
            if (r3 != r6) goto L_0x006b
            goto L_0x0047
        L_0x005b:
            char[] r0 = r5.f6329j
            int r3 = r5.f6327h
            char r4 = r0[r3]
            if (r4 != r6) goto L_0x0064
            r2 = r1
        L_0x0064:
            if (r2 == 0) goto L_0x006b
            int r3 = r3 + r1
            int r6 = r0.length
            if (r3 != r6) goto L_0x006b
            goto L_0x0047
        L_0x006b:
            int r6 = r5.f6327h
            int r6 = r6 + r1
            r5.f6327h = r6
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLToken.T(char, long):boolean");
    }
}
