package ad;

import android.text.TextUtils;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.libtpinappmessaging.cloud.b;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import com.tplink.libtpinappmessaging.model.g;
import com.tplink.libtpinappmessaging.model.j;
import com.tplink.libtpinappmessaging.utils.m;
import com.tplink.libtpinappmessaging.utils.o;
import dd.f;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class a0 {

    /* renamed from: b  reason: collision with root package name */
    private static final String f53465b = "a0";

    /* renamed from: a  reason: collision with root package name */
    private IAMRepository f53466a;

    public a0(IAMRepository iAMRepository) {
        this.f53466a = iAMRepository;
    }

    private void c(List<HitTask> list, String str, boolean z10) {
        for (HitTask next : list) {
            if (HitTask.PushType.NOTIFICATION_WEB_PAGE.equals(next.getPushType()) || HitTask.PushType.NOTIFICATION_MODAL.equals(next.getPushType())) {
                List<Task> taskList = next.getTaskList();
                if (!CollectionUtils.isEmpty(taskList)) {
                    Collections.sort(taskList, new y());
                    Iterator<Task> it2 = taskList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            continue;
                            break;
                        }
                        Task next2 = it2.next();
                        if (!(next2 == null || next2.getTaskId() == null || !next2.getTaskId().equals(str))) {
                            if (HitTask.PushType.NOTIFICATION_WEB_PAGE.equals(next.getPushType()) && next2.getMaterial() != null && !TextUtils.isEmpty(next2.getMaterial().getWebPageUrl())) {
                                j jVar = new j();
                                jVar.l(next2.getMaterial().getWebPageUrl());
                                jVar.j(next2.getTaskId());
                                jVar.f(next2.getBusinessType());
                                jVar.i(next.getPushType());
                                m.m(jVar);
                                this.f53466a.b6(next2.getTaskId());
                                return;
                            } else if (z10 && HitTask.PushType.NOTIFICATION_MODAL.equals(next.getPushType()) && next2.getMaterial() != null && !TextUtils.isEmpty(next2.getMaterial().getImageUrl())) {
                                Map<String, String> f42 = this.f53466a.f4();
                                String imageUrl = f42.containsKey(next2.getMaterialId()) ? f42.get(next2.getMaterialId()) : next2.getMaterial().getImageUrl();
                                g gVar = new g();
                                gVar.n(imageUrl);
                                String webPageUrl = next2.getMaterial().getWebPageUrl();
                                String deepLinkUrl = next2.getMaterial().getDeepLinkUrl();
                                boolean isEmpty = TextUtils.isEmpty(webPageUrl);
                                if (isEmpty) {
                                    webPageUrl = deepLinkUrl;
                                }
                                gVar.o(webPageUrl);
                                gVar.p(!isEmpty);
                                gVar.j(next2.getTaskId());
                                gVar.f(next2.getBusinessType());
                                gVar.i(next.getPushType());
                                for (f a10 : this.f53466a.m4()) {
                                    if (a10.a(gVar)) {
                                    }
                                }
                                m.m(gVar);
                                return;
                            }
                        }
                    }
                } else {
                    continue;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int g(Task task, Task task2) {
        return task.getPriority() - task2.getPriority();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(String str, boolean z10, List list) throws Exception {
        com.tplink.libtpinappmessaging.utils.j.b(f53465b + " filterMessage hitTasks: " + com.tplink.libtpinappmessaging.utils.f.f55640a.z(list) + " taskId: " + str);
        c(list, str, z10);
    }

    public void d(RemoteMessage remoteMessage) {
        if (remoteMessage != null) {
            String c10 = o.c(remoteMessage);
            if (!TextUtils.isEmpty(c10)) {
                e(c10);
            }
        }
    }

    public void e(String str) {
        f(str, true);
    }

    public void f(String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.f53466a.b4())) {
            com.tplink.libtpinappmessaging.utils.j.b(f53465b + "handleNotificationMessage taskId:" + str);
            (!this.f53466a.M3(str) ? this.f53466a.D5() : this.f53466a.s4()).doOnNext(new z(this, str, z10)).doOnError(new b()).subscribe();
        }
    }
}
