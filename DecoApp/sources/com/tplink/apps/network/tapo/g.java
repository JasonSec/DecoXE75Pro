package com.tplink.apps.network.tapo;

import android.text.TextUtils;
import com.tplink.apps.network.tapo.bean.common.IoTResult;
import com.tplink.apps.network.tapo.exception.IoTException;
import com.tplink.apps.network.tapo.exception.IoTTransportException;
import com.tplink.apps.network.tapo.transport.IoTAbstractTransport;
import com.tplink.apps.network.tapo.transport.IoTTransportBaseParams;
import com.tplink.apps.network.tapo.transport.ble.IoTBLETransport;
import com.tplink.apps.network.tapo.transport.ble.IoTBLETransportParams;
import com.tplink.apps.network.tapo.transport.http.IoTHTTPTransport;
import com.tplink.apps.network.tapo.transport.http.IoTHTTPTransportParams;
import com.tplink.apps.network.tapo.transport.klap.IotKLAPTransport;
import com.tplink.apps.network.tapo.transport.remote.IoTPassThroughTransport;
import com.tplink.apps.network.tapo.transport.remote.IoTPassThroughTransportParams;
import com.tplink.libtputility.id.a;
import com.tplink.tmp.client.e;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import io.reactivex.b0;
import io.reactivex.c0;
import io.reactivex.e0;
import io.reactivex.f0;
import io.reactivex.z;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import ol.o;
import ol.r;

public class g {

    /* renamed from: i  reason: collision with root package name */
    private static final int f44760i = 30;

    /* renamed from: a  reason: collision with root package name */
    private final String f44761a = g.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private IoTBLETransport f44762b;

    /* renamed from: c  reason: collision with root package name */
    private IoTHTTPTransport f44763c;

    /* renamed from: d  reason: collision with root package name */
    private IotKLAPTransport f44764d;

    /* renamed from: e  reason: collision with root package name */
    private IoTPassThroughTransport f44765e;

    /* renamed from: f  reason: collision with root package name */
    private final List<IoTCommandRemark> f44766f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final io.reactivex.subjects.c<Boolean> f44767g = io.reactivex.subjects.a.l().j();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public IoTAbstractTransport f44768h;

    class a implements ol.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f44769a;

        a(TPIoTRequest tPIoTRequest) {
            this.f44769a = tPIoTRequest;
        }

