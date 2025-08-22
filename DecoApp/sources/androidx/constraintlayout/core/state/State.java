package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.state.helpers.b;
import androidx.constraintlayout.core.state.helpers.c;
import androidx.constraintlayout.core.state.helpers.f;
import androidx.constraintlayout.core.state.helpers.g;
import androidx.constraintlayout.core.state.helpers.h;
import java.util.ArrayList;
import java.util.HashMap;

public class State {

    /* renamed from: f  reason: collision with root package name */
    static final int f6396f = -1;

    /* renamed from: g  reason: collision with root package name */
    static final int f6397g = 0;

    /* renamed from: h  reason: collision with root package name */
    static final int f6398h = 1;

    /* renamed from: i  reason: collision with root package name */
    static final int f6399i = 2;

    /* renamed from: j  reason: collision with root package name */
    public static final Integer f6400j = 0;

    /* renamed from: a  reason: collision with root package name */
    protected HashMap<Object, c> f6401a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    protected HashMap<Object, a> f6402b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    HashMap<String, ArrayList<String>> f6403c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintReference f6404d;

    /* renamed from: e  reason: collision with root package name */
    private int f6405e;

    public enum Chain {
        SPREAD,
        SPREAD_INSIDE,
        PACKED
    }

    public enum Constraint {
        LEFT_TO_LEFT,
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT,
        RIGHT_TO_RIGHT,
        START_TO_START,
        START_TO_END,
        END_TO_START,
        END_TO_END,
        TOP_TO_TOP,
        TOP_TO_BOTTOM,
        BOTTOM_TO_TOP,
        BOTTOM_TO_BOTTOM,
        BASELINE_TO_BASELINE,
        BASELINE_TO_TOP,
        BASELINE_TO_BOTTOM,
        CENTER_HORIZONTALLY,
        CENTER_VERTICALLY,
        CIRCULAR_CONSTRAINT
    }

    public enum Direction {
        LEFT,
        RIGHT,
        START,
        END,
        TOP,
        BOTTOM
    }

