package com.tplink.apps.network.tapo.transport.remote;

import androidx.core.app.NotificationCompat;
import com.google.gson.i;
import com.tplink.apps.network.tapo.TPIoTRequest;
import com.tplink.apps.network.tapo.TPIoTResponse;
import com.tplink.apps.network.tapo.exception.IoTTransportException;
import com.tplink.apps.network.tapo.transport.IoTAbstractTransport;
import com.tplink.apps.network.tapo.transport.remote.MultiRequest.MultiRequestQueue;
import com.tplink.apps.network.tapo.transport.remote.MultiRequest.RequestMethod;
import com.tplink.cloud.bean.common.CloudParams;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.passthrough.params.PassThroughParams;
import com.tplink.cloud.bean.passthrough.result.PassThroughResult;
import io.reactivex.b0;
import io.reactivex.c0;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.c;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import lb.n;
import ob.a;
import ol.g;
import ol.o;
import ol.r;

public class IoTPassThroughTransport extends IoTAbstractTransport {
    /* access modifiers changed from: private */
    public MultiRequestQueue ioTRequestList = new MultiRequestQueue();
    private b mLooperQueueDisposable;
    /* access modifiers changed from: private */
    public c<TPIoTRequest> mLooperQueueSubject = PublishSubject.l().j();
    /* access modifiers changed from: private */
    public n passThroughApi;
    /* access modifiers changed from: private */
    public IoTPassThroughTransportParams tpIoTPassThroughTransportParams;

    public IoTPassThroughTransport(IoTPassThroughTransportParams ioTPassThroughTransportParams) {
        this.tpIoTPassThroughTransportParams = ioTPassThroughTransportParams;
        this.passThroughApi = (n) ioTPassThroughTransportParams.getAccountContext().h().m(n.class);
        RequestMethod.init();
        loopRequestQueue();
    }

