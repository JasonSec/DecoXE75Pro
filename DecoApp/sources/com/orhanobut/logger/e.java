package com.orhanobut.logger;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class e implements h {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Handler f27780a;

    static class a extends Handler {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final String f27781a;

        /* renamed from: b  reason: collision with root package name */
        private final int f27782b;

        a(@NonNull Looper looper, @NonNull String str, int i10) {
            super((Looper) o.a(looper));
            this.f27781a = (String) o.a(str);
            this.f27782b = i10;
        }

        private File a(@NonNull String str, @NonNull String str2) {
            o.a(str);
            o.a(str2);
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, String.format("%s_%s.csv", new Object[]{str2, 0}));
            File file3 = null;
            int i10 = 0;
            while (file2.exists()) {
                i10++;
                file3 = file2;
                file2 = new File(file, String.format("%s_%s.csv", new Object[]{str2, Integer.valueOf(i10)}));
            }
            return (file3 == null || file3.length() >= ((long) this.f27782b)) ? file2 : file3;
        }

        private void b(@NonNull FileWriter fileWriter, @NonNull String str) throws IOException {
            o.a(fileWriter);
            o.a(str);
            fileWriter.append(str);
        }

        public void handleMessage(@NonNull Message message) {
            String str = (String) message.obj;
            FileWriter fileWriter = null;
            try {
                FileWriter fileWriter2 = new FileWriter(a(this.f27781a, "logs"), true);
                try {
                    b(fileWriter2, str);
                    fileWriter2.flush();
                    fileWriter2.close();
                } catch (IOException unused) {
                    fileWriter = fileWriter2;
                }
            } catch (IOException unused2) {
                if (fileWriter != null) {
                    try {
                        fileWriter.flush();
                        fileWriter.close();
                    } catch (IOException unused3) {
                    }
                }
            }
        }
    }

    public e(@NonNull Handler handler) {
        this.f27780a = (Handler) o.a(handler);
    }

    public void a(int i10, @Nullable String str, @NonNull String str2) {
        o.a(str2);
        Handler handler = this.f27780a;
        handler.sendMessage(handler.obtainMessage(i10, str2));
    }
}
