package com.github.mikephil.charting.utils;

import android.os.Environment;
import android.util.Log;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f20841a = "MPChart-FileUtils";

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0051 A[SYNTHETIC, Splitter:B:18:0x0051] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0060 A[SYNTHETIC, Splitter:B:24:0x0060] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<com.github.mikephil.charting.data.BarEntry> a(android.content.res.AssetManager r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "MPChart-FileUtils"
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0047 }
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0047 }
            java.io.InputStream r5 = r5.open(r6)     // Catch:{ IOException -> 0x0047 }
            java.lang.String r6 = "UTF-8"
            r4.<init>(r5, r6)     // Catch:{ IOException -> 0x0047 }
            r3.<init>(r4)     // Catch:{ IOException -> 0x0047 }
        L_0x0018:
            java.lang.String r5 = r3.readLine()     // Catch:{ IOException -> 0x0042, all -> 0x003f }
            if (r5 == 0) goto L_0x003b
            java.lang.String r6 = "#"
            java.lang.String[] r5 = r5.split(r6)     // Catch:{ IOException -> 0x0042, all -> 0x003f }
            com.github.mikephil.charting.data.BarEntry r6 = new com.github.mikephil.charting.data.BarEntry     // Catch:{ IOException -> 0x0042, all -> 0x003f }
            r2 = 1
            r2 = r5[r2]     // Catch:{ IOException -> 0x0042, all -> 0x003f }
            float r2 = java.lang.Float.parseFloat(r2)     // Catch:{ IOException -> 0x0042, all -> 0x003f }
            r4 = 0
            r5 = r5[r4]     // Catch:{ IOException -> 0x0042, all -> 0x003f }
            float r5 = java.lang.Float.parseFloat(r5)     // Catch:{ IOException -> 0x0042, all -> 0x003f }
            r6.<init>((float) r2, (float) r5)     // Catch:{ IOException -> 0x0042, all -> 0x003f }
            r1.add(r6)     // Catch:{ IOException -> 0x0042, all -> 0x003f }
            goto L_0x0018
        L_0x003b:
            r3.close()     // Catch:{ IOException -> 0x0055 }
            goto L_0x005d
        L_0x003f:
            r5 = move-exception
            r2 = r3
            goto L_0x005e
        L_0x0042:
            r5 = move-exception
            r2 = r3
            goto L_0x0048
        L_0x0045:
            r5 = move-exception
            goto L_0x005e
        L_0x0047:
            r5 = move-exception
        L_0x0048:
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0045 }
            android.util.Log.e(r0, r5)     // Catch:{ all -> 0x0045 }
            if (r2 == 0) goto L_0x005d
            r2.close()     // Catch:{ IOException -> 0x0055 }
            goto L_0x005d
        L_0x0055:
            r5 = move-exception
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r0, r5)
        L_0x005d:
            return r1
        L_0x005e:
            if (r2 == 0) goto L_0x006c
            r2.close()     // Catch:{ IOException -> 0x0064 }
            goto L_0x006c
        L_0x0064:
            r6 = move-exception
            java.lang.String r6 = r6.toString()
            android.util.Log.e(r0, r6)
        L_0x006c:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.utils.d.a(android.content.res.AssetManager, java.lang.String):java.util.List");
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0075 A[SYNTHETIC, Splitter:B:25:0x0075] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0084 A[SYNTHETIC, Splitter:B:31:0x0084] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<com.github.mikephil.charting.data.Entry> b(android.content.res.AssetManager r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "MPChart-FileUtils"
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch:{ IOException -> 0x006b }
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x006b }
            java.io.InputStream r7 = r7.open(r8)     // Catch:{ IOException -> 0x006b }
            java.lang.String r8 = "UTF-8"
            r4.<init>(r7, r8)     // Catch:{ IOException -> 0x006b }
            r3.<init>(r4)     // Catch:{ IOException -> 0x006b }
        L_0x0018:
            java.lang.String r7 = r3.readLine()     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            if (r7 == 0) goto L_0x005f
            java.lang.String r8 = "#"
            java.lang.String[] r7 = r7.split(r8)     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            int r8 = r7.length     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            r2 = 2
            r4 = 0
            r5 = 1
            if (r8 > r2) goto L_0x003f
            com.github.mikephil.charting.data.Entry r8 = new com.github.mikephil.charting.data.Entry     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            r2 = r7[r5]     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            float r2 = java.lang.Float.parseFloat(r2)     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            r7 = r7[r4]     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            float r7 = java.lang.Float.parseFloat(r7)     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            r8.<init>(r2, r7)     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
        L_0x003b:
            r1.add(r8)     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            goto L_0x0018
        L_0x003f:
            int r8 = r7.length     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            int r8 = r8 - r5
            float[] r2 = new float[r8]     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
        L_0x0043:
            if (r4 >= r8) goto L_0x0050
            r6 = r7[r4]     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            float r6 = java.lang.Float.parseFloat(r6)     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            r2[r4] = r6     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            int r4 = r4 + 1
            goto L_0x0043
        L_0x0050:
            com.github.mikephil.charting.data.BarEntry r8 = new com.github.mikephil.charting.data.BarEntry     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            int r4 = r7.length     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            int r4 = r4 - r5
            r7 = r7[r4]     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            int r7 = java.lang.Integer.parseInt(r7)     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            float r7 = (float) r7     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            r8.<init>((float) r7, (float[]) r2)     // Catch:{ IOException -> 0x0066, all -> 0x0063 }
            goto L_0x003b
        L_0x005f:
            r3.close()     // Catch:{ IOException -> 0x0079 }
            goto L_0x0081
        L_0x0063:
            r7 = move-exception
            r2 = r3
            goto L_0x0082
        L_0x0066:
            r7 = move-exception
            r2 = r3
            goto L_0x006c
        L_0x0069:
            r7 = move-exception
            goto L_0x0082
        L_0x006b:
            r7 = move-exception
        L_0x006c:
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x0069 }
            android.util.Log.e(r0, r7)     // Catch:{ all -> 0x0069 }
            if (r2 == 0) goto L_0x0081
            r2.close()     // Catch:{ IOException -> 0x0079 }
            goto L_0x0081
        L_0x0079:
            r7 = move-exception
            java.lang.String r7 = r7.toString()
            android.util.Log.e(r0, r7)
        L_0x0081:
            return r1
        L_0x0082:
            if (r2 == 0) goto L_0x0090
            r2.close()     // Catch:{ IOException -> 0x0088 }
            goto L_0x0090
        L_0x0088:
            r8 = move-exception
            java.lang.String r8 = r8.toString()
            android.util.Log.e(r0, r8)
        L_0x0090:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.utils.d.b(android.content.res.AssetManager, java.lang.String):java.util.List");
    }

    public static List<Entry> c(String str) {
        Object barEntry;
        File file = new File(Environment.getExternalStorageDirectory(), str);
        ArrayList arrayList = new ArrayList();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split("#");
                if (split.length <= 2) {
                    barEntry = new Entry(Float.parseFloat(split[0]), (float) Integer.parseInt(split[1]));
                } else {
                    int length = split.length - 1;
                    float[] fArr = new float[length];
                    for (int i10 = 0; i10 < length; i10++) {
                        fArr[i10] = Float.parseFloat(split[i10]);
                    }
                    barEntry = new BarEntry((float) Integer.parseInt(split[split.length - 1]), fArr);
                }
                arrayList.add(barEntry);
            }
        } catch (IOException e10) {
            Log.e(f20841a, e10.toString());
        }
        return arrayList;
    }

    public static void d(List<Entry> list, String str) {
        File file = new File(Environment.getExternalStorageDirectory(), str);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e10) {
                Log.e(f20841a, e10.toString());
            }
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, true));
            for (Entry next : list) {
                bufferedWriter.append(next.d() + "#" + next.o());
                bufferedWriter.newLine();
            }
            bufferedWriter.close();
        } catch (IOException e11) {
            Log.e(f20841a, e11.toString());
        }
    }
}
