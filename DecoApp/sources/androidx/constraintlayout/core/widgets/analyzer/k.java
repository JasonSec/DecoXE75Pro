package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import androidx.constraintlayout.core.widgets.g;
import java.util.List;

public class k extends WidgetRun {

    /* renamed from: k  reason: collision with root package name */
    private static int[] f6647k = new int[2];

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6648a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType[] r0 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f6648a = r0
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r1 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.START     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f6648a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r1 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.END     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f6648a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r1 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.CENTER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.k.a.<clinit>():void");
        }
    }

    public k(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f6598h.f6583e = DependencyNode.Type.LEFT;
        this.f6599i.f6583e = DependencyNode.Type.RIGHT;
        this.f6596f = 0;
    }

    private void u(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 == -1) {
            int i17 = (int) ((((float) i16) * f10) + 0.5f);
            int i18 = (int) ((((float) i15) / f10) + 0.5f);
            if (i17 <= i15) {
                iArr[0] = i17;
                iArr[1] = i16;
            } else if (i18 <= i16) {
                iArr[0] = i15;
                iArr[1] = i18;
            }
        } else if (i14 == 0) {
            iArr[0] = (int) ((((float) i16) * f10) + 0.5f);
            iArr[1] = i16;
        } else if (i14 == 1) {
            iArr[0] = i15;
            iArr[1] = (int) ((((float) i15) * f10) + 0.5f);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0296, code lost:
        if (r14 != 1) goto L_0x02e8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(androidx.constraintlayout.core.widgets.analyzer.d r17) {
        /*
            r16 = this;
            r8 = r16
            int[] r0 = androidx.constraintlayout.core.widgets.analyzer.k.a.f6648a
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r1 = r8.f6600j
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 2
            r2 = 3
            r9 = 1
            r10 = 0
            if (r0 == r9) goto L_0x0029
            if (r0 == r1) goto L_0x0023
            if (r0 == r2) goto L_0x0017
            goto L_0x002e
        L_0x0017:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r8.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r0.Q
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.S
            r3 = r17
            r8.q(r3, r1, r0, r10)
            return
        L_0x0023:
            r3 = r17
            r16.r(r17)
            goto L_0x002e
        L_0x0029:
            r3 = r17
            r16.s(r17)
        L_0x002e:
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r8.f6595e
            boolean r0 = r0.f6588j
            r11 = 1056964608(0x3f000000, float:0.5)
            if (r0 != 0) goto L_0x02e8
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r8.f6594d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 != r3) goto L_0x02e8
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r8.f6592b
            int r3 = r0.f6569w
            if (r3 == r1) goto L_0x02ce
            if (r3 == r2) goto L_0x0046
            goto L_0x02e8
        L_0x0046:
            int r1 = r0.f6571x
            r3 = -1
            if (r1 == 0) goto L_0x0080
            if (r1 != r2) goto L_0x004e
            goto L_0x0080
        L_0x004e:
            int r0 = r0.B()
            if (r0 == r3) goto L_0x0069
            if (r0 == 0) goto L_0x005a
            if (r0 == r9) goto L_0x0069
            r0 = r10
            goto L_0x0079
        L_0x005a:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r8.f6592b
            androidx.constraintlayout.core.widgets.analyzer.m r1 = r0.f6535f
            androidx.constraintlayout.core.widgets.analyzer.f r1 = r1.f6595e
            int r1 = r1.f6585g
            float r1 = (float) r1
            float r0 = r0.A()
            float r1 = r1 / r0
            goto L_0x0077
        L_0x0069:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r8.f6592b
            androidx.constraintlayout.core.widgets.analyzer.m r1 = r0.f6535f
            androidx.constraintlayout.core.widgets.analyzer.f r1 = r1.f6595e
            int r1 = r1.f6585g
            float r1 = (float) r1
            float r0 = r0.A()
            float r1 = r1 * r0
        L_0x0077:
            float r1 = r1 + r11
            int r0 = (int) r1
        L_0x0079:
            androidx.constraintlayout.core.widgets.analyzer.f r1 = r8.f6595e
            r1.e(r0)
            goto L_0x02e8
        L_0x0080:
            androidx.constraintlayout.core.widgets.analyzer.m r1 = r0.f6535f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r12 = r1.f6598h
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r13 = r1.f6599i
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r0.Q
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r1.f6494f
            if (r1 == 0) goto L_0x008e
            r1 = r9
            goto L_0x008f
        L_0x008e:
            r1 = r10
        L_0x008f:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r0.R
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.f6494f
            if (r2 == 0) goto L_0x0097
            r2 = r9
            goto L_0x0098
        L_0x0097:
            r2 = r10
        L_0x0098:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r0.S
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r4.f6494f
            if (r4 == 0) goto L_0x00a0
            r4 = r9
            goto L_0x00a1
        L_0x00a0:
            r4 = r10
        L_0x00a1:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = r0.T
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = r5.f6494f
            if (r5 == 0) goto L_0x00a9
            r5 = r9
            goto L_0x00aa
        L_0x00a9:
            r5 = r10
        L_0x00aa:
            int r14 = r0.B()
            if (r1 == 0) goto L_0x01ee
            if (r2 == 0) goto L_0x01ee
            if (r4 == 0) goto L_0x01ee
            if (r5 == 0) goto L_0x01ee
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r8.f6592b
            float r15 = r0.A()
            boolean r0 = r12.f6588j
            if (r0 == 0) goto L_0x011f
            boolean r0 = r13.f6588j
            if (r0 == 0) goto L_0x011f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6598h
            boolean r1 = r0.f6581c
            if (r1 == 0) goto L_0x011e
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r8.f6599i
            boolean r1 = r1.f6581c
            if (r1 != 0) goto L_0x00d1
            goto L_0x011e
        L_0x00d1:
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r0.f6590l
            java.lang.Object r0 = r0.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r0
            int r0 = r0.f6585g
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r8.f6598h
            int r1 = r1.f6584f
            int r2 = r0 + r1
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6599i
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r0.f6590l
            java.lang.Object r0 = r0.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r0
            int r0 = r0.f6585g
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r8.f6599i
            int r1 = r1.f6584f
            int r3 = r0 - r1
            int r0 = r12.f6585g
            int r1 = r12.f6584f
            int r4 = r0 + r1
            int r0 = r13.f6585g
            int r1 = r13.f6584f
            int r5 = r0 - r1
            int[] r1 = f6647k
            r0 = r16
            r6 = r15
            r7 = r14
            r0.u(r1, r2, r3, r4, r5, r6, r7)
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r8.f6595e
            int[] r1 = f6647k
            r1 = r1[r10]
            r0.e(r1)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r8.f6592b
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r0.f6535f
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r0.f6595e
            int[] r1 = f6647k
            r1 = r1[r9]
            r0.e(r1)
        L_0x011e:
            return
        L_0x011f:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6598h
            boolean r1 = r0.f6588j
            if (r1 == 0) goto L_0x017c
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r8.f6599i
            boolean r2 = r1.f6588j
            if (r2 == 0) goto L_0x017c
            boolean r2 = r12.f6581c
            if (r2 == 0) goto L_0x017b
            boolean r2 = r13.f6581c
            if (r2 != 0) goto L_0x0134
            goto L_0x017b
        L_0x0134:
            int r2 = r0.f6585g
            int r0 = r0.f6584f
            int r2 = r2 + r0
            int r0 = r1.f6585g
            int r1 = r1.f6584f
            int r3 = r0 - r1
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r12.f6590l
            java.lang.Object r0 = r0.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r0
            int r0 = r0.f6585g
            int r1 = r12.f6584f
            int r4 = r0 + r1
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r13.f6590l
            java.lang.Object r0 = r0.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r0
            int r0 = r0.f6585g
            int r1 = r13.f6584f
            int r5 = r0 - r1
            int[] r1 = f6647k
            r0 = r16
            r6 = r15
            r7 = r14
            r0.u(r1, r2, r3, r4, r5, r6, r7)
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r8.f6595e
            int[] r1 = f6647k
            r1 = r1[r10]
            r0.e(r1)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r8.f6592b
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r0.f6535f
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r0.f6595e
            int[] r1 = f6647k
            r1 = r1[r9]
            r0.e(r1)
            goto L_0x017c
        L_0x017b:
            return
        L_0x017c:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6598h
            boolean r1 = r0.f6581c
            if (r1 == 0) goto L_0x01ed
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r8.f6599i
            boolean r1 = r1.f6581c
            if (r1 == 0) goto L_0x01ed
            boolean r1 = r12.f6581c
            if (r1 == 0) goto L_0x01ed
            boolean r1 = r13.f6581c
            if (r1 != 0) goto L_0x0191
            goto L_0x01ed
        L_0x0191:
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r0.f6590l
            java.lang.Object r0 = r0.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r0
            int r0 = r0.f6585g
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r8.f6598h
            int r1 = r1.f6584f
            int r2 = r0 + r1
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6599i
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r0.f6590l
            java.lang.Object r0 = r0.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r0
            int r0 = r0.f6585g
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r8.f6599i
            int r1 = r1.f6584f
            int r3 = r0 - r1
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r12.f6590l
            java.lang.Object r0 = r0.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r0
            int r0 = r0.f6585g
            int r1 = r12.f6584f
            int r4 = r0 + r1
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r13.f6590l
            java.lang.Object r0 = r0.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r0
            int r0 = r0.f6585g
            int r1 = r13.f6584f
            int r5 = r0 - r1
            int[] r1 = f6647k
            r0 = r16
            r6 = r15
            r7 = r14
            r0.u(r1, r2, r3, r4, r5, r6, r7)
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r8.f6595e
            int[] r1 = f6647k
            r1 = r1[r10]
            r0.e(r1)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r8.f6592b
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r0.f6535f
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r0.f6595e
            int[] r1 = f6647k
            r1 = r1[r9]
            goto L_0x02c9
        L_0x01ed:
            return
        L_0x01ee:
            if (r1 == 0) goto L_0x0265
            if (r4 == 0) goto L_0x0265
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6598h
            boolean r0 = r0.f6581c
            if (r0 == 0) goto L_0x0264
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6599i
            boolean r0 = r0.f6581c
            if (r0 != 0) goto L_0x01ff
            goto L_0x0264
        L_0x01ff:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r8.f6592b
            float r0 = r0.A()
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r8.f6598h
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r1 = r1.f6590l
            java.lang.Object r1 = r1.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r1
            int r1 = r1.f6585g
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r8.f6598h
            int r2 = r2.f6584f
            int r1 = r1 + r2
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r8.f6599i
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r2 = r2.f6590l
            java.lang.Object r2 = r2.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r2
            int r2 = r2.f6585g
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r4 = r8.f6599i
            int r4 = r4.f6584f
            int r2 = r2 - r4
            if (r14 == r3) goto L_0x0241
            if (r14 == 0) goto L_0x0241
            if (r14 == r9) goto L_0x022f
            goto L_0x02e8
        L_0x022f:
            int r2 = r2 - r1
            int r1 = r8.g(r2, r10)
            float r2 = (float) r1
            float r2 = r2 / r0
            float r2 = r2 + r11
            int r2 = (int) r2
            int r3 = r8.g(r2, r9)
            if (r2 == r3) goto L_0x0254
            float r1 = (float) r3
            float r1 = r1 * r0
            goto L_0x0252
        L_0x0241:
            int r2 = r2 - r1
            int r1 = r8.g(r2, r10)
            float r2 = (float) r1
            float r2 = r2 * r0
            float r2 = r2 + r11
            int r2 = (int) r2
            int r3 = r8.g(r2, r9)
            if (r2 == r3) goto L_0x0254
            float r1 = (float) r3
            float r1 = r1 / r0
        L_0x0252:
            float r1 = r1 + r11
            int r1 = (int) r1
        L_0x0254:
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r8.f6595e
            r0.e(r1)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r8.f6592b
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r0.f6535f
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r0.f6595e
            r0.e(r3)
            goto L_0x02e8
        L_0x0264:
            return
        L_0x0265:
            if (r2 == 0) goto L_0x02e8
            if (r5 == 0) goto L_0x02e8
            boolean r0 = r12.f6581c
            if (r0 == 0) goto L_0x02cd
            boolean r0 = r13.f6581c
            if (r0 != 0) goto L_0x0272
            goto L_0x02cd
        L_0x0272:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r8.f6592b
            float r0 = r0.A()
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r1 = r12.f6590l
            java.lang.Object r1 = r1.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r1
            int r1 = r1.f6585g
            int r2 = r12.f6584f
            int r1 = r1 + r2
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r2 = r13.f6590l
            java.lang.Object r2 = r2.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r2
            int r2 = r2.f6585g
            int r4 = r13.f6584f
            int r2 = r2 - r4
            if (r14 == r3) goto L_0x02ab
            if (r14 == 0) goto L_0x0299
            if (r14 == r9) goto L_0x02ab
            goto L_0x02e8
        L_0x0299:
            int r2 = r2 - r1
            int r1 = r8.g(r2, r9)
            float r2 = (float) r1
            float r2 = r2 * r0
            float r2 = r2 + r11
            int r2 = (int) r2
            int r3 = r8.g(r2, r10)
            if (r2 == r3) goto L_0x02be
            float r1 = (float) r3
            float r1 = r1 / r0
            goto L_0x02bc
        L_0x02ab:
            int r2 = r2 - r1
            int r1 = r8.g(r2, r9)
            float r2 = (float) r1
            float r2 = r2 / r0
            float r2 = r2 + r11
            int r2 = (int) r2
            int r3 = r8.g(r2, r10)
            if (r2 == r3) goto L_0x02be
            float r1 = (float) r3
            float r1 = r1 * r0
        L_0x02bc:
            float r1 = r1 + r11
            int r1 = (int) r1
        L_0x02be:
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r8.f6595e
            r0.e(r3)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r8.f6592b
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r0.f6535f
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r0.f6595e
        L_0x02c9:
            r0.e(r1)
            goto L_0x02e8
        L_0x02cd:
            return
        L_0x02ce:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.U()
            if (r0 == 0) goto L_0x02e8
            androidx.constraintlayout.core.widgets.analyzer.k r0 = r0.f6533e
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r0.f6595e
            boolean r1 = r0.f6588j
            if (r1 == 0) goto L_0x02e8
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r8.f6592b
            float r1 = r1.B
            int r0 = r0.f6585g
            float r0 = (float) r0
            float r0 = r0 * r1
            float r0 = r0 + r11
            int r0 = (int) r0
            goto L_0x0079
        L_0x02e8:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6598h
            boolean r1 = r0.f6581c
            if (r1 == 0) goto L_0x0408
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r8.f6599i
            boolean r2 = r1.f6581c
            if (r2 != 0) goto L_0x02f6
            goto L_0x0408
        L_0x02f6:
            boolean r0 = r0.f6588j
            if (r0 == 0) goto L_0x0305
            boolean r0 = r1.f6588j
            if (r0 == 0) goto L_0x0305
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r8.f6595e
            boolean r0 = r0.f6588j
            if (r0 == 0) goto L_0x0305
            return
        L_0x0305:
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r8.f6595e
            boolean r0 = r0.f6588j
            if (r0 != 0) goto L_0x034f
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r8.f6594d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 != r1) goto L_0x034f
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r8.f6592b
            int r1 = r0.f6569w
            if (r1 != 0) goto L_0x034f
            boolean r0 = r0.B0()
            if (r0 != 0) goto L_0x034f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6598h
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r0.f6590l
            java.lang.Object r0 = r0.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r0
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r8.f6599i
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r1 = r1.f6590l
            java.lang.Object r1 = r1.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r1
            int r0 = r0.f6585g
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r8.f6598h
            int r3 = r2.f6584f
            int r0 = r0 + r3
            int r1 = r1.f6585g
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r3 = r8.f6599i
            int r3 = r3.f6584f
            int r1 = r1 + r3
            int r3 = r1 - r0
            r2.e(r0)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6599i
            r0.e(r1)
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r8.f6595e
            r0.e(r3)
            return
        L_0x034f:
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r8.f6595e
            boolean r0 = r0.f6588j
            if (r0 != 0) goto L_0x03b3
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r8.f6594d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 != r1) goto L_0x03b3
            int r0 = r8.f6591a
            if (r0 != r9) goto L_0x03b3
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6598h
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r0.f6590l
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x03b3
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6599i
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r0.f6590l
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x03b3
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6598h
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r0.f6590l
            java.lang.Object r0 = r0.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r0
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r8.f6599i
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r1 = r1.f6590l
            java.lang.Object r1 = r1.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r1
            int r0 = r0.f6585g
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r8.f6598h
            int r2 = r2.f6584f
            int r0 = r0 + r2
            int r1 = r1.f6585g
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r8.f6599i
            int r2 = r2.f6584f
            int r1 = r1 + r2
            int r1 = r1 - r0
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r8.f6595e
            int r0 = r0.f6638m
            int r0 = java.lang.Math.min(r1, r0)
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r8.f6592b
            int r2 = r1.A
            int r1 = r1.f6575z
            int r0 = java.lang.Math.max(r1, r0)
            if (r2 <= 0) goto L_0x03ae
            int r0 = java.lang.Math.min(r2, r0)
        L_0x03ae:
            androidx.constraintlayout.core.widgets.analyzer.f r1 = r8.f6595e
            r1.e(r0)
        L_0x03b3:
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r8.f6595e
            boolean r0 = r0.f6588j
            if (r0 != 0) goto L_0x03ba
            return
        L_0x03ba:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6598h
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r0.f6590l
            java.lang.Object r0 = r0.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r0
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r8.f6599i
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r1 = r1.f6590l
            java.lang.Object r1 = r1.get(r10)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r1
            int r2 = r0.f6585g
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r3 = r8.f6598h
            int r3 = r3.f6584f
            int r2 = r2 + r3
            int r3 = r1.f6585g
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r4 = r8.f6599i
            int r4 = r4.f6584f
            int r3 = r3 + r4
            androidx.constraintlayout.core.widgets.ConstraintWidget r4 = r8.f6592b
            float r4 = r4.E()
            if (r0 != r1) goto L_0x03e9
            int r2 = r0.f6585g
            int r3 = r1.f6585g
            r4 = r11
        L_0x03e9:
            int r3 = r3 - r2
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r8.f6595e
            int r0 = r0.f6585g
            int r3 = r3 - r0
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6598h
            float r1 = (float) r2
            float r1 = r1 + r11
            float r2 = (float) r3
            float r2 = r2 * r4
            float r1 = r1 + r2
            int r1 = (int) r1
            r0.e(r1)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r8.f6599i
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r8.f6598h
            int r1 = r1.f6585g
            androidx.constraintlayout.core.widgets.analyzer.f r2 = r8.f6595e
            int r2 = r2.f6585g
            int r1 = r1 + r2
            r0.e(r1)
        L_0x0408:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.k.a(androidx.constraintlayout.core.widgets.analyzer.d):void");
    }

    /* access modifiers changed from: package-private */
    public void d() {
        ConstraintAnchor constraintAnchor;
        DependencyNode dependencyNode;
        int i10;
        DependencyNode dependencyNode2;
        DependencyNode dependencyNode3;
        Object obj;
        List list;
        DependencyNode dependencyNode4;
        int i11;
        DependencyNode dependencyNode5;
        DependencyNode dependencyNode6;
        int i12;
        DependencyNode dependencyNode7;
        DependencyNode dependencyNode8;
        ConstraintWidget U;
        ConstraintWidget U2;
        ConstraintWidget constraintWidget = this.f6592b;
        if (constraintWidget.f6525a) {
            this.f6595e.e(constraintWidget.m0());
        }
        if (!this.f6595e.f6588j) {
            ConstraintWidget.DimensionBehaviour H = this.f6592b.H();
            this.f6594d = H;
            if (H != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (H == dimensionBehaviour && (U2 = this.f6592b.U()) != null && (U2.H() == ConstraintWidget.DimensionBehaviour.FIXED || U2.H() == dimensionBehaviour)) {
                    int m02 = (U2.m0() - this.f6592b.Q.g()) - this.f6592b.S.g();
                    b(this.f6598h, U2.f6533e.f6598h, this.f6592b.Q.g());
                    b(this.f6599i, U2.f6533e.f6599i, -this.f6592b.S.g());
                    this.f6595e.e(m02);
                    return;
                } else if (this.f6594d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f6595e.e(this.f6592b.m0());
                }
            }
        } else {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.f6594d;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour2 == dimensionBehaviour3 && (U = this.f6592b.U()) != null && (U.H() == ConstraintWidget.DimensionBehaviour.FIXED || U.H() == dimensionBehaviour3)) {
                b(this.f6598h, U.f6533e.f6598h, this.f6592b.Q.g());
                b(this.f6599i, U.f6533e.f6599i, -this.f6592b.S.g());
                return;
            }
        }
        f fVar = this.f6595e;
        if (fVar.f6588j) {
            ConstraintWidget constraintWidget2 = this.f6592b;
            if (constraintWidget2.f6525a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.Y;
                ConstraintAnchor constraintAnchor2 = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor3 = constraintAnchor2.f6494f;
                if (constraintAnchor3 == null || constraintAnchorArr[1].f6494f == null) {
                    if (constraintAnchor3 != null) {
                        dependencyNode8 = h(constraintAnchor2);
                        if (dependencyNode8 != null) {
                            dependencyNode7 = this.f6598h;
                            i12 = this.f6592b.Y[0].g();
                        } else {
                            return;
                        }
                    } else {
                        ConstraintAnchor constraintAnchor4 = constraintAnchorArr[1];
                        if (constraintAnchor4.f6494f != null) {
                            DependencyNode h10 = h(constraintAnchor4);
                            if (h10 != null) {
                                b(this.f6599i, h10, -this.f6592b.Y[1].g());
                                dependencyNode6 = this.f6598h;
                                dependencyNode5 = this.f6599i;
                                i11 = -this.f6595e.f6585g;
                                b(dependencyNode6, dependencyNode5, i11);
                                return;
                            }
                            return;
                        } else if (!(constraintWidget2 instanceof g) && constraintWidget2.U() != null && this.f6592b.r(ConstraintAnchor.Type.CENTER).f6494f == null) {
                            dependencyNode8 = this.f6592b.U().f6533e.f6598h;
                            dependencyNode7 = this.f6598h;
                            i12 = this.f6592b.o0();
                        } else {
                            return;
                        }
                    }
                    b(dependencyNode7, dependencyNode8, i12);
                    dependencyNode6 = this.f6599i;
                    dependencyNode5 = this.f6598h;
                    i11 = this.f6595e.f6585g;
                    b(dependencyNode6, dependencyNode5, i11);
                    return;
                } else if (constraintWidget2.B0()) {
                    this.f6598h.f6584f = this.f6592b.Y[0].g();
                    dependencyNode = this.f6599i;
                    constraintAnchor = this.f6592b.Y[1];
                    dependencyNode.f6584f = -constraintAnchor.g();
                } else {
                    DependencyNode h11 = h(this.f6592b.Y[0]);
                    if (h11 != null) {
                        b(this.f6598h, h11, this.f6592b.Y[0].g());
                    }
                    DependencyNode h12 = h(this.f6592b.Y[1]);
                    if (h12 != null) {
                        b(this.f6599i, h12, -this.f6592b.Y[1].g());
                    }
                    this.f6598h.f6580b = true;
                    this.f6599i.f6580b = true;
                    return;
                }
            }
        }
        if (this.f6594d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.f6592b;
            int i13 = constraintWidget3.f6569w;
            if (i13 == 2) {
                ConstraintWidget U3 = constraintWidget3.U();
                if (U3 != null) {
                    f fVar2 = U3.f6535f.f6595e;
                    this.f6595e.f6590l.add(fVar2);
                    fVar2.f6589k.add(this.f6595e);
                    f fVar3 = this.f6595e;
                    fVar3.f6580b = true;
                    fVar3.f6589k.add(this.f6598h);
                    list = this.f6595e.f6589k;
                    obj = this.f6599i;
                }
            } else if (i13 == 3) {
                if (constraintWidget3.f6571x == 3) {
                    this.f6598h.f6579a = this;
                    this.f6599i.f6579a = this;
                    m mVar = constraintWidget3.f6535f;
                    mVar.f6598h.f6579a = this;
                    mVar.f6599i.f6579a = this;
                    fVar.f6579a = this;
                    if (constraintWidget3.D0()) {
                        this.f6595e.f6590l.add(this.f6592b.f6535f.f6595e);
                        this.f6592b.f6535f.f6595e.f6589k.add(this.f6595e);
                        m mVar2 = this.f6592b.f6535f;
                        mVar2.f6595e.f6579a = this;
                        this.f6595e.f6590l.add(mVar2.f6598h);
                        this.f6595e.f6590l.add(this.f6592b.f6535f.f6599i);
                        this.f6592b.f6535f.f6598h.f6589k.add(this.f6595e);
                        list = this.f6592b.f6535f.f6599i.f6589k;
                        obj = this.f6595e;
                    } else if (this.f6592b.B0()) {
                        this.f6592b.f6535f.f6595e.f6590l.add(this.f6595e);
                        list = this.f6595e.f6589k;
                        obj = this.f6592b.f6535f.f6595e;
                    } else {
                        dependencyNode4 = this.f6592b.f6535f.f6595e;
                    }
                } else {
                    f fVar4 = constraintWidget3.f6535f.f6595e;
                    fVar.f6590l.add(fVar4);
                    fVar4.f6589k.add(this.f6595e);
                    this.f6592b.f6535f.f6598h.f6589k.add(this.f6595e);
                    this.f6592b.f6535f.f6599i.f6589k.add(this.f6595e);
                    f fVar5 = this.f6595e;
                    fVar5.f6580b = true;
                    fVar5.f6589k.add(this.f6598h);
                    this.f6595e.f6589k.add(this.f6599i);
                    this.f6598h.f6590l.add(this.f6595e);
                    dependencyNode4 = this.f6599i;
                }
                list = dependencyNode4.f6590l;
                obj = this.f6595e;
            }
            list.add(obj);
        }
        ConstraintWidget constraintWidget4 = this.f6592b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget4.Y;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.f6494f;
        if (constraintAnchor6 == null || constraintAnchorArr2[1].f6494f == null) {
            if (constraintAnchor6 != null) {
                dependencyNode3 = h(constraintAnchor5);
                if (dependencyNode3 != null) {
                    dependencyNode2 = this.f6598h;
                    i10 = this.f6592b.Y[0].g();
                } else {
                    return;
                }
            } else {
                ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[1];
                if (constraintAnchor7.f6494f != null) {
                    DependencyNode h13 = h(constraintAnchor7);
                    if (h13 != null) {
                        b(this.f6599i, h13, -this.f6592b.Y[1].g());
                        c(this.f6598h, this.f6599i, -1, this.f6595e);
                        return;
                    }
                    return;
                } else if (!(constraintWidget4 instanceof g) && constraintWidget4.U() != null) {
                    dependencyNode3 = this.f6592b.U().f6533e.f6598h;
                    dependencyNode2 = this.f6598h;
                    i10 = this.f6592b.o0();
                } else {
                    return;
                }
            }
            b(dependencyNode2, dependencyNode3, i10);
            c(this.f6599i, this.f6598h, 1, this.f6595e);
        } else if (constraintWidget4.B0()) {
            this.f6598h.f6584f = this.f6592b.Y[0].g();
            dependencyNode = this.f6599i;
            constraintAnchor = this.f6592b.Y[1];
            dependencyNode.f6584f = -constraintAnchor.g();
        } else {
            DependencyNode h14 = h(this.f6592b.Y[0]);
            DependencyNode h15 = h(this.f6592b.Y[1]);
            if (h14 != null) {
                h14.b(this);
            }
            if (h15 != null) {
                h15.b(this);
            }
            this.f6600j = WidgetRun.RunType.CENTER;
        }
    }

    public void e() {
        DependencyNode dependencyNode = this.f6598h;
        if (dependencyNode.f6588j) {
            this.f6592b.f2(dependencyNode.f6585g);
        }
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f6593c = null;
        this.f6598h.c();
        this.f6599i.c();
        this.f6595e.c();
        this.f6597g = false;
    }

    /* access modifiers changed from: package-private */
    public void n() {
        this.f6597g = false;
        this.f6598h.c();
        this.f6598h.f6588j = false;
        this.f6599i.c();
        this.f6599i.f6588j = false;
        this.f6595e.f6588j = false;
    }

    /* access modifiers changed from: package-private */
    public boolean p() {
        return this.f6594d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f6592b.f6569w == 0;
    }

    public String toString() {
        return "HorizontalRun " + this.f6592b.y();
    }
}
