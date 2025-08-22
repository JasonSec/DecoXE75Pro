package com.tplink.base.util.wireless.onvif.util;

import android.content.Context;
import ib.a;
import java.util.ArrayList;
import java.util.HashMap;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static String f45781a = "OnvifSdk";

    /* renamed from: b  reason: collision with root package name */
    private static HashMap<String, jb.a> f45782b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private static Context f45783c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static boolean f45784d;

    class a implements a.C0413a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a.b f45785a;

        a(a.b bVar) {
            this.f45785a = bVar;
        }

        public void a(ArrayList<jb.a> arrayList) {
            if (arrayList != null) {
                this.f45785a.a(arrayList);
                boolean unused = b.f45784d = false;
            }
        }
    }

    /* renamed from: com.tplink.base.util.wireless.onvif.util.b$b  reason: collision with other inner class name */
    class C0402b implements a.C0413a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a.C0413a f45786a;

        C0402b(a.C0413a aVar) {
            this.f45786a = aVar;
        }

        public void a(ArrayList<jb.a> arrayList) {
            this.f45786a.a(arrayList);
        }
    }

    private static void b(Context context, String str, a.C0413a aVar) {
        new ib.a(context, str, new C0402b(aVar)).start();
    }

    public static synchronized void c(Context context, String str, a.b bVar) {
        synchronized (b.class) {
            if (!f45784d) {
                f45784d = true;
                f45782b.clear();
                b(context, str, new a(bVar));
            }
        }
    }

    public static HashMap<String, jb.a> d() {
        return f45782b;
    }

    public static void e(Context context) {
        f45783c = context;
    }
}
