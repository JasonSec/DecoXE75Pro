package androidx.constraintlayout.core.motion;

public class CustomAttribute {

    /* renamed from: i  reason: collision with root package name */
    private static final String f5663i = "TransitionLayout";

    /* renamed from: a  reason: collision with root package name */
    private boolean f5664a;

    /* renamed from: b  reason: collision with root package name */
    String f5665b;

    /* renamed from: c  reason: collision with root package name */
    private AttributeType f5666c;

    /* renamed from: d  reason: collision with root package name */
    private int f5667d;

    /* renamed from: e  reason: collision with root package name */
    private float f5668e;

    /* renamed from: f  reason: collision with root package name */
    private String f5669f;

    /* renamed from: g  reason: collision with root package name */
    boolean f5670g;

    /* renamed from: h  reason: collision with root package name */
    private int f5671h;

    public enum AttributeType {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5672a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f5672a = r0
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.REFERENCE_TYPE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f5672a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.BOOLEAN_TYPE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f5672a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.STRING_TYPE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f5672a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.COLOR_TYPE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f5672a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.COLOR_DRAWABLE_TYPE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f5672a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.INT_TYPE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f5672a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.FLOAT_TYPE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f5672a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.DIMENSION_TYPE     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.a.<clinit>():void");
        }
    }

    public CustomAttribute(CustomAttribute customAttribute, Object obj) {
        this.f5664a = false;
        this.f5665b = customAttribute.f5665b;
        this.f5666c = customAttribute.f5666c;
        m(obj);
    }

    public CustomAttribute(String str, AttributeType attributeType) {
        this.f5664a = false;
        this.f5665b = str;
        this.f5666c = attributeType;
    }

    public CustomAttribute(String str, AttributeType attributeType, Object obj, boolean z10) {
        this.f5665b = str;
        this.f5666c = attributeType;
        this.f5664a = z10;
        m(obj);
    }

    private static int a(int i10) {
        int i11 = (i10 & (~(i10 >> 31))) - 255;
        return (i11 & (i11 >> 31)) + 255;
    }

    public static int f(float f10, float f11, float f12) {
        float f13 = f10 * 6.0f;
        int i10 = (int) f13;
        float f14 = f13 - ((float) i10);
        float f15 = f12 * 255.0f;
        int i11 = (int) (((1.0f - f11) * f15) + 0.5f);
        int i12 = (int) (((1.0f - (f14 * f11)) * f15) + 0.5f);
        int i13 = (int) (((1.0f - ((1.0f - f14) * f11)) * f15) + 0.5f);
        int i14 = (int) (f15 + 0.5f);
        if (i10 == 0) {
            return ((i14 << 16) + (i13 << 8) + i11) | -16777216;
        }
        if (i10 == 1) {
            return ((i12 << 16) + (i14 << 8) + i11) | -16777216;
        }
        if (i10 == 2) {
            return ((i11 << 16) + (i14 << 8) + i13) | -16777216;
        }
        if (i10 == 3) {
            return ((i11 << 16) + (i12 << 8) + i14) | -16777216;
        }
        if (i10 == 4) {
            return ((i13 << 16) + (i11 << 8) + i14) | -16777216;
        }
        if (i10 != 5) {
            return 0;
        }
        return ((i14 << 16) + (i11 << 8) + i12) | -16777216;
    }

    public boolean b(CustomAttribute customAttribute) {
        AttributeType attributeType;
        if (customAttribute == null || (attributeType = this.f5666c) != customAttribute.f5666c) {
            return false;
        }
        switch (a.f5672a[attributeType.ordinal()]) {
            case 1:
            case 6:
                return this.f5667d == customAttribute.f5667d;
            case 2:
                return this.f5670g == customAttribute.f5670g;
            case 3:
                return this.f5667d == customAttribute.f5667d;
            case 4:
            case 5:
                return this.f5671h == customAttribute.f5671h;
            case 7:
                return this.f5668e == customAttribute.f5668e;
            case 8:
                return this.f5668e == customAttribute.f5668e;
            default:
                return false;
        }
    }

    public AttributeType c() {
        return this.f5666c;
    }

    public float d() {
        switch (a.f5672a[this.f5666c.ordinal()]) {
            case 2:
                return this.f5670g ? 1.0f : 0.0f;
            case 3:
                throw new RuntimeException("Cannot interpolate String");
            case 4:
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                return (float) this.f5667d;
            case 7:
                return this.f5668e;
            case 8:
                return this.f5668e;
            default:
                return Float.NaN;
        }
    }

    public void e(float[] fArr) {
        switch (a.f5672a[this.f5666c.ordinal()]) {
            case 2:
                fArr[0] = this.f5670g ? 1.0f : 0.0f;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int i10 = this.f5671h;
                float pow = (float) Math.pow((double) (((float) ((i10 >> 16) & 255)) / 255.0f), 2.2d);
                float pow2 = (float) Math.pow((double) (((float) ((i10 >> 8) & 255)) / 255.0f), 2.2d);
                fArr[0] = pow;
                fArr[1] = pow2;
                fArr[2] = (float) Math.pow((double) (((float) (i10 & 255)) / 255.0f), 2.2d);
                fArr[3] = ((float) ((i10 >> 24) & 255)) / 255.0f;
                return;
            case 6:
                fArr[0] = (float) this.f5667d;
                return;
            case 7:
                fArr[0] = this.f5668e;
                return;
            case 8:
                fArr[0] = this.f5668e;
                return;
            default:
                return;
        }
    }

    public boolean g() {
        int i10 = a.f5672a[this.f5666c.ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 3) ? false : true;
    }

    public int h() {
        int i10 = a.f5672a[this.f5666c.ordinal()];
        return (i10 == 4 || i10 == 5) ? 4 : 1;
    }

    public void i(int i10) {
        this.f5671h = i10;
    }

    public void j(float f10) {
        this.f5668e = f10;
    }

    public void k(int i10) {
        this.f5667d = i10;
    }

    public void l(String str) {
        this.f5669f = str;
    }

    public void m(Object obj) {
        switch (a.f5672a[this.f5666c.ordinal()]) {
            case 1:
            case 6:
                this.f5667d = ((Integer) obj).intValue();
                return;
            case 2:
                this.f5670g = ((Boolean) obj).booleanValue();
                return;
            case 3:
                this.f5669f = (String) obj;
                return;
            case 4:
            case 5:
                this.f5671h = ((Integer) obj).intValue();
                return;
            case 7:
            case 8:
                this.f5668e = ((Float) obj).floatValue();
                return;
            default:
                return;
        }
    }

    public void n(float[] fArr) {
        float f10;
        boolean z10 = true;
        switch (a.f5672a[this.f5666c.ordinal()]) {
            case 1:
            case 6:
                this.f5667d = (int) fArr[0];
                return;
            case 2:
                if (((double) fArr[0]) <= 0.5d) {
                    z10 = false;
                }
                this.f5670g = z10;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int f11 = f(fArr[0], fArr[1], fArr[2]);
                this.f5671h = f11;
                this.f5671h = (a((int) (fArr[3] * 255.0f)) << 24) | (f11 & 16777215);
                return;
            case 7:
                f10 = fArr[0];
                break;
            case 8:
                f10 = fArr[0];
                break;
            default:
                return;
        }
        this.f5668e = f10;
    }
}
