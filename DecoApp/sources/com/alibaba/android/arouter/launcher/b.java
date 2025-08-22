package com.alibaba.android.arouter.launcher;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.core.e;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.exception.InitException;
import com.alibaba.android.arouter.exception.NoRouteFoundException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.service.AutowiredService;
import com.alibaba.android.arouter.facade.service.DegradeService;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.service.PathReplaceService;
import com.alibaba.android.arouter.facade.service.PretreatmentService;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.utils.f;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.ThreadPoolExecutor;

final class b {

    /* renamed from: a  reason: collision with root package name */
    static ILogger f17287a = new com.alibaba.android.arouter.utils.c("ARouter::");

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f17288b = false;

    /* renamed from: c  reason: collision with root package name */
    private static volatile boolean f17289c = false;

    /* renamed from: d  reason: collision with root package name */
    private static volatile boolean f17290d = false;

    /* renamed from: e  reason: collision with root package name */
    private static volatile b f17291e = null;

    /* renamed from: f  reason: collision with root package name */
    private static volatile boolean f17292f = false;

    /* renamed from: g  reason: collision with root package name */
    private static volatile ThreadPoolExecutor f17293g = com.alibaba.android.arouter.thread.b.a();

    /* renamed from: h  reason: collision with root package name */
    private static Handler f17294h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static Context f17295i;

    /* renamed from: j  reason: collision with root package name */
    private static InterceptorService f17296j;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Postcard f17297a;

        a(Postcard postcard) {
            this.f17297a = postcard;
        }

