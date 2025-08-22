package ad;

import android.text.TextUtils;
import cd.a;
import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import com.tplink.libtpinappmessaging.model.h;
import com.tplink.libtpinappmessaging.utils.e;
import com.tplink.libtpinappmessaging.utils.m;
import dd.f;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class j0 {

    /* renamed from: g  reason: collision with root package name */
    private static final String f53478g = "j0";

    /* renamed from: a  reason: collision with root package name */
    private IAMRepository f53479a;

    /* renamed from: b  reason: collision with root package name */
    private final List<HitTask> f53480b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private Map<String, String> f53481c;

    /* renamed from: d  reason: collision with root package name */
    private int f53482d = 1;

    /* renamed from: e  reason: collision with root package name */
    private String f53483e = "";

    /* renamed from: f  reason: collision with root package name */
    private String f53484f = "";

    public j0(IAMRepository iAMRepository) {
        this.f53479a = iAMRepository;
    }

    private h j(Task task, String str) {
        h hVar = new h();
        hVar.m(str);
        hVar.n(task.getRatingContext());
        hVar.j(task.getTaskId());
        hVar.f(task.getBusinessType());
        hVar.i(HitTask.PushType.RATING);
        return hVar;
    }

    /* access modifiers changed from: private */
    public void k() {
        z.fromIterable(this.f53480b).doOnNext(new b0(this)).doOnError(new c0()).subscribeOn(b.b(a.a())).subscribe();
    }

    private void n(boolean z10) {
        this.f53479a.s4().flatMap(new d0(this)).flatMap(new e0()).filter(new c()).filter(new f0(this)).doOnNext(new g0(this, z10)).doOnError(new h0()).doOnComplete(new i0(this)).subscribeOn(b.b(a.a())).subscribe();
    }

    private boolean o(String str) {
        return this.f53479a.D4(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(HitTask hitTask) throws Exception {
        this.f53481c = this.f53479a.f4();
        List<Task> taskList = hitTask.getTaskList();
        if (!CollectionUtils.isEmpty(taskList)) {
            for (Task next : taskList) {
                this.f53479a.X3(next.getMaterialId(), next.getMaterial().getImageUrl(), false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 r(List list) throws Exception {
        this.f53480b.clear();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            HitTask hitTask = (HitTask) it2.next();
            if (HitTask.PushType.RATING.equals(hitTask.getPushType())) {
                this.f53480b.add(hitTask);
            }
        }
        return z.fromIterable(this.f53480b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean t(Task task) throws Exception {
        return o(task.getTaskId());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(boolean z10, Task task) throws Exception {
        Map<String, String> f42 = this.f53479a.f4();
        this.f53481c = f42;
        if (f42.containsKey(task.getMaterialId())) {
            w(task, z10);
        } else if (task.getMaterial() != null && task.getPageList() != null) {
            if ((z10 && task.getPageList().contains(this.f53483e)) || (!z10 && task.getPageList().contains(this.f53484f))) {
                h j10 = j(task, z10 ? this.f53483e : this.f53484f);
                for (f a10 : this.f53479a.m4()) {
                    if (a10.a(j10)) {
                        return;
                    }
                }
                if (z10) {
                    x(j10.e());
                }
                m.m(j10);
            }
        }
    }

    private void w(Task task, boolean z10) {
        if (task.getMaterial() != null && task.getPageList() != null) {
            String str = this.f53481c.get(task.getMaterialId());
            if (e.b(str) && !TextUtils.isEmpty(str)) {
                if ((z10 && task.getPageList().contains(this.f53483e)) || (!z10 && task.getPageList().contains(this.f53484f))) {
                    h j10 = j(task, z10 ? this.f53483e : this.f53484f);
                    for (f a10 : this.f53479a.m4()) {
                        if (a10.a(j10)) {
                            return;
                        }
                    }
                    if (z10) {
                        x(j10.e());
                    }
                    m.m(j10);
                }
            }
        }
    }

    private void x(String str) {
        this.f53479a.Z5(str, this.f53482d);
        this.f53479a.Q5(true);
    }

    public void i() {
        this.f53480b.clear();
    }

    public void l(String str) {
        if (!TextUtils.isEmpty(this.f53479a.b4())) {
            this.f53483e = str;
            n(true);
        }
    }

    public void m(String str) {
        if (!TextUtils.isEmpty(this.f53479a.b4())) {
            this.f53484f = str;
            n(false);
        }
    }
}
