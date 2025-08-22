package ad;

import android.text.TextUtils;
import cd.a;
import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import com.tplink.libtpinappmessaging.model.IAMException;
import com.tplink.libtpinappmessaging.model.c;
import com.tplink.libtpinappmessaging.utils.e;
import com.tplink.libtpinappmessaging.utils.j;
import com.tplink.libtpinappmessaging.utils.m;
import dd.f;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private final IAMRepository f53485a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, String> f53486b;

    /* renamed from: c  reason: collision with root package name */
    private final List<HitTask> f53487c = new ArrayList();

    public k(IAMRepository iAMRepository) {
        this.f53485a = iAMRepository;
    }

    /* access modifiers changed from: private */
    public void k() {
        z.fromIterable(this.f53487c).doOnNext(new i(this)).doOnError(new j()).subscribeOn(b.b(a.a())).subscribe();
    }

    /* access modifiers changed from: private */
    /* renamed from: m */
    public void u(c cVar, Task task) {
        if (cVar != null && cVar.c()) {
            y(task);
        }
    }

    private void n() {
        this.f53485a.s4().flatMap(new a(this)).flatMap(new b()).filter(new c()).doOnNext(new d(this)).doOnError(new e()).doOnComplete(new f(this)).subscribeOn(b.b(a.a())).subscribe();
    }

    /* JADX WARNING: Removed duplicated region for block: B:6:0x0016  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean o(java.util.Map<java.lang.String, java.lang.String> r4, com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task r5) {
        /*
            r3 = this;
            java.util.List r5 = r5.getMaterialList()
            boolean r0 = com.google.android.gms.common.util.CollectionUtils.isEmpty(r5)
            r1 = 0
            if (r0 == 0) goto L_0x000c
            return r1
        L_0x000c:
            java.util.Iterator r5 = r5.iterator()
        L_0x0010:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x0035
            java.lang.Object r0 = r5.next()
            com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial r0 = (com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial) r0
            java.lang.String r2 = r0.getMaterialId()
            boolean r2 = r4.containsKey(r2)
            if (r2 == 0) goto L_0x0034
            java.lang.String r2 = r0.getMaterialId()
            int r0 = r0.getVersion()
            boolean r0 = r3.p(r2, r0)
            if (r0 == 0) goto L_0x0010
        L_0x0034:
            return r1
        L_0x0035:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ad.k.o(java.util.Map, com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task):boolean");
    }

    private boolean p(String str, int i10) {
        if (i10 == 0) {
            return false;
        }
        Map<String, Integer> d42 = this.f53485a.d4();
        if (d42.get(str) != null) {
            return d42.get(str).intValue() != i10;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(HitTask hitTask) throws Exception {
        this.f53486b = this.f53485a.f4();
        List<Task> taskList = hitTask.getTaskList();
        if (!CollectionUtils.isEmpty(taskList)) {
            for (Task materialList : taskList) {
                List<BannerMaterial> materialList2 = materialList.getMaterialList();
                if (!CollectionUtils.isEmpty(materialList2)) {
                    for (BannerMaterial next : materialList2) {
                        j.a("IAC -> handleAllMessages: " + next.toString());
                        if (!this.f53486b.containsKey(next.getMaterialId()) || p(next.getMaterialId(), next.getVersion())) {
                            this.f53485a.T3(next.getMaterialId(), next.getImageUrl(), next.getVersion());
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void r(Throwable th2) throws Exception {
        IAMException iAMException = new IAMException(-1, th2.getMessage());
        j.a("IAC -> handleAllMessages:doOnError=" + th2.getMessage());
        m.g(iAMException);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 s(List list) throws Exception {
        j.a("BannerMessageModule: handleShowMessage filter bannerTask");
        this.f53487c.clear();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            HitTask hitTask = (HitTask) it2.next();
            if (HitTask.PushType.BANNER.equals(hitTask.getPushType())) {
                this.f53487c.add(hitTask);
            }
        }
        if (this.f53487c.isEmpty() || CollectionUtils.isEmpty(this.f53487c.get(0).getTaskList())) {
            m.h(new com.tplink.libtpinappmessaging.model.a());
        }
        return z.fromIterable(this.f53487c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(Task task) throws Exception {
        j.a("BannerMessageModule: handleShowMessage filter show task");
        this.f53486b = this.f53485a.f4();
        List<BannerMaterial> materialList = task.getMaterialList();
        if (CollectionUtils.isEmpty(materialList)) {
            return;
        }
        if (o(this.f53486b, task)) {
            j.b("BannerMessageModule: hasAllDone ok");
            y(task);
            return;
        }
        for (BannerMaterial next : materialList) {
            if (!this.f53486b.containsKey(next.getMaterialId()) || p(next.getMaterialId(), next.getVersion())) {
                this.f53485a.V3(next.getMaterialId(), next.getImageUrl(), next.getVersion()).doOnNext(new h(this, task)).subscribeOn(b.b(a.a())).subscribe();
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int x(BannerMaterial bannerMaterial, BannerMaterial bannerMaterial2) {
        return bannerMaterial.getSequence() - bannerMaterial2.getSequence();
    }

    private void y(Task task) {
        List<BannerMaterial> materialList = task.getMaterialList();
        Collections.sort(materialList, new g());
        if (!CollectionUtils.isEmpty(materialList)) {
            for (BannerMaterial next : materialList) {
                String str = this.f53486b.get(next.getMaterialId());
                j.b("BannerMessageModule: showBanner toShowFileName=" + str);
                if (!e.b(str)) {
                    j.c("BannerMessageModule: showBanner fileIsExists=false");
                    return;
                }
                next.setFilePath(str);
                String webpageUrl = next.getWebpageUrl();
                String deepLinkUrl = next.getDeepLinkUrl();
                boolean isEmpty = TextUtils.isEmpty(webpageUrl);
                if (isEmpty) {
                    webpageUrl = deepLinkUrl;
                }
                next.setJumpUrl(webpageUrl);
                next.setJumpWebpage(!isEmpty);
            }
            com.tplink.libtpinappmessaging.model.a aVar = new com.tplink.libtpinappmessaging.model.a();
            aVar.j(task.getTaskId());
            aVar.f(HitTask.PushType.BANNER);
            aVar.f(task.getBusinessType());
            aVar.m(materialList);
            aVar.n(task.getPageList());
            for (f a10 : this.f53485a.m4()) {
                if (a10.a(aVar)) {
                    return;
                }
            }
            m.h(aVar);
        }
    }

    public void j() {
        this.f53487c.clear();
    }

    public void l() {
        j.a("BannerMessageModule: handleBannerMessage");
        n();
    }
}
