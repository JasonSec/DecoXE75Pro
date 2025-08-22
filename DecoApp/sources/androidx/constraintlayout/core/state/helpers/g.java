package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.State;
import java.util.Iterator;

public class g extends d {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6429a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                androidx.constraintlayout.core.state.State$Chain[] r0 = androidx.constraintlayout.core.state.State.Chain.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f6429a = r0
                androidx.constraintlayout.core.state.State$Chain r1 = androidx.constraintlayout.core.state.State.Chain.SPREAD     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f6429a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.core.state.State$Chain r1 = androidx.constraintlayout.core.state.State.Chain.SPREAD_INSIDE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f6429a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.core.state.State$Chain r1 = androidx.constraintlayout.core.state.State.Chain.PACKED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.state.helpers.g.a.<clinit>():void");
        }
    }

    public g(State state) {
        super(state, State.Helper.HORIZONTAL_CHAIN);
    }

    public void b() {
        ConstraintReference A;
        ConstraintReference c02;
        int i10;
        ConstraintReference A2;
        ConstraintReference A0;
        ConstraintReference c03;
        int i11;
        ConstraintReference A02;
        Iterator<Object> it2 = this.f6409l0.iterator();
        while (it2.hasNext()) {
            this.f6407j0.e(it2.next()).v();
        }
        Iterator<Object> it3 = this.f6409l0.iterator();
        ConstraintReference constraintReference = null;
        ConstraintReference constraintReference2 = null;
        while (it3.hasNext()) {
            ConstraintReference e10 = this.f6407j0.e(it3.next());
            if (constraintReference2 == null) {
                Object obj = this.O;
                if (obj != null) {
                    A02 = e10.B0(obj);
                } else {
                    Object obj2 = this.P;
                    if (obj2 != null) {
                        A02 = e10.A0(obj2);
                    } else {
                        Object obj3 = this.K;
                        if (obj3 != null) {
                            A0 = e10.B0(obj3);
                        } else {
                            Object obj4 = this.L;
                            if (obj4 != null) {
                                A0 = e10.A0(obj4);
                            } else {
                                e10.B0(State.f6400j);
                                constraintReference2 = e10;
                            }
                        }
                        c03 = A0.c0(this.f6365k);
                        i11 = this.f6371q;
                        c03.e0(i11);
                        constraintReference2 = e10;
                    }
                }
                c03 = A02.c0(this.f6367m);
                i11 = this.f6373s;
                c03.e0(i11);
                constraintReference2 = e10;
            }
            if (constraintReference != null) {
                constraintReference.B(e10.getKey());
                e10.A0(constraintReference.getKey());
            }
            constraintReference = e10;
        }
        if (constraintReference != null) {
            Object obj5 = this.Q;
            if (obj5 != null) {
                A2 = constraintReference.B(obj5);
            } else {
                Object obj6 = this.R;
                if (obj6 != null) {
                    A2 = constraintReference.A(obj6);
                } else {
                    Object obj7 = this.M;
                    if (obj7 != null) {
                        A = constraintReference.B(obj7);
                    } else {
                        Object obj8 = this.N;
                        if (obj8 != null) {
                            A = constraintReference.A(obj8);
                        } else {
                            constraintReference.A(State.f6400j);
                        }
                    }
                    c02 = A.c0(this.f6366l);
                    i10 = this.f6372r;
                    c02.e0(i10);
                }
            }
            c02 = A2.c0(this.f6368n);
            i10 = this.f6374t;
            c02.e0(i10);
        }
        if (constraintReference2 != null) {
            float f10 = this.f6420n0;
            if (f10 != 0.5f) {
                constraintReference2.Y(f10);
            }
            int i12 = a.f6429a[this.f6421o0.ordinal()];
            if (i12 == 1) {
                constraintReference2.s0(0);
            } else if (i12 == 2) {
                constraintReference2.s0(1);
            } else if (i12 == 3) {
                constraintReference2.s0(2);
            }
        }
    }
}
