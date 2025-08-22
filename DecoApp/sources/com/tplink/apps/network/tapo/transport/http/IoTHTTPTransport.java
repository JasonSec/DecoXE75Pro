package com.tplink.apps.network.tapo.transport.http;

import android.text.TextUtils;
import android.util.Base64;
import androidx.lifecycle.CoroutineLiveDataKt;
import com.tplink.apps.network.tapo.TPIoTRequest;
import com.tplink.apps.network.tapo.TPIoTResponse;
import com.tplink.apps.network.tapo.b;
import com.tplink.apps.network.tapo.bean.common.IoTDataWrapper;
import com.tplink.apps.network.tapo.exception.IoTTransportException;
import com.tplink.apps.network.tapo.transport.IoTAbstractTransport;
import com.tplink.apps.network.tapo.transport.http.api.IoTHttpApi;
import com.tplink.apps.network.tapo.transport.http.bean.handshake.HandShakeRequest;
import com.tplink.apps.network.tapo.transport.http.bean.handshake.HandShakeResponse;
import com.tplink.apps.network.tapo.transport.http.bean.login.LoginDeviceRequest;
import com.tplink.apps.network.tapo.transport.http.bean.login.LoginDeviceResponse;
import com.tplink.apps.network.tapo.transport.http.bean.secure.SecurePassThroughRequest;
import com.tplink.apps.network.tapo.transport.http.bean.secure.SecurePassThroughResponse;
import com.tplink.apps.network.tapo.transport.http.cookie.MemoryCookieStore;
import com.tplink.cloud.core.https.d;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.subjects.a;
import io.reactivex.subjects.c;
import io.reactivex.z;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import ol.g;
import ol.o;
import ol.r;
import retrofit2.HttpException;

public class IoTHTTPTransport extends IoTAbstractTransport {
    private static final String TAG = "IoTHTTPTransport";
    /* access modifiers changed from: private */
    public volatile long cacheNotifyTime;
    /* access modifiers changed from: private */
    public MemoryCookieStore cookieStore;
    private b disposable;
    /* access modifiers changed from: private */
    public EncryptManager encryptManager;
    /* access modifiers changed from: private */
    public IoTHTTPTransportParams httpParams;
    private IoTHttpApi ioTHttpApi;
    /* access modifiers changed from: private */
    public volatile boolean isHandShakeExecuted;
    private z<String> memoryData = new z<String>() {
        /* access modifiers changed from: protected */
        public void subscribeActual(g0<? super String> g0Var) {
            g0Var.onNext(IoTHTTPTransport.this.cookieStore.getToken());
            g0Var.onComplete();
        }
    };
    private z<String> netWorkData;
    /* access modifiers changed from: private */
    public c<IoTDataWrapper<String>> subject = a.l().j();
    /* access modifiers changed from: private */
    public z<String> tokenSource;

    public IoTHTTPTransport(IoTHTTPTransportParams ioTHTTPTransportParams) {
        z<String> flatMap = z.just(0).flatMap(new o<Integer, e0<String>>() {
            public e0<String> apply(@Nullable Integer num) throws Exception {
                if (IoTHTTPTransport.this.httpParams != null) {
                    IoTHTTPTransport ioTHTTPTransport = IoTHTTPTransport.this;
                    return ioTHTTPTransport.login(ioTHTTPTransport.httpParams.getUserName(), IoTHTTPTransport.this.httpParams.getPassword());
                }
                throw new IoTTransportException(-1, "param is null");
            }
        });
        this.netWorkData = flatMap;
        this.tokenSource = z.concat(this.memoryData, flatMap).filter(new r<String>() {
            public boolean test(String str) throws Exception {
                return !TextUtils.isEmpty(str);
            }
        }).firstElement().N1();
        this.httpParams = ioTHTTPTransportParams;
        EncryptManager encryptManager2 = new EncryptManager();
        this.encryptManager = encryptManager2;
        MemoryCookieStore memoryCookieStore = new MemoryCookieStore(encryptManager2, ioTHTTPTransportParams.getDeviceIdMD5());
        this.cookieStore = memoryCookieStore;
        this.ioTHttpApi = (IoTHttpApi) d.b(new IotRetrofitFactory(memoryCookieStore, ioTHTTPTransportParams.getUrl())).a(ioTHTTPTransportParams.getUrl()).g(IoTHttpApi.class);
    }

