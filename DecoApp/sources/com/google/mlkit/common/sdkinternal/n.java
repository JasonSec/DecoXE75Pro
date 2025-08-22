package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstall;
import com.google.android.gms.common.moduleinstall.ModuleInstallRequest;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_common.zzar;
import com.google.android.gms.internal.mlkit_common.zzat;
import com.google.android.gms.internal.mlkit_common.zzau;
import com.google.android.gms.tasks.Tasks;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@KeepForSdk
public class n {
    @NonNull
    @KeepForSdk
    public static final String A = "ocr";
    @NonNull
    @KeepForSdk
    public static final String B = "langid";
    @NonNull
    @KeepForSdk
    public static final String C = "nlclassifier";
    @NonNull
    @KeepForSdk
    public static final String D = "tflite_dynamite";
    @NonNull
    @KeepForSdk
    public static final String E = "barcode_ui";
    @NonNull
    @KeepForSdk
    public static final String F = "smart_reply";
    @NonNull
    @KeepForSdk
    public static final Feature G;
    @NonNull
    @KeepForSdk
    public static final Feature H;
    @NonNull
    @KeepForSdk
    public static final Feature I;
    @NonNull
    @KeepForSdk
    public static final Feature J;
    @NonNull
    @KeepForSdk
    public static final Feature K;
    @NonNull
    @KeepForSdk
    public static final Feature L = new Feature("mlkit.ocr.chinese", 1);
    @NonNull
    @KeepForSdk
    public static final Feature M = new Feature("mlkit.ocr.common", 1);
    @NonNull
    @KeepForSdk
    public static final Feature N = new Feature("mlkit.ocr.devanagari", 1);
    @NonNull
    @KeepForSdk
    public static final Feature O = new Feature("mlkit.ocr.japanese", 1);
    @NonNull
    @KeepForSdk
    public static final Feature P = new Feature("mlkit.ocr.korean", 1);
    @NonNull
    @KeepForSdk
    public static final Feature Q;
    @NonNull
    @KeepForSdk
    public static final Feature R;
    @NonNull
    @KeepForSdk
    public static final Feature S;
    @NonNull
    @KeepForSdk
    public static final Feature T;
    @NonNull
    @KeepForSdk
    public static final Feature U;
    @NonNull
    @KeepForSdk
    public static final Feature V = new Feature("mlkit.image.caption", 1);
    @NonNull
    @KeepForSdk
    public static final Feature W = new Feature("mlkit.docscan.detect", 1);
    @NonNull
    @KeepForSdk
    public static final Feature X = new Feature("mlkit.docscan.crop", 1);
    @NonNull
    @KeepForSdk
    public static final Feature Y = new Feature("mlkit.docscan.enhance", 1);
    @NonNull
    @KeepForSdk
    public static final Feature Z = new Feature("mlkit.quality.aesthetic", 1);
    @NonNull
    @KeepForSdk

    /* renamed from: a  reason: collision with root package name */
    public static final Feature[] f26460a = new Feature[0];
    @NonNull
    @KeepForSdk

    /* renamed from: a0  reason: collision with root package name */
    public static final Feature f26461a0 = new Feature("mlkit.quality.technical", 1);
    @NonNull
    @KeepForSdk

    /* renamed from: b  reason: collision with root package name */
    public static final String f26462b = "com.google.android.gms.vision.dynamite";

    /* renamed from: b0  reason: collision with root package name */
    private static final zzau f26463b0;
    @NonNull
    @KeepForSdk

    /* renamed from: c  reason: collision with root package name */
    public static final String f26464c = "com.google.android.gms.vision.barcode";

    /* renamed from: c0  reason: collision with root package name */
    private static final zzau f26465c0;
    @NonNull
    @KeepForSdk

    /* renamed from: d  reason: collision with root package name */
    public static final String f26466d = "com.google.android.gms.vision.custom.ica";
    @NonNull
    @KeepForSdk

    /* renamed from: e  reason: collision with root package name */
    public static final String f26467e = "com.google.android.gms.vision.face";
    @NonNull
    @KeepForSdk

    /* renamed from: f  reason: collision with root package name */
    public static final String f26468f = "com.google.android.gms.vision.ica";
    @NonNull
    @KeepForSdk

    /* renamed from: g  reason: collision with root package name */
    public static final String f26469g = "com.google.android.gms.vision.ocr";
    @NonNull
    @KeepForSdk

    /* renamed from: h  reason: collision with root package name */
    public static final String f26470h = "com.google.android.gms.mlkit_ocr_chinese";
    @NonNull
    @KeepForSdk

    /* renamed from: i  reason: collision with root package name */
    public static final String f26471i = "com.google.android.gms.mlkit_ocr_common";
    @NonNull
    @KeepForSdk

    /* renamed from: j  reason: collision with root package name */
    public static final String f26472j = "com.google.android.gms.mlkit_ocr_devanagari";
    @NonNull
    @KeepForSdk

    /* renamed from: k  reason: collision with root package name */
    public static final String f26473k = "com.google.android.gms.mlkit_ocr_japanese";
    @NonNull
    @KeepForSdk

    /* renamed from: l  reason: collision with root package name */
    public static final String f26474l = "com.google.android.gms.mlkit_ocr_korean";
    @NonNull
    @KeepForSdk

    /* renamed from: m  reason: collision with root package name */
    public static final String f26475m = "com.google.android.gms.mlkit.langid";
    @NonNull
    @KeepForSdk

    /* renamed from: n  reason: collision with root package name */
    public static final String f26476n = "com.google.android.gms.mlkit.nlclassifier";
    @NonNull
    @KeepForSdk

