package ad;

import android.text.TextUtils;
import android.util.Log;
import cd.a;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import com.tplink.libtpinappmessaging.model.IAMException;
import com.tplink.libtpinappmessaging.model.c;
import com.tplink.libtpinappmessaging.model.i;
import com.tplink.libtpinappmessaging.utils.e;
import com.tplink.libtpinappmessaging.utils.j;
import com.tplink.libtpinappmessaging.utils.m;
import com.tplink.libtpinappmessaging.utils.p;
import dd.f;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class s0 {

    /* renamed from: c  reason: collision with root package name */
    private static volatile boolean f53505c = false;

    /* renamed from: d  reason: collision with root package name */
    private static final int f53506d = 300;

    /* renamed from: a  reason: collision with root package name */
    private IAMRepository f53507a;

    /* renamed from: b  reason: collision with root package name */
    private p f53508b;

    public s0(IAMRepository iAMRepository, int i10) {
        this.f53507a = iAMRepository;
        this.f53508b = new p(i10);
    }

    private void i() {
        m.p(new IAMException(-1, "no cache hit!"));
        v();
    }

    private void j(c cVar) {
        HitTask hitTask;
        List<Task> taskList;
        if (cVar != null && cVar.c() && !f53505c && (hitTask = this.f53507a.u4().get(0)) != null && (taskList = hitTask.getTaskList()) != null && !taskList.isEmpty()) {
            for (Task next : taskList) {
                if (cVar.b().equals(next.getMaterialId()) && next.isShow() && !TextUtils.isEmpty(cVar.a()) && e.b(cVar.a())) {
                    i iVar = new i();
                    iVar.o(cVar.a());
                    iVar.p(next.getMaterial().getWebPageUrl());
                    iVar.n(next.getMaterial().getDeepLinkUrl());
                    iVar.j(next.getTaskId());
                    iVar.f(next.getBusinessType());
                    iVar.i(hitTask.getPushType());
                    iVar.g(next.getMaterial().getImageDescription());
                    for (f a10 : this.f53507a.m4()) {
                        if (a10.a(iVar)) {
                        }
                    }
                    f53505c = true;
                    this.f53508b.cancel();
                    m.q(iVar);
                    this.f53507a.b6(next.getTaskId());
                    return;
                }
            }
        }
    }

    private void l(boolean z10) {
        if (!TextUtils.isEmpty(this.f53507a.b4()) && this.f53507a.t4().contains(HitTask.PushType.SPLASH) && !TextUtils.isEmpty(this.f53507a.o4())) {
            if (!z10) {
                this.f53508b.start();
            }
            this.f53507a.H5().flatMap(new o0(this, z10)).flatMap(new p0(this)).doOnNext(new q0(this, z10)).doOnError(new r0(this, z10)).subscribeOn(b.b(a.a())).subscribe();
        } else if (!z10) {
            m.p(new IAMException(-3, "cached AccountId empty!"));
        }
    }

    private void m(List<Task> list, Map<String, String> map, String str, List<String> list2) {
        String str2;
        String str3;
        if (!list.isEmpty()) {
            Collections.sort(list, new k0());
            for (Task next : list) {
                if (next.isShow()) {
                    String materialId = next.getMaterialId();
                    String str4 = map.get(materialId);
                    if (next.getMaterial() != null) {
                        str3 = next.getMaterial().getWebPageUrl();
                        str2 = next.getMaterial().getDeepLinkUrl();
                    } else {
                        str3 = "";
                        str2 = str3;
                    }
                    if (!e.b(str4)) {
                        list2.add(materialId);
                    } else if (!TextUtils.isEmpty(str4)) {
                        i iVar = new i();
                        iVar.o(str4);
                        iVar.p(str3);
                        iVar.n(str2);
                        iVar.j(next.getTaskId());
                        iVar.f(next.getBusinessType());
                        iVar.i(str);
                        iVar.g(next.getMaterial().getImageDescription());
                        for (f a10 : this.f53507a.m4()) {
                            if (a10.a(iVar)) {
                            }
                        }
                        f53505c = true;
                        this.f53508b.cancel();
                        m.q(iVar);
                        this.f53507a.b6(next.getTaskId());
                        return;
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            l(false);
        } else {
            i();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(Throwable th2) throws Exception {
        i();
        j.a(Log.getStackTraceString(th2));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int p(Task task, Task task2) {
        return task.getPriority() - task2.getPriority();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 q(boolean z10, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            Map<String, String> g42 = this.f53507a.g4();
            List<HitTask> u42 = this.f53507a.u4();
            if (!u42.isEmpty()) {
                HitTask hitTask = u42.get(0);
                List<Task> taskList = hitTask.getTaskList();
                if (taskList != null) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<Task> arrayList3 = new ArrayList<>();
                    for (Task next : taskList) {
                        if (g42.containsKey(next.getMaterialId())) {
                            arrayList.add(next);
                        } else {
                            arrayList3.add(next);
                        }
                    }
                    for (String next2 : g42.keySet()) {
                        Iterator<Task> it2 = taskList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (it2.next().getMaterialId().equals(next2)) {
                                    break;
                                }
                            } else {
                                arrayList2.add(next2);
                                break;
                            }
                        }
                    }
                    if (!z10) {
                        m(arrayList, g42, hitTask.getPushType(), arrayList2);
                    }
                    if (!arrayList2.isEmpty()) {
                        this.f53507a.Q3(arrayList2);
                    }
                    Collections.sort(arrayList3, new l0());
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    for (Task task : arrayList3) {
                        if (task.isShow()) {
                            arrayList4.add(task);
                        } else {
                            arrayList5.add(task);
                        }
                    }
                    if (!z10 && arrayList4.isEmpty() && !f53505c) {
                        this.f53508b.cancel();
                        f53505c = true;
                        m.p(new IAMException(-1, "need download res task list empty!"));
                    }
                    arrayList4.addAll(arrayList5);
                    return z.fromIterable(arrayList4);
                }
            } else {
                this.f53507a.P3();
            }
        }
        return z.error((Throwable) new IAMException(-1, "have no active task"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 r(Task task) throws Exception {
        return (TextUtils.isEmpty(task.getMaterialId()) || task.getMaterial() == null || TextUtils.isEmpty(task.getMaterial().getImageUrl())) ? z.error((Throwable) new IAMException(-1, "task param error")) : this.f53507a.Z3(task.getMaterialId(), task.getMaterial().getImageUrl(), true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(boolean z10, c cVar) throws Exception {
        if (!z10) {
            j(cVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(boolean z10, Throwable th2) throws Exception {
        j.a(Log.getStackTraceString(th2));
        if (!z10) {
            this.f53508b.cancel();
            m.p(new IAMException(-1, th2.getMessage()));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int u(Task task, Task task2) {
        return task.getPriority() - task2.getPriority();
    }

    public void k() {
        z.just(Boolean.valueOf(this.f53507a.G3())).timeout(300, TimeUnit.MILLISECONDS).doOnNext(new m0(this)).doOnError(new n0(this)).subscribe();
    }

    public void v() {
        l(true);
    }
}
