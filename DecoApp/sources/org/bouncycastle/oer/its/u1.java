package org.bouncycastle.oer.its;

import java.util.Iterator;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.w;

public class u1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final c0 f100823a;

    /* renamed from: b  reason: collision with root package name */
    private final e2 f100824b;

    /* renamed from: c  reason: collision with root package name */
    private final w1 f100825c;

    /* renamed from: d  reason: collision with root package name */
    private final t1 f100826d;

    public class a {

        /* renamed from: a  reason: collision with root package name */
        private c0 f100827a;

        /* renamed from: b  reason: collision with root package name */
        private e2 f100828b;

        /* renamed from: c  reason: collision with root package name */
        private w1 f100829c;

        /* renamed from: d  reason: collision with root package name */
        private t1 f100830d;

        public a() {
        }

        public u1 a() {
            return new u1(this.f100827a, this.f100828b, this.f100829c, this.f100830d);
        }

        public a b(c0 c0Var) {
            this.f100827a = c0Var;
            return this;
        }

        public a c(t1 t1Var) {
            this.f100830d = t1Var;
            return this;
        }

        public a d(w1 w1Var) {
            this.f100829c = w1Var;
            return this;
        }

        public a e(e2 e2Var) {
            this.f100828b = e2Var;
            return this;
        }
    }

    public u1(c0 c0Var, e2 e2Var, w1 w1Var, t1 t1Var) {
        this.f100823a = c0Var;
        this.f100824b = e2Var;
        this.f100825c = w1Var;
        this.f100826d = t1Var;
    }

    public static u1 L(Object obj) {
        if (obj instanceof u1) {
            return (u1) obj;
        }
        Iterator<h> it2 = f0.a0(obj).iterator();
        return new u1(c0.J(it2.next()), e2.K(it2.next()), w1.L(it2.next()), t1.L(it2.next()));
    }

    public a J() {
        return new a();
    }

    public c0 K() {
        return this.f100823a;
    }

    public t1 Q() {
        return this.f100826d;
    }

    public w1 S() {
        return this.f100825c;
    }

    public e2 T() {
        return this.f100824b;
    }

    public c0 o() {
        return i2.e(this.f100823a, this.f100824b, this.f100825c, this.f100826d);
    }
}