    /* renamed from: o  reason: collision with root package name */
    public static final String f26477o = "com.google.android.gms.tflite_dynamite";
    @NonNull
    @KeepForSdk

    /* renamed from: p  reason: collision with root package name */
    public static final String f26478p = "com.google.android.gms.mlkit_smartreply";
    @NonNull
    @KeepForSdk

    /* renamed from: q  reason: collision with root package name */
    public static final String f26479q = "com.google.android.gms.mlkit_image_caption";
    @NonNull
    @KeepForSdk

    /* renamed from: r  reason: collision with root package name */
    public static final String f26480r = "com.google.android.gms.mlkit_quality_aesthetic";
    @NonNull
    @KeepForSdk

    /* renamed from: s  reason: collision with root package name */
    public static final String f26481s = "com.google.android.gms.mlkit_quality_technical";
    @NonNull
    @KeepForSdk

    /* renamed from: t  reason: collision with root package name */
    public static final String f26482t = "com.google.android.gms.mlkit_docscan_detect";
    @NonNull
    @KeepForSdk

    /* renamed from: u  reason: collision with root package name */
    public static final String f26483u = "com.google.android.gms.mlkit_docscan_crop";
    @NonNull
    @KeepForSdk

    /* renamed from: v  reason: collision with root package name */
    public static final String f26484v = "com.google.android.gms.mlkit_docscan_enhance";
    @NonNull
    @KeepForSdk

    /* renamed from: w  reason: collision with root package name */
    public static final String f26485w = "barcode";
    @NonNull
    @KeepForSdk

    /* renamed from: x  reason: collision with root package name */
    public static final String f26486x = "custom_ica";
    @NonNull
    @KeepForSdk

    /* renamed from: y  reason: collision with root package name */
    public static final String f26487y = "face";
    @NonNull
    @KeepForSdk

    /* renamed from: z  reason: collision with root package name */
    public static final String f26488z = "ica";

    static {
        Feature feature = new Feature("vision.barcode", 1);
        G = feature;
        Feature feature2 = new Feature("vision.custom.ica", 1);
        H = feature2;
        Feature feature3 = new Feature("vision.face", 1);
        I = feature3;
        Feature feature4 = new Feature("vision.ica", 1);
        J = feature4;
        Feature feature5 = new Feature("vision.ocr", 1);
        K = feature5;
        Feature feature6 = new Feature("mlkit.langid", 1);
        Q = feature6;
        Feature feature7 = new Feature("mlkit.nlclassifier", 1);
        R = feature7;
        Feature feature8 = new Feature(D, 1);
        S = feature8;
        Feature feature9 = new Feature("mlkit.barcode.ui", 1);
        T = feature9;
        Feature feature10 = new Feature("mlkit.smartreply", 1);
        U = feature10;
        zzat zzat = new zzat();
        zzat.zza("barcode", feature);
        zzat.zza(f26486x, feature2);
        zzat.zza(f26487y, feature3);
        zzat.zza(f26488z, feature4);
        zzat.zza("ocr", feature5);
        zzat.zza(B, feature6);
        zzat.zza(C, feature7);
        zzat.zza(D, feature8);
        zzat.zza(E, feature9);
        zzat.zza(F, feature10);
        f26463b0 = zzat.zzb();
        zzat zzat2 = new zzat();
        zzat2.zza(f26464c, feature);
        zzat2.zza(f26466d, feature2);
        zzat2.zza(f26467e, feature3);
        zzat2.zza(f26468f, feature4);
        zzat2.zza(f26469g, feature5);
        zzat2.zza(f26475m, feature6);
        zzat2.zza(f26476n, feature7);
        zzat2.zza(f26477o, feature8);
        zzat2.zza(f26478p, feature10);
        f26465c0 = zzat2.zzb();
    }

    private n() {
    }

    @WorkerThread
    @KeepForSdk
    @Deprecated
    public static boolean a(@NonNull Context context, @NonNull List<String> list) {
        if (GoogleApiAvailabilityLight.getInstance().getApkVersion(context) >= 221500000) {
            return b(context, f(f26465c0, list));
        }
        try {
            for (String load : list) {
                DynamiteModule.load(context, DynamiteModule.PREFER_REMOTE, load);
            }
            return true;
        } catch (DynamiteModule.LoadingException unused) {
            return false;
        }
    }

    @WorkerThread
    @KeepForSdk
    public static boolean b(@NonNull Context context, @NonNull Feature[] featureArr) {
        try {
            return ((ModuleAvailabilityResponse) Tasks.await(ModuleInstall.getClient(context).areModulesAvailable(new d0(featureArr)).addOnFailureListener(e0.f26370a))).areModulesAvailable();
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e10);
            return false;
        }
    }

    @KeepForSdk
    @Deprecated
    public static void c(@NonNull Context context, @NonNull String str) {
        d(context, zzar.zzh(str));
    }

    @KeepForSdk
    @Deprecated
    public static void d(@NonNull Context context, @NonNull List<String> list) {
        if (GoogleApiAvailabilityLight.getInstance().getApkVersion(context) >= 221500000) {
            e(context, f(f26463b0, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(AppInfo.f17638o, list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    @KeepForSdk
    public static void e(@NonNull Context context, @NonNull Feature[] featureArr) {
        ModuleInstall.getClient(context).installModules(ModuleInstallRequest.newBuilder().addApi(new f0(featureArr)).build()).addOnFailureListener(g0.f26372a);
    }

    private static Feature[] f(Map map, List list) {
        Feature[] featureArr = new Feature[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            featureArr[i10] = (Feature) Preconditions.checkNotNull((Feature) map.get(list.get(i10)));
        }
        return featureArr;
    }
}