        public void run() {
            Context b10 = b.f17295i;
            Toast.makeText(b10, "There's no route matched!\n Path = [" + this.f17297a.getPath() + "]\n Group = [" + this.f17297a.getGroup() + "]", 1).show();
        }
    }

    /* renamed from: com.alibaba.android.arouter.launcher.b$b  reason: collision with other inner class name */
    class C0195b implements InterceptorCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f17299a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ NavigationCallback f17300b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Postcard f17301c;

        C0195b(int i10, NavigationCallback navigationCallback, Postcard postcard) {
            this.f17299a = i10;
            this.f17300b = navigationCallback;
            this.f17301c = postcard;
        }

        public void onContinue(Postcard postcard) {
            Object unused = b.this.a(postcard, this.f17299a, this.f17300b);
        }

        public void onInterrupt(Throwable th2) {
            NavigationCallback navigationCallback = this.f17300b;
            if (navigationCallback != null) {
                navigationCallback.onInterrupt(this.f17301c);
            }
            ILogger iLogger = b.f17287a;
            iLogger.info("ARouter::", "Navigation failed, termination by interceptor : " + th2.getMessage());
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f17303a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f17304b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Intent f17305c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Postcard f17306d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ NavigationCallback f17307e;

        c(int i10, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
            this.f17303a = i10;
            this.f17304b = context;
            this.f17305c = intent;
            this.f17306d = postcard;
            this.f17307e = navigationCallback;
        }

        public void run() {
            b.this.C(this.f17303a, this.f17304b, this.f17305c, this.f17306d, this.f17307e);
        }
    }

    static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f17309a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|(3:13|14|16)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|16) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.alibaba.android.arouter.facade.enums.RouteType[] r0 = com.alibaba.android.arouter.facade.enums.RouteType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f17309a = r0
                com.alibaba.android.arouter.facade.enums.RouteType r1 = com.alibaba.android.arouter.facade.enums.RouteType.ACTIVITY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f17309a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.alibaba.android.arouter.facade.enums.RouteType r1 = com.alibaba.android.arouter.facade.enums.RouteType.PROVIDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f17309a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.alibaba.android.arouter.facade.enums.RouteType r1 = com.alibaba.android.arouter.facade.enums.RouteType.BOARDCAST     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f17309a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.alibaba.android.arouter.facade.enums.RouteType r1 = com.alibaba.android.arouter.facade.enums.RouteType.CONTENT_PROVIDER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f17309a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.alibaba.android.arouter.facade.enums.RouteType r1 = com.alibaba.android.arouter.facade.enums.RouteType.FRAGMENT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f17309a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.alibaba.android.arouter.facade.enums.RouteType r1 = com.alibaba.android.arouter.facade.enums.RouteType.METHOD     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f17309a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.alibaba.android.arouter.facade.enums.RouteType r1 = com.alibaba.android.arouter.facade.enums.RouteType.SERVICE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.arouter.launcher.b.d.<clinit>():void");
        }
    }

    private b() {
    }

    static synchronized void A(ThreadPoolExecutor threadPoolExecutor) {
        synchronized (b.class) {
            f17293g = threadPoolExecutor;
        }
    }

    static void B(ILogger iLogger) {
        if (iLogger != null) {
            f17287a = iLogger;
        }
    }

    /* access modifiers changed from: private */
    public void C(int i10, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
        if (i10 < 0) {
            ContextCompat.startActivity(context, intent, postcard.getOptionsBundle());
        } else if (context instanceof Activity) {
            androidx.core.app.b.s((Activity) context, intent, i10, postcard.getOptionsBundle());
        } else {
            f17287a.warning("ARouter::", "Must use [navigation(activity, ...)] to support [startActivityForResult]");
        }
        if (!(-1 == postcard.getEnterAnim() || -1 == postcard.getExitAnim() || !(context instanceof Activity))) {
            ((Activity) context).overridePendingTransition(postcard.getEnterAnim(), postcard.getExitAnim());
        }
        if (navigationCallback != null) {
            navigationCallback.onArrival(postcard);
        }
    }

    /* access modifiers changed from: private */
    public Object a(Postcard postcard, int i10, NavigationCallback navigationCallback) {
        Context context = postcard.getContext();
        int i11 = d.f17309a[postcard.getType().ordinal()];
        if (i11 == 1) {
            Intent intent = new Intent(context, postcard.getDestination());
            intent.putExtras(postcard.getExtras());
            int flags = postcard.getFlags();
            if (flags != 0) {
                intent.setFlags(flags);
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            String action = postcard.getAction();
            if (!f.d(action)) {
                intent.setAction(action);
            }
            z(new c(i10, context, intent, postcard, navigationCallback));
            return null;
        } else if (i11 == 2) {
            return postcard.getProvider();
        } else {
            if (i11 == 3 || i11 == 4 || i11 == 5) {
                try {
                    Object newInstance = postcard.getDestination().getConstructor(new Class[0]).newInstance(new Object[0]);
                    if (newInstance instanceof Fragment) {
                        ((Fragment) newInstance).setArguments(postcard.getExtras());
                    } else if (newInstance instanceof androidx.fragment.app.Fragment) {
                        ((androidx.fragment.app.Fragment) newInstance).setArguments(postcard.getExtras());
                    }
                    return newInstance;
                } catch (Exception e10) {
                    ILogger iLogger = f17287a;
                    iLogger.error("ARouter::", "Fetch fragment instance error, " + f.a(e10.getStackTrace()));
                }
            }
            return null;
        }
    }

    static void f() {
        f17296j = (InterceptorService) a.j().d("/arouter/service/interceptor").navigation();
    }

    @Deprecated
    static void g() {
        Log.i("ARouter::", "ARouter start attachBaseContext");
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke((Object) null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mInstrumentation");
            declaredField.setAccessible(true);
            declaredField.set(invoke, new com.alibaba.android.arouter.core.c());
            Log.i("ARouter::", "ARouter hook instrumentation success!");
        } catch (Exception e10) {
            Log.e("ARouter::", "ARouter hook instrumentation failed! [" + e10.getMessage() + "]");
        }
    }

    @Deprecated
    static boolean k() {
        return f17290d;
    }

    static boolean l() {
        return f17289c;
    }

    static synchronized void m() {
        synchronized (b.class) {
            if (l()) {
                f17292f = false;
                e.l();
                f17287a.info("ARouter::", "ARouter destroy success!");
            } else {
                f17287a.error("ARouter::", "Destroy can be used in debug mode only!");
            }
        }
    }

    @Deprecated
    static synchronized void n() {
        synchronized (b.class) {
            f17290d = true;
        }
    }

    private String o(String str) {
        if (f.d(str) || !str.startsWith(com.tplink.tpm5.component.more.wan.b.K)) {
            throw new HandlerException("ARouter::Extract the default group failed, the path must be start with '/' and contain more than 2 '/'!");
        }
        try {
            String substring = str.substring(1, str.indexOf(com.tplink.tpm5.component.more.wan.b.K, 1));
            if (!f.d(substring)) {
                return substring;
            }
            throw new HandlerException("ARouter::Extract the default group failed! There's nothing between 2 '/'!");
        } catch (Exception e10) {
            ILogger iLogger = f17287a;
            iLogger.warning("ARouter::", "Failed to extract default group! " + e10.getMessage());
            return null;
        }
    }

    protected static b p() {
        if (f17292f) {
            if (f17291e == null) {
                synchronized (b.class) {
                    if (f17291e == null) {
                        f17291e = new b();
                    }
                }
            }
            return f17291e;
        }
        throw new InitException("ARouterCore::Init::Invoke init(context) first!");
    }

    protected static synchronized boolean q(Application application) {
        synchronized (b.class) {
            f17295i = application;
            e.d(application, f17293g);
            f17287a.info("ARouter::", "ARouter init success!");
            f17292f = true;
            f17294h = new Handler(Looper.getMainLooper());
        }
        return true;
    }

    static void r(Object obj) {
        AutowiredService autowiredService = (AutowiredService) a.j().d("/arouter/service/autowired").navigation();
        if (autowiredService != null) {
            autowiredService.autowire(obj);
        }
    }

    static boolean s() {
        return f17288b;
    }

    static synchronized void t() {
        synchronized (b.class) {
            f17288b = true;
            f17287a.info("ARouter::", "ARouter monitorMode on");
        }
    }

    static synchronized void w() {
        synchronized (b.class) {
            f17289c = true;
            f17287a.info("ARouter::", "ARouter openDebug");
        }
    }

    static synchronized void x() {
        synchronized (b.class) {
            f17287a.showLog(true);
            f17287a.info("ARouter::", "ARouter openLog");
        }
    }

    static synchronized void y() {
        synchronized (b.class) {
            f17287a.showStackTrace(true);
            f17287a.info("ARouter::", "ARouter printStackTrace");
        }
    }

    private void z(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            f17294h.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x001d A[Catch:{ Exception -> 0x0075 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean e(com.alibaba.android.arouter.facade.template.IRouteGroup r8) {
        /*
            r7 = this;
            java.lang.String r0 = "ARouter::"
            r1 = 0
            if (r8 != 0) goto L_0x0006
            return r1
        L_0x0006:
            java.util.HashMap r2 = new java.util.HashMap     // Catch:{ Exception -> 0x0075 }
            r2.<init>()     // Catch:{ Exception -> 0x0075 }
            r8.loadInto(r2)     // Catch:{ Exception -> 0x0075 }
            java.util.Set r3 = r2.entrySet()     // Catch:{ Exception -> 0x0075 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ Exception -> 0x0075 }
            r4 = 0
        L_0x0017:
            boolean r5 = r3.hasNext()     // Catch:{ Exception -> 0x0075 }
            if (r5 == 0) goto L_0x0049
            java.lang.Object r5 = r3.next()     // Catch:{ Exception -> 0x0075 }
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch:{ Exception -> 0x0075 }
            java.lang.Object r6 = r5.getKey()     // Catch:{ Exception -> 0x0075 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x0075 }
            java.lang.String r6 = r7.o(r6)     // Catch:{ Exception -> 0x0075 }
            java.lang.Object r5 = r5.getValue()     // Catch:{ Exception -> 0x0075 }
            com.alibaba.android.arouter.facade.model.RouteMeta r5 = (com.alibaba.android.arouter.facade.model.RouteMeta) r5     // Catch:{ Exception -> 0x0075 }
            if (r4 != 0) goto L_0x0036
            r4 = r6
        L_0x0036:
            if (r4 == 0) goto L_0x0048
            boolean r6 = r4.equals(r6)     // Catch:{ Exception -> 0x0075 }
            if (r6 == 0) goto L_0x0048
            java.lang.String r5 = r5.getGroup()     // Catch:{ Exception -> 0x0075 }
            boolean r5 = r4.equals(r5)     // Catch:{ Exception -> 0x0075 }
            if (r5 != 0) goto L_0x0017
        L_0x0048:
            return r1
        L_0x0049:
            com.alibaba.android.arouter.core.e.a(r4, r8)     // Catch:{ Exception -> 0x0075 }
            com.alibaba.android.arouter.facade.template.ILogger r8 = f17287a     // Catch:{ Exception -> 0x0075 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0075 }
            r3.<init>()     // Catch:{ Exception -> 0x0075 }
            java.lang.String r5 = "Add route group ["
            r3.append(r5)     // Catch:{ Exception -> 0x0075 }
            r3.append(r4)     // Catch:{ Exception -> 0x0075 }
            java.lang.String r4 = "] finish, "
            r3.append(r4)     // Catch:{ Exception -> 0x0075 }
            int r2 = r2.size()     // Catch:{ Exception -> 0x0075 }
            r3.append(r2)     // Catch:{ Exception -> 0x0075 }
            java.lang.String r2 = " new route meta."
            r3.append(r2)     // Catch:{ Exception -> 0x0075 }
            java.lang.String r2 = r3.toString()     // Catch:{ Exception -> 0x0075 }
            r8.info(r0, r2)     // Catch:{ Exception -> 0x0075 }
            r8 = 1
            return r8
        L_0x0075:
            r8 = move-exception
            com.alibaba.android.arouter.facade.template.ILogger r2 = f17287a
            java.lang.String r3 = "Add route group dynamic exception!"
            r2.error(r0, r3, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.arouter.launcher.b.e(com.alibaba.android.arouter.facade.template.IRouteGroup):boolean");
    }

    /* access modifiers changed from: protected */
    public Postcard h(Uri uri) {
        if (uri == null || f.d(uri.toString())) {
            throw new HandlerException("ARouter::Parameter invalid!");
        }
        PathReplaceService pathReplaceService = (PathReplaceService) a.j().p(PathReplaceService.class);
        if (pathReplaceService != null) {
            uri = pathReplaceService.forUri(uri);
        }
        return new Postcard(uri.getPath(), o(uri.getPath()), uri, (Bundle) null);
    }

    /* access modifiers changed from: protected */
    public Postcard i(String str) {
        if (!f.d(str)) {
            PathReplaceService pathReplaceService = (PathReplaceService) a.j().p(PathReplaceService.class);
            if (pathReplaceService != null) {
                str = pathReplaceService.forString(str);
            }
            return j(str, o(str), Boolean.TRUE);
        }
        throw new HandlerException("ARouter::Parameter is invalid!");
    }

    /* access modifiers changed from: protected */
    public Postcard j(String str, String str2, Boolean bool) {
        PathReplaceService pathReplaceService;
        if (f.d(str) || f.d(str2)) {
            throw new HandlerException("ARouter::Parameter is invalid!");
        }
        if (!bool.booleanValue() && (pathReplaceService = (PathReplaceService) a.j().p(PathReplaceService.class)) != null) {
            str = pathReplaceService.forString(str);
        }
        return new Postcard(str, str2);
    }

    /* access modifiers changed from: protected */
    public Object u(Context context, Postcard postcard, int i10, NavigationCallback navigationCallback) {
        PretreatmentService pretreatmentService = (PretreatmentService) a.j().p(PretreatmentService.class);
        if (pretreatmentService != null && !pretreatmentService.onPretreatment(context, postcard)) {
            return null;
        }
        postcard.setContext(context == null ? f17295i : context);
        try {
            e.c(postcard);
            if (navigationCallback != null) {
                navigationCallback.onFound(postcard);
            }
            if (postcard.isGreenChannel()) {
                return a(postcard, i10, navigationCallback);
            }
            f17296j.doInterceptions(postcard, new C0195b(i10, navigationCallback, postcard));
            return null;
        } catch (NoRouteFoundException e10) {
            f17287a.warning("ARouter::", e10.getMessage());
            if (l()) {
                z(new a(postcard));
            }
            if (navigationCallback != null) {
                navigationCallback.onLost(postcard);
            } else {
                DegradeService degradeService = (DegradeService) a.j().p(DegradeService.class);
                if (degradeService != null) {
                    degradeService.onLost(context, postcard);
                }
            }
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public <T> T v(Class<? extends T> cls) {
        try {
            Postcard b10 = e.b(cls.getName());
            if (b10 == null) {
                b10 = e.b(cls.getSimpleName());
            }
            if (b10 == null) {
                return null;
            }
            b10.setContext(f17295i);
            e.c(b10);
            return b10.getProvider();
        } catch (NoRouteFoundException e10) {
            f17287a.warning("ARouter::", e10.getMessage());
            return null;
        }
    }
}
