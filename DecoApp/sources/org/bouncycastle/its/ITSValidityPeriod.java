package org.bouncycastle.its;

import java.util.Date;
import org.bouncycastle.asn1.t;
import org.bouncycastle.oer.its.j2;
import org.bouncycastle.oer.its.o;

public class ITSValidityPeriod {

    /* renamed from: a  reason: collision with root package name */
    private final long f16355a;

    /* renamed from: b  reason: collision with root package name */
    private final int f16356b;

    /* renamed from: c  reason: collision with root package name */
    private final Unit f16357c;

    public enum Unit {
        microseconds(0),
        milliseconds(1),
        seconds(2),
        minutes(3),
        hours(4),
        sixtyHours(5),
        years(6);
        
        /* access modifiers changed from: private */
        public final int unitTag;

        private Unit(int i10) {
            this.unitTag = i10;
        }
    }

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final long f16358a;

        a(Date date) {
            this.f16358a = date.getTime();
        }

        public ITSValidityPeriod a(int i10) {
            return new ITSValidityPeriod(this.f16358a, i10, Unit.sixtyHours);
        }

        public ITSValidityPeriod b(int i10) {
            return new ITSValidityPeriod(this.f16358a, i10, Unit.years);
        }
    }

    ITSValidityPeriod(long j10, int i10, Unit unit) {
        this.f16355a = j10;
        this.f16356b = i10;
        this.f16357c = unit;
    }

    public ITSValidityPeriod(j2 j2Var) {
        this.f16355a = j2Var.Q().l0();
        o K = j2Var.K();
        this.f16356b = K.L();
        this.f16357c = Unit.values()[K.K()];
    }

    public static a a(Date date) {
        return new a(date);
    }

    public Date b() {
        return new Date(this.f16355a);
    }

    public j2 c() {
        return j2.J().c(new t(this.f16355a / 1000)).b(new o(this.f16356b, this.f16357c.unitTag)).a();
    }
}
