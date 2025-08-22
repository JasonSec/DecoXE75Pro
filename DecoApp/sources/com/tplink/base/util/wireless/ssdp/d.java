package com.tplink.base.util.wireless.ssdp;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public class d {
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final String f45812h = "d";

    /* renamed from: i  reason: collision with root package name */
    private static final int f45813i = 16;

    /* renamed from: j  reason: collision with root package name */
    private static final int f45814j = 16;

    /* renamed from: a  reason: collision with root package name */
    private WifiManager f45815a;

    /* renamed from: b  reason: collision with root package name */
    private WifiManager.MulticastLock f45816b = null;

    /* renamed from: c  reason: collision with root package name */
    private volatile c f45817c = null;

    /* renamed from: d  reason: collision with root package name */
    private b f45818d = null;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public ThreadPoolExecutor f45819e = null;

    /* renamed from: f  reason: collision with root package name */
    private boolean f45820f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f45821g;

    private class b extends AsyncTask<String, Integer, Boolean> {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public b f45822a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public c f45823b;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            long f45825a = System.currentTimeMillis();

            a() {
            }

            public void run() {
                while (!d.this.f45821g) {
                    if (System.currentTimeMillis() - this.f45825a >= 3000) {
                        try {
                            b.this.f45823b.c(b.this.f45822a.toString());
                            this.f45825a = System.currentTimeMillis();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                }
            }
        }

        /* renamed from: com.tplink.base.util.wireless.ssdp.d$b$b  reason: collision with other inner class name */
        class C0403b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f45827a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f45828b;

            C0403b(String str, String str2) {
                this.f45827a = str;
                this.f45828b = str2;
            }

            public void run() {
                d.this.j(this.f45827a, this.f45828b);
            }
        }

        class c implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f45830a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f45831b;

            c(String str, String str2) {
                this.f45830a = str;
                this.f45831b = str2;
            }

            public void run() {
                d.this.k(this.f45830a, this.f45831b);
            }
        }

        private b() {
            this.f45823b = null;
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x00ab, code lost:
            if (r5 != null) goto L_0x00b8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x00b6, code lost:
            if (r5 == null) goto L_0x00bb;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x00b8, code lost:
            r5.a();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x00bb, code lost:
            r4.f45824c.p();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x00c2, code lost:
            return java.lang.Boolean.TRUE;
         */
        /* renamed from: c */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Boolean doInBackground(java.lang.String... r5) {
            /*
                r4 = this;
                com.tplink.base.util.wireless.ssdp.c r5 = r4.f45823b     // Catch:{ Exception -> 0x00b0 }
                com.tplink.base.util.wireless.ssdp.b r0 = r4.f45822a     // Catch:{ Exception -> 0x00b0 }
                java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x00b0 }
                r5.c(r0)     // Catch:{ Exception -> 0x00b0 }
                java.lang.String r5 = com.tplink.base.util.wireless.ssdp.d.f45812h     // Catch:{ Exception -> 0x00b0 }
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00b0 }
                r0.<init>()     // Catch:{ Exception -> 0x00b0 }
                java.lang.String r1 = "要发送的消息为："
                r0.append(r1)     // Catch:{ Exception -> 0x00b0 }
                com.tplink.base.util.wireless.ssdp.b r1 = r4.f45822a     // Catch:{ Exception -> 0x00b0 }
                java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x00b0 }
                r0.append(r1)     // Catch:{ Exception -> 0x00b0 }
                java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x00b0 }
                td.a.l(r5, r0)     // Catch:{ Exception -> 0x00b0 }
                java.lang.Thread r5 = new java.lang.Thread     // Catch:{ Exception -> 0x00b0 }
                com.tplink.base.util.wireless.ssdp.d$b$a r0 = new com.tplink.base.util.wireless.ssdp.d$b$a     // Catch:{ Exception -> 0x00b0 }
                r0.<init>()     // Catch:{ Exception -> 0x00b0 }
                r5.<init>(r0)     // Catch:{ Exception -> 0x00b0 }
                r5.start()     // Catch:{ Exception -> 0x00b0 }
            L_0x0036:
                com.tplink.base.util.wireless.ssdp.d r5 = com.tplink.base.util.wireless.ssdp.d.this     // Catch:{ Exception -> 0x00b0 }
                boolean r5 = r5.f45821g     // Catch:{ Exception -> 0x00b0 }
                if (r5 != 0) goto L_0x00a9
                com.tplink.base.util.wireless.ssdp.c r5 = r4.f45823b     // Catch:{ Exception -> 0x00b0 }
                java.net.DatagramPacket r5 = r5.b()     // Catch:{ Exception -> 0x00b0 }
                java.lang.String r0 = new java.lang.String     // Catch:{ Exception -> 0x00b0 }
                byte[] r1 = r5.getData()     // Catch:{ Exception -> 0x00b0 }
                r0.<init>(r1)     // Catch:{ Exception -> 0x00b0 }
                java.lang.String r0 = r0.trim()     // Catch:{ Exception -> 0x00b0 }
                java.net.InetAddress r5 = r5.getAddress()     // Catch:{ Exception -> 0x00b0 }
                java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x00b0 }
                java.lang.String r5 = r5.trim()     // Catch:{ Exception -> 0x00b0 }
                java.lang.String r1 = "/"
                boolean r1 = r5.startsWith(r1)     // Catch:{ Exception -> 0x00b0 }
                if (r1 == 0) goto L_0x006a
                r1 = 1
                java.lang.String r5 = r5.substring(r1)     // Catch:{ Exception -> 0x00b0 }
            L_0x006a:
                com.tplink.base.util.wireless.ssdp.d r1 = com.tplink.base.util.wireless.ssdp.d.this     // Catch:{ Exception -> 0x00b0 }
                java.lang.String r1 = r1.i(r0, r5)     // Catch:{ Exception -> 0x00b0 }
                com.tplink.base.util.wireless.ssdp.d r2 = com.tplink.base.util.wireless.ssdp.d.this     // Catch:{ Exception -> 0x00b0 }
                java.util.concurrent.ThreadPoolExecutor r2 = r2.f45819e     // Catch:{ Exception -> 0x00b0 }
                if (r2 == 0) goto L_0x0086
                com.tplink.base.util.wireless.ssdp.d r2 = com.tplink.base.util.wireless.ssdp.d.this     // Catch:{ Exception -> 0x00b0 }
                java.util.concurrent.ThreadPoolExecutor r2 = r2.f45819e     // Catch:{ Exception -> 0x00b0 }
                com.tplink.base.util.wireless.ssdp.d$b$b r3 = new com.tplink.base.util.wireless.ssdp.d$b$b     // Catch:{ Exception -> 0x00b0 }
                r3.<init>(r5, r0)     // Catch:{ Exception -> 0x00b0 }
                r2.execute(r3)     // Catch:{ Exception -> 0x00b0 }
            L_0x0086:
                boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x00b0 }
                if (r0 != 0) goto L_0x0036
                boolean r0 = r4.isCancelled()     // Catch:{ Exception -> 0x00b0 }
                if (r0 != 0) goto L_0x0036
                com.tplink.base.util.wireless.ssdp.d r0 = com.tplink.base.util.wireless.ssdp.d.this     // Catch:{ Exception -> 0x00b0 }
                java.util.concurrent.ThreadPoolExecutor r0 = r0.f45819e     // Catch:{ Exception -> 0x00b0 }
                if (r0 == 0) goto L_0x0036
                com.tplink.base.util.wireless.ssdp.d r0 = com.tplink.base.util.wireless.ssdp.d.this     // Catch:{ Exception -> 0x00b0 }
                java.util.concurrent.ThreadPoolExecutor r0 = r0.f45819e     // Catch:{ Exception -> 0x00b0 }
                com.tplink.base.util.wireless.ssdp.d$b$c r2 = new com.tplink.base.util.wireless.ssdp.d$b$c     // Catch:{ Exception -> 0x00b0 }
                r2.<init>(r1, r5)     // Catch:{ Exception -> 0x00b0 }
                r0.execute(r2)     // Catch:{ Exception -> 0x00b0 }
                goto L_0x0036
            L_0x00a9:
                com.tplink.base.util.wireless.ssdp.c r5 = r4.f45823b
                if (r5 == 0) goto L_0x00bb
                goto L_0x00b8
            L_0x00ae:
                r5 = move-exception
                goto L_0x00c3
            L_0x00b0:
                r5 = move-exception
                r5.printStackTrace()     // Catch:{ all -> 0x00ae }
                com.tplink.base.util.wireless.ssdp.c r5 = r4.f45823b
                if (r5 == 0) goto L_0x00bb
            L_0x00b8:
                r5.a()
            L_0x00bb:
                com.tplink.base.util.wireless.ssdp.d r5 = com.tplink.base.util.wireless.ssdp.d.this
                r5.p()
                java.lang.Boolean r5 = java.lang.Boolean.TRUE
                return r5
            L_0x00c3:
                com.tplink.base.util.wireless.ssdp.c r0 = r4.f45823b
                if (r0 == 0) goto L_0x00ca
                r0.a()
            L_0x00ca:
                com.tplink.base.util.wireless.ssdp.d r0 = com.tplink.base.util.wireless.ssdp.d.this
                r0.p()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.ssdp.d.b.doInBackground(java.lang.String[]):java.lang.Boolean");
        }

        /* access modifiers changed from: protected */
        public void onCancelled() {
            super.onCancelled();
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            super.onPreExecute();
            this.f45822a = new b(a.f45803m);
            try {
                this.f45823b = new c();
            } catch (IOException e10) {
                e10.printStackTrace();
                d.this.p();
            }
        }
    }

    public interface c {
        void a(String str, String str2, String str3, String str4, String str5);
    }

    public d(Context context) {
        this.f45815a = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    private void g() {
        if (this.f45816b == null && this.f45820f) {
            WifiManager.MulticastLock createMulticastLock = this.f45815a.createMulticastLock("multicast.test");
            this.f45816b = createMulticastLock;
            createMulticastLock.setReferenceCounted(false);
            this.f45816b.acquire();
        }
    }

    private synchronized void h(String str, String str2, String str3, String str4, String str5) {
        if (this.f45817c != null) {
            this.f45817c.a(str, str2, str3, str4, str5);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r2 = r2.substring(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String i(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r3 = "LOCATION:"
            int r3 = r2.indexOf(r3)
            r0 = -1
            if (r3 == r0) goto L_0x001c
            java.lang.String r2 = r2.substring(r3)
            java.lang.String r3 = "\r\n"
            int r3 = r2.indexOf(r3)
            if (r3 == r0) goto L_0x001c
            r0 = 10
            java.lang.String r2 = r2.substring(r0, r3)
            goto L_0x001d
        L_0x001c:
            r2 = 0
        L_0x001d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.ssdp.d.i(java.lang.String, java.lang.String):java.lang.String");
    }

    /* access modifiers changed from: private */
    public void j(String str, String str2) {
        if (this.f45817c != null) {
            Matcher matcher = Pattern.compile("urn:schemas-upnp-org.*\\n").matcher(str2);
            String str3 = f45812h;
            Log.d(str3, "parse response " + str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2);
            try {
                if (matcher.find()) {
                    h(str, "", matcher.group(), "", "");
                    return;
                }
                h(str, "", "", "", "");
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* access modifiers changed from: private */
    public void k(String str, String str2) {
        String str3;
        if (!TextUtils.isEmpty(str)) {
            StringBuffer stringBuffer = new StringBuffer();
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setConnectTimeout(3000);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    stringBuffer.append(readLine);
                }
                bufferedReader.close();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            str3 = stringBuffer.toString();
        } else {
            str3 = "";
        }
        if (!TextUtils.isEmpty(str3)) {
            try {
                String str4 = f45812h;
                Log.d(str4, "ssdputil parseXML " + str3);
                XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
                newPullParser.setInput(new StringReader(str3));
                String str5 = "";
                String str6 = str5;
                String str7 = str6;
                String str8 = str7;
                for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if (TextUtils.isEmpty(str6) && "deviceType".equals(name)) {
                            str6 = newPullParser.nextText();
                        }
                        if (TextUtils.isEmpty(str5) && "friendlyName".equals(name)) {
                            str5 = newPullParser.nextText();
                        }
                        if (TextUtils.isEmpty(str7) && "modelName".equals(name)) {
                            str7 = newPullParser.nextText();
                        }
                        if (TextUtils.isDigitsOnly(str8) && "manufacturer".equals(name)) {
                            str8 = newPullParser.nextText();
                        }
                    }
                }
                if (this.f45817c != null && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                    String str9 = f45812h;
                    td.a.e(str9, "onDeviceDiscover" + str2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str5 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str6 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str7);
                    h(str2, str5, str6, str7, str8);
                }
            } catch (XmlPullParserException e11) {
                e11.printStackTrace();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
    }

    private void l() {
        WifiManager.MulticastLock multicastLock = this.f45816b;
        if (multicastLock != null) {
            multicastLock.release();
            this.f45816b = null;
        }
    }

    public void m(c cVar) {
        this.f45817c = cVar;
    }

    public void n(boolean z10) {
        this.f45820f = z10;
    }

    public void o() {
        if (this.f45818d == null) {
            this.f45821g = false;
            this.f45818d = new b();
        }
        g();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(16, 16, 1000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256));
        this.f45819e = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f45819e.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy());
        this.f45818d.executeOnExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 1, TimeUnit.SECONDS, new SynchronousQueue()), new String[0]);
    }

    public synchronized void p() {
        b bVar = this.f45818d;
        if (bVar != null) {
            this.f45821g = true;
            bVar.cancel(true);
            this.f45818d = null;
        }
        this.f45817c = null;
        ThreadPoolExecutor threadPoolExecutor = this.f45819e;
        if (threadPoolExecutor != null) {
            List<Runnable> shutdownNow = threadPoolExecutor.shutdownNow();
            for (int i10 = 0; i10 < shutdownNow.size(); i10++) {
                this.f45819e.remove(shutdownNow.get(i10));
            }
            this.f45819e = null;
        }
        l();
    }
}
