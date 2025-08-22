package okhttp3.internal.platform;

import com.tplink.tpm5.component.more.dslsetting.view.DSLSettingDialogFragment;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;
import okhttp3.internal.c;

class i extends k {

    /* renamed from: e  reason: collision with root package name */
    private final Method f93947e;

    /* renamed from: f  reason: collision with root package name */
    private final Method f93948f;

    /* renamed from: g  reason: collision with root package name */
    private final Method f93949g;

    /* renamed from: h  reason: collision with root package name */
    private final Class<?> f93950h;

    /* renamed from: i  reason: collision with root package name */
    private final Class<?> f93951i;

    private static class a implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f93952a;

        /* renamed from: b  reason: collision with root package name */
        boolean f93953b;

        /* renamed from: c  reason: collision with root package name */
        String f93954c;

        a(List<String> list) {
            this.f93952a = list;
        }

        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2;
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = c.f93483b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f93953b = true;
                return null;
            } else if (name.equals("protocols") && objArr.length == 0) {
                return this.f93952a;
            } else {
                if ((name.equals("selectProtocol") || name.equals(DSLSettingDialogFragment.f62628y2)) && String.class == returnType && objArr.length == 1) {
                    Object obj3 = objArr[0];
                    if (obj3 instanceof List) {
                        List list = (List) obj3;
                        int size = list.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size) {
                                obj2 = this.f93952a.get(0);
                                break;
                            } else if (this.f93952a.contains(list.get(i10))) {
                                obj2 = list.get(i10);
                                break;
                            } else {
                                i10++;
                            }
                        }
                        String str = (String) obj2;
                        this.f93954c = str;
                        return str;
                    }
                }
                if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                }
                this.f93954c = (String) objArr[0];
                return null;
            }
        }
    }

    i(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f93947e = method;
        this.f93948f = method2;
        this.f93949g = method3;
        this.f93950h = cls;
        this.f93951i = cls2;
    }

    public static k y() {
        Class<SSLSocket> cls = SSLSocket.class;
        try {
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN" + "$Provider");
            Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN" + "$ClientProvider");
            Class<?> cls5 = Class.forName("org.eclipse.jetty.alpn.ALPN" + "$ServerProvider");
            Method method = cls2.getMethod("put", new Class[]{cls, cls3});
            return new i(method, cls2.getMethod("get", new Class[]{cls}), cls2.getMethod("remove", new Class[]{cls}), cls4, cls5);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    public void a(SSLSocket sSLSocket) {
        try {
            this.f93949g.invoke((Object) null, new Object[]{sSLSocket});
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw c.b("unable to remove alpn", e10);
        }
    }

    public void h(SSLSocket sSLSocket, String str, List<Protocol> list) {
        List<String> b10 = k.b(list);
        try {
            Object newProxyInstance = Proxy.newProxyInstance(k.class.getClassLoader(), new Class[]{this.f93950h, this.f93951i}, new a(b10));
            this.f93947e.invoke((Object) null, new Object[]{sSLSocket, newProxyInstance});
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw c.b("unable to set alpn", e10);
        }
    }

    @Nullable
    public String p(SSLSocket sSLSocket) {
        try {
            a aVar = (a) Proxy.getInvocationHandler(this.f93948f.invoke((Object) null, new Object[]{sSLSocket}));
            boolean z10 = aVar.f93953b;
            if (!z10 && aVar.f93954c == null) {
                k.m().u(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            } else if (z10) {
                return null;
            } else {
                return aVar.f93954c;
            }
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw c.b("unable to get selected protocol", e10);
        }
    }
}
