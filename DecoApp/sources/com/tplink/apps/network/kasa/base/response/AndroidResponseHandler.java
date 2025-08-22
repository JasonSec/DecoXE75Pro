package com.tplink.apps.network.kasa.base.response;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;

public abstract class AndroidResponseHandler implements ResponseHandler {
    protected Object[] callbackData;
    private Handler handler;

    /* renamed from: com.tplink.apps.network.kasa.base.response.AndroidResponseHandler$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplink$apps$network$kasa$base$response$IOTResponseStatus;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus[] r0 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$tplink$apps$network$kasa$base$response$IOTResponseStatus = r0
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.SUCCESS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$tplink$apps$network$kasa$base$response$IOTResponseStatus     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.FAILED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$tplink$apps$network$kasa$base$response$IOTResponseStatus     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.UNAUTHORIZED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$tplink$apps$network$kasa$base$response$IOTResponseStatus     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.FORBIDDEN     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$tplink$apps$network$kasa$base$response$IOTResponseStatus     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.CANCELLED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$com$tplink$apps$network$kasa$base$response$IOTResponseStatus     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.ERROR     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$com$tplink$apps$network$kasa$base$response$IOTResponseStatus     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.TIMEOUT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = $SwitchMap$com$tplink$apps$network$kasa$base$response$IOTResponseStatus     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.PROGRESS     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.base.response.AndroidResponseHandler.AnonymousClass1.<clinit>():void");
        }
    }

    private static class ResponderHandler extends Handler {
        private final AndroidResponseHandler cloudResponseHandler;

        ResponderHandler(AndroidResponseHandler androidResponseHandler, Looper looper) {
            super(looper);
            this.cloudResponseHandler = androidResponseHandler;
        }

        public void handleMessage(Message message) {
            this.cloudResponseHandler.handleMessage(message);
        }
    }

    public AndroidResponseHandler() {
        this.handler = null;
        this.handler = new ResponderHandler(this, Looper.getMainLooper());
    }

    public AndroidResponseHandler(Object... objArr) {
        this();
        this.callbackData = objArr;
    }

    public final void handle(Object... objArr) {
        IOTResponse iOTResponse = objArr[0];
        this.handler.sendMessage(Message.obtain(this.handler, iOTResponse.getStatus().getCode(), iOTResponse));
    }

    /* access modifiers changed from: protected */
    public final void handleMessage(Message message) {
        IOTResponse iOTResponse = (IOTResponse) message.obj;
        if (iOTResponse.getErrorCode() == null || iOTResponse.getErrorCode().intValue() != -44) {
            switch (AnonymousClass1.$SwitchMap$com$tplink$apps$network$kasa$base$response$IOTResponseStatus[iOTResponse.getStatus().ordinal()]) {
                case 1:
                    onComplete((IOTResponse) message.obj);
                    break;
                case 5:
                    onCancelled((IOTResponse) message.obj);
                    break;
                case 6:
                case 7:
                    onException((IOTResponse) message.obj);
                    break;
                case 8:
                    onProgress((IOTResponse) message.obj);
                    break;
                default:
                    onFailed((IOTResponse) message.obj);
                    break;
            }
            onFinish(iOTResponse);
            return;
        }
        onContextChangeFailure(iOTResponse);
        onFinish(iOTResponse);
    }

    public void onCancelled(IOTResponse iOTResponse) {
    }

    public abstract void onComplete(IOTResponse iOTResponse);

    public void onContextChangeFailure(IOTResponse iOTResponse) {
    }

    public abstract void onException(IOTResponse iOTResponse);

    public abstract void onFailed(IOTResponse iOTResponse);

    public void onFinish(IOTResponse iOTResponse) {
    }

    public void onProgress(IOTResponse iOTResponse) {
    }
}
