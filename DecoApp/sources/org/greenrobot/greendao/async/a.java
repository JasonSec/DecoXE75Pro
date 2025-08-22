package org.greenrobot.greendao.async;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.d;
import org.greenrobot.greendao.query.j;

class a implements Runnable, Handler.Callback {

    /* renamed from: k  reason: collision with root package name */
    private static ExecutorService f102658k = Executors.newCachedThreadPool();

    /* renamed from: a  reason: collision with root package name */
    private final BlockingQueue<AsyncOperation> f102659a = new LinkedBlockingQueue();

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f102660b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f102661c = 50;

    /* renamed from: d  reason: collision with root package name */
    private volatile b f102662d;

    /* renamed from: e  reason: collision with root package name */
    private volatile b f102663e;

    /* renamed from: f  reason: collision with root package name */
    private volatile int f102664f = 50;

    /* renamed from: g  reason: collision with root package name */
    private int f102665g;

    /* renamed from: h  reason: collision with root package name */
    private int f102666h;

    /* renamed from: i  reason: collision with root package name */
    private Handler f102667i;

    /* renamed from: j  reason: collision with root package name */
    private int f102668j;

    /* renamed from: org.greenrobot.greendao.async.a$a  reason: collision with other inner class name */
    static /* synthetic */ class C0698a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f102669a;

