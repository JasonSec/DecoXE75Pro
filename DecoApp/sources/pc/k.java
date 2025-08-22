package pc;

import android.os.Handler;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.d;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.webservice.params.DataCollectEventBean;
import com.tplink.cloud.bean.webservice.params.DataCollectRequestParams;
import com.tplink.libtpanalytics.bean.EncryptedContent;
import com.tplink.libtpanalytics.bean.EncryptedSourceParam;
import com.tplink.libtpanalytics.bean.EncryptionVersionOption;
import com.tplink.libtpanalytics.bean.EventParams;
import com.tplink.libtpanalytics.bean.PlaintextEventParam;
import com.tplink.libtpanalytics.bean.SourceParams;
import com.tplink.libtpanalytics.net.TPCloudManager;
import com.tplink.libtpanalytics.utils.encrypt.g;
import com.tplink.libtpanalytics.utils.h;
import com.tplink.libtpanalytics.utils.j;
import java.util.ArrayList;
import java.util.List;
import qc.a;
import qc.c;
import xc.b;

public class k {

    /* renamed from: i  reason: collision with root package name */
    private static final String f67785i = "android";

    /* renamed from: j  reason: collision with root package name */
    private static final int f67786j = 5;

    /* renamed from: k  reason: collision with root package name */
    private static final int f67787k = 20000;

    /* renamed from: a  reason: collision with root package name */
    private volatile boolean f67788a = false;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f67789b = new Handler(a.f67867a.getLooper());

    /* renamed from: c  reason: collision with root package name */
    private final Gson f67790c = new d().e().d();

    /* renamed from: d  reason: collision with root package name */
    private final b f67791d;

    /* renamed from: e  reason: collision with root package name */
    private final TPCloudManager f67792e;

    /* renamed from: f  reason: collision with root package name */
    private final c f67793f;

    /* renamed from: g  reason: collision with root package name */
    private final xc.c f67794g;

    /* renamed from: h  reason: collision with root package name */
    private final List<vc.a> f67795h = new ArrayList();

    public k(b bVar, TPCloudManager tPCloudManager, c cVar, xc.c cVar2) {
        this.f67793f = cVar;
        this.f67792e = tPCloudManager;
        this.f67791d = bVar;
        this.f67794g = cVar2;
    }

    /* access modifiers changed from: private */
    public void A() {
        vc.a e10;
        xc.c cVar = this.f67794g;
        if (cVar != null && (cVar instanceof g) && (e10 = ((g) cVar).e()) != null) {
            this.f67791d.a(e10);
        }
    }

    private void B(qc.b bVar, com.google.gson.k kVar, int i10, List<vc.b> list, String str, String str2) {
        DataCollectRequestParams dataCollectRequestParams = new DataCollectRequestParams();
        dataCollectRequestParams.setUvi(str);
        dataCollectRequestParams.setSource("android");
        dataCollectRequestParams.setSourceParams(kVar);
        dataCollectRequestParams.setLanguage(this.f67793f.h());
        dataCollectRequestParams.setTimeZone(Integer.valueOf(i10));
        ArrayList arrayList = new ArrayList();
        for (vc.b l10 : list) {
            arrayList.add(l(l10));
        }
        y(bVar, 0, 0, list.size(), arrayList, dataCollectRequestParams, list, str2);
    }

    private void k() {
        com.tplink.libtpanalytics.utils.k.b("events count > 20000");
        this.f67791d.o();
        this.f67791d.m();
        A();
        this.f67795h.clear();
    }

    private DataCollectEventBean l(vc.b bVar) {
        DataCollectEventBean dataCollectEventBean = new DataCollectEventBean();
        dataCollectEventBean.setCurrentTime(bVar.m());
        dataCollectEventBean.setEventId(bVar.g());
        dataCollectEventBean.setEventParams(this.f67790c.G(o(bVar)).t());
        dataCollectEventBean.setUserId(bVar.n());
        dataCollectEventBean.setPageViewId(bVar.f());
        return dataCollectEventBean;
    }

