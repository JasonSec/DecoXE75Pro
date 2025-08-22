package com.amazon.identity.auth.device.workflow;

import android.os.Bundle;
import com.amazon.identity.auth.device.workflow.WorkflowConstants;

public final class WorkflowCancellation {

    /* renamed from: a  reason: collision with root package name */
    private final Cause f17983a;

    /* renamed from: b  reason: collision with root package name */
    private final String f17984b;

    public enum Cause {
        USER_TERMINATED;

        static Cause fromCode(int i10) {
            return USER_TERMINATED;
        }
    }

    public WorkflowCancellation(Bundle bundle) {
        this(Cause.fromCode(bundle.getInt(WorkflowConstants.API.CANCELLATION_CODE.val)), bundle.getString(WorkflowConstants.API.CANCELLATION_DESCRIPTION.val));
    }

    public WorkflowCancellation(Cause cause, String str) {
        this.f17983a = cause;
        this.f17984b = str;
    }

    public Cause a() {
        return this.f17983a;
    }

    public String b() {
        return this.f17984b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WorkflowCancellation.class != obj.getClass()) {
            return false;
        }
        WorkflowCancellation workflowCancellation = (WorkflowCancellation) obj;
        if (this.f17983a != workflowCancellation.f17983a) {
            return false;
        }
        String str = this.f17984b;
        String str2 = workflowCancellation.f17984b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Cause cause = this.f17983a;
        int i10 = 0;
        int hashCode = ((cause == null ? 0 : cause.hashCode()) + 31) * 31;
        String str = this.f17984b;
        if (str != null) {
            i10 = str.hashCode();
        }
        return hashCode + i10;
    }

    public String toString() {
        return String.format("%s {cause='%s', description='%s'}", new Object[]{super.toString(), this.f17983a.toString(), this.f17984b});
    }
}
