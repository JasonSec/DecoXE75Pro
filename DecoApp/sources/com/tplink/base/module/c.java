package com.tplink.base.module;

import android.os.AsyncTask;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.base.entity.ping.PingResult;
import com.tplink.base.entity.ping.PingSetting;
import com.tplink.base.util.v;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.xbill.DNS.Lookup;
import org.xbill.DNS.Record;
import org.xbill.DNS.SimpleResolver;
import org.xbill.DNS.TextParseException;

public class c {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public f0<Boolean> f45155a = new f0<>();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public f0<PingResult> f45156b = new f0<>();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public f0<PingResult> f45157c = new f0<>();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public f0<PingResult[]> f45158d = new f0<>();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public v.c f45159e = new a();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public v.c f45160f = new b();

    class a implements v.c {
        a() {
        }

        public void a(PingResult pingResult) {
            c.this.f45156b.n(pingResult);
        }

        public void b(PingResult[] pingResultArr) {
            c.this.f45158d.n(pingResultArr);
        }
    }

    class b implements v.c {
        b() {
        }

        public void a(PingResult pingResult) {
            c.this.f45157c.n(pingResult);
        }

        public void b(PingResult[] pingResultArr) {
            c.this.f45158d.n(pingResultArr);
        }
    }

    /* renamed from: com.tplink.base.module.c$c  reason: collision with other inner class name */
    class C0386c implements v.c {
        C0386c() {
        }

        public void a(PingResult pingResult) {
            c.this.f45156b.n(pingResult);
        }

        public void b(PingResult[] pingResultArr) {
        }
    }

    class d extends AsyncTask<PingSetting, Void, PingSetting> {
        d() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public PingSetting doInBackground(PingSetting... pingSettingArr) {
            try {
                if (pingSettingArr.length > 0) {
                    String g10 = c.this.g(pingSettingArr[0].getUrl(), 1);
                    String g11 = c.this.g(pingSettingArr[0].getUrl(), 28);
                    if (vd.b.j(g10)) {
                        pingSettingArr[0].setUrl(g10);
                    }
                    if (vd.b.l(g11)) {
                        pingSettingArr[0].setIpv6(g11);
                    }
                }
            } catch (UnknownHostException | TextParseException e10) {
                e10.printStackTrace();
            }
            return pingSettingArr[0];
        }

        /* access modifiers changed from: protected */
        /* renamed from: b */
        public void onPostExecute(PingSetting pingSetting) {
            v.c cVar;
            super.onPostExecute(pingSetting);
            if (vd.b.l(pingSetting.getIpv6())) {
                if (vd.b.j(pingSetting.getUrl())) {
                    c.this.f45155a.n(null);
                    PingSetting pingSetting2 = new PingSetting(pingSetting.getUrl(), pingSetting.getCount());
                    pingSetting2.setPeriod(pingSetting.getPeriod());
                    pingSetting2.setPayloadSize(pingSetting.getPayloadSize());
                    v.l(pingSetting2, c.this.f45159e);
                } else {
                    c.this.f45155a.n(Boolean.TRUE);
                }
                pingSetting.setUrl(pingSetting.getIpv6());
                cVar = c.this.f45160f;
            } else {
                c.this.f45155a.n(Boolean.FALSE);
                cVar = c.this.f45159e;
            }
            v.l(pingSetting, cVar);
        }
    }

    /* access modifiers changed from: protected */
    public String g(String str, int i10) throws UnknownHostException, TextParseException {
        Lookup lookup = new Lookup(str, i10);
        InetAddress byName = InetAddress.getByName("8.8.8.8");
        SimpleResolver simpleResolver = new SimpleResolver();
        simpleResolver.setAddress(byName);
        simpleResolver.setTCP(true);
        simpleResolver.setTimeout(5);
        lookup.setResolver(simpleResolver);
        lookup.run();
        if (lookup.getResult() != 0) {
            return "Error：" + lookup.getErrorString();
        }
        Record[] answers = lookup.getAnswers();
        if (answers.length <= 0) {
            return null;
        }
        String[] split = answers[0].toString().split("\t");
        return split[split.length - 1];
    }

    public LiveData<PingResult> h() {
        return this.f45157c;
    }

    public LiveData<Boolean> i() {
        return this.f45155a;
    }

    public LiveData<PingResult> j() {
        return this.f45156b;
    }

    public LiveData<PingResult[]> k() {
        return this.f45158d;
    }

    public void l(PingSetting pingSetting) {
        if (pingSetting == null) {
            this.f45155a.n(Boolean.TRUE);
            return;
        }
        pingSetting.setCount(1);
        v.l(pingSetting, new C0386c());
    }

    public void m(PingSetting pingSetting) {
        f0<Boolean> f0Var;
        Boolean bool;
        if (pingSetting != null) {
            String url = pingSetting.getUrl();
            if (vd.b.j(url)) {
                v.l(pingSetting, this.f45159e);
                f0Var = this.f45155a;
                bool = Boolean.FALSE;
            } else if (vd.b.l(url)) {
                pingSetting.setIpv6(url);
                v.l(pingSetting, this.f45160f);
                f0Var = this.f45155a;
                bool = Boolean.TRUE;
            } else {
                new d().execute(new PingSetting[]{pingSetting});
                return;
            }
            f0Var.n(bool);
        }
    }

    public void n() {
        v.m(this.f45160f);
    }

    public void o() {
        v.m(this.f45159e);
    }
}
