package ad;

import android.text.TextUtils;
import com.tplink.libtpinappmessaging.cloud.b;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import com.tplink.libtpinappmessaging.model.j;
import com.tplink.libtpinappmessaging.utils.m;
import dd.f;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class v0 {

    /* renamed from: a  reason: collision with root package name */
    private IAMRepository f53512a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Integer> f53513b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private int f53514c = 1;

    public v0(IAMRepository iAMRepository) {
        this.f53512a = iAMRepository;
    }

    private boolean c() {
        return !TextUtils.isEmpty(this.f53512a.b4());
    }

    private boolean d(String str) {
        return this.f53513b.get(str) == null || this.f53513b.get(str).intValue() < this.f53514c;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int f(Task task, Task task2) {
        return task.getPriority() - task2.getPriority();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(String str, List list) throws Exception {
        List<Task> taskList;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            HitTask hitTask = (HitTask) it2.next();
            if (HitTask.PushType.WEB_PAGE.equals(hitTask.getPushType()) && (taskList = hitTask.getTaskList()) != null && !taskList.isEmpty()) {
                Collections.sort(taskList, new u0());
                for (Task next : taskList) {
                    if (next != null && next.getPageList() != null && next.getPageList().contains(str) && next.isShow()) {
                        if (next.getMaterial() != null) {
                            j jVar = new j();
                            jVar.l(next.getMaterial().getWebPageUrl());
                            jVar.j(next.getTaskId());
                            jVar.f(next.getBusinessType());
                            jVar.i(hitTask.getPushType());
                            for (f a10 : this.f53512a.m4()) {
                                if (a10.a(jVar)) {
                                }
                            }
                            m.m(jVar);
                            this.f53512a.b6(next.getTaskId());
                            if (this.f53513b.get(str) == null) {
                                this.f53513b.put(str, 1);
                                return;
                            }
                            this.f53513b.put(str, Integer.valueOf(this.f53513b.get(str).intValue() + 1));
                            return;
                        }
                        return;
                    }
                }
                continue;
            }
        }
    }

    public void e(String str) {
        if (c() && d(str)) {
            this.f53512a.s4().doOnNext(new t0(this, str)).doOnError(new b()).subscribe();
        }
    }

    public void h() {
        if (c()) {
            this.f53512a.F5().doOnError(new b()).subscribe();
        }
    }

    public void i(int i10) {
        this.f53514c = i10;
    }
}
