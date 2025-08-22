package com.tplink.base.util.operator;

import androidx.lifecycle.f0;
import cb.d;
import com.jcraft.jsch.ChannelShell;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.UserInfo;
import com.tplink.base.entity.operator.RNOperationModulePromiseData;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class b {

    /* renamed from: k  reason: collision with root package name */
    private static b f45363k;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public JSch f45364a = null;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Session f45365b = null;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public ChannelShell f45366c = null;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public InputStream f45367d = null;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public OutputStream f45368e = null;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public volatile a f45369f = new a();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public volatile boolean f45370g = false;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public Thread f45371h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public Thread f45372i;

    /* renamed from: j  reason: collision with root package name */
    private f0<RNOperationModulePromiseData> f45373j = new f0<>();

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Integer f45374a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f45375b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f45376c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f45377d;

        /* renamed from: com.tplink.base.util.operator.b$a$a  reason: collision with other inner class name */
        class C0391a implements Runnable {
            C0391a() {
            }

            public void run() {
                while (b.this.f45370g) {
                    b.this.y();
                }
            }
        }

        /* renamed from: com.tplink.base.util.operator.b$a$b  reason: collision with other inner class name */
        class C0392b implements Runnable {
            C0392b() {
            }

            public void run() {
                String c10;
                while (b.this.f45370g) {
                    if (b.this.f45368e == null) {
                        b.this.z(false);
                        return;
                    } else if (!b.this.f45369f.b() && (c10 = b.this.f45369f.c()) != null) {
                        byte[] bytes = c10.getBytes();
                        try {
                            if (bytes.length > 0) {
                                b.this.f45368e.write(bytes, 0, bytes.length);
                                b.this.f45368e.flush();
                            }
                        } catch (IOException e10) {
                            e10.printStackTrace();
                            b.this.z(true);
                        }
                    }
                }
            }
        }

        a(Integer num, String str, String str2, String str3) {
            this.f45374a = num;
            this.f45375b = str;
            this.f45376c = str2;
            this.f45377d = str3;
        }

        public void run() {
            Integer num = this.f45374a;
            int intValue = num != null ? num.intValue() : 22;
            try {
                JSch unused = b.this.f45364a = new JSch();
                b bVar = b.this;
                Session unused2 = bVar.f45365b = bVar.f45364a.getSession(this.f45375b, this.f45376c, intValue);
                b.this.f45365b.setPassword(this.f45377d);
                b.this.f45365b.setUserInfo(new c(b.this, (a) null));
                b.this.f45365b.connect();
                b bVar2 = b.this;
                ChannelShell unused3 = bVar2.f45366c = (ChannelShell) bVar2.f45365b.openChannel("shell");
                b.this.f45366c.connect();
                b bVar3 = b.this;
                InputStream unused4 = bVar3.f45367d = bVar3.f45366c.getInputStream();
                b bVar4 = b.this;
                OutputStream unused5 = bVar4.f45368e = bVar4.f45366c.getOutputStream();
                boolean unused6 = b.this.f45370g = true;
                Thread unused7 = b.this.f45371h = new Thread(new C0391a());
                b.this.f45371h.start();
                Thread unused8 = b.this.f45372i = new Thread(new C0392b());
                b.this.f45372i.start();
            } catch (Exception e10) {
                e10.printStackTrace();
                b.this.z(true);
            }
        }
    }

    /* renamed from: com.tplink.base.util.operator.b$b  reason: collision with other inner class name */
    class C0393b implements Runnable {
        C0393b() {
        }

        public void run() {
            b.this.t();
            if (b.this.f45371h != null && b.this.f45371h.isAlive()) {
                b.this.f45371h.interrupt();
            }
            if (b.this.f45372i != null && b.this.f45372i.isAlive()) {
                b.this.f45372i.interrupt();
            }
            boolean unused = b.this.f45370g = false;
            if (b.this.f45366c != null) {
                b.this.f45366c.disconnect();
            }
            if (b.this.f45365b != null) {
                b.this.f45365b.disconnect();
            }
        }
    }

    private class c implements UserInfo {
        private c() {
        }

        /* synthetic */ c(b bVar, a aVar) {
            this();
        }

        public String getPassphrase() {
            return null;
        }

        public String getPassword() {
            return null;
        }

        public boolean promptPassphrase(String str) {
            return false;
        }

        public boolean promptPassword(String str) {
            return false;
        }

        public boolean promptYesNo(String str) {
            return true;
        }

        public void showMessage(String str) {
        }
    }

    private b() {
    }

    private void B(String str) {
        RNOperationModulePromiseData rNOperationModulePromiseData = new RNOperationModulePromiseData();
        rNOperationModulePromiseData.setMessage(str);
        this.f45373j.n(rNOperationModulePromiseData);
    }

    /* access modifiers changed from: private */
    public void t() {
        try {
            InputStream inputStream = this.f45367d;
            if (inputStream != null) {
                inputStream.close();
                this.f45367d = null;
            }
            OutputStream outputStream = this.f45368e;
            if (outputStream != null) {
                outputStream.close();
                this.f45368e = null;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public static b w() {
        if (f45363k == null) {
            synchronized (b.class) {
                if (f45363k == null) {
                    b bVar = new b();
                    return bVar;
                }
            }
        }
        return f45363k;
    }

    /* access modifiers changed from: private */
    public void y() {
        if (this.f45367d != null) {
            try {
                byte[] bArr = new byte[1024];
                this.f45370g = this.f45366c.isConnected();
                if (!this.f45370g) {
                    z(true);
                    return;
                }
                int read = this.f45367d.read(bArr);
                if (read >= 0) {
                    B(("" + new String(bArr, 0, read)).replace(d.f35633e, d.f35634f).replace("\u0000", ""));
                }
            } catch (IOException e10) {
                e10.printStackTrace();
                z(true);
            }
        }
    }

    /* access modifiers changed from: private */
    public void z(boolean z10) {
        RNOperationModulePromiseData rNOperationModulePromiseData = new RNOperationModulePromiseData();
        rNOperationModulePromiseData.setMessage(z10 ? "ConnectError" : "Connecting");
        this.f45373j.n(rNOperationModulePromiseData);
    }

    public void A(boolean z10, String str) {
        if (z10) {
            str = d.f35632d[Integer.valueOf(str).intValue()];
        }
        this.f45369f.a(str);
    }

    public void u(String str, Integer num, String str2, String str3) {
        new Thread(new a(num, str2, str, str3)).start();
    }

    public void v() {
        new Thread(new C0393b()).start();
    }

    public f0<RNOperationModulePromiseData> x() {
        return this.f45373j;
    }
}
