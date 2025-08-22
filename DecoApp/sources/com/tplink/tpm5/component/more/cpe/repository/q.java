package com.tplink.tpm5.component.more.cpe.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.cpe.repository.bo.BandBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CellLockInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.InternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.NetworkSelection;
import com.tplink.tpm5.component.more.cpe.repository.bo.OperatorBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.SignalIndicator;
import com.tplink.tpm5.component.more.cpe.repository.bo.params.CpeProfileRemoveParams;
import com.tplink.tpm5.component.more.cpe.repository.bo.params.IspProfileUpdateParams;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.BandSearchResult;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.CellLockResult;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.CpeProfileAddResult;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.CpeProfileListResult;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.NetworkSearchResult;
import io.reactivex.j;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okhttp3.e0;
import okhttp3.u;
import ol.g;
import org.reactivestreams.o;
import retrofit2.HttpException;
import retrofit2.s;

public class q extends d {

    /* renamed from: o  reason: collision with root package name */
    private static final String f62018o = "CpeInternetInfoModel";

    /* renamed from: p  reason: collision with root package name */
    private static final String f62019p = "mCpeInternetInfo";

    /* renamed from: q  reason: collision with root package name */
    private static final String f62020q = "mExtraTagSignalListInfo";

    /* renamed from: r  reason: collision with root package name */
    private static final String f62021r = "mInternetInfo";

    /* renamed from: a  reason: collision with root package name */
    private CpeInternetInfoBean f62022a;

    /* renamed from: b  reason: collision with root package name */
    private CpeInternetInfoBean f62023b;

    /* renamed from: c  reason: collision with root package name */
    private CpeProfileListResult f62024c = new CpeProfileListResult();

    /* renamed from: d  reason: collision with root package name */
    private List<InternetInfoBean> f62025d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private CpeInternetInfoBean f62026e;

    /* renamed from: f  reason: collision with root package name */
    private String f62027f = "";

    /* renamed from: g  reason: collision with root package name */
    private long f62028g = 0;

    /* renamed from: h  reason: collision with root package name */
    private boolean f62029h = true;

    /* renamed from: i  reason: collision with root package name */
    private final f0<k<CpeInternetInfoBean>> f62030i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<k<CpeInternetBriefInfoBean>> f62031j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private final f0<k<CpeProfileListResult>> f62032k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    private final f0<List<InternetInfoBean>> f62033l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private final f0<k<CpeInternetInfoBean>> f62034m = new f0<>();

    /* renamed from: n  reason: collision with root package name */
    private final TCAccountRepository f62035n;

    protected q(c cVar) {
        super(cVar);
        this.f62035n = (TCAccountRepository) com.tplink.apps.network.cloud.c.a(cVar.g(), TCAccountRepository.class);
        E0();
    }

