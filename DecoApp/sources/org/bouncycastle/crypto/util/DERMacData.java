package org.bouncycastle.crypto.util;

import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.Strings;

public final class DERMacData {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f67687a;

    public enum Type {
        UNILATERALU("KC_1_U"),
        UNILATERALV("KC_1_V"),
        BILATERALU("KC_2_U"),
        BILATERALV("KC_2_V");
        
        private final String enc;

        private Type(String str) {
            this.enc = str;
        }

        public byte[] getHeader() {
            return Strings.i(this.enc);
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f67688a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                org.bouncycastle.crypto.util.DERMacData$Type[] r0 = org.bouncycastle.crypto.util.DERMacData.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f67688a = r0
                org.bouncycastle.crypto.util.DERMacData$Type r1 = org.bouncycastle.crypto.util.DERMacData.Type.UNILATERALU     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f67688a     // Catch:{ NoSuchFieldError -> 0x001d }
                org.bouncycastle.crypto.util.DERMacData$Type r1 = org.bouncycastle.crypto.util.DERMacData.Type.BILATERALU     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f67688a     // Catch:{ NoSuchFieldError -> 0x0028 }
                org.bouncycastle.crypto.util.DERMacData$Type r1 = org.bouncycastle.crypto.util.DERMacData.Type.UNILATERALV     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f67688a     // Catch:{ NoSuchFieldError -> 0x0033 }
                org.bouncycastle.crypto.util.DERMacData$Type r1 = org.bouncycastle.crypto.util.DERMacData.Type.BILATERALV     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.util.DERMacData.a.<clinit>():void");
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final Type f67689a;

        /* renamed from: b  reason: collision with root package name */
        private z f67690b;

        /* renamed from: c  reason: collision with root package name */
        private z f67691c;

        /* renamed from: d  reason: collision with root package name */
        private z f67692d;

        /* renamed from: e  reason: collision with root package name */
        private z f67693e;

        /* renamed from: f  reason: collision with root package name */
        private byte[] f67694f;

        public b(Type type, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
            this.f67689a = type;
            this.f67690b = DerUtil.a(bArr);
            this.f67691c = DerUtil.a(bArr2);
            this.f67692d = DerUtil.a(bArr3);
            this.f67693e = DerUtil.a(bArr4);
        }

        private byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
            return org.bouncycastle.util.a.B(org.bouncycastle.util.a.C(bArr, bArr2, bArr3), org.bouncycastle.util.a.C(bArr4, bArr5, bArr6));
        }

        public DERMacData a() {
            int i10 = a.f67688a[this.f67689a.ordinal()];
            if (i10 == 1 || i10 == 2) {
                return new DERMacData(b(this.f67689a.getHeader(), DerUtil.b(this.f67690b), DerUtil.b(this.f67691c), DerUtil.b(this.f67692d), DerUtil.b(this.f67693e), this.f67694f), (a) null);
            } else if (i10 == 3 || i10 == 4) {
                return new DERMacData(b(this.f67689a.getHeader(), DerUtil.b(this.f67691c), DerUtil.b(this.f67690b), DerUtil.b(this.f67693e), DerUtil.b(this.f67692d), this.f67694f), (a) null);
            } else {
                throw new IllegalStateException("Unknown type encountered in build");
            }
        }

        public b c(byte[] bArr) {
            this.f67694f = DerUtil.b(new n2(false, 0, (h) DerUtil.a(bArr)));
            return this;
        }
    }

    private DERMacData(byte[] bArr) {
        this.f67687a = bArr;
    }

    /* synthetic */ DERMacData(byte[] bArr, a aVar) {
        this(bArr);
    }

    public byte[] a() {
        return org.bouncycastle.util.a.p(this.f67687a);
    }
}
