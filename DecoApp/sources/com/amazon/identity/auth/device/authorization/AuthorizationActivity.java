package com.amazon.identity.auth.device.authorization;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import com.amazon.identity.auth.device.workflow.WorkflowActivity;
import com.amazon.identity.auth.map.device.utils.a;

@SuppressLint({"Registered"})
public class AuthorizationActivity extends Activity {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17460a = "com.amazon.identity.auth.device.authorization.AuthorizationActivity";

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String str = f17460a;
        a.a(str, "onCreate");
        WorkflowActivity.a(getIntent().getData(), this, str);
        a.a(str, "finish");
        finish();
    }
}
