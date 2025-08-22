package com.google.android.libraries.barhopper;

import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByNative;

@UsedByNative("jni_common.cc")
public class RecognitionOptions {

    /* renamed from: a  reason: collision with root package name */
    public static final int f16082a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f16083b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f16084c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f16085d = 4;

    /* renamed from: e  reason: collision with root package name */
    public static final int f16086e = 8;

    /* renamed from: f  reason: collision with root package name */
    public static final int f16087f = 16;

    /* renamed from: g  reason: collision with root package name */
    public static final int f16088g = 32;

    /* renamed from: h  reason: collision with root package name */
    public static final int f16089h = 64;

    /* renamed from: i  reason: collision with root package name */
    public static final int f16090i = 128;

    /* renamed from: j  reason: collision with root package name */
    public static final int f16091j = 256;

    /* renamed from: k  reason: collision with root package name */
    public static final int f16092k = 512;

    /* renamed from: l  reason: collision with root package name */
    public static final int f16093l = 1024;

    /* renamed from: m  reason: collision with root package name */
    public static final int f16094m = 2048;

    /* renamed from: n  reason: collision with root package name */
    public static final int f16095n = 4096;

    /* renamed from: o  reason: collision with root package name */
    public static final int f16096o = 32768;
    @UsedByNative("jni_common.cc")
    private int barcodeFormats = 0;
    @UsedByNative("jni_common.cc")
    private boolean enableQrAlignmentGrid = false;
    @UsedByNative("jni_common.cc")
    private boolean enableUseKeypointAsFinderPattern = false;
    @UsedByNative("jni_common.cc")
    private OnedRecognitionOptions onedRecognitionOptions = new OnedRecognitionOptions();
    @UsedByNative("jni_common.cc")
    private boolean outputUnrecognizedBarcodes = false;
    @UsedByNative("jni_common.cc")
    private boolean useQrMobilenetV3 = false;

    public int a() {
        return this.barcodeFormats;
    }

    public boolean b() {
        return this.enableQrAlignmentGrid;
    }

    public boolean c() {
        return this.enableUseKeypointAsFinderPattern;
    }

    @NonNull
    public OnedRecognitionOptions d() {
        return this.onedRecognitionOptions;
    }

    public boolean e() {
        return this.outputUnrecognizedBarcodes;
    }

    public boolean f() {
        return this.useQrMobilenetV3;
    }

    public void g(int i10) {
        this.barcodeFormats = i10;
    }

    public void h(boolean z10) {
        this.enableQrAlignmentGrid = z10;
    }

    public void i(boolean z10) {
        this.enableUseKeypointAsFinderPattern = z10;
    }

    public void j(@NonNull OnedRecognitionOptions onedRecognitionOptions2) {
        this.onedRecognitionOptions = onedRecognitionOptions2;
    }

    public void k(boolean z10) {
        this.outputUnrecognizedBarcodes = z10;
    }

    public void l(boolean z10) {
        this.useQrMobilenetV3 = z10;
    }
}