    private void A() {
        this.mAppDataStoreDAO.S0("");
        this.mAppDataStoreDAO.T0("");
        this.mAppDataStoreDAO.p1(-1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CpeInternetInfoBean A0(CpeInternetInfoBean cpeInternetInfoBean) throws Exception {
        Z0(cpeInternetInfoBean);
        return this.f62022a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CpeInternetInfoBean B0(Boolean bool) throws Exception {
        this.f62023b = (CpeInternetInfoBean) a.a(this.f62022a);
        return this.f62022a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CpeInternetInfoBean C0(Throwable th2) throws Exception {
        return M0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CpeInternetInfoBean D0(NetworkSelection networkSelection, Boolean bool) throws Exception {
        Z0(new CpeInternetInfoBean(networkSelection));
        this.f62023b = (CpeInternetInfoBean) a.a(this.f62022a);
        return this.f62022a;
    }

    private void H0(CpeProfileBean cpeProfileBean) {
        for (int i10 = 0; i10 < this.f62024c.getProfileList().size(); i10++) {
            if (this.f62024c.getProfileList().get(i10).getId().equals(cpeProfileBean.getId())) {
                this.f62024c.getProfileList().set(i10, cpeProfileBean);
                return;
            }
        }
    }

    private void L0(int i10) {
        Iterator<CpeProfileBean> it2 = this.f62024c.getProfileList().iterator();
        while (it2.hasNext()) {
            if (it2.next().getId().equals(Integer.valueOf(i10))) {
                it2.remove();
                return;
            }
        }
    }

    private CpeInternetInfoBean M0() {
        CpeInternetInfoBean cpeInternetInfoBean = this.f62023b;
        if (cpeInternetInfoBean != null) {
            this.f62022a = (CpeInternetInfoBean) a.a(cpeInternetInfoBean);
        }
        return this.f62022a;
    }

    private void N0() {
        io.reactivex.a.V(new f(this)).N0(b.d()).K0(new g(this));
    }

    private void Z0(CpeInternetInfoBean cpeInternetInfoBean) {
        if (this.f62022a == null) {
            this.f62022a = new CpeInternetInfoBean();
        }
        if (cpeInternetInfoBean.getMobileData() != null) {
            this.f62022a.setMobileData(cpeInternetInfoBean.getMobileData());
        }
        if (cpeInternetInfoBean.getDataRoaming() != null) {
            this.f62022a.setDataRoaming(cpeInternetInfoBean.getDataRoaming());
        }
        if (cpeInternetInfoBean.getNetworkMode() != null) {
            this.f62022a.setNetworkMode(cpeInternetInfoBean.getNetworkMode());
        }
        if (cpeInternetInfoBean.getNetworkNrModeType() != null) {
            this.f62022a.setNetworkNrModeType(cpeInternetInfoBean.getNetworkNrModeType());
        }
        if (cpeInternetInfoBean.getNetworkSelection() != null) {
            this.f62022a.setNetworkSelection(cpeInternetInfoBean.getNetworkSelection());
        }
        if (cpeInternetInfoBean.getBandSelection() != null) {
            if (cpeInternetInfoBean.getBandSelection().getAuto() != null) {
                this.f62022a.getBandSelection().setAuto(cpeInternetInfoBean.getBandSelection().getAuto());
            }
            if (cpeInternetInfoBean.getBandSelection().getSelectedList() != null) {
                this.f62022a.getBandSelection().setSelectedList(cpeInternetInfoBean.getBandSelection().getSelectedList());
            }
            if (cpeInternetInfoBean.getBandSelection().getResultErrorCode() != null) {
                this.f62022a.getBandSelection().setResultErrorCode(cpeInternetInfoBean.getBandSelection().getResultErrorCode());
            }
        }
        if (cpeInternetInfoBean.getCpeProfile() != null) {
            this.f62022a.setCpeProfile(cpeInternetInfoBean.getCpeProfile());
        }
        if (cpeInternetInfoBean.getEnablePing() != null) {
            this.f62022a.setEnablePing(cpeInternetInfoBean.getEnablePing());
        }
    }

    private void a1(String str, s<e0> sVar) {
        FileOutputStream fileOutputStream;
        File parentFile = new File(str).getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        u f10 = sVar.f();
        this.mAppDataStoreDAO.S0(f10.d("ETag"));
        this.mAppDataStoreDAO.T0(f10.d("Last-Modified"));
        e0 a10 = sVar.a();
        if (a10 != null) {
            InputStream a11 = a10.a();
            try {
                fileOutputStream = new FileOutputStream(str);
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = a11.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                fileOutputStream.close();
            } catch (IOException e10) {
                td.a.i(e10, "", new Object[0]);
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        }
        b1(str);
        return;
        throw th;
    }

    private void b1(String str) {
        BufferedReader bufferedReader;
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str), 4096));
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(zipInputStream));
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry != null) {
                        if (!nextEntry.isDirectory() && "attachment".equals(nextEntry.getName())) {
                            this.mAppDataStoreDAO.p1(w(bufferedReader.readLine()));
                            break;
                        }
                    }
                }
                bufferedReader.close();
                zipInputStream.close();
                return;
            } catch (Throwable th2) {
                zipInputStream.close();
                throw th2;
            }
            throw th;
        } catch (IOException e10) {
            td.a.i(e10, "", new Object[0]);
        } catch (Throwable th3) {
            th2.addSuppressed(th3);
        }
    }

    /* access modifiers changed from: private */
    public CpeInternetInfoBean m0(CpeInternetInfoBean cpeInternetInfoBean) {
        this.f62022a = cpeInternetInfoBean;
        this.f62023b = (CpeInternetInfoBean) a.a(cpeInternetInfoBean);
        x(cpeInternetInfoBean);
        return this.f62022a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CpeProfileListResult p0(CpeProfileBean cpeProfileBean, CpeProfileAddResult cpeProfileAddResult) throws Exception {
        v(cpeProfileAddResult, cpeProfileBean);
        return this.f62024c;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean q0(String str, s sVar) throws Exception {
        if (sVar.b() == 200) {
            a1(str, sVar);
        }
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o r0(String str, Throwable th2) throws Exception {
        if (!(th2 instanceof HttpException) || ((HttpException) th2).code() != 304 || !new File(str).exists()) {
            return j.m2(th2);
        }
        b1(str);
        return j.w3(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CpeProfileListResult t0(CpeProfileListResult cpeProfileListResult) throws Exception {
        this.f62024c = cpeProfileListResult;
        return cpeProfileListResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u0(List list) throws Exception {
        this.f62025d.clear();
        this.f62025d.addAll(list);
        this.f62033l.n(this.f62025d);
    }

    private void v(CpeProfileAddResult cpeProfileAddResult, CpeProfileBean cpeProfileBean) {
        if (cpeProfileAddResult != null) {
            cpeProfileBean.setId(Integer.valueOf(cpeProfileAddResult.getProfileId()));
            cpeProfileBean.setType("custom");
            this.f62024c.getProfileList().add(cpeProfileBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CpeProfileListResult v0(CpeProfileBean cpeProfileBean, Boolean bool) throws Exception {
        H0(cpeProfileBean);
        return this.f62024c;
    }

    private int w(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            td.a.i(e10, "", new Object[0]);
            return -1;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CpeProfileListResult w0(CpeProfileRemoveParams cpeProfileRemoveParams, Boolean bool) throws Exception {
        L0(cpeProfileRemoveParams.getProfileIdList().get(0).intValue());
        return this.f62024c;
    }

    private void x(CpeInternetInfoBean cpeInternetInfoBean) {
        CpeInternetBriefInfoBean cpeInternetBriefInfoBean = new CpeInternetBriefInfoBean();
        cpeInternetBriefInfoBean.setNetworkType(cpeInternetInfoBean.getNetworkType());
        cpeInternetBriefInfoBean.setNetworkNrModeType(cpeInternetInfoBean.getNetworkNrModeType());
        cpeInternetBriefInfoBean.setSimStatus(cpeInternetInfoBean.getSimStatus());
        cpeInternetBriefInfoBean.setSignalStrength(cpeInternetInfoBean.getSignalStrength());
        cpeInternetBriefInfoBean.setVoiceStatus(cpeInternetInfoBean.getVoiceStatus());
        if (cpeInternetInfoBean.getSignalIndicatorList() != null) {
            HashMap hashMap = new HashMap(2);
            for (SignalIndicator next : cpeInternetInfoBean.getSignalIndicatorList()) {
                if (!hashMap.containsKey("nr") && "nr".equals(next.getNetworkType())) {
                    hashMap.put("nr", next);
                }
                if (!hashMap.containsKey("lte") && "lte".equals(next.getNetworkType())) {
                    hashMap.put("lte", next);
                }
            }
            SignalIndicator signalIndicator = (SignalIndicator) hashMap.get("nr");
            SignalIndicator signalIndicator2 = (SignalIndicator) hashMap.get("lte");
            int i10 = -1;
            if (signalIndicator != null) {
                cpeInternetBriefInfoBean.setSignalStrengthNr(Integer.valueOf(signalIndicator.getSignalStrength() != null ? signalIndicator.getSignalStrength().intValue() : -1));
            }
            if (signalIndicator2 != null) {
                if (signalIndicator2.getSignalStrength() != null) {
                    i10 = signalIndicator2.getSignalStrength().intValue();
                }
                cpeInternetBriefInfoBean.setSignalStrengthLte(Integer.valueOf(i10));
            }
        }
        k f10 = this.f62031j.f();
        OperatorBean operatorBean = null;
        CpeInternetBriefInfoBean cpeInternetBriefInfoBean2 = f10 != null ? (CpeInternetBriefInfoBean) f10.c() : null;
        if (cpeInternetBriefInfoBean2 != null) {
            cpeInternetBriefInfoBean.setLocationOptimize(cpeInternetBriefInfoBean2.getLocationOptimize());
        }
        if (cpeInternetInfoBean.getOperator() != null) {
            cpeInternetBriefInfoBean.setOperator(cpeInternetInfoBean.getOperator());
        } else if (cpeInternetInfoBean.getCpeProfile() != null) {
            OperatorBean operatorBean2 = new OperatorBean();
            operatorBean2.setAlphaShort(cpeInternetInfoBean.getCpeProfile().getName());
            if (cpeInternetBriefInfoBean2 != null) {
                operatorBean = cpeInternetBriefInfoBean2.getOperator();
            }
            if (operatorBean != null && xd.b.a(operatorBean.getAlphaShort(), cpeInternetInfoBean.getCpeProfile().getName())) {
                operatorBean2.setNumeric(operatorBean.getNumeric());
            }
            cpeInternetBriefInfoBean.setOperator(operatorBean2);
        }
        cpeInternetBriefInfoBean.setRoamingStatus(cpeInternetInfoBean.getRoamingStatus());
        cpeInternetBriefInfoBean.setDataRoaming(cpeInternetInfoBean.getDataRoaming());
        this.f62031j.n(k.m(cpeInternetBriefInfoBean));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x0() throws Exception {
        saveToDatabase(f62020q, new ArrayList(this.f62025d));
    }

    /* access modifiers changed from: private */
    /* renamed from: y */
    public CpeInternetInfoBean s0(CpeInternetInfoBean cpeInternetInfoBean, long j10) {
        this.f62026e = cpeInternetInfoBean;
        this.f62028g = j10;
        this.f62027f = cpeInternetInfoBean.getLocalPhoneNumber();
        return this.f62026e;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y0() throws Exception {
        this.f62033l.n(this.f62025d);
    }

    private CpeInternetInfoBean z(CpeInternetInfoBean cpeInternetInfoBean) {
        return (cpeInternetInfoBean == null || cpeInternetInfoBean.getCpeProfile() == null) ? cpeInternetInfoBean : new CpeInternetInfoBean(new CpeProfileBean(cpeInternetInfoBean.getCpeProfile().getId()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CpeInternetInfoBean z0(BandBean bandBean, BandBean bandBean2) throws Exception {
        bandBean2.setAuto(bandBean.getAuto());
        Z0(new CpeInternetInfoBean(bandBean2));
        this.f62023b = (CpeInternetInfoBean) a.a(this.f62022a);
        return this.f62022a;
    }

    public j<Boolean> B(String str, String str2, String str3) {
        String str4;
        String str5;
        if (new File(str2).exists()) {
            str5 = this.mAppDataStoreDAO.q();
            str4 = this.mAppDataStoreDAO.r();
        } else {
            A();
            str5 = null;
            str4 = null;
        }
        return this.f62035n.j(str, (Map<String, String>) null, str2, str3, str5, str4).L3(new l(this, str2)).B4(new m(this, str2));
    }

    public z<BandSearchResult> C() {
        return postRequestForGet(T(), null, BandSearchResult.class).N1();
    }

    public z<CellLockInfoBean> D() {
        return postRequestForGet(X(), null, CellLockInfoBean.class).N1();
    }

    public LiveData<k<CpeInternetBriefInfoBean>> E() {
        return this.f62031j;
    }

    public void E0() {
        loadListFromDatabase(f62020q, InternetInfoBean.class).p1(new b(this));
    }

    public z<CpeInternetBriefInfoBean> F() {
        return postRequestForGet(Z(), null, CpeInternetBriefInfoBean.class, this.f62031j).N1();
    }

    public void F0(String str, boolean z10, Long l10, String str2) {
        InternetInfoBean internetInfoBean = null;
        for (InternetInfoBean next : this.f62025d) {
            if (Objects.equals(l10, next.getTestTime()) && Objects.equals(str2, next.getLocation())) {
                internetInfoBean = next;
            }
        }
        if (internetInfoBean != null) {
            internetInfoBean.setLocation(str);
            if (z10) {
                internetInfoBean.setTestTime(Long.valueOf(this.f62028g));
                internetInfoBean.copyInternetInfo(this.f62026e);
            }
            N0();
        }
    }

    public LiveData<k<CpeInternetInfoBean>> G() {
        return this.f62030i;
    }

    public io.reactivex.a G0(CpeProfileBean cpeProfileBean) {
        return postRequestForSet(f0(), cpeProfileBean, Boolean.class, CpeProfileListResult.class, Boolean.TRUE, (Callable) null, new k(this, cpeProfileBean), (ol.o) null, (String) null, this.f62032k).t0();
    }

    public z<CpeInternetInfoBean> H() {
        return postRequestForGet(a0(), null, CpeInternetInfoBean.class, new j(this), (g<Throwable>) null, f62019p, this.f62030i).N1();
    }

    public z<CpeInternetInfoBean> I(long j10) {
        return postRequestForGet(a0(), null, CpeInternetInfoBean.class, new e(this, j10), (g<Throwable>) null, f62021r, this.f62034m).N1();
    }

    public void I0() {
        this.f62025d.clear();
        N0();
    }

    public CpeInternetInfoBean J() {
        return this.f62023b;
    }

    public io.reactivex.a J0(CpeProfileRemoveParams cpeProfileRemoveParams) {
        return postRequestForSet(e0(), cpeProfileRemoveParams, Boolean.class, CpeProfileListResult.class, Boolean.TRUE, (Callable) null, new h(this, cpeProfileRemoveParams), (ol.o) null, (String) null, this.f62032k).t0();
    }

    public z<CpeProfileListResult> K() {
        return postRequestForGet(d0(), null, CpeProfileListResult.class, new d(this), (g<Throwable>) null, (String) null, this.f62032k).N1();
    }

    public void K0(long j10, String str) {
        Iterator<InternetInfoBean> it2 = this.f62025d.iterator();
        while (it2.hasNext()) {
            InternetInfoBean next = it2.next();
            if ((j10 == -1 || next.getTestTime().longValue() == j10) && Objects.equals(str, next.getLocation())) {
                it2.remove();
            }
        }
        N0();
    }

    public LiveData<k<CpeProfileListResult>> L() {
        return this.f62032k;
    }

    public String M() {
        return this.f62024c.getDefaultPdpType();
    }

    public LiveData<k<CpeInternetInfoBean>> N() {
        return this.f62034m;
    }

    public LiveData<List<InternetInfoBean>> O() {
        return this.f62033l;
    }

    public void O0(String str) {
        for (InternetInfoBean next : this.f62025d) {
            if (next.getTestTime().longValue() == this.f62028g && Objects.equals(next.getLocation(), str)) {
                return;
            }
        }
        InternetInfoBean internetInfoBean = new InternetInfoBean();
        internetInfoBean.setLocation(str);
        internetInfoBean.setTitleNumber((String) null);
        internetInfoBean.copyInternetInfo(this.f62026e);
        internetInfoBean.setTestTime(Long.valueOf(this.f62028g));
        this.f62025d.add(internetInfoBean);
        N0();
    }

    public String P() {
        return this.f62024c.getVersion();
    }

    public z<BandBean> P0(BandBean bandBean) {
        return postRequestForSet(W(), bandBean, BandBean.class, CpeInternetInfoBean.class, null, (Callable) null, new a(this, bandBean), (ol.o) null, f62019p, this.f62030i).N1();
    }

    public int Q() {
        return this.mAppDataStoreDAO.C();
    }

    public z<CellLockResult> Q0(CellLockInfoBean cellLockInfoBean) {
        return postRequestForSet(Y(), cellLockInfoBean, CellLockResult.class).N1();
    }

    public String R() {
        return this.f62027f;
    }

    public io.reactivex.a R0(CpeInternetInfoBean cpeInternetInfoBean) {
        return postRequestForSet(b0(), z(cpeInternetInfoBean), Boolean.class, CpeInternetInfoBean.class, Boolean.TRUE, new n(this, cpeInternetInfoBean), new o(this), new p(this), f62019p, this.f62030i).t0();
    }

    public z<NetworkSearchResult> S() {
        return postRequestForGet(h0(), null, NetworkSearchResult.class).N1();
    }

    public io.reactivex.a S0(boolean z10, String str) {
        return postRequestForSet(g0(), new IspProfileUpdateParams(z10, str), Boolean.class).t0();
    }

    /* access modifiers changed from: protected */
    public short T() {
        return r.f56291g3;
    }

    public void T0(boolean z10) {
        this.mNetworkDataStoreDAO.i1(((c) this.networkContext).z(), z10);
    }

    /* access modifiers changed from: protected */
    public short U() {
        return r.f56267e3;
    }

    public void U0(boolean z10) {
        this.f62029h = z10;
    }

    /* access modifiers changed from: protected */
    public short V() {
        return r.f56279f3;
    }

    public io.reactivex.a V0(NetworkSelection networkSelection) {
        return postRequestForSet(i0(), networkSelection, Boolean.class, CpeInternetInfoBean.class, Boolean.TRUE, (Callable) null, new c(this, networkSelection), (ol.o) null, f62019p, this.f62030i).t0();
    }

    /* access modifiers changed from: protected */
    public short W() {
        return r.f56303h3;
    }

    public io.reactivex.a W0() {
        return postRequestForSet(U(), null, Boolean.class).t0();
    }

    /* access modifiers changed from: protected */
    public short X() {
        return r.f56410q8;
    }

    public io.reactivex.a X0() {
        return postRequestForSet(j0(), null, Boolean.class).t0();
    }

    /* access modifiers changed from: protected */
    public short Y() {
        return r.f56421r8;
    }

    public io.reactivex.a Y0() {
        return postRequestForSet(V(), null, Boolean.class).t0();
    }

    /* access modifiers changed from: protected */
    public short Z() {
        return r.Z2;
    }

    /* access modifiers changed from: protected */
    public short a0() {
        return r.X2;
    }

    /* access modifiers changed from: protected */
    public short b0() {
        return r.Y2;
    }

    /* access modifiers changed from: protected */
    public short c0() {
        return r.f56231b3;
    }

    /* access modifiers changed from: protected */
    public short d0() {
        return r.f56219a3;
    }

    /* access modifiers changed from: protected */
    public short e0() {
        return r.f56255d3;
    }

    /* access modifiers changed from: protected */
    public short f0() {
        return r.f56243c3;
    }

    /* access modifiers changed from: protected */
    public short g0() {
        return r.I3;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f62018o;
    }

    /* access modifiers changed from: protected */
    public short h0() {
        return r.f56327j3;
    }

    /* access modifiers changed from: protected */
    public short i0() {
        return r.f56315i3;
    }

    /* access modifiers changed from: protected */
    public short j0() {
        return r.f56339k3;
    }

    public List<CpeProfileBean> k0() {
        return this.f62024c.getProfileList();
    }

    public int l0() {
        return this.f62024c.getUserProfileMaxCount();
    }

    public boolean n0() {
        return this.mNetworkDataStoreDAO.k0(((c) this.networkContext).z());
    }

    public boolean o0() {
        return this.f62029h;
    }

    public z<CpeProfileAddResult> u(CpeProfileBean cpeProfileBean) {
        return postRequestForSet(c0(), cpeProfileBean, CpeProfileAddResult.class, CpeProfileListResult.class, null, (Callable) null, new i(this, cpeProfileBean), (ol.o) null, (String) null, this.f62032k).N1();
    }
}