    /* access modifiers changed from: private */
    public void checkAESAndTryLogin() {
        if (this.encryptManager.isAESAvailable() && !TextUtils.isEmpty(this.cookieStore.getToken())) {
            this.subject.onNext(new IoTDataWrapper(this.cookieStore.getToken()));
        } else if (!this.isHandShakeExecuted) {
            this.isHandShakeExecuted = true;
            handshake().flatMap(new o<HandShakeResponse, e0<String>>() {
                public e0<String> apply(HandShakeResponse handShakeResponse) throws Exception {
                    return IoTHTTPTransport.this.tokenSource;
                }
            }).subscribe(new g<String>() {
                public void accept(String str) throws Exception {
                    boolean unused = IoTHTTPTransport.this.isHandShakeExecuted = false;
                    long unused2 = IoTHTTPTransport.this.cacheNotifyTime = System.currentTimeMillis();
                    IoTHTTPTransport.this.subject.onNext(new IoTDataWrapper(str));
                }
            }, new g<Throwable>() {
                public void accept(Throwable th2) throws Exception {
                    boolean unused = IoTHTTPTransport.this.isHandShakeExecuted = false;
                    IoTHTTPTransport.this.cookieStore.removeCache();
                    IoTHTTPTransport.this.cookieStore.removeToken();
                    th2.printStackTrace();
                    IoTHTTPTransport.this.subject.onNext(new IoTDataWrapper(th2));
                }
            });
        }
    }

    private <T> z<HandShakeResponse> createHandShakeRetrofitRequest(TPIoTRequest<T> tPIoTRequest) {
        return this.ioTHttpApi.handShake(tPIoTRequest);
    }

    /* access modifiers changed from: private */
    public <T> z<SecurePassThroughResponse> createLoginRetrofitRequest(SecurePassThroughRequest securePassThroughRequest) {
        return this.ioTHttpApi.login(securePassThroughRequest);
    }

    /* access modifiers changed from: private */
    public <T> z<SecurePassThroughResponse> createRetrofitRequest(SecurePassThroughRequest securePassThroughRequest, String str) {
        return this.ioTHttpApi.securePassThrough(str, securePassThroughRequest);
    }

    /* access modifiers changed from: private */
    public void disableIotHttpTransport(Throwable th2) {
        if (isTransportNotAvailableException(th2)) {
            setAvailable(false);
        }
    }

    /* access modifiers changed from: private */
    public SecurePassThroughRequest encryptIotRequest(TPIoTRequest tPIoTRequest) {
        return new SecurePassThroughRequest(new SecurePassThroughRequest.ParamsBean(this.encryptManager.encryptParams(rd.b.a().A(tPIoTRequest, TPIoTRequest.class))));
    }

    private <T> z<HandShakeResponse> handShakePassThrough(TPIoTRequest<T> tPIoTRequest) {
        return createHandShakeRetrofitRequest(tPIoTRequest);
    }

    private z<HandShakeResponse> handshake() {
        HandShakeRequest handShakeRequest = new HandShakeRequest();
        handShakeRequest.setKey(this.encryptManager.getRsaPublicKey());
        TPIoTRequest tPIoTRequest = new TPIoTRequest();
        tPIoTRequest.setMethod(b.C0382b.N);
        tPIoTRequest.setParams(handShakeRequest);
        td.a.k(this.encryptManager.getRsaPublicKey());
        return handShakePassThrough(tPIoTRequest).doOnNext(new g<HandShakeResponse>() {
            public void accept(HandShakeResponse handShakeResponse) throws Exception {
                if (handShakeResponse == null || handShakeResponse.getResult() == null || TextUtils.isEmpty(handShakeResponse.getResult().getKey())) {
                    throw new IoTTransportException(handShakeResponse == null ? 1100 : handShakeResponse.getErrorCode(), handShakeResponse == null ? "hand shake response is null" : handShakeResponse.getErrMsg());
                }
                IoTHTTPTransport.this.encryptManager.decryptRsa(handShakeResponse.getResult().getKey());
            }
        });
    }

