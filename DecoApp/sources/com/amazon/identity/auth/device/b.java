package com.amazon.identity.auth.device;

import android.content.Context;
import android.content.Intent;
import com.amazon.identity.auth.device.authorization.AuthorizationActivity;
import com.amazon.identity.auth.device.workflow.WorkflowActivity;

final class b {

    /* renamed from: a  reason: collision with root package name */
    private Boolean f17631a;

    /* renamed from: b  reason: collision with root package name */
    private Boolean f17632b;

    b() {
    }

    public boolean a(Context context) {
        if (this.f17631a == null) {
            this.f17631a = Boolean.valueOf(b(context, new Intent(context, AuthorizationActivity.class)));
        }
        return this.f17631a.booleanValue();
    }

    /* access modifiers changed from: package-private */
    public boolean b(Context context, Intent intent) {
        return !context.getPackageManager().queryIntentActivities(intent, 65536).isEmpty();
    }

    public boolean c(Context context) {
        if (this.f17632b == null) {
            this.f17632b = Boolean.valueOf(b(context, new Intent(context, WorkflowActivity.class)));
        }
        return this.f17632b.booleanValue();
    }
}
