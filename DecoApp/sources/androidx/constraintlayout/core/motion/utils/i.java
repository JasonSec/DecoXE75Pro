package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import java.io.PrintStream;
import java.util.Arrays;

public class i {

    public static class a {

        /* renamed from: d  reason: collision with root package name */
        private static final int f5982d = 999;

        /* renamed from: a  reason: collision with root package name */
        int[] f5983a = new int[101];

        /* renamed from: b  reason: collision with root package name */
        CustomAttribute[] f5984b = new CustomAttribute[101];

        /* renamed from: c  reason: collision with root package name */
        int f5985c;

        public a() {
            b();
        }

        public void a(int i10, CustomAttribute customAttribute) {
            if (this.f5984b[i10] != null) {
                e(i10);
            }
            this.f5984b[i10] = customAttribute;
            int[] iArr = this.f5983a;
            int i11 = this.f5985c;
            this.f5985c = i11 + 1;
            iArr[i11] = i10;
            Arrays.sort(iArr);
        }

        public void b() {
            Arrays.fill(this.f5983a, 999);
            Arrays.fill(this.f5984b, (Object) null);
            this.f5985c = 0;
        }

        public void c() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.f5983a, this.f5985c)));
            System.out.print("K: [");
            int i10 = 0;
            while (i10 < this.f5985c) {
                PrintStream printStream2 = System.out;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10 == 0 ? "" : ", ");
                sb2.append(g(i10));
                printStream2.print(sb2.toString());
                i10++;
            }
            System.out.println("]");
        }

        public int d(int i10) {
            return this.f5983a[i10];
        }

        public void e(int i10) {
            this.f5984b[i10] = null;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                int i13 = this.f5985c;
                if (i11 < i13) {
                    int[] iArr = this.f5983a;
                    if (i10 == iArr[i11]) {
                        iArr[i11] = 999;
                        i12++;
                    }
                    if (i11 != i12) {
                        iArr[i11] = iArr[i12];
                    }
                    i12++;
                    i11++;
                } else {
                    this.f5985c = i13 - 1;
                    return;
                }
            }
        }

        public int f() {
            return this.f5985c;
        }

        public CustomAttribute g(int i10) {
            return this.f5984b[this.f5983a[i10]];
        }
    }

    public static class b {

        /* renamed from: d  reason: collision with root package name */
        private static final int f5986d = 999;

        /* renamed from: a  reason: collision with root package name */
        int[] f5987a = new int[101];

        /* renamed from: b  reason: collision with root package name */
        androidx.constraintlayout.core.motion.a[] f5988b = new androidx.constraintlayout.core.motion.a[101];

        /* renamed from: c  reason: collision with root package name */
        int f5989c;

        public b() {
            b();
        }

        public void a(int i10, androidx.constraintlayout.core.motion.a aVar) {
            if (this.f5988b[i10] != null) {
                e(i10);
            }
            this.f5988b[i10] = aVar;
            int[] iArr = this.f5987a;
            int i11 = this.f5989c;
            this.f5989c = i11 + 1;
            iArr[i11] = i10;
            Arrays.sort(iArr);
        }

        public void b() {
            Arrays.fill(this.f5987a, 999);
            Arrays.fill(this.f5988b, (Object) null);
            this.f5989c = 0;
        }

        public void c() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.f5987a, this.f5989c)));
            System.out.print("K: [");
            int i10 = 0;
            while (i10 < this.f5989c) {
                PrintStream printStream2 = System.out;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10 == 0 ? "" : ", ");
                sb2.append(g(i10));
                printStream2.print(sb2.toString());
                i10++;
            }
            System.out.println("]");
        }

        public int d(int i10) {
            return this.f5987a[i10];
        }

        public void e(int i10) {
            this.f5988b[i10] = null;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                int i13 = this.f5989c;
                if (i11 < i13) {
                    int[] iArr = this.f5987a;
                    if (i10 == iArr[i11]) {
                        iArr[i11] = 999;
                        i12++;
                    }
                    if (i11 != i12) {
                        iArr[i11] = iArr[i12];
                    }
                    i12++;
                    i11++;
                } else {
                    this.f5989c = i13 - 1;
                    return;
                }
            }
        }

        public int f() {
            return this.f5989c;
        }

        public androidx.constraintlayout.core.motion.a g(int i10) {
            return this.f5988b[this.f5987a[i10]];
        }
    }

    static class c {

        /* renamed from: d  reason: collision with root package name */
        private static final int f5990d = 999;

        /* renamed from: a  reason: collision with root package name */
        int[] f5991a = new int[101];

        /* renamed from: b  reason: collision with root package name */
        float[][] f5992b = new float[101][];

        /* renamed from: c  reason: collision with root package name */
        int f5993c;

        public c() {
            b();
        }

        public void a(int i10, float[] fArr) {
            if (this.f5992b[i10] != null) {
                e(i10);
            }
            this.f5992b[i10] = fArr;
            int[] iArr = this.f5991a;
            int i11 = this.f5993c;
            this.f5993c = i11 + 1;
            iArr[i11] = i10;
            Arrays.sort(iArr);
        }

        public void b() {
            Arrays.fill(this.f5991a, 999);
            Arrays.fill(this.f5992b, (Object) null);
            this.f5993c = 0;
        }

        public void c() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.f5991a, this.f5993c)));
            System.out.print("K: [");
            int i10 = 0;
            while (i10 < this.f5993c) {
                PrintStream printStream2 = System.out;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10 == 0 ? "" : ", ");
                sb2.append(Arrays.toString(g(i10)));
                printStream2.print(sb2.toString());
                i10++;
            }
            System.out.println("]");
        }

        public int d(int i10) {
            return this.f5991a[i10];
        }

        public void e(int i10) {
            this.f5992b[i10] = null;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                int i13 = this.f5993c;
                if (i11 < i13) {
                    int[] iArr = this.f5991a;
                    if (i10 == iArr[i11]) {
                        iArr[i11] = 999;
                        i12++;
                    }
                    if (i11 != i12) {
                        iArr[i11] = iArr[i12];
                    }
                    i12++;
                    i11++;
                } else {
                    this.f5993c = i13 - 1;
                    return;
                }
            }
        }

        public int f() {
            return this.f5993c;
        }

        public float[] g(int i10) {
            return this.f5992b[this.f5991a[i10]];
        }
    }
}
