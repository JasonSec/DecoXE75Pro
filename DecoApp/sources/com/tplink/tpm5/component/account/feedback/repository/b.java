package com.tplink.tpm5.component.account.feedback.repository;

import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.account.feedback.repository.bo.results.FeedbackLogResult;
import io.reactivex.q;
import io.reactivex.z;

public class b extends d {
    protected b(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g(FeedbackLogResult feedbackLogResult) throws Exception {
        StringBuilder sb2;
        String str = feedbackLogResult.getProtocol() + "://" + ((c) this.networkContext).o() + ":" + feedbackLogResult.getPort();
        if (feedbackLogResult.getLogPath().startsWith(com.tplink.tpm5.component.more.wan.b.K)) {
            sb2 = new StringBuilder();
            sb2.append(str);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(com.tplink.tpm5.component.more.wan.b.K);
        }
        sb2.append(feedbackLogResult.getLogPath());
        return sb2.toString();
    }

    public z<String> f() {
        q<R> x02 = postRequestForGet(r.f56470w2, null, FeedbackLogResult.class).x0(new a(this));
        q<R> X0 = x02.X0("http://" + ((c) this.networkContext).o() + ":30000/log_export/feedback.log");
        return X0.F("http://" + ((c) this.networkContext).o() + ":30000/log_export/feedback.log").N1();
    }
}
