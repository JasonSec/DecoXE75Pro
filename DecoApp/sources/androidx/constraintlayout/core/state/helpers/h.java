package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.State;
import java.util.Iterator;

public class h extends d {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6430a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                androidx.constraintlayout.core.state.State$Chain[] r0 = androidx.constraintlayout.core.state.State.Chain.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f6430a = r0
                androidx.constraintlayout.core.state.State$Chain r1 = androidx.constraintlayout.core.state.State.Chain.SPREAD     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f6430a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.core.state.State$Chain r1 = androidx.constraintlayout.core.state.State.Chain.SPREAD_INSIDE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f6430a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.core.state.State$Chain r1 = androidx.constraintlayout.core.state.State.Chain.PACKED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.state.helpers.h.a.<clinit>():void");
        }
    }

    public h(State state) {
        super(state, State.Helper.VERTICAL_CHAIN);
    }

    public void b() {
        ConstraintReference p10;
        ConstraintReference D0;
        Iterator<Object> it2 = this.f6409l0.iterator();
        while (it2.hasNext()) {
            this.f6407j0.e(it2.next()).w();
        }
        Iterator<Object> it3 = this.f6409l0.iterator();
        ConstraintReference constraintReference = null;
        ConstraintReference constraintReference2 = null;
        while (it3.hasNext()) {
            ConstraintReference e10 = this.f6407j0.e(it3.next());
            if (constraintReference2 == null) {
                Object obj = this.S;
                if (obj != null) {
                    D0 = e10.E0(obj);
                } else {
                    Object obj2 = this.T;
                    if (obj2 != null) {
                        D0 = e10.D0(obj2);
                    } else {
                        e10.E0(State.f6400j);
                        constraintReference2 = e10;
                    }
                }
                D0.c0(this.f6369o).e0(this.f6375u);
                constraintReference2 = e10;
            }
            if (constraintReference != null) {
                constraintReference.q(e10.getKey());
                e10.D0(constraintReference.getKey());
            }
            constraintReference = e10;
        }
        if (constraintReference != null) {
            Object obj3 = this.U;
            if (obj3 != null) {
                p10 = constraintReference.q(obj3);
            } else {
                Object obj4 = this.V;
                if (obj4 != null) {
                    p10 = constraintReference.p(obj4);
                } else {
                    constraintReference.p(State.f6400j);
                }
            }
            p10.c0(this.f6370p).e0(this.f6376v);
        }
        if (constraintReference2 != null) {
            float f10 = this.f6420n0;
            if (f10 != 0.5f) {
                constraintReference2.J0(f10);
            }
            int i10 = a.f6430a[this.f6421o0.ordinal()];
            if (i10 == 1) {
                constraintReference2.v0(0);
            } else if (i10 == 2) {
                constraintReference2.v0(1);
            } else if (i10 == 3) {
                constraintReference2.v0(2);
            }
        }
    }
}
