package org.junit.runner.notification;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.notification.RunListener;

public class a {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final List<RunListener> f103414a = new CopyOnWriteArrayList();

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f103415b = false;

    /* renamed from: org.junit.runner.notification.a$a  reason: collision with other inner class name */
    class C0724a extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Description f103416c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0724a(Description description) throws Exception {
            super(a.this);
            this.f103416c = description;
        }

        /* access modifiers changed from: protected */
        public void a(RunListener runListener) throws Exception {
            runListener.f(this.f103416c);
        }
    }

    class b extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Result f103418c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Result result) throws Exception {
            super(a.this);
            this.f103418c = result;
        }

        /* access modifiers changed from: protected */
        public void a(RunListener runListener) throws Exception {
            runListener.e(this.f103418c);
        }
    }

    class c extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Description f103420c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(Description description) throws Exception {
            super(a.this);
            this.f103420c = description;
        }

        /* access modifiers changed from: protected */
        public void a(RunListener runListener) throws Exception {
            runListener.g(this.f103420c);
        }
    }

    class d extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f103422c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(List list, List list2) throws Exception {
            super(list);
            this.f103422c = list2;
        }

        /* access modifiers changed from: protected */
        public void a(RunListener runListener) throws Exception {
            for (Failure b10 : this.f103422c) {
                runListener.b(b10);
            }
        }
    }

    class e extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Failure f103424c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(Failure failure) {
            super(a.this);
            this.f103424c = failure;
        }

        /* access modifiers changed from: protected */
        public void a(RunListener runListener) throws Exception {
            runListener.a(this.f103424c);
        }
    }

    class f extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Description f103426c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(Description description) throws Exception {
            super(a.this);
            this.f103426c = description;
        }

        /* access modifiers changed from: protected */
        public void a(RunListener runListener) throws Exception {
            runListener.d(this.f103426c);
        }
    }

    class g extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Description f103428c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(Description description) throws Exception {
            super(a.this);
            this.f103428c = description;
        }

        /* access modifiers changed from: protected */
        public void a(RunListener runListener) throws Exception {
            runListener.c(this.f103428c);
        }
    }

    private abstract class h {

        /* renamed from: a  reason: collision with root package name */
        private final List<RunListener> f103430a;

        h(a aVar) {
            this(aVar.f103414a);
        }

        h(List<RunListener> list) {
            this.f103430a = list;
        }

        /* access modifiers changed from: protected */
        public abstract void a(RunListener runListener) throws Exception;

        /* access modifiers changed from: package-private */
        public void b() {
            int size = this.f103430a.size();
            ArrayList arrayList = new ArrayList(size);
            ArrayList arrayList2 = new ArrayList(size);
            for (RunListener next : this.f103430a) {
                try {
                    a(next);
                    arrayList.add(next);
                } catch (Exception e10) {
                    arrayList2.add(new Failure(Description.TEST_MECHANISM, e10));
                }
            }
            a.this.g(arrayList, arrayList2);
        }
    }

    /* access modifiers changed from: private */
    public void g(List<RunListener> list, List<Failure> list2) {
        if (!list2.isEmpty()) {
            new d(list, list2).b();
        }
    }

    public void c(RunListener runListener) {
        if (runListener != null) {
            this.f103414a.add(0, o(runListener));
            return;
        }
        throw new NullPointerException("Cannot add a null listener");
    }

    public void d(RunListener runListener) {
        if (runListener != null) {
            this.f103414a.add(o(runListener));
            return;
        }
        throw new NullPointerException("Cannot add a null listener");
    }

    public void e(Failure failure) {
        new e(failure).b();
    }

    public void f(Failure failure) {
        g(this.f103414a, Arrays.asList(new Failure[]{failure}));
    }

    public void h(Description description) {
        new g(description).b();
    }

    public void i(Description description) {
        new f(description).b();
    }

    public void j(Result result) {
        new b(result).b();
    }

    public void k(Description description) {
        new C0724a(description).b();
    }

    public void l(Description description) throws StoppedByUserException {
        if (!this.f103415b) {
            new c(description).b();
            return;
        }
        throw new StoppedByUserException();
    }

    public void m() {
        this.f103415b = true;
    }

    public void n(RunListener runListener) {
        if (runListener != null) {
            this.f103414a.remove(o(runListener));
            return;
        }
        throw new NullPointerException("Cannot remove a null listener");
    }

    /* access modifiers changed from: package-private */
    public RunListener o(RunListener runListener) {
        return runListener.getClass().isAnnotationPresent(RunListener.ThreadSafe.class) ? runListener : new b(runListener, this);
    }
}