    public enum Helper {
        HORIZONTAL_CHAIN,
        VERTICAL_CHAIN,
        ALIGN_HORIZONTALLY,
        ALIGN_VERTICALLY,
        BARRIER,
        LAYER,
        FLOW
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6406a;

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
                androidx.constraintlayout.core.state.State$Helper[] r0 = androidx.constraintlayout.core.state.State.Helper.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f6406a = r0
                androidx.constraintlayout.core.state.State$Helper r1 = androidx.constraintlayout.core.state.State.Helper.HORIZONTAL_CHAIN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f6406a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.core.state.State$Helper r1 = androidx.constraintlayout.core.state.State.Helper.VERTICAL_CHAIN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f6406a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.core.state.State$Helper r1 = androidx.constraintlayout.core.state.State.Helper.ALIGN_HORIZONTALLY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f6406a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.constraintlayout.core.state.State$Helper r1 = androidx.constraintlayout.core.state.State.Helper.ALIGN_VERTICALLY     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f6406a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.constraintlayout.core.state.State$Helper r1 = androidx.constraintlayout.core.state.State.Helper.BARRIER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.state.State.a.<clinit>():void");
        }
    }

    public State() {
        ConstraintReference constraintReference = new ConstraintReference(this);
        this.f6404d = constraintReference;
        this.f6405e = 0;
        this.f6401a.put(f6400j, constraintReference);
    }

    private String h() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("__HELPER_KEY_");
        int i10 = this.f6405e;
        this.f6405e = i10 + 1;
        sb2.append(i10);
        sb2.append("__");
        return sb2.toString();
    }

    public f A(Object obj) {
        return k(obj, 1);
    }

    public State B(Dimension dimension) {
        return x(dimension);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0149, code lost:
        r1 = (androidx.constraintlayout.core.state.a) r0.e();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(androidx.constraintlayout.core.widgets.d r8) {
        /*
            r7 = this;
            r8.p2()
            androidx.constraintlayout.core.state.ConstraintReference r0 = r7.f6404d
            androidx.constraintlayout.core.state.Dimension r0 = r0.W()
            r1 = 0
            r0.j(r7, r8, r1)
            androidx.constraintlayout.core.state.ConstraintReference r0 = r7.f6404d
            androidx.constraintlayout.core.state.Dimension r0 = r0.E()
            r1 = 1
            r0.j(r7, r8, r1)
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.a> r0 = r7.f6402b
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0021:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x004b
            java.lang.Object r1 = r0.next()
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.a> r2 = r7.f6402b
            java.lang.Object r2 = r2.get(r1)
            androidx.constraintlayout.core.state.a r2 = (androidx.constraintlayout.core.state.a) r2
            androidx.constraintlayout.core.widgets.h r2 = r2.N0()
            if (r2 == 0) goto L_0x0021
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.c> r3 = r7.f6401a
            java.lang.Object r3 = r3.get(r1)
            androidx.constraintlayout.core.state.c r3 = (androidx.constraintlayout.core.state.c) r3
            if (r3 != 0) goto L_0x0047
            androidx.constraintlayout.core.state.ConstraintReference r3 = r7.e(r1)
        L_0x0047:
            r3.c(r2)
            goto L_0x0021
        L_0x004b:
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.c> r0 = r7.f6401a
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0055:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0091
            java.lang.Object r1 = r0.next()
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.c> r2 = r7.f6401a
            java.lang.Object r2 = r2.get(r1)
            androidx.constraintlayout.core.state.c r2 = (androidx.constraintlayout.core.state.c) r2
            androidx.constraintlayout.core.state.ConstraintReference r3 = r7.f6404d
            if (r2 == r3) goto L_0x0055
            androidx.constraintlayout.core.state.helpers.e r3 = r2.e()
            boolean r3 = r3 instanceof androidx.constraintlayout.core.state.a
            if (r3 == 0) goto L_0x0055
            androidx.constraintlayout.core.state.helpers.e r2 = r2.e()
            androidx.constraintlayout.core.state.a r2 = (androidx.constraintlayout.core.state.a) r2
            androidx.constraintlayout.core.widgets.h r2 = r2.N0()
            if (r2 == 0) goto L_0x0055
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.c> r3 = r7.f6401a
            java.lang.Object r3 = r3.get(r1)
            androidx.constraintlayout.core.state.c r3 = (androidx.constraintlayout.core.state.c) r3
            if (r3 != 0) goto L_0x008d
            androidx.constraintlayout.core.state.ConstraintReference r3 = r7.e(r1)
        L_0x008d:
            r3.c(r2)
            goto L_0x0055
        L_0x0091:
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.c> r0 = r7.f6401a
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x009b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00d7
            java.lang.Object r1 = r0.next()
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.c> r2 = r7.f6401a
            java.lang.Object r1 = r2.get(r1)
            androidx.constraintlayout.core.state.c r1 = (androidx.constraintlayout.core.state.c) r1
            androidx.constraintlayout.core.state.ConstraintReference r2 = r7.f6404d
            if (r1 == r2) goto L_0x00d3
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r1.a()
            java.lang.Object r3 = r1.getKey()
            java.lang.String r3 = r3.toString()
            r2.j1(r3)
            r3 = 0
            r2.S1(r3)
            androidx.constraintlayout.core.state.helpers.e r3 = r1.e()
            boolean r3 = r3 instanceof androidx.constraintlayout.core.state.helpers.f
            if (r3 == 0) goto L_0x00cf
            r1.b()
        L_0x00cf:
            r8.a(r2)
            goto L_0x009b
        L_0x00d3:
            r1.c(r8)
            goto L_0x009b
        L_0x00d7:
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.a> r8 = r7.f6402b
            java.util.Set r8 = r8.keySet()
            java.util.Iterator r8 = r8.iterator()
        L_0x00e1:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x0121
            java.lang.Object r0 = r8.next()
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.a> r1 = r7.f6402b
            java.lang.Object r0 = r1.get(r0)
            androidx.constraintlayout.core.state.a r0 = (androidx.constraintlayout.core.state.a) r0
            androidx.constraintlayout.core.widgets.h r1 = r0.N0()
            if (r1 == 0) goto L_0x011d
            java.util.ArrayList<java.lang.Object> r1 = r0.f6409l0
            java.util.Iterator r1 = r1.iterator()
        L_0x00ff:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x011d
            java.lang.Object r2 = r1.next()
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.c> r3 = r7.f6401a
            java.lang.Object r2 = r3.get(r2)
            androidx.constraintlayout.core.state.c r2 = (androidx.constraintlayout.core.state.c) r2
            androidx.constraintlayout.core.widgets.h r3 = r0.N0()
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r2.a()
            r3.a(r2)
            goto L_0x00ff
        L_0x011d:
            r0.b()
            goto L_0x00e1
        L_0x0121:
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.c> r8 = r7.f6401a
            java.util.Set r8 = r8.keySet()
            java.util.Iterator r8 = r8.iterator()
        L_0x012b:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x019d
            java.lang.Object r0 = r8.next()
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.c> r1 = r7.f6401a
            java.lang.Object r0 = r1.get(r0)
            androidx.constraintlayout.core.state.c r0 = (androidx.constraintlayout.core.state.c) r0
            androidx.constraintlayout.core.state.ConstraintReference r1 = r7.f6404d
            if (r0 == r1) goto L_0x012b
            androidx.constraintlayout.core.state.helpers.e r1 = r0.e()
            boolean r1 = r1 instanceof androidx.constraintlayout.core.state.a
            if (r1 == 0) goto L_0x012b
            androidx.constraintlayout.core.state.helpers.e r1 = r0.e()
            androidx.constraintlayout.core.state.a r1 = (androidx.constraintlayout.core.state.a) r1
            androidx.constraintlayout.core.widgets.h r2 = r1.N0()
            if (r2 == 0) goto L_0x012b
            java.util.ArrayList<java.lang.Object> r1 = r1.f6409l0
            java.util.Iterator r1 = r1.iterator()
        L_0x015b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0199
            java.lang.Object r3 = r1.next()
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.c> r4 = r7.f6401a
            java.lang.Object r4 = r4.get(r3)
            androidx.constraintlayout.core.state.c r4 = (androidx.constraintlayout.core.state.c) r4
            if (r4 == 0) goto L_0x0177
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r4.a()
        L_0x0173:
            r2.a(r3)
            goto L_0x015b
        L_0x0177:
            boolean r4 = r3 instanceof androidx.constraintlayout.core.state.c
            if (r4 == 0) goto L_0x0182
            androidx.constraintlayout.core.state.c r3 = (androidx.constraintlayout.core.state.c) r3
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r3.a()
            goto L_0x0173
        L_0x0182:
            java.io.PrintStream r4 = java.lang.System.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "couldn't find reference for "
            r5.append(r6)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r4.println(r3)
            goto L_0x015b
        L_0x0199:
            r0.b()
            goto L_0x012b
        L_0x019d:
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.c> r8 = r7.f6401a
            java.util.Set r8 = r8.keySet()
            java.util.Iterator r8 = r8.iterator()
        L_0x01a7:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x01cb
            java.lang.Object r0 = r8.next()
            java.util.HashMap<java.lang.Object, androidx.constraintlayout.core.state.c> r1 = r7.f6401a
            java.lang.Object r1 = r1.get(r0)
            androidx.constraintlayout.core.state.c r1 = (androidx.constraintlayout.core.state.c) r1
            r1.b()
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r1.a()
            if (r1 == 0) goto L_0x01a7
            if (r0 == 0) goto L_0x01a7
            java.lang.String r0 = r0.toString()
            r1.f6553o = r0
            goto L_0x01a7
        L_0x01cb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.state.State.a(androidx.constraintlayout.core.widgets.d):void");
    }

    public c b(Object obj, Direction direction) {
        ConstraintReference e10 = e(obj);
        if (e10.e() == null || !(e10.e() instanceof c)) {
            c cVar = new c(this);
            cVar.Q0(direction);
            e10.q0(cVar);
        }
        return (c) e10.e();
    }

    public androidx.constraintlayout.core.state.helpers.a c(Object... objArr) {
        androidx.constraintlayout.core.state.helpers.a aVar = (androidx.constraintlayout.core.state.helpers.a) m((Object) null, Helper.ALIGN_HORIZONTALLY);
        aVar.M0(objArr);
        return aVar;
    }

    public b d(Object... objArr) {
        b bVar = (b) m((Object) null, Helper.ALIGN_VERTICALLY);
        bVar.M0(objArr);
        return bVar;
    }

    public ConstraintReference e(Object obj) {
        c cVar = this.f6401a.get(obj);
        if (cVar == null) {
            cVar = g(obj);
            this.f6401a.put(obj, cVar);
            cVar.d(obj);
        }
        if (cVar instanceof ConstraintReference) {
            return (ConstraintReference) cVar;
        }
        return null;
    }

    public int f(Object obj) {
        if (obj instanceof Float) {
            return ((Float) obj).intValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    public ConstraintReference g(Object obj) {
        return new ConstraintReference(this);
    }

    public void i() {
        for (Object next : this.f6401a.keySet()) {
            ConstraintReference e10 = e(next);
            if (e10 instanceof ConstraintReference) {
                e10.x0(next);
            }
        }
    }

    public ArrayList<String> j(String str) {
        if (this.f6403c.containsKey(str)) {
            return this.f6403c.get(str);
        }
        return null;
    }

    public f k(Object obj, int i10) {
        ConstraintReference e10 = e(obj);
        if (e10.e() == null || !(e10.e() instanceof f)) {
            f fVar = new f(this);
            fVar.i(i10);
            fVar.d(obj);
            e10.q0(fVar);
        }
        return (f) e10.e();
    }

    public State l(Dimension dimension) {
        return v(dimension);
    }

    public a m(Object obj, Helper helper) {
        a aVar;
        if (obj == null) {
            obj = h();
        }
        a aVar2 = this.f6402b.get(obj);
        if (aVar2 == null) {
            int i10 = a.f6406a[helper.ordinal()];
            if (i10 == 1) {
                aVar = new g(this);
            } else if (i10 == 2) {
                aVar = new h(this);
            } else if (i10 == 3) {
                aVar = new androidx.constraintlayout.core.state.helpers.a(this);
            } else if (i10 == 4) {
                aVar = new b(this);
            } else if (i10 != 5) {
                aVar2 = new a(this, helper);
                aVar2.d(obj);
                this.f6402b.put(obj, aVar2);
            } else {
                aVar = new c(this);
            }
            aVar2 = aVar;
            aVar2.d(obj);
            this.f6402b.put(obj, aVar2);
        }
        return aVar2;
    }

    public g n() {
        return (g) m((Object) null, Helper.HORIZONTAL_CHAIN);
    }

    public g o(Object... objArr) {
        g gVar = (g) m((Object) null, Helper.HORIZONTAL_CHAIN);
        gVar.M0(objArr);
        return gVar;
    }

    public f p(Object obj) {
        return k(obj, 0);
    }

    public void q(Object obj, Object obj2) {
        ConstraintReference e10 = e(obj);
        if (e10 instanceof ConstraintReference) {
            e10.x0(obj2);
        }
    }

    /* access modifiers changed from: package-private */
    public c r(Object obj) {
        return this.f6401a.get(obj);
    }

    public void s() {
        this.f6402b.clear();
        this.f6403c.clear();
    }

    public boolean t(int i10) {
        return this.f6404d.E().k(i10);
    }

    public boolean u(int i10) {
        return this.f6404d.W().k(i10);
    }

    public State v(Dimension dimension) {
        this.f6404d.r0(dimension);
        return this;
    }

    public void w(String str, String str2) {
        ArrayList arrayList;
        ConstraintReference e10 = e(str);
        if (e10 instanceof ConstraintReference) {
            e10.u0(str2);
            if (!this.f6403c.containsKey(str2)) {
                arrayList = new ArrayList();
                this.f6403c.put(str2, arrayList);
            } else {
                arrayList = this.f6403c.get(str2);
            }
            arrayList.add(str);
        }
    }

    public State x(Dimension dimension) {
        this.f6404d.y0(dimension);
        return this;
    }

    public h y() {
        return (h) m((Object) null, Helper.VERTICAL_CHAIN);
    }

    public h z(Object... objArr) {
        h hVar = (h) m((Object) null, Helper.VERTICAL_CHAIN);
        hVar.M0(objArr);
        return hVar;
    }
}
