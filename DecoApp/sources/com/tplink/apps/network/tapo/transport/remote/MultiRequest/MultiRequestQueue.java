package com.tplink.apps.network.tapo.transport.remote.MultiRequest;

import android.text.TextUtils;
import com.tplink.apps.network.tapo.TPIoTRequest;
import com.tplink.apps.network.tapo.TPIoTResponse;
import com.tplink.apps.network.tapo.b;
import com.tplink.apps.network.tapo.transport.remote.MultiRequest.RequestMethod;
import io.reactivex.i;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import td.a;

public class MultiRequestQueue {
    private static final int MULTI_REQUEST_SIZE = 3;
    private volatile ArrayList<TPIoTRequest> multiRequestList = new ArrayList<>();
    private volatile CopyOnWriteArrayList<TPIoTRequest> requestQueue = new CopyOnWriteArrayList<>();
    private ConcurrentHashMap<TPIoTRequest, List<i<TPIoTResponse>>> responseEmitterMap = new ConcurrentHashMap<>();

    /* renamed from: com.tplink.apps.network.tapo.transport.remote.MultiRequest.MultiRequestQueue$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplink$apps$network$tapo$transport$remote$MultiRequest$RequestMethod$RequestMethodType;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.network.tapo.transport.remote.MultiRequest.RequestMethod$RequestMethodType[] r0 = com.tplink.apps.network.tapo.transport.remote.MultiRequest.RequestMethod.RequestMethodType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$tplink$apps$network$tapo$transport$remote$MultiRequest$RequestMethod$RequestMethodType = r0
                com.tplink.apps.network.tapo.transport.remote.MultiRequest.RequestMethod$RequestMethodType r1 = com.tplink.apps.network.tapo.transport.remote.MultiRequest.RequestMethod.RequestMethodType.REPLACE_DIRECT_TYPE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$tplink$apps$network$tapo$transport$remote$MultiRequest$RequestMethod$RequestMethodType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.network.tapo.transport.remote.MultiRequest.RequestMethod$RequestMethodType r1 = com.tplink.apps.network.tapo.transport.remote.MultiRequest.RequestMethod.RequestMethodType.REPLACE_COMBINE_TYPE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$tplink$apps$network$tapo$transport$remote$MultiRequest$RequestMethod$RequestMethodType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.network.tapo.transport.remote.MultiRequest.RequestMethod$RequestMethodType r1 = com.tplink.apps.network.tapo.transport.remote.MultiRequest.RequestMethod.RequestMethodType.NOT_REPLACE_TYPE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tapo.transport.remote.MultiRequest.MultiRequestQueue.AnonymousClass1.<clinit>():void");
        }
    }

    private TPIoTRequest buildMultiRequest() {
        TPIoTRequest tPIoTRequest = new TPIoTRequest();
        MultiRequestBean multiRequestBean = new MultiRequestBean();
        tPIoTRequest.setMethod(b.C0382b.O);
        ArrayList arrayList = new ArrayList();
        this.multiRequestList.clear();
        if (!this.requestQueue.isEmpty()) {
            if (!RequestMethod.isSupportMultiRequest(this.requestQueue.get(0).getMethod())) {
                TPIoTRequest tPIoTRequest2 = this.requestQueue.get(0);
                this.multiRequestList.add(this.requestQueue.remove(0));
                return tPIoTRequest2;
            }
            Iterator<TPIoTRequest> it2 = this.requestQueue.iterator();
            while (it2.hasNext() && arrayList.size() <= 3) {
                TPIoTRequest next = it2.next();
                if (RequestMethod.isSupportMultiRequest(next.getMethod()) && !isHasSameNameAndNotReplace(arrayList, next)) {
                    replaceRequest(arrayList, next);
                    this.requestQueue.remove(0);
                }
            }
        }
        this.multiRequestList.addAll(arrayList);
        multiRequestBean.setRequests(arrayList);
        tPIoTRequest.setParams(multiRequestBean);
        return tPIoTRequest;
    }

    private void combineEmitter(TPIoTRequest tPIoTRequest, TPIoTRequest tPIoTRequest2) {
        if (!this.responseEmitterMap.isEmpty()) {
            this.responseEmitterMap.get(tPIoTRequest).addAll(this.responseEmitterMap.get(tPIoTRequest2));
            this.responseEmitterMap.remove(tPIoTRequest2);
        }
    }

    private Object combineSameRequest(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return obj;
        }
        Class<?> cls = obj.getClass();
        Class<?> cls2 = obj2.getClass();
        Field[] declaredFields = cls.getDeclaredFields();
        Field[] declaredFields2 = cls2.getDeclaredFields();
        for (int i10 = 0; i10 < declaredFields.length; i10++) {
            Field field = declaredFields[i10];
            Field field2 = declaredFields2[i10];
            field.setAccessible(true);
            field2.setAccessible(true);
            try {
                if (field.get(obj) != null) {
                    field2.set(obj2, field.get(obj));
                }
            } catch (IllegalAccessException | IllegalArgumentException e10) {
                e10.printStackTrace();
            }
        }
        return obj2;
    }

    private void dispatchError(Throwable th2, TPIoTRequest tPIoTRequest) {
        List<i> list = this.responseEmitterMap.get(tPIoTRequest);
        if (list != null && list.size() != 0) {
            for (i onError : list) {
                onError.onError(th2);
            }
        }
    }

    private void dispatchResponse(TPIoTResponse tPIoTResponse, TPIoTRequest tPIoTRequest) {
        List<i> list = this.responseEmitterMap.get(tPIoTRequest);
        if (list != null && list.size() != 0) {
            for (i iVar : list) {
                iVar.onNext(tPIoTResponse);
                iVar.onComplete();
            }
        }
    }

    private boolean isHasSameNameAndNotReplace(List<TPIoTRequest> list, TPIoTRequest tPIoTRequest) {
        return TextUtils.equals(RequestMethod.getRequestType(tPIoTRequest.getMethod()).toString(), RequestMethod.RequestMethodType.NOT_REPLACE_TYPE.toString()) && isListHasSameRequest(list, tPIoTRequest);
    }

    private boolean isListHasSameRequest(List<TPIoTRequest> list, TPIoTRequest tPIoTRequest) {
        if (list != null && !list.isEmpty()) {
            for (TPIoTRequest method : list) {
                if (TextUtils.equals(method.getMethod(), tPIoTRequest.getMethod())) {
                    return true;
                }
            }
        }
        return false;
    }

    private void replaceCombine(List<TPIoTRequest> list, TPIoTRequest tPIoTRequest) {
        if (list.isEmpty()) {
            list.add(tPIoTRequest);
            return;
        }
        Iterator<TPIoTRequest> it2 = list.iterator();
        while (it2.hasNext()) {
            TPIoTRequest next = it2.next();
            if (TextUtils.equals(next.getMethod(), tPIoTRequest.getMethod())) {
                a.k("request is combine -->" + tPIoTRequest.getMethod() + ",,hashCode = " + tPIoTRequest.getMethod().hashCode());
                it2.remove();
                tPIoTRequest.setParams(combineSameRequest(tPIoTRequest.getParams(), next.getParams()));
                combineEmitter(tPIoTRequest, next);
            }
        }
        list.add(tPIoTRequest);
    }

    private void replaceDirect(List<TPIoTRequest> list, TPIoTRequest tPIoTRequest) {
        if (list.isEmpty()) {
            list.add(tPIoTRequest);
            return;
        }
        for (TPIoTRequest next : list) {
            if (TextUtils.equals(next.getMethod(), tPIoTRequest.getMethod())) {
                combineEmitter(next, tPIoTRequest);
                return;
            }
        }
        list.add(tPIoTRequest);
    }

    private void replaceRequest(List<TPIoTRequest> list, TPIoTRequest tPIoTRequest) {
        int i10 = AnonymousClass1.$SwitchMap$com$tplink$apps$network$tapo$transport$remote$MultiRequest$RequestMethod$RequestMethodType[RequestMethod.getRequestType(tPIoTRequest.getMethod()).ordinal()];
        if (i10 == 1) {
            replaceDirect(list, tPIoTRequest);
        } else if (i10 != 2) {
            list.add(tPIoTRequest);
        } else {
            replaceCombine(list, tPIoTRequest);
        }
    }

    public void add(TPIoTRequest tPIoTRequest) {
        this.requestQueue.add(tPIoTRequest);
    }

    public void addEmitter(TPIoTRequest tPIoTRequest, List<i<TPIoTResponse>> list) {
        this.responseEmitterMap.put(tPIoTRequest, list);
    }

    public synchronized TPIoTRequest getMultiRequest() {
        return buildMultiRequest();
    }

    public boolean isEmpty() {
        return this.requestQueue.isEmpty();
    }

    public boolean isPreviousRequestIsMultiRequestType() {
        Iterator<TPIoTRequest> it2 = this.multiRequestList.iterator();
        while (it2.hasNext()) {
            if (!RequestMethod.isSupportMultiRequest(it2.next().getMethod())) {
                return false;
            }
        }
        return true;
    }

    public void postResponseFailed(Throwable th2) {
        if (!this.multiRequestList.isEmpty() && !this.responseEmitterMap.isEmpty()) {
            Iterator<TPIoTRequest> it2 = this.multiRequestList.iterator();
            while (it2.hasNext()) {
                TPIoTRequest next = it2.next();
                dispatchError(th2, next);
                it2.remove();
                this.responseEmitterMap.remove(next);
            }
        }
    }

    public void postResponseSuccess(TPIoTResponse tPIoTResponse) {
        if (!this.multiRequestList.isEmpty() && !this.responseEmitterMap.isEmpty()) {
            dispatchResponse(tPIoTResponse, this.multiRequestList.get(0));
            this.responseEmitterMap.remove(this.multiRequestList.remove(0));
        }
    }
}
