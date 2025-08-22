package ad;

import android.text.TextUtils;
import cd.a;
import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import com.tplink.libtpinappmessaging.model.c;
import com.tplink.libtpinappmessaging.model.g;
import com.tplink.libtpinappmessaging.utils.e;
import com.tplink.libtpinappmessaging.utils.m;
import dd.f;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class x {

    /* renamed from: g  reason: collision with root package name */
    private static final String f53516g = "x";

    /* renamed from: a  reason: collision with root package name */
    private IAMRepository f53517a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Integer> f53518b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final List<HitTask> f53519c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private Map<String, String> f53520d;

    /* renamed from: e  reason: collision with root package name */
    private int f53521e = 1;

    /* renamed from: f  reason: collision with root package name */
    private String f53522f = "";

    public x(IAMRepository iAMRepository) {
        this.f53517a = iAMRepository;
    }

    private boolean h(String str) {
        return this.f53518b.get(str) == null || this.f53518b.get(str).intValue() < this.f53521e;
    }

    private g j(Task task, String str) {
        String webPageUrl = task.getMaterial().getWebPageUrl();
        String deepLinkUrl = task.getMaterial().getDeepLinkUrl();
        boolean isEmpty = TextUtils.isEmpty(webPageUrl);
        if (isEmpty) {
            webPageUrl = deepLinkUrl;
        }
        boolean z10 = !isEmpty;
        g gVar = new g();
        gVar.n(str);
        gVar.o(webPageUrl);
        gVar.p(z10);
        gVar.j(task.getTaskId());
        gVar.f(task.getBusinessType());
        gVar.i(HitTask.PushType.MODAL);
        gVar.g(task.getMaterial().getImageDescription());
        return gVar;
    }

    /* access modifiers changed from: private */
    public void k() {
        z.fromIterable(this.f53519c).doOnNext(new q(this)).doOnError(new r()).subscribeOn(b.b(a.a())).subscribe();
    }

    private void l(c cVar, Task task) {
        if (cVar != null && cVar.c()) {
            v(task);
        }
    }

    private void n() {
        this.f53517a.s4().flatMap(new s(this)).flatMap(new t()).filter(new c()).doOnNext(new u(this)).doOnError(new v()).doOnComplete(new w(this)).subscribeOn(b.b(a.a())).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(HitTask hitTask) throws Exception {
        this.f53520d = this.f53517a.f4();
        List<Task> taskList = hitTask.getTaskList();
        if (!CollectionUtils.isEmpty(taskList)) {
            for (Task next : taskList) {
                this.f53517a.X3(next.getMaterialId(), next.getMaterial().getImageUrl(), false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 q(List list) throws Exception {
        this.f53519c.clear();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            HitTask hitTask = (HitTask) it2.next();
            if (HitTask.PushType.MODAL.equals(hitTask.getPushType())) {
                this.f53519c.add(hitTask);
            }
        }
        return z.fromIterable(this.f53519c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(Task task) throws Exception {
        Map<String, String> f42 = this.f53517a.f4();
        this.f53520d = f42;
        if (f42.containsKey(task.getMaterialId())) {
            v(task);
        } else if (task.getMaterial() != null && task.getPageList() != null && task.getPageList().contains(this.f53522f)) {
            String imageUrl = task.getMaterial().getImageUrl();
            if (!TextUtils.isEmpty(imageUrl)) {
                g j10 = j(task, imageUrl);
                for (f a10 : this.f53517a.m4()) {
                    if (a10.a(j10)) {
                        return;
                    }
                }
                m.m(j10);
                this.f53517a.b6(task.getTaskId());
                w(this.f53522f);
            }
        }
    }

    private void v(Task task) {
        if (task.getMaterial() != null && task.getPageList() != null && task.getPageList().contains(this.f53522f)) {
            String str = this.f53520d.get(task.getMaterialId());
            if (e.b(str) && !TextUtils.isEmpty(str)) {
                g j10 = j(task, str);
                for (f a10 : this.f53517a.m4()) {
                    if (a10.a(j10)) {
                        return;
                    }
                }
                m.m(j10);
                this.f53517a.b6(task.getTaskId());
                w(this.f53522f);
            }
        }
    }

    private void w(String str) {
        if (this.f53518b.get(str) == null) {
            this.f53518b.put(str, 1);
            return;
        }
        this.f53518b.put(str, Integer.valueOf(this.f53518b.get(str).intValue() + 1));
    }

    public void i() {
        this.f53519c.clear();
    }

    public void m(String str) {
        if (!TextUtils.isEmpty(this.f53517a.b4()) && h(str)) {
            this.f53522f = str;
            n();
        }
    }

    public void u(int i10) {
        this.f53521e = i10;
    }
}
