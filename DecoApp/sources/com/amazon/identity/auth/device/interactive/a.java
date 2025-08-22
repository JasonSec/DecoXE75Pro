package com.amazon.identity.auth.device.interactive;

import android.content.Context;
import android.net.Uri;
import com.amazon.identity.auth.device.interactive.d;
import com.amazon.identity.auth.device.workflow.WorkflowCancellation;
import java.util.Collections;
import java.util.Set;

public final class a<T extends d<S, U, V>, S, U, V> implements d<S, U, V> {

    /* renamed from: a  reason: collision with root package name */
    private String f17895a;

    /* renamed from: b  reason: collision with root package name */
    private Set<T> f17896b;

    public a(String str, Set<T> set) {
        this.f17895a = str;
        set = set == null ? Collections.emptySet() : set;
        this.f17896b = set;
        for (T t10 : set) {
            if (!str.equals(t10.h())) {
                throw new IllegalStateException("AggregateInteractiveListener created for request type \"" + str + "\" but received listener with request type \"" + t10.h() + "\"");
            }
        }
    }

    public void a(V v10) {
        for (T a10 : this.f17896b) {
            a10.a(v10);
        }
    }

    public void e(U u10) {
        for (T e10 : this.f17896b) {
            e10.e(u10);
        }
    }

    public void f(Context context, InteractiveRequestRecord interactiveRequestRecord, WorkflowCancellation workflowCancellation) {
        for (T f10 : this.f17896b) {
            f10.f(context, interactiveRequestRecord, workflowCancellation);
        }
    }

    public void g(Context context, InteractiveRequestRecord interactiveRequestRecord, Uri uri) {
        for (T g10 : this.f17896b) {
            g10.g(context, interactiveRequestRecord, uri);
        }
    }

    public String h() {
        return this.f17895a;
    }

    public void i(Context context, InteractiveRequestRecord interactiveRequestRecord, Exception exc) {
        for (T i10 : this.f17896b) {
            i10.i(context, interactiveRequestRecord, exc);
        }
    }

    public void onSuccess(S s10) {
        for (T onSuccess : this.f17896b) {
            onSuccess.onSuccess(s10);
        }
    }
}
