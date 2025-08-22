package chip.devicecontroller;

import javax.annotation.Nullable;

public class ReportCallbackJni {
    private long callbackHandle;
    private ReportCallback wrappedReportCallback;
    @Nullable
    private ResubscriptionAttemptCallback wrappedResubscriptionAttemptCallback;
    @Nullable
    private SubscriptionEstablishedCallback wrappedSubscriptionEstablishedCallback;

    public ReportCallbackJni(@Nullable SubscriptionEstablishedCallback subscriptionEstablishedCallback, ReportCallback reportCallback, ResubscriptionAttemptCallback resubscriptionAttemptCallback) {
        this.wrappedSubscriptionEstablishedCallback = subscriptionEstablishedCallback;
        this.wrappedReportCallback = reportCallback;
        this.wrappedResubscriptionAttemptCallback = resubscriptionAttemptCallback;
        this.callbackHandle = newCallback(subscriptionEstablishedCallback, reportCallback, resubscriptionAttemptCallback);
    }

    private native void deleteCallback(long j10);

    private native long newCallback(@Nullable SubscriptionEstablishedCallback subscriptionEstablishedCallback, ReportCallback reportCallback, @Nullable ResubscriptionAttemptCallback resubscriptionAttemptCallback);

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        super.finalize();
        long j10 = this.callbackHandle;
        if (j10 != 0) {
            deleteCallback(j10);
            this.callbackHandle = 0;
        }
    }

    /* access modifiers changed from: package-private */
    public long getCallbackHandle() {
        return this.callbackHandle;
    }
}