    private String m() {
        EncryptedContent encryptedContent = new EncryptedContent();
        encryptedContent.setAppId(this.f67793f.d());
        encryptedContent.setAppVersion(this.f67793f.e());
        encryptedContent.setRegion(this.f67793f.l());
        encryptedContent.setNetworkType(this.f67793f.j());
        encryptedContent.setMobileBrand(this.f67793f.i().c());
        encryptedContent.setMobileModel(this.f67793f.i().d());
        encryptedContent.setSystemVersion(this.f67793f.k());
        return this.f67794g.a(this.f67790c.z(encryptedContent));
    }

    private List<EncryptionVersionOption> n() {
        ArrayList arrayList = new ArrayList();
        for (vc.a next : this.f67795h) {
            EncryptionVersionOption encryptionVersionOption = new EncryptionVersionOption();
            encryptionVersionOption.setEncryptionVersionOptionId(next.a());
            encryptionVersionOption.setKey(next.b());
            encryptionVersionOption.setKeySize(next.c());
            encryptionVersionOption.setTransformation(next.d());
            arrayList.add(encryptionVersionOption);
        }
        return arrayList;
    }

    private EventParams o(vc.b bVar) {
        EventParams eventParams = new EventParams();
        String e10 = bVar.e();
        int c10 = bVar.c();
        eventParams.setEncryptedEventParam(e10);
        eventParams.setPlaintextEventParam((PlaintextEventParam) this.f67790c.n(bVar.k(), PlaintextEventParam.class));
        eventParams.setEncryptedVersion(c10);
        if (!TextUtils.isEmpty(bVar.d())) {
            eventParams.setEncryptedVersionOptionId(bVar.d());
        }
        String str = null;
        String b10 = bVar.b().equals(this.f67793f.e()) ? null : bVar.b();
        String l10 = bVar.l().equals(this.f67793f.l()) ? null : bVar.l();
        String h10 = bVar.h().equals(this.f67793f.h()) ? null : bVar.h();
        if (!bVar.j().equals(this.f67793f.k())) {
            str = bVar.j();
        }
        EncryptedSourceParam encryptedSourceParam = new EncryptedSourceParam();
        encryptedSourceParam.setAppVersion(b10);
        encryptedSourceParam.setLanguage(h10);
        encryptedSourceParam.setRegion(l10);
        encryptedSourceParam.setSystemVersion(str);
        if (encryptedSourceParam.isNotAllNull()) {
            String a10 = this.f67794g.a(this.f67790c.z(encryptedSourceParam));
            if (e10 != null) {
                eventParams.setEncryptedSourceParam(a10);
            }
        }
        return eventParams;
    }

