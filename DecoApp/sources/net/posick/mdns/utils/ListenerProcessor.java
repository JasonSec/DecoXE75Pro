package net.posick.mdns.utils;

import java.io.Closeable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.LinkedHashSet;
import java.util.Stack;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ListenerProcessor<T> implements Closeable {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final Logger f93201d = Logger.getLogger(ListenerProcessor.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final Class<T> f93202a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Object[] f93203b = new Object[0];

    /* renamed from: c  reason: collision with root package name */
    private T f93204c;

    public static class StopDispatchException extends Exception {
        private static final long serialVersionUID = 201401211841L;
    }

    protected static class a implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        ListenerProcessor<?> f93205a;

        protected a(ListenerProcessor<?> listenerProcessor) {
            this.f93205a = listenerProcessor;
        }

        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            Object[] a10 = this.f93205a.f93203b;
            int length = a10.length;
            int i10 = 0;
            while (i10 < length) {
                try {
                    method.invoke(a10[i10], objArr);
                    i10++;
                } catch (IllegalArgumentException e10) {
                    ListenerProcessor.f93201d.log(Level.WARNING, e10.getMessage(), e10);
                    throw e10;
                } catch (IllegalAccessException e11) {
                    ListenerProcessor.f93201d.log(Level.WARNING, e11.getMessage(), e11);
                    throw e11;
                } catch (InvocationTargetException e12) {
                    if (e12.getTargetException() instanceof StopDispatchException) {
                        return null;
                    }
                    ListenerProcessor.f93201d.log(Level.WARNING, e12.getTargetException().getMessage(), e12.getTargetException());
                    throw e12.getTargetException();
                } catch (Exception e13) {
                    ListenerProcessor.f93201d.log(Level.WARNING, e13.getMessage(), e13);
                    throw e13;
                }
            }
            return null;
        }
    }

    public ListenerProcessor(Class<T> cls) {
        this.f93202a = cls;
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("\"" + cls.getName() + "\" is not an interface.");
        }
    }

    protected static final Class<?>[] e(Class<?> cls) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Stack stack = new Stack();
        stack.push(cls);
        if (cls.isInterface()) {
            linkedHashSet.add(cls);
        }
        while (!stack.isEmpty()) {
            Class cls2 = (Class) stack.pop();
            Class[] interfaces = cls2.getInterfaces();
            if (interfaces != null && interfaces.length > 0) {
                for (Class cls3 : interfaces) {
                    if (linkedHashSet.add(cls3)) {
                        stack.push(cls3);
                    }
                }
            }
            Class superclass = cls2.getSuperclass();
            if (superclass != null) {
                if (superclass.isInterface()) {
                    linkedHashSet.add(superclass);
                }
                stack.push(superclass);
            }
        }
        return (Class[]) linkedHashSet.toArray(new Class[linkedHashSet.size()]);
    }

    public void close() {
        int i10 = 0;
        while (true) {
            Object[] objArr = this.f93203b;
            if (i10 < objArr.length) {
                objArr[i10] = null;
                i10++;
            } else {
                this.f93203b = new Object[0];
                return;
            }
        }
    }

    public T g() {
        if (this.f93204c == null) {
            this.f93204c = Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{this.f93202a}, new a(this));
        }
        return this.f93204c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003d, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized T h(T r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            if (r4 == 0) goto L_0x003c
            java.lang.Class<T> r0 = r3.f93202a     // Catch:{ all -> 0x0039 }
            java.lang.Class r1 = r4.getClass()     // Catch:{ all -> 0x0039 }
            boolean r0 = r0.isAssignableFrom(r1)     // Catch:{ all -> 0x0039 }
            if (r0 == 0) goto L_0x003c
            r0 = 0
        L_0x0010:
            java.lang.Object[] r1 = r3.f93203b     // Catch:{ all -> 0x0039 }
            int r2 = r1.length     // Catch:{ all -> 0x0039 }
            if (r0 >= r2) goto L_0x0029
            r1 = r1[r0]     // Catch:{ all -> 0x0039 }
            if (r1 == r4) goto L_0x0023
            boolean r1 = r1.equals(r4)     // Catch:{ all -> 0x0039 }
            if (r1 == 0) goto L_0x0020
            goto L_0x0023
        L_0x0020:
            int r0 = r0 + 1
            goto L_0x0010
        L_0x0023:
            java.lang.Object[] r4 = r3.f93203b     // Catch:{ all -> 0x0039 }
            r4 = r4[r0]     // Catch:{ all -> 0x0039 }
            monitor-exit(r3)
            return r4
        L_0x0029:
            int r0 = r1.length     // Catch:{ all -> 0x0039 }
            int r0 = r0 + 1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)     // Catch:{ all -> 0x0039 }
            int r1 = r0.length     // Catch:{ all -> 0x0039 }
            int r1 = r1 + -1
            r0[r1] = r4     // Catch:{ all -> 0x0039 }
            r3.f93203b = r0     // Catch:{ all -> 0x0039 }
            monitor-exit(r3)
            return r4
        L_0x0039:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        L_0x003c:
            monitor-exit(r3)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: net.posick.mdns.utils.ListenerProcessor.h(java.lang.Object):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0036, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized T j(T r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            if (r5 == 0) goto L_0x0035
            java.lang.Object[] r0 = r4.f93203b     // Catch:{ all -> 0x0032 }
            int r1 = r0.length     // Catch:{ all -> 0x0032 }
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)     // Catch:{ all -> 0x0032 }
            r1 = 0
        L_0x000b:
            int r2 = r0.length     // Catch:{ all -> 0x0032 }
            if (r1 >= r2) goto L_0x0035
            r2 = r0[r1]     // Catch:{ all -> 0x0032 }
            if (r2 == r5) goto L_0x001c
            boolean r2 = r2.equals(r5)     // Catch:{ all -> 0x0032 }
            if (r2 == 0) goto L_0x0019
            goto L_0x001c
        L_0x0019:
            int r1 = r1 + 1
            goto L_0x000b
        L_0x001c:
            r5 = r0[r1]     // Catch:{ all -> 0x0032 }
            int r2 = r1 + 1
            int r3 = r0.length     // Catch:{ all -> 0x0032 }
            int r3 = r3 - r1
            int r3 = r3 + -1
            java.lang.System.arraycopy(r0, r2, r0, r1, r3)     // Catch:{ all -> 0x0032 }
            int r1 = r0.length     // Catch:{ all -> 0x0032 }
            int r1 = r1 + -1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)     // Catch:{ all -> 0x0032 }
            r4.f93203b = r0     // Catch:{ all -> 0x0032 }
            monitor-exit(r4)
            return r5
        L_0x0032:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        L_0x0035:
            monitor-exit(r4)
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: net.posick.mdns.utils.ListenerProcessor.j(java.lang.Object):java.lang.Object");
    }
}
