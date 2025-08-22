package com.amazon.identity.auth.device.workflow;

import android.content.Context;
import android.net.Uri;
import com.amazon.identity.auth.device.interactive.InteractiveRequestRecord;
import com.amazon.identity.auth.device.interactive.d;
import com.amazon.identity.auth.map.device.utils.a;
import org.json.JSONObject;

public abstract class b<T, U, V> implements d<T, U, V> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f18001a = "com.amazon.identity.auth.device.workflow.b";

    public final void f(Context context, InteractiveRequestRecord interactiveRequestRecord, WorkflowCancellation workflowCancellation) {
        a.a(f18001a, "onRequestCancel");
        j(context, interactiveRequestRecord, workflowCancellation);
    }

    public final void g(Context context, InteractiveRequestRecord interactiveRequestRecord, Uri uri) {
        f fVar = new f(uri);
        if (fVar.d()) {
            String str = f18001a;
            a.a(str, "onRequestCompletion failure: " + fVar.b().getMessage());
            k(context, interactiveRequestRecord, fVar.b());
            return;
        }
        String str2 = f18001a;
        a.l(str2, "onRequestCompletion success", "result=" + fVar.c());
        l(context, interactiveRequestRecord, fVar.c());
    }

    public final void i(Context context, InteractiveRequestRecord interactiveRequestRecord, Exception exc) {
        String str = f18001a;
        a.a(str, "onRequestError: " + exc.getMessage());
        k(context, interactiveRequestRecord, exc);
    }

    /* access modifiers changed from: protected */
    public abstract void j(Context context, InteractiveRequestRecord interactiveRequestRecord, WorkflowCancellation workflowCancellation);

    /* access modifiers changed from: protected */
    public abstract void k(Context context, InteractiveRequestRecord interactiveRequestRecord, Exception exc);

    /* access modifiers changed from: protected */
    public abstract void l(Context context, InteractiveRequestRecord interactiveRequestRecord, JSONObject jSONObject);
}
