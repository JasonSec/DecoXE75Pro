package com.tplink.base.util.wireless;

import android.content.Context;
import android.os.AsyncTask;
import com.tplink.base.entity.wireless.wirelessdata.SpeedData;
import com.tplink.base.util.speed.m;
import com.tplink.base.util.speed.o;
import com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executors;

public class t {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Context f45833a;

    /* renamed from: b  reason: collision with root package name */
    private b f45834b = null;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public c f45835c = null;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public List<Float> f45836d = Collections.synchronizedList(new ArrayList());
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public List<Float> f45837e = Collections.synchronizedList(new ArrayList());
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f45838f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f45839g;

    private class b extends AsyncTask<ConnectionIpInfoResult, Integer, Boolean> {

        class a implements o {
            a() {
            }

            public void a(float f10) {
                if (f10 > 0.0f) {
                    t.this.f45837e.add(Float.valueOf(f10));
                    if (t.this.f45835c != null) {
                        t.this.f45835c.c(f10);
                    }
                }
            }

            public void b(float f10) {
                if (f10 > 0.0f) {
                    t.this.f45836d.add(Float.valueOf(f10));
                    if (t.this.f45835c != null) {
                        t.this.f45835c.b(f10);
                    }
                }
            }

            public void c() {
                boolean unused = t.this.f45839g = true;
                boolean unused2 = t.this.f45838f = true;
            }

            public void d() {
                if (t.this.f45835c != null) {
                    c h10 = t.this.f45835c;
                    b bVar = b.this;
                    h10.d(bVar.c(t.this.f45837e), true);
                }
            }

            public void onError(String str) {
                boolean unused = t.this.f45839g = false;
                boolean unused2 = t.this.f45838f = true;
            }
        }

        private b() {
        }

        /* access modifiers changed from: private */
        public float c(List<Float> list) {
            int i10;
            float f10;
            if (list == null || list.size() == 0) {
                return 0.0f;
            }
            synchronized (list) {
                int size = list.size() - 1;
                i10 = 0;
                f10 = 0.0f;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    f10 += list.get(size).floatValue();
                    i10++;
                    if (i10 >= 5) {
                        break;
                    }
                    size--;
                }
            }
            if (i10 == 0) {
                return 0.0f;
            }
            return f10 / ((float) i10);
        }

        /* access modifiers changed from: protected */
        /* renamed from: b */
        public Boolean doInBackground(ConnectionIpInfoResult... connectionIpInfoResultArr) {
            SpeedData speedData;
            try {
                m.v(t.this.f45833a, connectionIpInfoResultArr[0], 1000, 20, new a());
                long currentTimeMillis = System.currentTimeMillis();
                while (!t.this.f45838f) {
                    Thread.sleep(1000);
                    if (System.currentTimeMillis() - currentTimeMillis >= 40000) {
                        boolean unused = t.this.f45839g = false;
                        boolean unused2 = t.this.f45838f = true;
                    }
                }
                if (t.this.f45835c != null) {
                    speedData = new SpeedData();
                    speedData.downSpeed = c(t.this.f45837e);
                    float c10 = c(t.this.f45836d);
                    speedData.upSpeed = c10;
                    if (speedData.downSpeed > 0.0f || c10 > 0.0f) {
                        boolean unused3 = t.this.f45839g = true;
                    } else {
                        boolean unused4 = t.this.f45839g = false;
                    }
                    t.this.f45835c.a(speedData, t.this.f45839g);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                if (t.this.f45835c != null) {
                    speedData = new SpeedData();
                    speedData.downSpeed = c(t.this.f45837e);
                    float c11 = c(t.this.f45836d);
                    speedData.upSpeed = c11;
                    if (speedData.downSpeed > 0.0f || c11 > 0.0f) {
                        boolean unused5 = t.this.f45839g = true;
                    } else {
                        boolean unused6 = t.this.f45839g = false;
                    }
                }
            } catch (Throwable th2) {
                if (t.this.f45835c != null) {
                    SpeedData speedData2 = new SpeedData();
                    speedData2.downSpeed = c(t.this.f45837e);
                    float c12 = c(t.this.f45836d);
                    speedData2.upSpeed = c12;
                    if (speedData2.downSpeed > 0.0f || c12 > 0.0f) {
                        boolean unused7 = t.this.f45839g = true;
                    } else {
                        boolean unused8 = t.this.f45839g = false;
                    }
                    t.this.f45835c.a(speedData2, t.this.f45839g);
                }
                m.h0();
                throw th2;
            }
            m.h0();
            return Boolean.TRUE;
        }

        /* access modifiers changed from: protected */
        public void onCancelled() {
            super.onCancelled();
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            super.onPreExecute();
            boolean unused = t.this.f45838f = false;
            boolean unused2 = t.this.f45839g = false;
            t.this.f45836d.clear();
            t.this.f45837e.clear();
        }
    }

    public interface c {
        void a(SpeedData speedData, boolean z10);

        void b(float f10);

        void c(float f10);

        void d(float f10, boolean z10);
    }

    public t(Context context) {
        this.f45833a = context;
    }

    public void i(c cVar) {
        this.f45835c = cVar;
    }

    public void j(ConnectionIpInfoResult connectionIpInfoResult) {
        if (this.f45834b == null) {
            this.f45834b = new b();
        }
        this.f45834b.executeOnExecutor(Executors.newCachedThreadPool(), new ConnectionIpInfoResult[]{connectionIpInfoResult});
    }

    public void k() {
        this.f45835c = null;
        b bVar = this.f45834b;
        if (bVar != null) {
            this.f45838f = true;
            bVar.cancel(true);
            this.f45834b = null;
        }
        m.h0();
    }
}
