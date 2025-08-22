package com.airbnb.lottie.animation.content;

import android.annotation.TargetApi;
import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;

@TargetApi(19)
public class l implements n, j {

    /* renamed from: a  reason: collision with root package name */
    private final Path f16671a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private final Path f16672b = new Path();

    /* renamed from: c  reason: collision with root package name */
    private final Path f16673c = new Path();

    /* renamed from: d  reason: collision with root package name */
    private final String f16674d;

    /* renamed from: e  reason: collision with root package name */
    private final List<n> f16675e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final MergePaths f16676f;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f16677a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.airbnb.lottie.model.content.MergePaths$MergePathsMode[] r0 = com.airbnb.lottie.model.content.MergePaths.MergePathsMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f16677a = r0
                com.airbnb.lottie.model.content.MergePaths$MergePathsMode r1 = com.airbnb.lottie.model.content.MergePaths.MergePathsMode.MERGE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f16677a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.airbnb.lottie.model.content.MergePaths$MergePathsMode r1 = com.airbnb.lottie.model.content.MergePaths.MergePathsMode.ADD     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f16677a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.airbnb.lottie.model.content.MergePaths$MergePathsMode r1 = com.airbnb.lottie.model.content.MergePaths.MergePathsMode.SUBTRACT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f16677a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.airbnb.lottie.model.content.MergePaths$MergePathsMode r1 = com.airbnb.lottie.model.content.MergePaths.MergePathsMode.INTERSECT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f16677a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.airbnb.lottie.model.content.MergePaths$MergePathsMode r1 = com.airbnb.lottie.model.content.MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.content.l.a.<clinit>():void");
        }
    }

    public l(MergePaths mergePaths) {
        this.f16674d = mergePaths.c();
        this.f16676f = mergePaths;
    }

    private void a() {
        for (int i10 = 0; i10 < this.f16675e.size(); i10++) {
            this.f16673c.addPath(this.f16675e.get(i10).getPath());
        }
    }

    @TargetApi(19)
    private void c(Path.Op op2) {
        this.f16672b.reset();
        this.f16671a.reset();
        for (int size = this.f16675e.size() - 1; size >= 1; size--) {
            n nVar = this.f16675e.get(size);
            if (nVar instanceof d) {
                d dVar = (d) nVar;
                List<n> i10 = dVar.i();
                for (int size2 = i10.size() - 1; size2 >= 0; size2--) {
                    Path path = i10.get(size2).getPath();
                    path.transform(dVar.j());
                    this.f16672b.addPath(path);
                }
            } else {
                this.f16672b.addPath(nVar.getPath());
            }
        }
        n nVar2 = this.f16675e.get(0);
        if (nVar2 instanceof d) {
            d dVar2 = (d) nVar2;
            List<n> i11 = dVar2.i();
            for (int i12 = 0; i12 < i11.size(); i12++) {
                Path path2 = i11.get(i12).getPath();
                path2.transform(dVar2.j());
                this.f16671a.addPath(path2);
            }
        } else {
            this.f16671a.set(nVar2.getPath());
        }
        this.f16673c.op(this.f16671a, this.f16672b, op2);
    }

    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < this.f16675e.size(); i10++) {
            this.f16675e.get(i10).b(list, list2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP:0: B:0:0x0000->B:3:0x000a, LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(java.util.ListIterator<com.airbnb.lottie.animation.content.c> r3) {
        /*
            r2 = this;
        L_0x0000:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L_0x000d
            java.lang.Object r0 = r3.previous()
            if (r0 == r2) goto L_0x000d
            goto L_0x0000
        L_0x000d:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L_0x0028
            java.lang.Object r0 = r3.previous()
            com.airbnb.lottie.animation.content.c r0 = (com.airbnb.lottie.animation.content.c) r0
            boolean r1 = r0 instanceof com.airbnb.lottie.animation.content.n
            if (r1 == 0) goto L_0x000d
            java.util.List<com.airbnb.lottie.animation.content.n> r1 = r2.f16675e
            com.airbnb.lottie.animation.content.n r0 = (com.airbnb.lottie.animation.content.n) r0
            r1.add(r0)
            r3.remove()
            goto L_0x000d
        L_0x0028:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.content.l.f(java.util.ListIterator):void");
    }

    public String getName() {
        return this.f16674d;
    }

    public Path getPath() {
        Path.Op op2;
        this.f16673c.reset();
        if (this.f16676f.d()) {
            return this.f16673c;
        }
        int i10 = a.f16677a[this.f16676f.b().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                op2 = Path.Op.UNION;
            } else if (i10 == 3) {
                op2 = Path.Op.REVERSE_DIFFERENCE;
            } else if (i10 == 4) {
                op2 = Path.Op.INTERSECT;
            } else if (i10 == 5) {
                op2 = Path.Op.XOR;
            }
            c(op2);
        } else {
            a();
        }
        return this.f16673c;
    }
}