        public void run() throws Exception {
            g.this.D(String.valueOf(this.f44769a.getRequestID()));
        }
    }

    class b implements r<Throwable> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EnumIoTTransportType f44771a;

        b(EnumIoTTransportType enumIoTTransportType) {
            this.f44771a = enumIoTTransportType;
        }

        /* renamed from: a */
        public boolean test(Throwable th2) throws Exception {
            g gVar = g.this;
            return gVar.q(this.f44771a, gVar.f44768h);
        }
    }

    class c implements ol.g<Throwable> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f44773a;

        c(TPIoTRequest tPIoTRequest) {
            this.f44773a = tPIoTRequest;
        }

        /* renamed from: a */
        public void accept(Throwable th2) throws Exception {
            g.this.C(String.valueOf(this.f44773a.getRequestID()));
        }
    }

    class d implements ol.g<IoTResult<R>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f44775a;

        d(TPIoTRequest tPIoTRequest) {
            this.f44775a = tPIoTRequest;
        }

        /* renamed from: a */
        public void accept(IoTResult<R> ioTResult) throws Exception {
            g.this.C(String.valueOf(this.f44775a.getRequestID()));
        }
    }

    class e implements o<IoTAbstractTransport, e0<TPIoTResponse>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f44777a;

        e(TPIoTRequest tPIoTRequest) {
            this.f44777a = tPIoTRequest;
        }

        /* renamed from: a */
        public e0<TPIoTResponse> apply(IoTAbstractTransport ioTAbstractTransport) throws Exception {
            return ioTAbstractTransport.postRequest(this.f44777a);
        }
    }

    class f implements o<Boolean, IoTAbstractTransport> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EnumIoTTransportType f44779a;

        f(EnumIoTTransportType enumIoTTransportType) {
            this.f44779a = enumIoTTransportType;
        }

        /* renamed from: a */
        public IoTAbstractTransport apply(Boolean bool) throws Exception {
            IoTAbstractTransport i10 = g.this.E(this.f44779a);
            if (i10 != null) {
                IoTAbstractTransport unused = g.this.f44768h = i10;
                return i10;
            }
            throw new IoTTransportException(1000);
        }
    }

    /* renamed from: com.tplink.apps.network.tapo.g$g  reason: collision with other inner class name */
    class C0383g implements o<Boolean, e0<Boolean>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f44781a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f44782b;

        /* renamed from: com.tplink.apps.network.tapo.g$g$a */
        class a implements c0<Boolean> {
            a() {
            }

            public void subscribe(b0<Boolean> b0Var) throws Exception {
                C0383g gVar = C0383g.this;
                g gVar2 = g.this;
                String valueOf = String.valueOf(gVar.f44781a.getRequestID());
                C0383g gVar3 = C0383g.this;
                gVar2.B(valueOf, gVar3.f44782b, gVar3.f44781a.getMethod(), b0Var);
            }
        }

        C0383g(TPIoTRequest tPIoTRequest, String str) {
            this.f44781a = tPIoTRequest;
            this.f44782b = str;
        }

        /* renamed from: a */
        public e0<Boolean> apply(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                return z.create(new a());
            }
            throw new TPGeneralNetworkException(-1);
        }
    }

    class h implements ol.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f44785a;

        h(String str) {
            this.f44785a = str;
        }

        public void run() throws Exception {
            g.this.C(this.f44785a);
        }
    }

    static /* synthetic */ class i {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f44787a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.tplink.apps.network.tapo.EnumIoTTransportType[] r0 = com.tplink.apps.network.tapo.EnumIoTTransportType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f44787a = r0
                com.tplink.apps.network.tapo.EnumIoTTransportType r1 = com.tplink.apps.network.tapo.EnumIoTTransportType.KLAP     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f44787a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.network.tapo.EnumIoTTransportType r1 = com.tplink.apps.network.tapo.EnumIoTTransportType.HTTP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f44787a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.network.tapo.EnumIoTTransportType r1 = com.tplink.apps.network.tapo.EnumIoTTransportType.PASS_THROUGH     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f44787a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.network.tapo.EnumIoTTransportType r1 = com.tplink.apps.network.tapo.EnumIoTTransportType.BLE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tapo.g.i.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public void B(String str, String str2, String str3, b0<Boolean> b0Var) {
        if (b.f44699g.containsKey(str3)) {
            ArrayList<IoTCommandRemark> arrayList = new ArrayList<>();
            synchronized (this.f44766f) {
                boolean z10 = true;
                for (IoTCommandRemark next : this.f44766f) {
                    if (next.getMethod().equals(str3)) {
                        arrayList.add(next);
                    }
                    Map<String, String> map = b.f44701i;
                    if (map.containsKey(str3 + "" + next.getMethod())) {
                        z10 = false;
                    }
                }
                if (arrayList.size() > 0) {
                    this.f44766f.removeAll(arrayList);
                    for (IoTCommandRemark k10 : arrayList) {
                        k(k10);
                    }
                }
                IoTCommandRemark ioTCommandRemark = new IoTCommandRemark(str3, str2, b0Var, str);
                if (z10) {
                    this.f44766f.add(ioTCommandRemark);
                    b0Var.onNext(Boolean.TRUE);
                } else {
                    k(ioTCommandRemark);
                }
            }
            return;
        }
        ArrayList<IoTCommandRemark> arrayList2 = new ArrayList<>();
        synchronized (this.f44766f) {
            for (IoTCommandRemark next2 : this.f44766f) {
                Map<String, String> map2 = b.f44701i;
                if (!map2.containsKey(next2.getMethod() + "" + str3)) {
                    if (b.f44700h.containsKey(str3) && next2.getMethod().equals(str3)) {
                        if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(next2.getUniqueKey())) {
                            if (!TextUtils.isEmpty(str2) && str2.equals(next2.getUniqueKey())) {
                            }
                        }
                    }
                }
                arrayList2.add(next2);
            }
            if (arrayList2.size() > 0) {
                this.f44766f.removeAll(arrayList2);
                for (IoTCommandRemark k11 : arrayList2) {
                    k(k11);
                }
            }
            this.f44766f.add(new IoTCommandRemark(str3, str2, b0Var, str));
            b0Var.onNext(Boolean.TRUE);
        }
    }

    /* access modifiers changed from: private */
    public void C(String str) {
        IoTCommandRemark ioTCommandRemark;
        synchronized (this.f44766f) {
            Iterator<IoTCommandRemark> it2 = this.f44766f.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    ioTCommandRemark = null;
                    break;
                }
                ioTCommandRemark = it2.next();
                if (str.equals(ioTCommandRemark.getCommandUniqueKey())) {
                    break;
                }
            }
            if (ioTCommandRemark != null) {
                this.f44766f.remove(ioTCommandRemark);
                ioTCommandRemark.getEmitter().onComplete();
            }
        }
    }

    /* access modifiers changed from: private */
    public void D(String str) {
        io.reactivex.a.w().N0(io.reactivex.schedulers.b.d()).K0(new h(str));
    }

    /* access modifiers changed from: private */
    public IoTAbstractTransport E(EnumIoTTransportType enumIoTTransportType) {
        IotKLAPTransport iotKLAPTransport;
        if (enumIoTTransportType == null) {
            IoTHTTPTransport ioTHTTPTransport = this.f44763c;
            if (ioTHTTPTransport != null && ioTHTTPTransport.isAvailable()) {
                return this.f44763c;
            }
            IoTBLETransport ioTBLETransport = this.f44762b;
            if (ioTBLETransport != null && ioTBLETransport.isAvailable()) {
                return this.f44762b;
            }
            IoTPassThroughTransport ioTPassThroughTransport = this.f44765e;
            if (ioTPassThroughTransport != null && ioTPassThroughTransport.isAvailable()) {
                return this.f44765e;
            }
            IotKLAPTransport iotKLAPTransport2 = this.f44764d;
            if (iotKLAPTransport2 == null || !iotKLAPTransport2.isAvailable()) {
                return null;
            }
            return this.f44764d;
        } else if (enumIoTTransportType == EnumIoTTransportType.HTTP) {
            IoTHTTPTransport ioTHTTPTransport2 = this.f44763c;
            if (ioTHTTPTransport2 == null || !ioTHTTPTransport2.isAvailable()) {
                return null;
            }
            return this.f44763c;
        } else if (enumIoTTransportType == EnumIoTTransportType.PASS_THROUGH) {
            IoTPassThroughTransport ioTPassThroughTransport2 = this.f44765e;
            if (ioTPassThroughTransport2 == null || !ioTPassThroughTransport2.isAvailable()) {
                return null;
            }
            return this.f44765e;
        } else if (enumIoTTransportType == EnumIoTTransportType.BLE) {
            IoTBLETransport ioTBLETransport2 = this.f44762b;
            if (ioTBLETransport2 == null || !ioTBLETransport2.isAvailable()) {
                return null;
            }
            return this.f44762b;
        } else if (enumIoTTransportType != EnumIoTTransportType.KLAP || (iotKLAPTransport = this.f44764d) == null || !iotKLAPTransport.isAvailable()) {
            return null;
        } else {
            return this.f44764d;
        }
    }

    public static <T> f0<TPIoTResponse, IoTResult<T>> F(Class<T> cls) {
        return new f(cls);
    }

    private void G() {
        IoTBLETransport ioTBLETransport;
        io.reactivex.subjects.c<Boolean> cVar;
        Boolean bool;
        IoTHTTPTransport ioTHTTPTransport = this.f44763c;
        if ((ioTHTTPTransport == null || !ioTHTTPTransport.isAvailable()) && ((ioTBLETransport = this.f44762b) == null || !ioTBLETransport.isAvailable())) {
            IotKLAPTransport iotKLAPTransport = this.f44764d;
            if (iotKLAPTransport == null || !iotKLAPTransport.isAvailable()) {
                IoTPassThroughTransport ioTPassThroughTransport = this.f44765e;
                if (ioTPassThroughTransport == null || !ioTPassThroughTransport.isAvailable()) {
                    cVar = this.f44767g;
                    bool = Boolean.FALSE;
                    cVar.onNext(bool);
                }
            } else {
                td.a.e("TPIoTClient", "update available transport  : klap : true");
            }
        }
        cVar = this.f44767g;
        bool = Boolean.TRUE;
        cVar.onNext(bool);
    }

    private void k(IoTCommandRemark ioTCommandRemark) {
        if (ioTCommandRemark != null && ioTCommandRemark.getEmitter() != null) {
            ioTCommandRemark.getEmitter().onError(new IoTTransportException(1001));
        }
    }

    /* access modifiers changed from: private */
    public boolean q(EnumIoTTransportType enumIoTTransportType, IoTAbstractTransport ioTAbstractTransport) {
        IoTPassThroughTransport ioTPassThroughTransport;
        if (enumIoTTransportType != null || !(ioTAbstractTransport instanceof IoTHTTPTransport) || ioTAbstractTransport.isAvailable() || (ioTPassThroughTransport = this.f44765e) == null) {
            return false;
        }
        return ioTPassThroughTransport.isAvailable();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean r(TPIoTResponse tPIoTResponse) throws Exception {
        if (tPIoTResponse.getErrorCode() == 0) {
            return true;
        }
        throw new TPGeneralNetworkException(tPIoTResponse.getErrorCode(), tPIoTResponse.getErrorMsg());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ IoTResult s(Class cls, TPIoTResponse tPIoTResponse) throws Exception {
        rd.a aVar = new rd.a(IoTResult.class, new Class[]{cls}, (Type) null);
        IoTResult ioTResult = (IoTResult) rd.b.a().o(tPIoTResponse.getResult(), aVar);
        if (ioTResult == null) {
            ioTResult = new IoTResult();
        }
        if (ioTResult.getErrCode() == 0) {
            return ioTResult;
        }
        throw new IoTException(ioTResult.getErrCode(), ioTResult.getMsg());
    }

    public <R, T> z<IoTResult<R>> A(String str, String str2, T t10, Class<R> cls, EnumIoTTransportType enumIoTTransportType, long j10) {
        TPIoTRequest tPIoTRequest = new TPIoTRequest();
        tPIoTRequest.setRequestID(a.b.a());
        tPIoTRequest.setMethod(str2);
        tPIoTRequest.setParams(t10);
        return this.f44767g.take(1).flatMap(new C0383g(tPIoTRequest, str)).map(new f(enumIoTTransportType)).flatMap(new e(tPIoTRequest)).compose(F(cls)).timeout(j10, TimeUnit.SECONDS).doOnNext(new d(tPIoTRequest)).doOnError(new c(tPIoTRequest)).retry(1, new b(enumIoTTransportType)).doOnDispose(new a(tPIoTRequest)).subscribeOn(io.reactivex.schedulers.b.d());
    }

    public void l() {
        IoTBLETransport ioTBLETransport = this.f44762b;
        if (ioTBLETransport != null) {
            ioTBLETransport.onClear();
        }
        IoTPassThroughTransport ioTPassThroughTransport = this.f44765e;
        if (ioTPassThroughTransport != null) {
            ioTPassThroughTransport.onClear();
        }
        IoTHTTPTransport ioTHTTPTransport = this.f44763c;
        if (ioTHTTPTransport != null) {
            ioTHTTPTransport.onClear();
        }
        IotKLAPTransport iotKLAPTransport = this.f44764d;
        if (iotKLAPTransport != null) {
            iotKLAPTransport.onClear();
        }
    }

    public void m() {
        td.a.g(this.f44761a, "closeBLETMPClient");
        IoTBLETransport ioTBLETransport = this.f44762b;
        if (ioTBLETransport != null) {
            if (ioTBLETransport.getTmpClient() != null) {
                this.f44762b.getTmpClient().e();
            }
            this.f44762b = null;
        }
    }

    public void n(EnumIoTTransportType enumIoTTransportType) {
        IoTAbstractTransport ioTAbstractTransport;
        if (enumIoTTransportType != null) {
            int i10 = i.f44787a[enumIoTTransportType.ordinal()];
            if (i10 == 1) {
                IotKLAPTransport iotKLAPTransport = this.f44764d;
                if (iotKLAPTransport != null) {
                    iotKLAPTransport.setAvailable(false);
                    td.a.e("TPIoTClient", "klap Transport : false");
                }
            } else if (i10 == 2 ? (ioTAbstractTransport = this.f44763c) != null : !(i10 == 3 ? (ioTAbstractTransport = this.f44765e) == null : i10 != 4 || (ioTAbstractTransport = this.f44762b) == null)) {
                ioTAbstractTransport.setAvailable(false);
            }
            G();
        }
    }

    public void o(IoTTransportBaseParams ioTTransportBaseParams) {
        IoTAbstractTransport ioTAbstractTransport;
        if (ioTTransportBaseParams != null) {
            if (ioTTransportBaseParams instanceof IoTHTTPTransportParams) {
                IoTHTTPTransportParams ioTHTTPTransportParams = (IoTHTTPTransportParams) ioTTransportBaseParams;
                if (ioTHTTPTransportParams.getEncryptType().equals("KLAP")) {
                    IotKLAPTransport iotKLAPTransport = this.f44764d;
                    if (iotKLAPTransport == null) {
                        td.a.e("TPIotClient", "klap");
                        this.f44764d = new IotKLAPTransport(ioTHTTPTransportParams);
                    } else {
                        iotKLAPTransport.updateTransportParams(ioTHTTPTransportParams);
                    }
                    ioTAbstractTransport = this.f44764d;
                } else {
                    IoTHTTPTransport ioTHTTPTransport = this.f44763c;
                    if (ioTHTTPTransport == null) {
                        this.f44763c = new IoTHTTPTransport(ioTHTTPTransportParams);
                    } else {
                        ioTHTTPTransport.updateTransportParams(ioTHTTPTransportParams);
                    }
                    ioTAbstractTransport = this.f44763c;
                }
            } else if (ioTTransportBaseParams instanceof IoTPassThroughTransportParams) {
                IoTPassThroughTransport ioTPassThroughTransport = this.f44765e;
                if (ioTPassThroughTransport == null) {
                    this.f44765e = new IoTPassThroughTransport((IoTPassThroughTransportParams) ioTTransportBaseParams);
                } else {
                    ioTPassThroughTransport.updateTransportParams((IoTPassThroughTransportParams) ioTTransportBaseParams);
                }
                ioTAbstractTransport = this.f44765e;
            } else {
                if (ioTTransportBaseParams instanceof IoTBLETransportParams) {
                    IoTBLETransport ioTBLETransport = this.f44762b;
                    if (ioTBLETransport == null) {
                        this.f44762b = new IoTBLETransport((IoTBLETransportParams) ioTTransportBaseParams);
                    } else {
                        ioTBLETransport.updateTransportParams((IoTBLETransportParams) ioTTransportBaseParams);
                    }
                    ioTAbstractTransport = this.f44762b;
                }
                G();
            }
            ioTAbstractTransport.setAvailable(true);
            G();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r1.f44764d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean p() {
        /*
            r1 = this;
            com.tplink.apps.network.tapo.transport.http.IoTHTTPTransport r0 = r1.f44763c
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.isAvailable()
            if (r0 != 0) goto L_0x0014
        L_0x000a:
            com.tplink.apps.network.tapo.transport.klap.IotKLAPTransport r0 = r1.f44764d
            if (r0 == 0) goto L_0x0016
            boolean r0 = r0.isAvailable()
            if (r0 == 0) goto L_0x0016
        L_0x0014:
            r0 = 1
            goto L_0x0017
        L_0x0016:
            r0 = 0
        L_0x0017:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tapo.g.p():boolean");
    }

    public void u(com.tplink.tmp.transport.ble.g gVar) {
        this.f44762b.setTmpClient(new e.b().e(com.tplink.tmp.business.v3.b.b()).g(com.tplink.tmp.v1.d.b()).j(gVar).i(bf.b.b()).c());
    }

    public <R> z<IoTResult<R>> v(String str, Class<R> cls) {
        return y("", str, (Object) null, cls);
    }

    public <R, T> z<IoTResult<R>> w(String str, T t10, Class<R> cls) {
        return y("", str, t10, cls);
    }

    public <R, T> z<IoTResult<R>> x(String str, T t10, Class<R> cls, EnumIoTTransportType enumIoTTransportType) {
        return A("", str, t10, cls, enumIoTTransportType, 30);
    }

    public <R, T> z<IoTResult<R>> y(String str, String str2, T t10, Class<R> cls) {
        return z(str, str2, t10, cls, 30);
    }

    public <R, T> z<IoTResult<R>> z(String str, String str2, T t10, Class<R> cls, long j10) {
        return A(str, str2, t10, cls, (EnumIoTTransportType) null, j10);
    }
}
