package io.reactivex.internal.util;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.functions.a;
import java.io.Serializable;
import org.reactivestreams.p;
import org.reactivestreams.q;

public enum NotificationLite {
    COMPLETE;

    static final class DisposableNotification implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
        final b upstream;

        DisposableNotification(b bVar) {
            this.upstream = bVar;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.upstream + "]";
        }
    }

    static final class ErrorNotification implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;

        /* renamed from: e  reason: collision with root package name */
        final Throwable f90336e;

        ErrorNotification(Throwable th2) {
            this.f90336e = th2;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ErrorNotification) {
                return a.c(this.f90336e, ((ErrorNotification) obj).f90336e);
            }
            return false;
        }

        public int hashCode() {
            return this.f90336e.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f90336e + "]";
        }
    }

    static final class SubscriptionNotification implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
        final q upstream;

        SubscriptionNotification(q qVar) {
            this.upstream = qVar;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.upstream + "]";
        }
    }

    public static <T> boolean accept(Object obj, g0<? super T> g0Var) {
        if (obj == COMPLETE) {
            g0Var.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            g0Var.onError(((ErrorNotification) obj).f90336e);
            return true;
        } else {
            g0Var.onNext(obj);
            return false;
        }
    }

    public static <T> boolean accept(Object obj, p<? super T> pVar) {
        if (obj == COMPLETE) {
            pVar.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            pVar.onError(((ErrorNotification) obj).f90336e);
            return true;
        } else {
            pVar.onNext(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, g0<? super T> g0Var) {
        if (obj == COMPLETE) {
            g0Var.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            g0Var.onError(((ErrorNotification) obj).f90336e);
            return true;
        } else if (obj instanceof DisposableNotification) {
            g0Var.onSubscribe(((DisposableNotification) obj).upstream);
            return false;
        } else {
            g0Var.onNext(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, p<? super T> pVar) {
        if (obj == COMPLETE) {
            pVar.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            pVar.onError(((ErrorNotification) obj).f90336e);
            return true;
        } else if (obj instanceof SubscriptionNotification) {
            pVar.onSubscribe(((SubscriptionNotification) obj).upstream);
            return false;
        } else {
            pVar.onNext(obj);
            return false;
        }
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(b bVar) {
        return new DisposableNotification(bVar);
    }

    public static Object error(Throwable th2) {
        return new ErrorNotification(th2);
    }

    public static b getDisposable(Object obj) {
        return ((DisposableNotification) obj).upstream;
    }

    public static Throwable getError(Object obj) {
        return ((ErrorNotification) obj).f90336e;
    }

    public static q getSubscription(Object obj) {
        return ((SubscriptionNotification) obj).upstream;
    }

    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof DisposableNotification;
    }

    public static boolean isError(Object obj) {
        return obj instanceof ErrorNotification;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof SubscriptionNotification;
    }

    public static <T> Object next(T t10) {
        return t10;
    }

    public static Object subscription(q qVar) {
        return new SubscriptionNotification(qVar);
    }

    public String toString() {
        return "NotificationLite.Complete";
    }
}