    private boolean isCacheNotify() {
        return System.currentTimeMillis() - this.cacheNotifyTime <= CoroutineLiveDataKt.f11872a;
    }

    /* access modifiers changed from: private */
    public boolean isTokenExpired(Throwable th2) {
        if (!(th2 instanceof IoTTransportException) || ((IoTTransportException) th2).getErrCode() != 9999) {
            return false;
        }
        if (this.isHandShakeExecuted || isCacheNotify()) {
            return true;
        }
        td.a.f("TokenExpired--> cookie is clear");
        this.cookieStore.removeToken();
        this.cookieStore.removeCache();
        return true;
    }

    private boolean isTransportNotAvailableException(Throwable th2) {
        return (th2 instanceof ProtocolException) || (th2 instanceof UnknownHostException) || (th2 instanceof ConnectException) || (th2 instanceof SocketException) || (th2 instanceof SocketTimeoutException) || ((th2 instanceof HttpException) && ((HttpException) th2).code() >= 300);
    }

    private <T> z<SecurePassThroughResponse> loginPassThrough(final TPIoTRequest<T> tPIoTRequest) {
        return z.just(new HandShakeResponse()).flatMap(new o<HandShakeResponse, e0<SecurePassThroughResponse>>() {
            public e0<SecurePassThroughResponse> apply(HandShakeResponse handShakeResponse) throws Exception {
                IoTHTTPTransport ioTHTTPTransport = IoTHTTPTransport.this;
                return ioTHTTPTransport.createLoginRetrofitRequest(ioTHTTPTransport.encryptIotRequest(tPIoTRequest));
            }
        });
    }

    private <T> z<SecurePassThroughResponse> securePassThrough(final TPIoTRequest<T> tPIoTRequest) {
        return this.subject.take(1).doOnSubscribe(new g<io.reactivex.disposables.b>() {
            public void accept(io.reactivex.disposables.b bVar) throws Exception {
                IoTHTTPTransport.this.checkAESAndTryLogin();
            }
        }).flatMap(new o<IoTDataWrapper<String>, e0<SecurePassThroughResponse>>() {
            public e0<SecurePassThroughResponse> apply(IoTDataWrapper<String> ioTDataWrapper) throws Exception {
                if (ioTDataWrapper.getData() == null) {
                    return z.error(ioTDataWrapper.getThrowable());
                }
                IoTHTTPTransport ioTHTTPTransport = IoTHTTPTransport.this;
                return ioTHTTPTransport.createRetrofitRequest(ioTHTTPTransport.encryptIotRequest(tPIoTRequest), ioTDataWrapper.getData());
            }
        });
    }

    public IoTHTTPTransportParams getHttpParams() {
        return this.httpParams;
    }

