package com.tplink.base.util.operator;

import androidx.lifecycle.f0;
import cb.d;
import com.tplink.base.entity.operator.RNOperationModulePromiseData;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.commons.net.telnet.e;

public class c {

    /* renamed from: i  reason: collision with root package name */
    private static c f45383i;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public e f45384a = null;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public InputStream f45385b = null;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public OutputStream f45386c = null;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public volatile a f45387d = new a();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public volatile boolean f45388e = false;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Thread f45389f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public Thread f45390g;

    /* renamed from: h  reason: collision with root package name */
    private f0<RNOperationModulePromiseData> f45391h = new f0<>();

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Integer f45392a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f45393b;

        /* renamed from: com.tplink.base.util.operator.c$a$a  reason: collision with other inner class name */
        class C0394a implements Runnable {
            C0394a() {
            }

            public void run() {
                while (c.this.f45388e) {
                    c.this.u();
                }
            }
        }

        class b implements Runnable {
            b() {
            }

            public void run() {
                String c10;
                while (c.this.f45388e) {
                    if (c.this.f45386c == null) {
                        c.this.v(false);
                        return;
                    } else if (!c.this.f45387d.b() && (c10 = c.this.f45387d.c()) != null) {
                        byte[] bytes = c10.getBytes();
                        try {
                            if (bytes.length > 0) {
                                c.this.f45386c.write(bytes, 0, bytes.length);
                                c.this.f45386c.flush();
                            }
                        } catch (IOException e10) {
                            e10.printStackTrace();
                            c.this.v(true);
                        }
                    }
                }
            }
        }

        a(Integer num, String str) {
            this.f45392a = num;
            this.f45393b = str;
        }

        public void run() {
            Integer num = this.f45392a;
            int intValue = num != null ? num.intValue() : 23;
            try {
                e unused = c.this.f45384a = new e();
                c.this.f45384a.h(this.f45393b, intValue);
                c cVar = c.this;
                InputStream unused2 = cVar.f45385b = cVar.f45384a.T0();
                c cVar2 = c.this;
                OutputStream unused3 = cVar2.f45386c = cVar2.f45384a.V0();
                boolean unused4 = c.this.f45388e = true;
                Thread unused5 = c.this.f45389f = new Thread(new C0394a());
                c.this.f45389f.start();
                Thread unused6 = c.this.f45390g = new Thread(new b());
                c.this.f45390g.start();
            } catch (Exception e10) {
                e10.printStackTrace();
                c.this.v(true);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            c.this.p();
            if (c.this.f45389f != null && c.this.f45389f.isAlive()) {
                c.this.f45389f.interrupt();
            }
            if (c.this.f45390g != null && c.this.f45390g.isAlive()) {
                c.this.f45390g.interrupt();
            }
            boolean unused = c.this.f45388e = false;
        }
    }

    private c() {
    }

    /* access modifiers changed from: private */
    public void p() {
        try {
            InputStream inputStream = this.f45385b;
            if (inputStream != null) {
                inputStream.close();
                this.f45385b = null;
            }
            OutputStream outputStream = this.f45386c;
            if (outputStream != null) {
                outputStream.close();
                this.f45386c = null;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public static c s() {
        if (f45383i == null) {
            synchronized (c.class) {
                if (f45383i == null) {
                    c cVar = new c();
                    return cVar;
                }
            }
        }
        return f45383i;
    }

    /* access modifiers changed from: private */
    public void u() {
        int read;
        try {
            byte[] bArr = new byte[1024];
            this.f45388e = this.f45384a.J();
            if (!this.f45388e) {
                v(true);
                return;
            }
            InputStream inputStream = this.f45385b;
            if (inputStream != null && (read = inputStream.read(bArr)) >= 0) {
                x(("" + new String(bArr, 0, read)).replace(d.f35633e, d.f35634f).replace("\u0000", ""));
            }
        } catch (IOException e10) {
            e10.printStackTrace();
            v(true);
        }
    }

    /* access modifiers changed from: private */
    public void v(boolean z10) {
        RNOperationModulePromiseData rNOperationModulePromiseData = new RNOperationModulePromiseData();
        rNOperationModulePromiseData.setMessage(z10 ? "ConnectError" : "Connecting");
        this.f45391h.n(rNOperationModulePromiseData);
    }

    private void x(String str) {
        RNOperationModulePromiseData rNOperationModulePromiseData = new RNOperationModulePromiseData();
        rNOperationModulePromiseData.setMessage(str);
        this.f45391h.n(rNOperationModulePromiseData);
    }

    public void q(String str, Integer num) {
        new Thread(new a(num, str)).start();
    }

    public void r() {
        new Thread(new b()).start();
    }

    public f0<RNOperationModulePromiseData> t() {
        return this.f45391h;
    }

    public void w(boolean z10, String str) {
        if (z10) {
            str = d.f35632d[Integer.valueOf(str).intValue()];
        }
        this.f45387d.a(str);
    }
}