        /* JADX WARNING: Can't wrap try/catch for region: R(44:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|(3:43|44|46)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(46:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|46) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00d8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00e4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00f0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00fc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                org.greenrobot.greendao.async.AsyncOperation$OperationType[] r0 = org.greenrobot.greendao.async.AsyncOperation.OperationType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f102669a = r0
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.Delete     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x001d }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.DeleteInTxIterable     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x0028 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.DeleteInTxArray     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x0033 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.Insert     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x003e }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertInTxIterable     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x0049 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertInTxArray     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x0054 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertOrReplace     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x0060 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertOrReplaceInTxIterable     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x006c }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertOrReplaceInTxArray     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x0078 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.Update     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x0084 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.UpdateInTxIterable     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x0090 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.UpdateInTxArray     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x009c }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.TransactionRunnable     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.TransactionCallable     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.QueryList     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.QueryUnique     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x00cc }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.DeleteByKey     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.DeleteAll     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.Load     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.LoadAll     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x00fc }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.Count     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = f102669a     // Catch:{ NoSuchFieldError -> 0x0108 }
                org.greenrobot.greendao.async.AsyncOperation$OperationType r1 = org.greenrobot.greendao.async.AsyncOperation.OperationType.Refresh     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.async.a.C0698a.<clinit>():void");
        }
    }

    a() {
    }

    private void b(AsyncOperation asyncOperation) {
        Object n10;
        asyncOperation.f102650f = System.currentTimeMillis();
        try {
            switch (C0698a.f102669a[asyncOperation.f102645a.ordinal()]) {
                case 1:
                    asyncOperation.f102646b.delete(asyncOperation.f102648d);
                    break;
                case 2:
                    asyncOperation.f102646b.deleteInTx((Iterable) asyncOperation.f102648d);
                    break;
                case 3:
                    asyncOperation.f102646b.deleteInTx((T[]) (Object[]) asyncOperation.f102648d);
                    break;
                case 4:
                    asyncOperation.f102646b.insert(asyncOperation.f102648d);
                    break;
                case 5:
                    asyncOperation.f102646b.insertInTx((Iterable) asyncOperation.f102648d);
                    break;
                case 6:
                    asyncOperation.f102646b.insertInTx((T[]) (Object[]) asyncOperation.f102648d);
                    break;
                case 7:
                    asyncOperation.f102646b.insertOrReplace(asyncOperation.f102648d);
                    break;
                case 8:
                    asyncOperation.f102646b.insertOrReplaceInTx((Iterable) asyncOperation.f102648d);
                    break;
                case 9:
                    asyncOperation.f102646b.insertOrReplaceInTx((T[]) (Object[]) asyncOperation.f102648d);
                    break;
                case 10:
                    asyncOperation.f102646b.update(asyncOperation.f102648d);
                    break;
                case 11:
                    asyncOperation.f102646b.updateInTx((Iterable) asyncOperation.f102648d);
                    break;
                case 12:
                    asyncOperation.f102646b.updateInTx((T[]) (Object[]) asyncOperation.f102648d);
                    break;
                case 13:
                    e(asyncOperation);
                    break;
                case 14:
                    d(asyncOperation);
                    break;
                case 15:
                    n10 = ((j) asyncOperation.f102648d).l().n();
                    break;
                case 16:
                    n10 = ((j) asyncOperation.f102648d).l().u();
                    break;
                case 17:
                    asyncOperation.f102646b.deleteByKey(asyncOperation.f102648d);
                    break;
                case 18:
                    asyncOperation.f102646b.deleteAll();
                    break;
                case 19:
                    n10 = asyncOperation.f102646b.load(asyncOperation.f102648d);
                    break;
                case 20:
                    n10 = asyncOperation.f102646b.loadAll();
                    break;
                case 21:
                    n10 = Long.valueOf(asyncOperation.f102646b.count());
                    break;
                case 22:
                    asyncOperation.f102646b.refresh(asyncOperation.f102648d);
                    break;
                default:
                    throw new DaoException("Unsupported operation: " + asyncOperation.f102645a);
            }
            asyncOperation.f102655k = n10;
        } catch (Throwable th2) {
            asyncOperation.f102653i = th2;
        }
        asyncOperation.f102651g = System.currentTimeMillis();
    }

    private void c(AsyncOperation asyncOperation) {
        b(asyncOperation);
        j(asyncOperation);
    }

    private void d(AsyncOperation asyncOperation) throws Exception {
        org.greenrobot.greendao.database.a b10 = asyncOperation.b();
        b10.beginTransaction();
        try {
            asyncOperation.f102655k = ((Callable) asyncOperation.f102648d).call();
            b10.setTransactionSuccessful();
        } finally {
            b10.endTransaction();
        }
    }

    private void e(AsyncOperation asyncOperation) {
        org.greenrobot.greendao.database.a b10 = asyncOperation.b();
        b10.beginTransaction();
        try {
            ((Runnable) asyncOperation.f102648d).run();
            b10.setTransactionSuccessful();
        } finally {
            b10.endTransaction();
        }
    }

    private void j(AsyncOperation asyncOperation) {
        asyncOperation.r();
        b bVar = this.f102662d;
        if (bVar != null) {
            bVar.a(asyncOperation);
        }
        if (this.f102663e != null) {
            if (this.f102667i == null) {
                this.f102667i = new Handler(Looper.getMainLooper(), this);
            }
            this.f102667i.sendMessage(this.f102667i.obtainMessage(1, asyncOperation));
        }
        synchronized (this) {
            int i10 = this.f102666h + 1;
            this.f102666h = i10;
            if (i10 == this.f102665g) {
                notifyAll();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0063, code lost:
        r5 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void l(org.greenrobot.greendao.async.AsyncOperation r8, org.greenrobot.greendao.async.AsyncOperation r9) {
        /*
            r7 = this;
            java.lang.String r0 = "Async transaction could not be ended, success so far was: "
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.add(r8)
            r1.add(r9)
            org.greenrobot.greendao.database.a r8 = r8.b()
            r8.beginTransaction()
            r9 = 0
            r2 = r9
        L_0x0016:
            int r3 = r1.size()     // Catch:{ all -> 0x00b5 }
            if (r2 >= r3) goto L_0x0063
            java.lang.Object r3 = r1.get(r2)     // Catch:{ all -> 0x00b5 }
            org.greenrobot.greendao.async.AsyncOperation r3 = (org.greenrobot.greendao.async.AsyncOperation) r3     // Catch:{ all -> 0x00b5 }
            r7.b(r3)     // Catch:{ all -> 0x00b5 }
            boolean r4 = r3.n()     // Catch:{ all -> 0x00b5 }
            if (r4 == 0) goto L_0x002c
            goto L_0x0063
        L_0x002c:
            int r4 = r1.size()     // Catch:{ all -> 0x00b5 }
            r5 = 1
            int r4 = r4 - r5
            if (r2 != r4) goto L_0x0060
            java.util.concurrent.BlockingQueue<org.greenrobot.greendao.async.AsyncOperation> r4 = r7.f102659a     // Catch:{ all -> 0x00b5 }
            java.lang.Object r4 = r4.peek()     // Catch:{ all -> 0x00b5 }
            org.greenrobot.greendao.async.AsyncOperation r4 = (org.greenrobot.greendao.async.AsyncOperation) r4     // Catch:{ all -> 0x00b5 }
            int r6 = r7.f102661c     // Catch:{ all -> 0x00b5 }
            if (r2 >= r6) goto L_0x005c
            boolean r3 = r3.p(r4)     // Catch:{ all -> 0x00b5 }
            if (r3 == 0) goto L_0x005c
            java.util.concurrent.BlockingQueue<org.greenrobot.greendao.async.AsyncOperation> r3 = r7.f102659a     // Catch:{ all -> 0x00b5 }
            java.lang.Object r3 = r3.remove()     // Catch:{ all -> 0x00b5 }
            org.greenrobot.greendao.async.AsyncOperation r3 = (org.greenrobot.greendao.async.AsyncOperation) r3     // Catch:{ all -> 0x00b5 }
            if (r3 != r4) goto L_0x0054
            r1.add(r3)     // Catch:{ all -> 0x00b5 }
            goto L_0x0060
        L_0x0054:
            org.greenrobot.greendao.DaoException r1 = new org.greenrobot.greendao.DaoException     // Catch:{ all -> 0x00b5 }
            java.lang.String r2 = "Internal error: peeked op did not match removed op"
            r1.<init>((java.lang.String) r2)     // Catch:{ all -> 0x00b5 }
            throw r1     // Catch:{ all -> 0x00b5 }
        L_0x005c:
            r8.setTransactionSuccessful()     // Catch:{ all -> 0x00b5 }
            goto L_0x0064
        L_0x0060:
            int r2 = r2 + 1
            goto L_0x0016
        L_0x0063:
            r5 = r9
        L_0x0064:
            r8.endTransaction()     // Catch:{ RuntimeException -> 0x0069 }
            r9 = r5
            goto L_0x007c
        L_0x0069:
            r8 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            r2.append(r5)
            java.lang.String r0 = r2.toString()
            org.greenrobot.greendao.d.g(r0, r8)
        L_0x007c:
            if (r9 == 0) goto L_0x0098
            int r8 = r1.size()
            java.util.Iterator r9 = r1.iterator()
        L_0x0086:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L_0x00b4
            java.lang.Object r0 = r9.next()
            org.greenrobot.greendao.async.AsyncOperation r0 = (org.greenrobot.greendao.async.AsyncOperation) r0
            r0.f102656l = r8
            r7.j(r0)
            goto L_0x0086
        L_0x0098:
            java.lang.String r8 = "Reverted merged transaction because one of the operations failed. Executing operations one by one instead..."
            org.greenrobot.greendao.d.f(r8)
            java.util.Iterator r8 = r1.iterator()
        L_0x00a1:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x00b4
            java.lang.Object r9 = r8.next()
            org.greenrobot.greendao.async.AsyncOperation r9 = (org.greenrobot.greendao.async.AsyncOperation) r9
            r9.q()
            r7.c(r9)
            goto L_0x00a1
        L_0x00b4:
            return
        L_0x00b5:
            r1 = move-exception
            r8.endTransaction()     // Catch:{ RuntimeException -> 0x00ba }
            goto L_0x00cd
        L_0x00ba:
            r8 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            r2.append(r9)
            java.lang.String r9 = r2.toString()
            org.greenrobot.greendao.d.g(r9, r8)
        L_0x00cd:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.async.a.l(org.greenrobot.greendao.async.AsyncOperation, org.greenrobot.greendao.async.AsyncOperation):void");
    }

    public void a(AsyncOperation asyncOperation) {
        synchronized (this) {
            int i10 = this.f102668j + 1;
            this.f102668j = i10;
            asyncOperation.f102657m = i10;
            this.f102659a.add(asyncOperation);
            this.f102665g++;
            if (!this.f102660b) {
                this.f102660b = true;
                f102658k.execute(this);
            }
        }
    }

    public b f() {
        return this.f102662d;
    }

    public b g() {
        return this.f102663e;
    }

    public int h() {
        return this.f102661c;
    }

    public boolean handleMessage(Message message) {
        b bVar = this.f102663e;
        if (bVar == null) {
            return false;
        }
        bVar.a((AsyncOperation) message.obj);
        return false;
    }

    public int i() {
        return this.f102664f;
    }

    public synchronized boolean k() {
        return this.f102665g == this.f102666h;
    }

    public void m(b bVar) {
        this.f102662d = bVar;
    }

    public void n(b bVar) {
        this.f102663e = bVar;
    }

    public void o(int i10) {
        this.f102661c = i10;
    }

    public void p(int i10) {
        this.f102664f = i10;
    }

    public synchronized void q() {
        while (!k()) {
            try {
                wait();
            } catch (InterruptedException e10) {
                throw new DaoException("Interrupted while waiting for all operations to complete", e10);
            }
        }
    }

    public synchronized boolean r(int i10) {
        if (!k()) {
            try {
                wait((long) i10);
            } catch (InterruptedException e10) {
                throw new DaoException("Interrupted while waiting for all operations to complete", e10);
            }
        }
        return k();
    }

    public void run() {
        AsyncOperation poll;
        while (true) {
            try {
                AsyncOperation poll2 = this.f102659a.poll(1, TimeUnit.SECONDS);
                if (poll2 == null) {
                    synchronized (this) {
                        poll2 = this.f102659a.poll();
                        if (poll2 == null) {
                            this.f102660b = false;
                            this.f102660b = false;
                            return;
                        }
                    }
                }
                if (!poll2.o() || (poll = this.f102659a.poll((long) this.f102664f, TimeUnit.MILLISECONDS)) == null) {
                    c(poll2);
                } else if (poll2.p(poll)) {
                    l(poll2, poll);
                } else {
                    c(poll2);
                    c(poll);
                }
            } catch (InterruptedException e10) {
                try {
                    d.m(Thread.currentThread().getName() + " was interruppted", e10);
                    return;
                } finally {
                    this.f102660b = false;
                }
            }
        }
    }
}