    public z<String> login(String str, String str2) {
        LoginDeviceRequest loginDeviceRequest = new LoginDeviceRequest();
        loginDeviceRequest.setUsername(Base64.encodeToString(xd.a.t(str).getBytes(), 2));
        loginDeviceRequest.setPassword(Base64.encodeToString(str2.getBytes(), 2));
        TPIoTRequest tPIoTRequest = new TPIoTRequest();
        tPIoTRequest.setMethod(b.C0382b.f44739k);
        tPIoTRequest.setParams(loginDeviceRequest);
        return loginPassThrough(tPIoTRequest).map(new o<SecurePassThroughResponse, String>() {
            public String apply(SecurePassThroughResponse securePassThroughResponse) throws Exception {
                LoginDeviceResponse loginDeviceResponse;
                int i10 = b.a.f44710h;
                if (securePassThroughResponse == null || securePassThroughResponse.getErrorCode() != 0) {
                    if (securePassThroughResponse != null) {
                        i10 = securePassThroughResponse.getErrorCode();
                    }
                    throw new IoTTransportException(i10, securePassThroughResponse == null ? "login Response is null " : securePassThroughResponse.getErrMsg());
                }
                if (securePassThroughResponse.getResult() != null) {
                    securePassThroughResponse.getResult().setResponse(IoTHTTPTransport.this.encryptManager.decryptParams(securePassThroughResponse.getResult().getResponse()));
                    loginDeviceResponse = (LoginDeviceResponse) rd.b.a().n(securePassThroughResponse.getResult().getResponse(), LoginDeviceResponse.class);
                } else {
                    loginDeviceResponse = null;
                }
                if (loginDeviceResponse == null || loginDeviceResponse.getErrorCode() != 0) {
                    if (loginDeviceResponse != null) {
                        i10 = loginDeviceResponse.getErrorCode();
                    }
                    throw new IoTTransportException(i10, "login in devices failed ");
                }
                String token = loginDeviceResponse.getResult().getToken();
                IoTHTTPTransport.this.cookieStore.setToken(token);
                return token;
            }
        });
    }

    public void onClear() {
        io.reactivex.disposables.b bVar = this.disposable;
        if (bVar != null) {
            bVar.dispose();
            this.disposable = null;
        }
        super.onClear();
    }

    public <T> z<TPIoTResponse> postRequest(TPIoTRequest<T> tPIoTRequest) throws IoTTransportException {
        if (isAvailable()) {
            return securePassThrough(tPIoTRequest).map(new o<SecurePassThroughResponse, TPIoTResponse>() {
                public TPIoTResponse apply(SecurePassThroughResponse securePassThroughResponse) throws IoTTransportException {
                    if (securePassThroughResponse == null) {
                        throw new IoTTransportException(b.a.f44711i, "response is null");
                    } else if (securePassThroughResponse.getErrorCode() == 0) {
                        TPIoTResponse tPIoTResponse = new TPIoTResponse();
                        if (securePassThroughResponse.getResult() != null) {
                            securePassThroughResponse.getResult().setResponse(IoTHTTPTransport.this.encryptManager.decryptParams(securePassThroughResponse.getResult().getResponse()));
                        }
                        tPIoTResponse.setErrorCode(securePassThroughResponse.getErrorCode());
                        SecurePassThroughResponse.ResultBean result = securePassThroughResponse.getResult();
                        if (!(result == null || result.getResponse() == null)) {
                            tPIoTResponse.setResult(result.getResponse());
                        }
                        return tPIoTResponse;
                    } else {
                        td.a.f("request failed -->" + securePassThroughResponse.getErrorCode());
                        throw new IoTTransportException(securePassThroughResponse.getErrorCode(), securePassThroughResponse.getErrMsg());
                    }
                }
            }).retry(1, new r<Throwable>() {
                public boolean test(Throwable th2) throws Exception {
                    return IoTHTTPTransport.this.isTokenExpired(th2);
                }
            }).doOnError(new g<Throwable>() {
                public void accept(Throwable th2) throws Exception {
                    th2.printStackTrace();
                    IoTHTTPTransport.this.disableIotHttpTransport(th2);
                }
            });
        }
        throw new IoTTransportException(1002);
    }

    public void updateTransportParams(IoTHTTPTransportParams ioTHTTPTransportParams) {
        if (!TextUtils.equals(this.httpParams.getUrl(), ioTHTTPTransportParams.getUrl())) {
            this.ioTHttpApi = (IoTHttpApi) d.b(new IotRetrofitFactory(this.cookieStore, ioTHTTPTransportParams.getUrl())).a(ioTHTTPTransportParams.getUrl()).g(IoTHttpApi.class);
        }
        this.httpParams = ioTHTTPTransportParams;
    }
}