    private void loopRequestQueue() {
        this.mLooperQueueDisposable = this.mLooperQueueSubject.observeOn(io.reactivex.schedulers.b.d()).filter(new r<TPIoTRequest>() {
            public boolean test(TPIoTRequest tPIoTRequest) throws Exception {
                return !IoTPassThroughTransport.this.ioTRequestList.isEmpty();
            }
        }).map(new o<TPIoTRequest, CloudParams<PassThroughParams>>() {
            public CloudParams<PassThroughParams> apply(TPIoTRequest tPIoTRequest) throws Exception {
                return new CloudParams<>(a.d.M, new PassThroughParams(IoTPassThroughTransport.this.tpIoTPassThroughTransportParams.getDeviceId(), IoTPassThroughTransport.this.ioTRequestList.getMultiRequest()));
            }
        }).flatMap(new o<CloudParams<PassThroughParams>, e0<CloudResult<PassThroughResult>>>() {
            public e0<CloudResult<PassThroughResult>> apply(CloudParams<PassThroughParams> cloudParams) throws Exception {
                return IoTPassThroughTransport.this.passThroughApi.a(IoTPassThroughTransport.this.tpIoTPassThroughTransportParams.getHost(), cloudParams).onErrorResumeNext(new o<Throwable, e0<CloudResult<PassThroughResult>>>() {
                    public e0<CloudResult<PassThroughResult>> apply(Throwable th2) throws Exception {
                        IoTPassThroughTransport.this.ioTRequestList.postResponseFailed(th2);
                        return z.just(new CloudResult());
                    }
                });
            }
        }).subscribe(new g<CloudResult<PassThroughResult>>() {
            public void accept(CloudResult<PassThroughResult> cloudResult) throws Exception {
                if (IoTPassThroughTransport.this.ioTRequestList.isPreviousRequestIsMultiRequestType()) {
                    IoTPassThroughTransport.this.parserResponses(cloudResult);
                } else {
                    IoTPassThroughTransport.this.parserResponseWhenNoInMultiRequest(cloudResult);
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public void parserResponseWhenNoInMultiRequest(CloudResult<PassThroughResult> cloudResult) {
        if (cloudResult == null) {
            this.ioTRequestList.postResponseFailed(new IoTTransportException(1200));
        } else if (cloudResult.getErrorCode() != 0) {
            this.ioTRequestList.postResponseFailed(new IoTTransportException(cloudResult.getErrorCode()));
        } else if (cloudResult.getResult() == null) {
            this.ioTRequestList.postResponseFailed(new IoTTransportException(1200));
        } else if (cloudResult.getResult().getResponseData() == null) {
            this.ioTRequestList.postResponseFailed(new IoTTransportException(1200));
        } else {
            TPIoTResponse tPIoTResponse = new TPIoTResponse();
            tPIoTResponse.setResult(cloudResult.getResult().getResponseData().toString());
            this.ioTRequestList.postResponseSuccess(tPIoTResponse);
        }
    }

    /* access modifiers changed from: private */
    public void parserResponses(CloudResult<PassThroughResult> cloudResult) {
        if (cloudResult == null) {
            this.ioTRequestList.postResponseFailed(new IoTTransportException(1200));
        } else if (cloudResult.getErrorCode() != 0) {
            this.ioTRequestList.postResponseFailed(new IoTTransportException(cloudResult.getErrorCode()));
        } else if (cloudResult.getResult() == null) {
            this.ioTRequestList.postResponseFailed(new IoTTransportException(1200));
        } else {
            i responseData = cloudResult.getResult().getResponseData();
            if (responseData == null) {
                this.ioTRequestList.postResponseFailed(new IoTTransportException(1200));
            } else if (responseData.t().Z("error_code").o() != 0) {
                this.ioTRequestList.postResponseFailed(new IoTTransportException(1200));
            } else {
                Iterator<i> it2 = responseData.t().Z("result").t().Z("responses").p().iterator();
                while (it2.hasNext()) {
                    i next = it2.next();
                    TPIoTResponse tPIoTResponse = new TPIoTResponse();
                    tPIoTResponse.setErrorCode(next.t().Z("error_code") == null ? -1 : next.t().Z("error_code").o());
                    tPIoTResponse.setErrorMsg(next.t().Z(NotificationCompat.f8188s0) == null ? "" : next.t().Z(NotificationCompat.f8188s0).G());
                    tPIoTResponse.setResult(next.t().toString());
                    this.ioTRequestList.postResponseSuccess(tPIoTResponse);
                }
            }
        }
    }

    public void onClear() {
        b bVar = this.mLooperQueueDisposable;
        if (bVar != null) {
            bVar.dispose();
            this.mLooperQueueDisposable = null;
        }
        super.onClear();
    }

    public <T> z<TPIoTResponse> postRequest(final TPIoTRequest<T> tPIoTRequest) {
        return z.just(Boolean.valueOf(isAvailable())).flatMap(new o<Boolean, e0<TPIoTResponse>>() {
            public e0<TPIoTResponse> apply(Boolean bool) throws Exception {
                return bool.booleanValue() ? z.create(new c0<TPIoTResponse>() {
                    public void subscribe(b0<TPIoTResponse> b0Var) throws Exception {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(b0Var);
                        IoTPassThroughTransport.this.ioTRequestList.addEmitter(tPIoTRequest, arrayList);
                        IoTPassThroughTransport.this.ioTRequestList.add(tPIoTRequest);
                        IoTPassThroughTransport.this.mLooperQueueSubject.onNext(tPIoTRequest);
                    }
                }) : z.error((Throwable) new IoTTransportException(1002));
            }
        });
    }

    public void updateTransportParams(IoTPassThroughTransportParams ioTPassThroughTransportParams) {
        this.tpIoTPassThroughTransportParams = ioTPassThroughTransportParams;
        this.passThroughApi = (n) ioTPassThroughTransportParams.getAccountContext().h().m(n.class);
    }
}
