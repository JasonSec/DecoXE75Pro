package com.tplink.apps.network.manager;

import android.content.Context;
import androidx.camera.view.o;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.extensions.rx.RxJavaKt;
import com.tplink.apps.extensions.rx.d;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.cloud.basic.repo.AbstractCloudStoreRepository;
import com.tplink.apps.network.manager.exception.NetworkConnectException;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import com.tplink.apps.network.manager.model.f;
import com.tplink.apps.network.manager.repo.NetworkTrait;
import com.tplink.apps.network.manager.repo.j1;
import com.tplink.apps.network.manager.repo.k1;
import com.tplink.apps.network.manager.repo.l1;
import com.tplink.apps.network.manager.repo.m1;
import com.tplink.apps.network.manager.repo.n1;
import com.tplink.apps.network.manager.repo.s1;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import com.tplink.cloud.context.TCAccountBean;
import gm.l;
import gm.p;
import gm.q;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.h0;
import io.reactivex.subjects.CompletableSubject;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.z;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ¯\u00012\u00020\u0001:\u0003°\u0001tB>\u0012\b\u0010ª\u0001\u001a\u00030©\u0001\u0012\b\u0010¬\u0001\u001a\u00030«\u0001\u0012\u0006\u0010v\u001a\u00020s\u0012\u0006\u0010z\u001a\u00020w\u0012\u0006\u0010~\u001a\u00020{\u0012\u0007\u0010\u0001\u001a\u00020¢\u0006\u0006\b­\u0001\u0010®\u0001J:\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0002J:\u0010\u0011\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002J>\u0010\u0015\u001a\u00020\u000b2\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002J8\u0010\u0017\u001a\u00020\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002J@\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002J\u0018\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J@\u0010!\u001a\u00020\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010 \u001a\u00020\u0006H\u0002J6\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002J\u0016\u0010$\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000eH\u0002J\b\u0010%\u001a\u00020\u000bH\u0002J8\u0010(\u001a\u00020\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002JD\u0010,\u001a\u00020\u001e2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010)\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010+\u001a\u0004\u0018\u00010*H\u0002J(\u0010.\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100-0\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\"\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100-0\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000201000\u000e0\rH\u0002J*\u00104\u001a\u00020\u00062\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u00103\u001a\b\u0012\u0004\u0012\u00020100H\u0002J8\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u000e0\r2\u0018\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\b\u00106\u001a\u0004\u0018\u00010\bH\u0002J\u0016\u00108\u001a\u00020\u001e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000eH\u0002J\u0010\u0010<\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0002J\u0018\u0010?\u001a\u00020;2\u0006\u0010=\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\u0006H\u0002J\u0010\u0010A\u001a\u00020@2\u0006\u0010=\u001a\u00020\u0010H\u0002J\u0010\u0010B\u001a\u00020@2\u0006\u0010\u0003\u001a\u00020;H\u0002J\u001a\u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020C0-0\rH\u0002J\u0016\u0010F\u001a\b\u0012\u0004\u0012\u00020C0\r2\u0006\u0010E\u001a\u00020\bH\u0002J\u0012\u0010G\u001a\u00020\u000b2\b\u0010=\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010H\u001a\u00020\u0006H\u0002J\u000e\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060IJ\u000e\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060IJ\u0010\u0010N\u001a\u00020\u000b2\b\u0010M\u001a\u0004\u0018\u00010LJ\u0006\u0010O\u001a\u00020\u0006J\u0006\u0010P\u001a\u00020\u0006J\u0006\u0010Q\u001a\u00020\u000bJ\b\u0010R\u001a\u0004\u0018\u00010;J\f\u0010S\u001a\b\u0012\u0004\u0012\u00020;00J\u0012\u0010U\u001a\u0004\u0018\u00010;2\b\u0010T\u001a\u0004\u0018\u00010\bJ\u0012\u0010W\u001a\u0004\u0018\u00010;2\b\u0010V\u001a\u0004\u0018\u00010\bJ\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001000J\u0006\u0010Y\u001a\u00020\u0006J\u0006\u0010Z\u001a\u00020\u0006J\u000e\u0010[\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u0010J\u0010\u0010\\\u001a\u00020\u000b2\b\u0010=\u001a\u0004\u0018\u00010\u0010J\u0006\u0010]\u001a\u00020\u001eJ\u000e\u0010_\u001a\u00020\u000b2\u0006\u0010^\u001a\u00020\bJ\u0018\u0010`\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002090\u000f0\rJ\u0006\u0010a\u001a\u00020\u000bJ\u000e\u0010b\u001a\u00020@2\u0006\u0010\u0003\u001a\u00020;J\u0016\u0010c\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010d\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010e\u001a\u00020\u001eJ\u000e\u0010g\u001a\u00020\u001e2\u0006\u0010f\u001a\u00020;J0\u0010h\u001a\b\u0012\u0004\u0012\u00020;0\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bJ\u0018\u0010i\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010\bJ\u0014\u0010j\u001a\b\u0012\u0004\u0012\u0002090\r2\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010k\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u0002J4\u0010p\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010;0\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010l\u001a\u00020\b2\u0006\u0010m\u001a\u00020\b2\u0006\u0010o\u001a\u00020nJ\u000e\u0010r\u001a\u00020\u000b2\u0006\u0010q\u001a\u00020\u0019R\u0014\u0010v\u001a\u00020s8\u0002X\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010z\u001a\u00020w8\u0002X\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010~\u001a\u00020{8\u0002X\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0017\u0010\u0001\u001a\u000208\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R$\u0010\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e0\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R#\u0010\u0001\u001a\u000f\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020@0\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\bb\u0010\u0001R#\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R#\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020;0-8\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010¢\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001b\u0010¨\u0001\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001¨\u0006±\u0001"}, d2 = {"Lcom/tplink/apps/network/manager/GenericNetworkManager;", "Lcom/tplink/apps/network/cloud/basic/repo/AbstractCloudStoreRepository;", "Landroid/content/Context;", "context", "Lcom/tplink/apps/network/manager/model/a;", "accountExtras", "", "checkDeviceMore", "", "preferDeviceKey", "filterDeviceKey", "Lkotlin/d1;", "e4", "Lio/reactivex/z;", "Lcom/tplink/apps/extensions/resource/k;", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "L4", "accountNetworkResource", "Lio/reactivex/subjects/CompletableSubject;", "preConnectResultSubject", "n4", "accountNetworkMap", "E5", "networkMap", "Lcom/tplink/cloud/context/TCAccountBean;", "account", "Lcom/tplink/apps/network/manager/repo/n1;", "S4", "finalNetwork", "Lio/reactivex/a;", "D5", "checkConnect", "y5", "O4", "resource", "j5", "o4", "", "cloudLoginException", "r4", "targetDeviceKey", "", "loginErrTag", "q4", "", "R5", "T5", "", "Lcom/tplink/apps/network/manager/model/TmpGenericDevice;", "V5", "tmpDeviceList", "Z5", "networkMapResource", "targetDeviceId", "Q4", "C4", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "tdpDevice", "Lcom/tplink/apps/network/manager/context/a;", "H4", "network", "update", "j6", "Lcom/tplink/apps/network/manager/repo/k1;", "i5", "h5", "Lcom/tplink/apps/network/manager/repo/NetworkTrait;", "a5", "cloudUserName", "b5", "e6", "k4", "Landroidx/lifecycle/LiveData;", "W4", "U4", "Lcom/tplink/apps/network/manager/GenericNetworkManager$b;", "watchdog", "h6", "d2", "k5", "l4", "X4", "f5", "contextKey", "e5", "networkMasterDeviceId", "V4", "g5", "l5", "m5", "i6", "d6", "v5", "deviceToken", "c6", "Y4", "m4", "l", "q5", "Y5", "k6", "networkContext", "I4", "L5", "B4", "g6", "P5", "deviceIdMd5", "wifiSSID", "", "count", "n5", "accountBean", "S5", "Lcom/tplink/apps/network/manager/repo/l1;", "b", "Lcom/tplink/apps/network/manager/repo/l1;", "networkLocalRepository", "Lcom/tplink/apps/network/manager/repo/j1;", "c", "Lcom/tplink/apps/network/manager/repo/j1;", "networkCloudRepository", "Lcom/tplink/apps/network/manager/repo/m1;", "d", "Lcom/tplink/apps/network/manager/repo/m1;", "managerAdapter", "Lcom/tplink/apps/network/manager/repo/s1;", "e", "Lcom/tplink/apps/network/manager/repo/s1;", "networkFactory", "Lio/reactivex/subjects/c;", "f", "Lio/reactivex/subjects/c;", "accountNetworkLoginSubject", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "g", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "cloudAuthFailEvent", "Landroidx/lifecycle/f0;", "h", "Landroidx/lifecycle/f0;", "allNetworkLoadingEvent", "Ljava/util/concurrent/atomic/AtomicBoolean;", "i", "Ljava/util/concurrent/atomic/AtomicBoolean;", "connectNetworkReady", "Ljava/util/concurrent/atomic/AtomicReference;", "j", "Ljava/util/concurrent/atomic/AtomicReference;", "preConnectNetwork", "k", "networkReconnecting", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "networkRepositoryMap", "m", "n", "Ljava/util/Map;", "networkContextMap", "o", "Lcom/tplink/apps/network/manager/context/a;", "currentNetworkContext", "p", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "switchTargetNetwork", "q", "Lcom/tplink/apps/network/manager/GenericNetworkManager$b;", "networkConnectionWatchdog", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudCacheStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;Lcom/tplink/apps/network/manager/repo/l1;Lcom/tplink/apps/network/manager/repo/j1;Lcom/tplink/apps/network/manager/repo/m1;Lcom/tplink/apps/network/manager/repo/s1;)V", "r", "a", "manager_release"}, k = 1, mv = {1, 7, 1})
public final class GenericNetworkManager extends AbstractCloudStoreRepository {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f44314r = new a((u) null);

    /* renamed from: s  reason: collision with root package name */
    private static final String f44315s = GenericNetworkManager.class.getSimpleName();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final String f44316t = "LAST_DEVICENETWORKTRAIT_MAP_KEY";
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final l1 f44317b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final j1 f44318c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final m1 f44319d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final s1 f44320e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final io.reactivex.subjects.c<k<Boolean>> f44321f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final SingleLiveEvent<Boolean> f44322g = new SingleLiveEvent<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final f0<Boolean> f44323h = new f0<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final AtomicBoolean f44324i = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final AtomicReference<GenericNetwork> f44325j = new AtomicReference<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final AtomicBoolean f44326k = new AtomicBoolean(false);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final ConcurrentHashMap<com.tplink.apps.network.manager.context.a, k1> f44327l = new ConcurrentHashMap<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final ConcurrentHashMap<String, GenericNetwork> f44328m = new ConcurrentHashMap<>();
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final Map<String, com.tplink.apps.network.manager.context.a> f44329n = new HashMap();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    public com.tplink.apps.network.manager.context.a f44330o;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    public GenericNetwork f44331p;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public b f44332q;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\n\u001a\n \t*\u0004\u0018\u00010\u00020\u00028\u0002X\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u0012\u0004\b\u000b\u0010\b¨\u0006\r"}, d2 = {"Lcom/tplink/apps/network/manager/GenericNetworkManager$a;", "", "", "LAST_NETWORK_MAP_KEY", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getLAST_NETWORK_MAP_KEY$annotations", "()V", "kotlin.jvm.PlatformType", "TAG", "getTAG$annotations", "<init>", "manager_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void b() {
        }

        @JvmStatic
        private static /* synthetic */ void c() {
        }

        @NotNull
        public final String a() {
            return GenericNetworkManager.f44316t;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/manager/GenericNetworkManager$b;", "", "Lcom/tplink/apps/extensions/resource/k;", "", "loginData", "Lkotlin/d1;", "L0", "manager_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void L0(@NotNull k<Integer> kVar);
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/network/manager/GenericNetworkManager$c", "Lcom/tplink/apps/extensions/rx/d;", "", "t", "", "d", "manager_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends d {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(z<Object> zVar) {
            super(1, 1000, zVar, (h0) null, 8, (u) null);
            kotlin.jvm.internal.f0.o(zVar, "toObservable<Any>()");
        }

        /* renamed from: d */
        public boolean test(@NotNull Throwable th2) {
            kotlin.jvm.internal.f0.p(th2, "t");
            Throwable cause = th2.getCause();
            if (cause != null) {
                th2 = cause;
            }
            return (th2 instanceof TimeoutException) || (th2 instanceof InterruptedException) || (th2 instanceof UnknownHostException);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GenericNetworkManager(@NotNull mb.d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar, @NotNull l1 l1Var, @NotNull j1 j1Var, @NotNull m1 m1Var, @NotNull s1 s1Var) {
        super(dVar, aVar);
        kotlin.jvm.internal.f0.p(dVar, "accountContext");
        kotlin.jvm.internal.f0.p(aVar, "cloudCacheStore");
        kotlin.jvm.internal.f0.p(l1Var, "networkLocalRepository");
        kotlin.jvm.internal.f0.p(j1Var, "networkCloudRepository");
        kotlin.jvm.internal.f0.p(m1Var, "managerAdapter");
        kotlin.jvm.internal.f0.p(s1Var, "networkFactory");
        this.f44317b = l1Var;
        this.f44318c = j1Var;
        this.f44319d = m1Var;
        this.f44320e = s1Var;
        PublishSubject l10 = PublishSubject.l();
        kotlin.jvm.internal.f0.o(l10, "create()");
        this.f44321f = l10;
    }

    /* access modifiers changed from: private */
    public static final g A4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void A5(boolean z10, GenericNetworkManager genericNetworkManager) {
        kotlin.jvm.internal.f0.p(genericNetworkManager, "this$0");
        if (z10) {
            genericNetworkManager.o4();
        }
    }

    /* access modifiers changed from: private */
    public static final void B5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.tplink.apps.network.manager.model.GenericNetwork} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: com.tplink.apps.network.manager.model.GenericNetwork} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: com.tplink.apps.network.manager.model.GenericNetwork} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: com.tplink.apps.network.manager.model.GenericNetwork} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: com.tplink.apps.network.manager.model.GenericNetwork} */
    /* JADX WARNING: type inference failed for: r2v5, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0059, code lost:
        if (((com.tplink.apps.network.manager.exception.NetworkConnectException) r1).getErrCode() == 5) goto L_0x005b;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.reactivex.a C4(com.tplink.apps.extensions.resource.k<com.tplink.apps.network.manager.repo.n1> r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r10.c()
            com.tplink.apps.network.manager.repo.n1 r0 = (com.tplink.apps.network.manager.repo.n1) r0
            boolean r1 = r10.g()
            r2 = 0
            if (r1 == 0) goto L_0x0035
            boolean r1 = r10.i()
            if (r1 == 0) goto L_0x0035
            if (r0 == 0) goto L_0x001b
            java.util.Map r1 = r0.h()
            if (r1 != 0) goto L_0x0020
        L_0x001b:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
        L_0x0020:
            r4 = r1
            if (r0 == 0) goto L_0x0027
            java.lang.String r2 = r0.j()
        L_0x0027:
            r5 = r2
            r6 = 0
            java.lang.Throwable r7 = r10.d()
            r8 = 0
            r3 = r9
            io.reactivex.a r10 = r3.q4(r4, r5, r6, r7, r8)
            goto L_0x00a8
        L_0x0035:
            boolean r1 = r10.g()
            if (r1 == 0) goto L_0x0077
            java.lang.Throwable r1 = r10.d()
            if (r1 == 0) goto L_0x005b
            java.lang.Throwable r1 = r10.d()
            boolean r1 = r1 instanceof com.tplink.apps.network.manager.exception.NetworkConnectException
            if (r1 == 0) goto L_0x0077
            java.lang.Throwable r1 = r10.d()
            java.lang.String r3 = "null cannot be cast to non-null type com.tplink.apps.network.manager.exception.NetworkConnectException"
            kotlin.jvm.internal.f0.n(r1, r3)
            com.tplink.apps.network.manager.exception.NetworkConnectException r1 = (com.tplink.apps.network.manager.exception.NetworkConnectException) r1
            int r1 = r1.getErrCode()
            r3 = 5
            if (r1 != r3) goto L_0x0077
        L_0x005b:
            com.tplink.apps.network.manager.context.a r10 = r9.f44330o
            if (r10 == 0) goto L_0x0064
            com.tplink.apps.network.manager.context.NetworkConnectionResult r0 = com.tplink.apps.network.manager.context.NetworkConnectionResult.UNREACHABLE
            r10.j0(r0)
        L_0x0064:
            com.tplink.apps.network.manager.exception.NetworkConnectException r10 = new com.tplink.apps.network.manager.exception.NetworkConnectException
            r2 = 8
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            io.reactivex.a r10 = io.reactivex.a.T(r10)
            java.lang.String r0 = "{\n                curren…          )\n            }"
            goto L_0x0090
        L_0x0077:
            boolean r1 = r10.g()
            if (r1 == 0) goto L_0x0094
            com.tplink.apps.network.manager.context.a r0 = r9.f44330o
            if (r0 == 0) goto L_0x0086
            com.tplink.apps.network.manager.context.NetworkConnectionResult r1 = com.tplink.apps.network.manager.context.NetworkConnectionResult.INTERNET_UNAVAILABLE
            r0.j0(r1)
        L_0x0086:
            java.lang.Throwable r10 = r10.d()
            io.reactivex.a r10 = io.reactivex.a.T(r10)
            java.lang.String r0 = "{\n                curren…rorMessage)\n            }"
        L_0x0090:
            kotlin.jvm.internal.f0.o(r10, r0)
            goto L_0x00a8
        L_0x0094:
            if (r0 == 0) goto L_0x009a
            com.tplink.apps.network.manager.model.GenericNetwork r2 = r0.k()
        L_0x009a:
            r9.e6(r2)
            kotlin.jvm.internal.f0.m(r2)
            com.tplink.apps.network.manager.repo.k1 r10 = r9.i5(r2)
            io.reactivex.a r10 = r10.g()
        L_0x00a8:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.GenericNetworkManager.C4(com.tplink.apps.extensions.resource.k):io.reactivex.a");
    }

    /* access modifiers changed from: private */
    public static final void C5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 D4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final io.reactivex.a D5(GenericNetwork genericNetwork, CompletableSubject completableSubject) {
        io.reactivex.a O = i5(genericNetwork).c().M(new x(this, genericNetwork, genericNetwork.H(), completableSubject)).O(new i0(new GenericNetworkManager$preConnectLocalNetwork$6(completableSubject)));
        kotlin.jvm.internal.f0.o(O, "preConnectResultSubject:…(throwable)\n            }");
        return O;
    }

    /* access modifiers changed from: private */
    public static final g E4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    private final void E5(Map<String, GenericNetwork> map, CompletableSubject completableSubject, String str, String str2) {
        z.fromCallable(new c(this)).flatMap(new d(new GenericNetworkManager$preConnectLocalNetwork$2(this, map, str, str2))).filter(new e(new GenericNetworkManager$preConnectLocalNetwork$3(this))).flatMapCompletable(new f(new GenericNetworkManager$preConnectLocalNetwork$4(this, completableSubject))).J0();
    }

    /* access modifiers changed from: private */
    public static final void F4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean F5(GenericNetworkManager genericNetworkManager) {
        kotlin.jvm.internal.f0.p(genericNetworkManager, "this$0");
        return Boolean.valueOf(o.a(genericNetworkManager.f44325j, (Object) null, (Object) null));
    }

    /* access modifiers changed from: private */
    public static final void G4(GenericNetworkManager genericNetworkManager) {
        kotlin.jvm.internal.f0.p(genericNetworkManager, "this$0");
        genericNetworkManager.f44326k.compareAndSet(true, false);
    }

    /* access modifiers changed from: private */
    public static final e0 G5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final com.tplink.apps.network.manager.context.a H4(TDPGenericDevice tDPGenericDevice) {
        GenericNetwork genericNetwork;
        String deviceId = tDPGenericDevice.getDeviceId();
        Iterator it2 = new ArrayList(this.f44328m.values()).iterator();
        while (true) {
            if (!it2.hasNext()) {
                genericNetwork = null;
                break;
            }
            genericNetwork = (GenericNetwork) it2.next();
            if (kotlin.jvm.internal.f0.g(genericNetwork.w(), deviceId)) {
                GenericDevice p10 = genericNetwork.p();
                if (p10 != null) {
                    p10.setTdpDevice(tDPGenericDevice);
                } else {
                    genericNetwork.h0(new GenericDevice(tDPGenericDevice, (TmpGenericDevice) null, (TCGenericDevice) null, 6, (u) null));
                }
            }
        }
        if (genericNetwork == null) {
            GenericDevice genericDevice = new GenericDevice(tDPGenericDevice, (TmpGenericDevice) null, (TCGenericDevice) null, 6, (u) null);
            genericNetwork = new GenericNetwork(genericDevice, (f) null, 2, (u) null);
            genericNetwork.e(genericDevice);
            this.f44328m.put(genericNetwork.w() + genericNetwork.H(), genericNetwork);
        }
        return j6(genericNetwork, true);
    }

    /* access modifiers changed from: private */
    public static final boolean H5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final g I5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void J4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void J5(GenericNetworkManager genericNetworkManager, GenericNetwork genericNetwork, String str, CompletableSubject completableSubject) {
        kotlin.jvm.internal.f0.p(genericNetworkManager, "this$0");
        kotlin.jvm.internal.f0.p(genericNetwork, "$finalNetwork");
        kotlin.jvm.internal.f0.p(completableSubject, "$preConnectResultSubject");
        genericNetworkManager.f44324i.compareAndSet(false, true);
        genericNetworkManager.e6(genericNetwork);
        String H = genericNetwork.H();
        String w10 = genericNetwork.w();
        if (!kotlin.jvm.internal.f0.g(str, H)) {
            genericNetworkManager.f44328m.put(w10 + H, genericNetwork);
            t0.k(genericNetworkManager.f44328m).remove(w10);
            if (genericNetworkManager.f44330o != null) {
                Map<String, com.tplink.apps.network.manager.context.a> map = genericNetworkManager.f44329n;
                String str2 = w10 + H;
                com.tplink.apps.network.manager.context.a aVar = genericNetworkManager.f44330o;
                kotlin.jvm.internal.f0.m(aVar);
                map.put(str2, aVar);
            }
            t0.k(genericNetworkManager.f44329n).remove(w10);
        }
        genericNetworkManager.f44321f.onNext(k.f29754e.g(Boolean.TRUE));
        completableSubject.onComplete();
    }

    /* access modifiers changed from: private */
    public static final void K4(com.tplink.apps.network.manager.context.a aVar) {
        if (aVar != null) {
            aVar.F(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public static final void K5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final z<k<Map<String, GenericNetwork>>> L4(Context context, com.tplink.apps.network.manager.model.a aVar, boolean z10) {
        z<R> compose = z.combineLatest(this.f44317b.f(context, aVar.k()).startWith(k.f29754e.e(Collections.emptyMap())), this.f44318c.e(aVar), new x0(new GenericNetworkManager$fetchAccountNetwork$1(this, new HashMap(), new HashMap(), z10))).compose(RxJavaKt.c());
        kotlin.jvm.internal.f0.o(compose, "private fun fetchAccount…etCauseThrowable())\n    }");
        return compose;
    }

    static /* synthetic */ z M4(GenericNetworkManager genericNetworkManager, Context context, com.tplink.apps.network.manager.model.a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return genericNetworkManager.L4(context, aVar, z10);
    }

    /* access modifiers changed from: private */
    public static final com.tplink.apps.network.manager.context.a M5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (com.tplink.apps.network.manager.context.a) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final k N4(p pVar, Object obj, Object obj2) {
        kotlin.jvm.internal.f0.p(pVar, "$tmp0");
        return (k) pVar.invoke(obj, obj2);
    }

    /* access modifiers changed from: private */
    public static final void N5(com.tplink.apps.network.manager.context.a aVar) {
        if (aVar != null) {
            aVar.F(Boolean.FALSE);
        }
    }

    private final z<n1> O4(Map<String, GenericNetwork> map, String str, String str2) {
        String cloudUserName = this.mAccountContext.d().getCloudUserName();
        kotlin.jvm.internal.f0.o(cloudUserName, "mAccountContext.account.cloudUserName");
        z<R> flatMap = b5(cloudUserName).flatMap(new g0(new GenericNetworkManager$findConnectNetwork$1(this, map, str, str2)));
        kotlin.jvm.internal.f0.o(flatMap, "private fun findConnectN…        )\n        }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final void O5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 P4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x001e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.reactivex.z<com.tplink.apps.extensions.resource.k<com.tplink.apps.network.manager.repo.n1>> Q4(com.tplink.apps.extensions.resource.k<java.util.Map<java.lang.String, com.tplink.apps.network.manager.model.GenericNetwork>> r4, java.lang.String r5) {
        /*
            r3 = this;
            r0 = 0
            if (r5 != 0) goto L_0x000e
            com.tplink.apps.network.manager.context.a r1 = r3.f44330o
            if (r1 == 0) goto L_0x000e
            if (r1 == 0) goto L_0x0015
            java.lang.String r1 = r1.C()
            goto L_0x0016
        L_0x000e:
            if (r5 == 0) goto L_0x0015
            java.lang.String r1 = xd.a.r(r5)
            goto L_0x0016
        L_0x0015:
            r1 = r0
        L_0x0016:
            java.lang.Object r2 = r4.c()
            java.util.Map r2 = (java.util.Map) r2
            if (r2 != 0) goto L_0x0023
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
        L_0x0023:
            io.reactivex.z r0 = r3.O4(r2, r1, r0)
            com.tplink.apps.network.manager.GenericNetworkManager$findConnectTargetNetwork$1 r1 = new com.tplink.apps.network.manager.GenericNetworkManager$findConnectTargetNetwork$1
            r1.<init>(r5, r3, r4)
            com.tplink.apps.network.manager.i r4 = new com.tplink.apps.network.manager.i
            r4.<init>(r1)
            io.reactivex.z r4 = r0.map(r4)
            java.lang.String r5 = "private fun findConnectT…    }\n            }\n    }"
            kotlin.jvm.internal.f0.o(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.GenericNetworkManager.Q4(com.tplink.apps.extensions.resource.k, java.lang.String):io.reactivex.z");
    }

    /* access modifiers changed from: private */
    public static final g Q5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final k R4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    private final z<k<Map<String, GenericNetwork>>> R5(com.tplink.apps.network.manager.model.a aVar) {
        return this.f44318c.d(aVar);
    }

    /* access modifiers changed from: private */
    public final z<n1> S4(Map<String, GenericNetwork> map, TCAccountBean tCAccountBean, String str, String str2) {
        String cloudUserName = this.mAccountContext.d().getCloudUserName();
        kotlin.jvm.internal.f0.o(cloudUserName, "mAccountContext.account.cloudUserName");
        z<R> flatMap = b5(cloudUserName).flatMap(new p0(new GenericNetworkManager$findPreConnectLocalNetwork$1(this, tCAccountBean, map, str, str2)));
        kotlin.jvm.internal.f0.o(flatMap, "private fun findPreConne…    )\n            }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final e0 T4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final z<Map<String, GenericNetwork>> T5(Context context) {
        l1 l1Var = this.f44317b;
        String cloudUserName = this.mAccountContext.d().getCloudUserName();
        z<Map<String, GenericNetwork>> onErrorReturn = l1Var.c(context, cloudUserName != null ? xd.a.r(cloudUserName) : null).timeout(2500, TimeUnit.MILLISECONDS).onErrorReturn(new g(GenericNetworkManager$refreshAccountLocalNetwork$2.f44336a));
        kotlin.jvm.internal.f0.o(onErrorReturn, "networkLocalRepository.r…ableMapOf()\n            }");
        return onErrorReturn;
    }

    /* access modifiers changed from: private */
    public static final Map U5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    private final z<k<List<TmpGenericDevice>>> V5() {
        z<R> onErrorReturn;
        String str;
        com.tplink.apps.network.manager.context.a aVar = this.f44330o;
        if (aVar == null) {
            onErrorReturn = z.just(k.f29754e.g(new ArrayList()));
            str = "just(Resource.success(arrayListOf()))";
        } else {
            kotlin.jvm.internal.f0.m(aVar);
            z<R> compose = h5(aVar).b().map(new f1(GenericNetworkManager$refreshCurrentNetwork$1.f44337a)).compose(RxJavaKt.c());
            com.tplink.apps.network.manager.context.a aVar2 = this.f44330o;
            kotlin.jvm.internal.f0.m(aVar2);
            onErrorReturn = compose.retryWhen(new c(I4(aVar2).d1())).onErrorReturn(new g1(GenericNetworkManager$refreshCurrentNetwork$3.f44338a));
            str = "getNetworkRepository(cur…rror(arrayListOf(), it) }";
        }
        kotlin.jvm.internal.f0.o(onErrorReturn, str);
        return onErrorReturn;
    }

    /* access modifiers changed from: private */
    public static final k W5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final k X5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    @NotNull
    public static final String Z4() {
        return f44314r.a();
    }

    /* access modifiers changed from: private */
    public final boolean Z5(Map<String, GenericNetwork> map, List<? extends TmpGenericDevice> list) {
        ArrayList arrayList = new ArrayList(this.f44328m.keySet());
        for (Map.Entry next : map.entrySet()) {
            GenericNetwork genericNetwork = this.f44328m.get(next.getKey());
            if (genericNetwork == null) {
                this.f44328m.put(next.getKey(), next.getValue());
            } else {
                genericNetwork.c0((GenericNetwork) next.getValue());
            }
            arrayList.remove(next.getKey());
        }
        if (this.f44330o == null) {
            return false;
        }
        ArrayList<TmpGenericDevice> arrayList2 = new ArrayList<>();
        Iterator it2 = list.iterator();
        while (true) {
            boolean z10 = true;
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            TmpGenericDevice tmpGenericDevice = (TmpGenericDevice) next2;
            if (tmpGenericDevice.isAgent() || tmpGenericDevice.masterDeviceId == null) {
                z10 = false;
            }
            if (z10) {
                arrayList2.add(next2);
            }
        }
        for (TmpGenericDevice tmpGenericDevice2 : arrayList2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(xd.a.r(tmpGenericDevice2.masterDeviceId));
            com.tplink.apps.network.manager.context.a aVar = this.f44330o;
            sb2.append(aVar != null ? aVar.y() : null);
            arrayList.remove(sb2.toString());
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            this.f44328m.remove((String) it3.next());
        }
        return true;
    }

    private final z<Map<String, NetworkTrait>> a5() {
        z<Map<String, NetworkTrait>> onErrorReturnItem = r2(f44316t, "").map(new b1(GenericNetworkManager$getLastDeviceNetworkTraitData$1.f44333a)).onErrorReturnItem(new HashMap());
        kotlin.jvm.internal.f0.o(onErrorReturnItem, "readFromAppDataStoreObse…orReturnItem(hashMapOf())");
        return onErrorReturnItem;
    }

    /* access modifiers changed from: private */
    public static final Boolean a6(q qVar, Object obj, Object obj2, Object obj3) {
        kotlin.jvm.internal.f0.p(qVar, "$tmp0");
        return (Boolean) qVar.invoke(obj, obj2, obj3);
    }

    private final z<NetworkTrait> b5(String str) {
        z<R> map = a5().map(new w(new GenericNetworkManager$getLastDeviceNetworkTraitData$2(str)));
        kotlin.jvm.internal.f0.o(map, "cloudUserName: String): …rkTrait(\"\", \"\")\n        }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final void b6(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Map c5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final NetworkTrait d5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (NetworkTrait) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void e4(Context context, com.tplink.apps.network.manager.model.a aVar, boolean z10, String str, String str2) {
        CompletableSubject m12 = CompletableSubject.m1();
        kotlin.jvm.internal.f0.o(m12, "create()");
        L4(context, aVar, z10).doOnSubscribe(new j(new GenericNetworkManager$asyncFetchAccountNetwork$1(this))).doFinally(new k(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new l(new GenericNetworkManager$asyncFetchAccountNetwork$3(this, m12, str, str2)), new n(new GenericNetworkManager$asyncFetchAccountNetwork$4(this)));
    }

    /* access modifiers changed from: private */
    public final void e6(GenericNetwork genericNetwork) {
        if (genericNetwork != null) {
            a5().subscribe(new y0(new GenericNetworkManager$saveLastDeviceNetworkTrait$1(genericNetwork, this)));
        }
    }

    static /* synthetic */ void f4(GenericNetworkManager genericNetworkManager, Context context, com.tplink.apps.network.manager.model.a aVar, boolean z10, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        genericNetworkManager.e4(context, aVar, z10, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : str2);
    }

    /* access modifiers changed from: private */
    public static final void f6(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void g4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h4(GenericNetworkManager genericNetworkManager) {
        kotlin.jvm.internal.f0.p(genericNetworkManager, "this$0");
        genericNetworkManager.f44326k.compareAndSet(true, false);
        genericNetworkManager.f44323h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public final k1 h5(com.tplink.apps.network.manager.context.a aVar) {
        k1 k1Var = this.f44327l.get(aVar);
        if (k1Var != null) {
            return k1Var;
        }
        k1 l10 = this.f44320e.l(aVar);
        this.f44327l.put(aVar, l10);
        return l10;
    }

    /* access modifiers changed from: private */
    public static final void i4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final k1 i5(GenericNetwork genericNetwork) {
        String str = f44315s;
        td.a.e(str, "RepositoryNetwork: " + genericNetwork.K());
        return h5(j6(genericNetwork, true));
    }

    /* access modifiers changed from: private */
    public static final void j4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c5, code lost:
        if (r3 != false) goto L_0x00d0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j5(com.tplink.apps.extensions.resource.k<com.tplink.apps.network.manager.repo.n1> r10) {
        /*
            r9 = this;
            boolean r0 = r10.j()
            if (r0 != 0) goto L_0x00e8
            java.lang.Throwable r0 = r10.d()
            if (r0 != 0) goto L_0x000e
            goto L_0x00e8
        L_0x000e:
            java.lang.Object r0 = r10.c()
            com.tplink.apps.network.manager.repo.n1 r0 = (com.tplink.apps.network.manager.repo.n1) r0
            r1 = 0
            if (r0 == 0) goto L_0x001c
            com.tplink.apps.network.manager.model.GenericNetwork r0 = r0.k()
            goto L_0x001d
        L_0x001c:
            r0 = r1
        L_0x001d:
            java.util.concurrent.atomic.AtomicReference<com.tplink.apps.network.manager.model.GenericNetwork> r2 = r9.f44325j
            java.lang.Object r2 = r2.get()
            com.tplink.apps.network.manager.model.GenericNetwork r2 = (com.tplink.apps.network.manager.model.GenericNetwork) r2
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x008d
            com.tplink.apps.network.manager.model.GenericDevice r5 = r2.p()
            if (r5 == 0) goto L_0x0037
            boolean r5 = r5.hasCloudData()
            if (r5 != r3) goto L_0x0037
            r5 = r3
            goto L_0x0038
        L_0x0037:
            r5 = r4
        L_0x0038:
            if (r5 == 0) goto L_0x008d
            java.lang.String r10 = r2.w()
            java.lang.String r0 = r2.H()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.tplink.apps.network.manager.model.GenericNetwork> r5 = r9.f44328m
            boolean r5 = r5.containsKey(r10)
            if (r5 == 0) goto L_0x008b
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.tplink.apps.network.manager.model.GenericNetwork> r5 = r9.f44328m
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r10)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.put(r6, r2)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.tplink.apps.network.manager.model.GenericNetwork> r5 = r9.f44328m
            java.util.Map r5 = kotlin.jvm.internal.t0.k(r5)
            r5.remove(r10)
            com.tplink.apps.network.manager.context.a r5 = r9.f44330o
            if (r5 == 0) goto L_0x008b
            java.util.Map<java.lang.String, com.tplink.apps.network.manager.context.a> r6 = r9.f44329n
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r10)
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            r6.put(r0, r5)
            java.util.Map<java.lang.String, com.tplink.apps.network.manager.context.a> r0 = r9.f44329n
            java.util.Map r0 = kotlin.jvm.internal.t0.k(r0)
            java.lang.Object r10 = r0.remove(r10)
            com.tplink.apps.network.manager.context.a r10 = (com.tplink.apps.network.manager.context.a) r10
        L_0x008b:
            r0 = r2
            goto L_0x00a4
        L_0x008d:
            if (r2 == 0) goto L_0x00a4
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r0)
            if (r2 == 0) goto L_0x00a4
            java.lang.Object r10 = r10.c()
            com.tplink.apps.network.manager.repo.n1 r10 = (com.tplink.apps.network.manager.repo.n1) r10
            if (r10 == 0) goto L_0x00a3
            com.tplink.apps.network.manager.model.GenericNetwork r10 = r10.i()
            r0 = r10
            goto L_0x00a4
        L_0x00a3:
            r0 = r1
        L_0x00a4:
            if (r0 == 0) goto L_0x00d0
            com.tplink.apps.network.manager.model.GenericDevice r10 = r0.p()
            if (r10 == 0) goto L_0x00b4
            boolean r10 = r10.hasCloudData()
            if (r10 != 0) goto L_0x00b4
            r10 = r3
            goto L_0x00b5
        L_0x00b4:
            r10 = r4
        L_0x00b5:
            if (r10 == 0) goto L_0x00c8
            com.tplink.apps.network.manager.model.GenericDevice r10 = r0.p()
            if (r10 == 0) goto L_0x00c4
            boolean r10 = r10.hasTdpData()
            if (r10 != 0) goto L_0x00c4
            goto L_0x00c5
        L_0x00c4:
            r3 = r4
        L_0x00c5:
            if (r3 == 0) goto L_0x00c8
            goto L_0x00d0
        L_0x00c8:
            com.tplink.apps.network.manager.repo.k1 r10 = r9.i5(r0)
            r10.h()
            goto L_0x00e8
        L_0x00d0:
            r9.f44330o = r1
            io.reactivex.subjects.c<com.tplink.apps.extensions.resource.k<java.lang.Boolean>> r10 = r9.f44321f
            com.tplink.apps.extensions.resource.k$a r0 = com.tplink.apps.extensions.resource.k.f29754e
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            com.tplink.apps.network.manager.exception.NetworkConnectException r8 = new com.tplink.apps.network.manager.exception.NetworkConnectException
            r3 = 5
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            com.tplink.apps.extensions.resource.k r0 = r0.b(r1, r8)
            goto L_0x00f2
        L_0x00e8:
            io.reactivex.subjects.c<com.tplink.apps.extensions.resource.k<java.lang.Boolean>> r10 = r9.f44321f
            com.tplink.apps.extensions.resource.k$a r0 = com.tplink.apps.extensions.resource.k.f29754e
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            com.tplink.apps.extensions.resource.k r0 = r0.g(r1)
        L_0x00f2:
            r10.onNext(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.GenericNetworkManager.j5(com.tplink.apps.extensions.resource.k):void");
    }

    private final com.tplink.apps.network.manager.context.a j6(GenericNetwork genericNetwork, boolean z10) {
        com.tplink.apps.network.manager.context.a aVar = this.f44329n.get(genericNetwork.K());
        if (aVar == null) {
            s1 s1Var = this.f44320e;
            mb.d dVar = this.mAccountContext;
            kotlin.jvm.internal.f0.o(dVar, "mAccountContext");
            aVar = s1Var.O0(dVar, genericNetwork);
            this.f44329n.put(genericNetwork.K(), aVar);
        } else {
            aVar.f44351b = genericNetwork;
        }
        if (z10) {
            this.f44330o = aVar;
        }
        return aVar;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0019, code lost:
        r0 = r0.p();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean k4() {
        /*
            r3 = this;
            com.tplink.apps.network.manager.context.a r0 = r3.f44330o
            r1 = 0
            if (r0 == 0) goto L_0x0040
            com.tplink.apps.network.manager.model.GenericNetwork r0 = r0.f44351b
            if (r0 == 0) goto L_0x0040
            java.lang.String r0 = r0.K()
            if (r0 == 0) goto L_0x0040
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.tplink.apps.network.manager.model.GenericNetwork> r2 = r3.f44328m
            java.lang.Object r0 = r2.get(r0)
            com.tplink.apps.network.manager.model.GenericNetwork r0 = (com.tplink.apps.network.manager.model.GenericNetwork) r0
            if (r0 == 0) goto L_0x0024
            com.tplink.apps.network.manager.model.GenericDevice r0 = r0.p()
            if (r0 == 0) goto L_0x0024
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r0.getTdpDevice()
            goto L_0x0025
        L_0x0024:
            r0 = 0
        L_0x0025:
            boolean r2 = r0 instanceof com.tplink.apps.network.tdp.bean.TDPMeshDevice
            if (r2 == 0) goto L_0x0040
            com.tplink.apps.network.tdp.bean.TDPMeshDevice r0 = (com.tplink.apps.network.tdp.bean.TDPMeshDevice) r0
            java.lang.Integer r2 = r0.getVer()
            if (r2 == 0) goto L_0x0040
            java.lang.Integer r0 = r0.getVer()
            kotlin.jvm.internal.f0.m(r0)
            int r0 = r0.intValue()
            r2 = 1
            if (r0 <= r2) goto L_0x0040
            r1 = r2
        L_0x0040:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.GenericNetworkManager.k4():boolean");
    }

    /* access modifiers changed from: private */
    public static final void l6(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void m6(GenericNetworkManager genericNetworkManager, com.tplink.apps.network.manager.context.a aVar) {
        kotlin.jvm.internal.f0.p(genericNetworkManager, "this$0");
        genericNetworkManager.f44331p = null;
        if (aVar != null) {
            aVar.F(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public final void n4(k<Map<String, GenericNetwork>> kVar, CompletableSubject completableSubject, String str, String str2) {
        if (kVar.g() && ta.a.g(kVar.d())) {
            this.f44321f.onNext(k.f29754e.b(Boolean.FALSE, kVar.d()));
            com.tplink.apps.network.manager.context.a aVar = this.f44330o;
            if (aVar != null) {
                aVar.c0();
            }
        } else if (kVar.g()) {
            Map c10 = kVar.c();
            if (c10 == null) {
                c10 = new HashMap();
            }
            r4(c10, kVar.d(), completableSubject, str2);
        } else if (!kVar.j()) {
            Map c11 = kVar.c();
            if (c11 == null) {
                c11 = new HashMap();
            }
            E5(c11, completableSubject, str, str2);
        } else if (this.f44324i.compareAndSet(false, true)) {
            Map c12 = kVar.c();
            if (c12 == null) {
                c12 = new HashMap();
            }
            y5(c12, completableSubject, str, str2, kVar.i());
        } else if (kVar.i()) {
            o4();
        }
    }

    /* access modifiers changed from: private */
    public static final GenericNetwork n6(GenericNetworkManager genericNetworkManager) {
        kotlin.jvm.internal.f0.p(genericNetworkManager, "this$0");
        return genericNetworkManager.f44331p;
    }

    private final void o4() {
        com.tplink.apps.network.manager.context.a aVar = this.f44330o;
        if (aVar != null) {
            if (!kotlin.jvm.internal.f0.g(aVar != null ? aVar.f44351b : null, this.f44325j.get())) {
                com.tplink.apps.network.manager.context.a aVar2 = this.f44330o;
                kotlin.jvm.internal.f0.m(aVar2);
                h5(aVar2).g().R(new h(new GenericNetworkManager$connectCloudAndLocalNetwork$1(this))).J0();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final com.tplink.apps.network.manager.context.a o5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (com.tplink.apps.network.manager.context.a) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final g o6(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 p5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final io.reactivex.a q4(Map<String, GenericNetwork> map, String str, String str2, Throwable th2, Object obj) {
        ArrayList arrayList = new ArrayList(map.values());
        io.reactivex.a u02 = z.fromIterable(arrayList).take(1).filter(new y(new GenericNetworkManager$connectLocalNetworkOnly$5(str, this, str2))).switchIfEmpty(z.error((Throwable) new NetworkConnectException(6, obj))).flatMapCompletable(new z(new GenericNetworkManager$connectLocalNetworkOnly$6(this))).u0(new a0(new GenericNetworkManager$connectLocalNetworkOnly$7(this, obj))).E0(new b0(new GenericNetworkManager$connectLocalNetworkOnly$8(arrayList))).u0(new c0(new GenericNetworkManager$connectLocalNetworkOnly$9(th2, this, map)));
        kotlin.jvm.internal.f0.o(u02, "private fun connectLocal…    }\n            }\n    }");
        return u02;
    }

    private final void r4(Map<String, GenericNetwork> map, Throwable th2, CompletableSubject completableSubject, String str) {
        if (!this.f44324i.get()) {
            z.fromCallable(new s(this)).flatMapCompletable(new t(new GenericNetworkManager$connectLocalNetworkOnly$2(completableSubject, this, map, str, th2))).L0(new u(this), new v(new GenericNetworkManager$connectLocalNetworkOnly$4(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final g r5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean s4(GenericNetworkManager genericNetworkManager) {
        kotlin.jvm.internal.f0.p(genericNetworkManager, "this$0");
        return Boolean.valueOf(genericNetworkManager.f44325j.get() != null);
    }

    /* access modifiers changed from: private */
    public static final void s5(GenericNetworkManager genericNetworkManager) {
        kotlin.jvm.internal.f0.p(genericNetworkManager, "this$0");
        b bVar = genericNetworkManager.f44332q;
        if (bVar != null) {
            bVar.L0(k.f29754e.g(0));
        }
    }

    /* access modifiers changed from: private */
    public static final g t4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u4(GenericNetworkManager genericNetworkManager) {
        kotlin.jvm.internal.f0.p(genericNetworkManager, "this$0");
        genericNetworkManager.f44321f.onNext(k.f29754e.g(Boolean.TRUE));
    }

    /* access modifiers changed from: private */
    public static final void u5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean w4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final void w5(GenericNetworkManager genericNetworkManager) {
        kotlin.jvm.internal.f0.p(genericNetworkManager, "this$0");
        genericNetworkManager.f44328m.clear();
    }

    /* access modifiers changed from: private */
    public static final g x4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void x5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final g y4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    private final void y5(Map<String, GenericNetwork> map, CompletableSubject completableSubject, String str, String str2, boolean z10) {
        O4(map, str, str2).flatMap(new o(new GenericNetworkManager$preConnectCloudAndLocalNetwork$1(this, completableSubject))).doAfterTerminate(new p(z10, this)).subscribe(new q(new GenericNetworkManager$preConnectCloudAndLocalNetwork$3(this)), new r(new GenericNetworkManager$preConnectCloudAndLocalNetwork$4(this)));
    }

    /* access modifiers changed from: private */
    public static final boolean z4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final e0 z5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    @NotNull
    public final io.reactivex.a B4(@NotNull Context context, @Nullable String str) {
        kotlin.jvm.internal.f0.p(context, "context");
        boolean z10 = true;
        io.reactivex.a flatMapCompletable = M4(this, context, new com.tplink.apps.network.manager.model.a((TCAccountBean) null, xd.a.r(this.mAccountContext.d().getCloudUserName()), d2(), (ba.a) null, (gm.a) null, 24, (u) null), false, 4, (Object) null).takeLast(1).flatMap(new q0(new GenericNetworkManager$connectTargetNetwork$1(this, str))).flatMapCompletable(new r0(new GenericNetworkManager$connectTargetNetwork$2(this)));
        com.tplink.apps.network.manager.context.a aVar = this.f44330o;
        if (aVar == null || !aVar.K()) {
            z10 = false;
        }
        io.reactivex.a N0 = flatMapCompletable.l(z10 ? io.reactivex.a.T(new NetworkConnectException(9, (String) null, (Object) null, 6, (u) null)) : io.reactivex.a.w()).R(new s0(new GenericNetworkManager$connectTargetNetwork$3(this))).L(new u0(this)).N0(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(N0, "fun connectTargetNetwork…On(Schedulers.io())\n    }");
        return N0;
    }

    @NotNull
    public final io.reactivex.a I4(@NotNull com.tplink.apps.network.manager.context.a aVar) {
        kotlin.jvm.internal.f0.p(aVar, "networkContext");
        com.tplink.apps.network.manager.context.a aVar2 = this.f44330o;
        this.f44330o = aVar;
        kotlin.jvm.internal.f0.m(aVar);
        io.reactivex.a N0 = h5(aVar).g().R(new v0(new GenericNetworkManager$fastConnectNetwork$1(aVar2))).L(new w0(aVar2)).N0(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(N0, "lastNetworkContext = cur…scribeOn(Schedulers.io())");
        return N0;
    }

    @NotNull
    public final z<com.tplink.apps.network.manager.context.a> L5(@NotNull Context context, @NotNull com.tplink.apps.network.manager.model.a aVar, @Nullable String str, @Nullable String str2) {
        kotlin.jvm.internal.f0.p(context, "context");
        kotlin.jvm.internal.f0.p(aVar, "accountExtras");
        com.tplink.apps.network.manager.context.a aVar2 = this.f44330o;
        z<R> subscribeOn = this.f44321f.take(1).map(new d0(new GenericNetworkManager$reconnectNetwork$1(this))).doFinally(new e0(aVar2)).doOnSubscribe(new f0(new GenericNetworkManager$reconnectNetwork$3(aVar2, this, context, aVar, str, str2))).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "fun reconnectNetwork(\n  …On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    @NotNull
    public final io.reactivex.a P5(@NotNull Context context) {
        io.reactivex.a l02;
        String str;
        kotlin.jvm.internal.f0.p(context, "context");
        if (this.f44326k.get()) {
            l02 = io.reactivex.a.T(new Exception("Network is Reconnecting"));
            str = "error(Exception(\"Network is Reconnecting\"))";
        } else {
            l02 = io.reactivex.a.l0(V5().ignoreElements(), T5(context).flatMapCompletable(new m0(new GenericNetworkManager$rediscoverAccountLocalNetwork$1(this))));
            str = "fun rediscoverAccountLoc…te()\n            })\n    }";
        }
        kotlin.jvm.internal.f0.o(l02, str);
        return l02;
    }

    public final void S5(@NotNull TCAccountBean tCAccountBean) {
        kotlin.jvm.internal.f0.p(tCAccountBean, "accountBean");
        this.mAccountContext.k(tCAccountBean);
    }

    @NotNull
    public final LiveData<Boolean> U4() {
        return this.f44323h;
    }

    @Nullable
    public final com.tplink.apps.network.manager.context.a V4(@Nullable String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        String r10 = xd.a.r(str);
        com.tplink.apps.network.manager.context.a aVar = this.f44330o;
        if (aVar == null) {
            return null;
        }
        if (!u.K1(r10, aVar != null ? aVar.C() : null, true)) {
            return null;
        }
        com.tplink.apps.network.manager.context.a aVar2 = this.f44330o;
        kotlin.jvm.internal.f0.m(aVar2);
        if (h5(aVar2).k()) {
            return this.f44330o;
        }
        return null;
    }

    @NotNull
    public final LiveData<Boolean> W4() {
        return this.f44322g;
    }

    @Nullable
    public final com.tplink.apps.network.manager.context.a X4() {
        return this.f44330o;
    }

    @NotNull
    public final z<Map<String, TDPGenericDevice>> Y4() {
        return this.f44317b.a();
    }

    @NotNull
    public final io.reactivex.a Y5(@NotNull Context context, @NotNull com.tplink.apps.network.manager.model.a aVar) {
        kotlin.jvm.internal.f0.p(context, "context");
        kotlin.jvm.internal.f0.p(aVar, "accountExtras");
        io.reactivex.a O = z.zip(R5(aVar), T5(context), V5(), new n0(new GenericNetworkManager$refreshNetwork$1(this))).compose(RxJavaKt.c()).ignoreElements().O(new o0(new GenericNetworkManager$refreshNetwork$2(this)));
        kotlin.jvm.internal.f0.o(O, "fun refreshNetwork(conte…        }\n        }\n    }");
        return O;
    }

    public final void c6(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceToken");
        this.f44318c.b(str);
    }

    public final boolean d2() {
        return this.f44318c.a();
    }

    public final void d6(@Nullable GenericNetwork genericNetwork) {
        if (genericNetwork != null) {
            this.f44328m.remove(genericNetwork.K());
        }
    }

    @Nullable
    public final com.tplink.apps.network.manager.context.a e5(@Nullable String str) {
        return this.f44329n.get(str);
    }

    @NotNull
    public final List<com.tplink.apps.network.manager.context.a> f5() {
        if (this.f44328m.values().isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (GenericNetwork next : this.f44328m.values()) {
            s1 s1Var = this.f44320e;
            mb.d dVar = this.mAccountContext;
            kotlin.jvm.internal.f0.o(dVar, "mAccountContext");
            kotlin.jvm.internal.f0.o(next, "network");
            arrayList.add(s1Var.O0(dVar, next));
        }
        return arrayList;
    }

    @NotNull
    public final List<GenericNetwork> g5() {
        return new ArrayList(this.f44328m.values());
    }

    @NotNull
    public final z<TDPGenericDevice> g6(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        return this.f44317b.e(context);
    }

    public final void h6(@Nullable b bVar) {
        this.f44332q = bVar;
    }

    @NotNull
    public final String i6(@NotNull GenericNetwork genericNetwork) {
        kotlin.jvm.internal.f0.p(genericNetwork, "network");
        this.f44331p = genericNetwork;
        if (genericNetwork != null) {
            genericNetwork.k0(false);
        }
        j6(genericNetwork, false);
        com.tplink.apps.network.manager.context.a aVar = this.f44330o;
        if (aVar != null) {
            aVar.F(Boolean.TRUE);
        }
        return genericNetwork.K();
    }

    public final boolean k5() {
        com.tplink.apps.network.manager.context.a aVar = this.f44330o;
        boolean z10 = false;
        if (aVar != null && aVar.N()) {
            z10 = true;
        }
        if (z10) {
            return true;
        }
        return this.f44318c.f();
    }

    @NotNull
    public final io.reactivex.a k6() {
        com.tplink.apps.network.manager.context.a aVar = this.f44330o;
        io.reactivex.a L = z.fromCallable(new t0(this)).flatMapCompletable(new c1(new GenericNetworkManager$switchTargetNetwork$2(this))).N0(io.reactivex.schedulers.b.d()).R(new d1(new GenericNetworkManager$switchTargetNetwork$3(aVar, this))).L(new e1(this, aVar));
        kotlin.jvm.internal.f0.o(L, "fun switchTargetNetwork(…lse)\n            }\n\n    }");
        return L;
    }

    @NotNull
    public final k1 l(@NotNull com.tplink.apps.network.manager.context.a aVar) {
        kotlin.jvm.internal.f0.p(aVar, "context");
        return h5(aVar);
    }

    public final void l4() {
        this.f44318c.h();
    }

    public final boolean l5() {
        return this.f44331p != null;
    }

    public final void m4() {
        this.f44317b.b();
    }

    public final boolean m5() {
        GenericDevice p10;
        GenericNetwork genericNetwork = this.f44331p;
        if (genericNetwork != null) {
            Boolean bool = Boolean.TRUE;
            Boolean bool2 = null;
            if (!kotlin.jvm.internal.f0.g(bool, genericNetwork != null ? Boolean.valueOf(genericNetwork.S()) : null)) {
                GenericNetwork genericNetwork2 = this.f44331p;
                if (!(genericNetwork2 == null || (p10 = genericNetwork2.p()) == null)) {
                    bool2 = Boolean.valueOf(p10.isComponentEmpty());
                }
                if (kotlin.jvm.internal.f0.g(bool, bool2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    public final z<k<com.tplink.apps.network.manager.context.a>> n5(@NotNull Context context, @NotNull String str, @NotNull String str2, int i10) {
        kotlin.jvm.internal.f0.p(context, "context");
        kotlin.jvm.internal.f0.p(str, "deviceIdMd5");
        kotlin.jvm.internal.f0.p(str2, "wifiSSID");
        z<R> defaultIfEmpty = this.f44317b.d(context, str2, str, i10).observeOn(io.reactivex.schedulers.b.d()).map(new z0(new GenericNetworkManager$localConnectSpecifiedDevice$1(this))).flatMap(new a1(new GenericNetworkManager$localConnectSpecifiedDevice$2(this))).defaultIfEmpty(k.f29754e.b(null, (Throwable) null));
        kotlin.jvm.internal.f0.o(defaultIfEmpty, "fun localConnectSpecifie….error(null, null))\n    }");
        return defaultIfEmpty;
    }

    @NotNull
    public final io.reactivex.a q5(@NotNull Context context, @NotNull com.tplink.apps.network.manager.model.a aVar) {
        kotlin.jvm.internal.f0.p(context, "context");
        kotlin.jvm.internal.f0.p(aVar, "accountExtras");
        io.reactivex.a R = this.f44321f.take(1).flatMapCompletable(new h0(GenericNetworkManager$loginNetwork$1.f44335a)).M(new j0(this)).O(new k0(new GenericNetworkManager$loginNetwork$3(this))).R(new l0(new GenericNetworkManager$loginNetwork$4(this, context, aVar)));
        kotlin.jvm.internal.f0.o(R, "fun loginNetwork(context…as, true)\n        }\n    }");
        return R;
    }

    @NotNull
    public final io.reactivex.a v5() {
        io.reactivex.a R = this.f44318c.c().L(new b(this)).R(new m(new GenericNetworkManager$logout$2(this)));
        kotlin.jvm.internal.f0.o(R, "fun logout(): Completabl…text)\n            }\n    }");
        return R;
    }
}
