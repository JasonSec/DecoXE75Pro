package com.github.mikephil.charting.utils;

import android.content.res.Resources;
import android.graphics.Color;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.net.ftp.l;
import org.apache.commons.net.telnet.f;
import org.xbill.DNS.WKSRecord;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final int f20830a = 1122867;

    /* renamed from: b  reason: collision with root package name */
    public static final int f20831b = 1122868;

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f20832c = {Color.rgb(MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, f.f95292i, f.f95294k), Color.rgb(148, l.f94880h, l.f94880h), Color.rgb(WKSRecord.Service.PROFILE, 180, tj.a.B), Color.rgb(118, 174, 175), Color.rgb(42, 109, 130)};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f20833d = {Color.rgb(217, 80, WKSRecord.Service.NETBIOS_DGM), Color.rgb(254, 149, 7), Color.rgb(254, f.f95293j, 120), Color.rgb(106, 167, WKSRecord.Service.INGRES_NET), Color.rgb(53, 194, 209)};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f20834e = {Color.rgb(64, 89, 128), Color.rgb(149, 165, 124), Color.rgb(217, 184, tj.a.L), Color.rgb(191, WKSRecord.Service.INGRES_NET, WKSRecord.Service.INGRES_NET), Color.rgb(179, 48, 80)};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f20835f = {Color.rgb(193, 37, 82), Color.rgb(255, 102, 0), Color.rgb(245, 199, 0), Color.rgb(106, 150, 31), Color.rgb(179, 100, 53)};

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f20836g = {Color.rgb(192, 255, 140), Color.rgb(255, f.f95293j, 140), Color.rgb(255, 208, 140), Color.rgb(140, 234, 255), Color.rgb(255, 140, 157)};

    /* renamed from: h  reason: collision with root package name */
    public static final int[] f20837h = {e("#2ecc71"), e("#f1c40f"), e("#e74c3c"), e("#3498db")};

    public static int a(int i10, int i11) {
        return (i10 & 16777215) | ((i11 & 255) << 24);
    }

    public static List<Integer> b(Resources resources, int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int color : iArr) {
            arrayList.add(Integer.valueOf(resources.getColor(color)));
        }
        return arrayList;
    }

    public static List<Integer> c(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int valueOf : iArr) {
            arrayList.add(Integer.valueOf(valueOf));
        }
        return arrayList;
    }

    public static int d() {
        return Color.rgb(51, 181, l.f94889q);
    }

    public static int e(String str) {
        int parseLong = (int) Long.parseLong(str.replace("#", ""), 16);
        return Color.rgb((parseLong >> 16) & 255, (parseLong >> 8) & 255, (parseLong >> 0) & 255);
    }
}
