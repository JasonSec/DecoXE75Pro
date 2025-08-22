package com.amazon.identity.auth.device.interactive;

import android.content.Context;
import android.net.Uri;
import com.amazon.identity.auth.device.workflow.WorkflowCancellation;

public interface i {
    void f(Context context, InteractiveRequestRecord interactiveRequestRecord, WorkflowCancellation workflowCancellation);

    void g(Context context, InteractiveRequestRecord interactiveRequestRecord, Uri uri);

    void i(Context context, InteractiveRequestRecord interactiveRequestRecord, Exception exc);
}
