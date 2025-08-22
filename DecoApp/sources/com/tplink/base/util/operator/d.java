package com.tplink.base.util.operator;

import androidx.lifecycle.f0;
import com.tplink.base.entity.operator.RNOperationModulePromiseData;
import com.tplink.base.entity.operator.TracertResult;
import com.tplink.base.entity.ping.PingResult;
import com.tplink.base.entity.ping.PingSetting;
import com.tplink.base.util.q;
import com.tplink.base.util.v;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class d implements v.c {

    /* renamed from: a  reason: collision with root package name */
    private String f45398a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f45399b = "";
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f45400c = "";

    /* renamed from: d  reason: collision with root package name */
    private Integer f45401d = null;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f45402e = 1;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public volatile boolean f45403f = false;

    /* renamed from: g  reason: collision with root package name */
    private f0<RNOperationModulePromiseData> f45404g = new f0<>();

    class a implements v.c {
        a() {
        }

        public void a(PingResult pingResult) {
        }

        public void b(PingResult[] pingResultArr) {
            d dVar = d.this;
            String unused = dVar.f45400c = dVar.o(pingResultArr[0].getRespondHost());
            d.this.r();
        }
    }

    class b implements v.c {
        b() {
        }

        public void a(PingResult pingResult) {
        }

        public void b(PingResult[] pingResultArr) {
            TracertResult f10 = d.this.q(pingResultArr);
            if (Objects.equals(d.this.f45399b, d.this.q(pingResultArr).respondIp)) {
                f10.isFinish = Boolean.TRUE;
                d.this.s(f10);
                return;
            }
            d.this.s(f10);
            if (d.this.f45403f) {
                boolean unused = d.this.f45403f = false;
            } else if (d.this.f45402e < 30) {
                d.l(d.this);
                d.this.w();
            } else {
                d dVar = d.this;
                dVar.t(dVar.f45399b);
            }
        }
    }

    public d(String str) {
        this.f45398a = str;
    }

    public d(String str, Integer num) {
        this.f45398a = str;
        this.f45401d = num;
    }

    static /* synthetic */ int l(d dVar) {
        int i10 = dVar.f45402e;
        dVar.f45402e = i10 + 1;
        return i10;
    }

    /* access modifiers changed from: private */
    public String o(String str) {
        if (str == null) {
            return "No RespondIp";
        }
        Matcher matcher = Pattern.compile("\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}").matcher(str);
        return matcher.find() ? matcher.group() : "No RespondIp";
    }

    /* access modifiers changed from: private */
    public TracertResult q(PingResult[] pingResultArr) {
        Float[] fArr = new Float[3];
        String str = "";
        for (int i10 = 0; i10 < pingResultArr.length; i10++) {
            String o10 = o(pingResultArr[i10].getRespondHost());
            if (o10 != null) {
                str = o10;
            }
            fArr[i10] = pingResultArr[i10].getRtt();
        }
        return new TracertResult(str, fArr, Integer.valueOf(this.f45402e), Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public void r() {
        v.l(new PingSetting(this.f45400c, 3), new b());
    }

    /* access modifiers changed from: private */
    public void s(TracertResult tracertResult) {
        RNOperationModulePromiseData rNOperationModulePromiseData = new RNOperationModulePromiseData();
        String b10 = q.b(tracertResult);
        if (b10 != null) {
            rNOperationModulePromiseData.setMessage(b10);
            this.f45404g.n(rNOperationModulePromiseData);
        }
    }

    /* access modifiers changed from: private */
    public void t(String str) {
        RNOperationModulePromiseData rNOperationModulePromiseData = new RNOperationModulePromiseData();
        rNOperationModulePromiseData.setMessage(str + "HostCannotAccess");
        this.f45404g.n(rNOperationModulePromiseData);
    }

    /* access modifiers changed from: private */
    public void w() {
        v.l(new PingSetting(this.f45399b, 1, (Integer) null, (Float) null, Integer.valueOf(this.f45402e), (Float) null), new a());
    }

    public void a(PingResult pingResult) {
    }

    public void b(PingResult[] pingResultArr) {
        this.f45399b = o(pingResultArr[0].getRespondHost());
        if (!pingResultArr[0].getSuccess().booleanValue()) {
            t(this.f45399b);
            return;
        }
        s(new TracertResult(this.f45399b, (Float[]) null, 0, Boolean.FALSE));
        w();
    }

    public f0<RNOperationModulePromiseData> p() {
        return this.f45404g;
    }

    public void u() {
        v.l(new PingSetting(this.f45398a, 1, (Integer) null, (Float) null, this.f45401d, (Float) null), this);
    }

    public void v() {
        this.f45403f = true;
    }
}