    private SourceParams p(String str) {
        SourceParams sourceParams = new SourceParams();
        xc.c cVar = this.f67794g;
        if (cVar != null && (cVar instanceof g) && !TextUtils.isEmpty(((g) cVar).f())) {
            sourceParams.setEncryptVersionOptionId(((g) this.f67794g).f());
        }
        if (!this.f67795h.isEmpty()) {
            sourceParams.setEncryptVersionOption(n());
        }
        sourceParams.setEncryptedContent(m());
        sourceParams.setEncryptedVersion(2);
        sourceParams.setLibraryVersion(4);
        sourceParams.setCommitMethod(str);
        return sourceParams;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Integer num) throws Exception {
        this.f67795h.clear();
        this.f67795h.addAll(this.f67791d.k());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(String str, String str2, Integer num) throws Exception {
        if (num.intValue() > 0) {
            com.google.gson.k t10 = this.f67790c.G(p(str)).t();
            int h10 = j.h();
            String n10 = this.f67793f.n() != null ? this.f67793f.n() : "";
            qc.b bVar = new qc.b(0);
            while (bVar.b().intValue() < num.intValue() && bVar.b().intValue() >= 0) {
                List<vc.b> b10 = this.f67791d.b(bVar.b().intValue());
                if (b10.size() == 0) {
                    break;
                }
                com.tplink.libtpanalytics.utils.k.b("upload:" + bVar + "---" + b10.size());
                B(bVar, t10, h10, b10, n10, str2);
            }
            this.f67791d.i();
            if (bVar.b().equals(num)) {
                this.f67791d.m();
                A();
                com.tplink.libtpanalytics.utils.k.b("上报成功");
            }
            this.f67795h.clear();
            com.tplink.libtpanalytics.utils.k.b("event count after:" + this.f67791d.n());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() throws Exception {
        this.f67788a = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(String str) {
        long n10 = this.f67791d.n();
        List<String> d10 = this.f67791d.d();
        com.tplink.libtpanalytics.utils.k.b("event count before:" + n10 + "  commitMethod:" + str);
        for (String next : d10) {
            if (!this.f67788a) {
                this.f67788a = true;
                if (n10 >= 20000) {
                    k();
                    this.f67788a = false;
                } else {
                    this.f67791d.f(next).doOnNext(new g(this)).doOnNext(new h(this, str, next)).doOnError(new i()).doFinally(new j(this)).subscribe();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean v(List list, int i10, qc.b bVar, DataCollectRequestParams dataCollectRequestParams, int i11, int i12, int i13, List list2, String str, CloudResult cloudResult) throws Exception {
        List list3 = list;
        this.f67791d.j(list.subList(0, i10));
        qc.b bVar2 = bVar;
        bVar.a(i10);
        DataCollectRequestParams dataCollectRequestParams2 = dataCollectRequestParams;
        dataCollectRequestParams.setEventList((ArrayList<DataCollectEventBean>) null);
        int i14 = i11 + i10;
        if (i14 < i12) {
            com.tplink.libtpanalytics.utils.k.b("递归上报");
            y(bVar, i13 + 1, i14, i12, list2.subList(i10, list2.size()), dataCollectRequestParams, list.subList(i10, list.size()), str);
        }
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(qc.b bVar, Throwable th2) throws Exception {
        bVar.c(-1);
        this.f67791d.i();
        if (this.f67791d.n() >= 20000) {
            k();
        }
        com.tplink.libtpanalytics.utils.k.b("上报失败");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x() {
        this.f67791d.i();
        this.f67791d.o();
        this.f67791d.m();
    }

    private void y(qc.b bVar, int i10, int i11, int i12, List<DataCollectEventBean> list, DataCollectRequestParams dataCollectRequestParams, List<vc.b> list2, String str) {
        DataCollectRequestParams dataCollectRequestParams2 = dataCollectRequestParams;
        if (i11 < i12 && i10 < 5) {
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            while (true) {
                if (size <= 0) {
                    List<DataCollectEventBean> list3 = list;
                    break;
                }
                arrayList.addAll(list.subList(0, size));
                dataCollectRequestParams2.setEventList(arrayList);
                if (this.f67790c.z(dataCollectRequestParams2).getBytes().length <= 1048576) {
                    break;
                }
                arrayList.clear();
                dataCollectRequestParams2.setEventList((ArrayList<DataCollectEventBean>) null);
                size /= 2;
            }
            if (size > 0 && size <= list.size()) {
                String str2 = str;
                qc.b bVar2 = bVar;
                this.f67792e.v2(dataCollectRequestParams2, str2).map(new e(this, list2, size, bVar, dataCollectRequestParams, i11, i12, i10, list, str2)).doOnError(new f(this, bVar)).subscribe();
            }
        }
    }

    public void j(String str) {
        if (h.a()) {
            this.f67789b.post(new b(this, str));
        }
    }

    public void z(boolean z10) {
        Handler handler;
        Runnable runnable;
        if (z10) {
            a.a().c(this);
            handler = this.f67789b;
            runnable = new c(this);
        } else {
            a.a().d();
            handler = this.f67789b;
            runnable = new d(this);
        }
        handler.post(runnable);
    }
}
