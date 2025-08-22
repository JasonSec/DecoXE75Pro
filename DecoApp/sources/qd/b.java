package qd;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class b {
    public static boolean b(File file, File file2) {
        if (!file.exists()) {
            return false;
        }
        if (!file2.exists()) {
            file2.mkdirs();
        }
        if (file.isFile()) {
            c(file, file2);
        } else {
            String name = file.getName();
            File file3 = new File(file2, name);
            int i10 = 0;
            while (file3.exists()) {
                i10++;
                file3 = new File(file2, name + "-copy" + i10);
            }
            file3.mkdirs();
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File b10 : listFiles) {
                    b(b10, file3);
                }
            }
        }
        return true;
    }

    public static boolean c(File file, File file2) {
        String str;
        String str2;
        FileChannel channel;
        if (!file.exists() || file.isDirectory()) {
            return false;
        }
        if (!file2.exists()) {
            file2.mkdirs();
        }
        String name = file.getName();
        Matcher matcher = Pattern.compile("\\.\\w+").matcher(name);
        if (matcher.find()) {
            str = name.substring(0, matcher.start());
            str2 = name.substring(matcher.start());
        } else {
            str2 = "";
            str = name;
        }
        File file3 = new File(file2, name);
        int i10 = 0;
        while (file3.exists()) {
            i10++;
            file3 = new File(file2, str + "-copy" + i10 + str2);
        }
        try {
            FileChannel channel2 = new FileInputStream(file).getChannel();
            try {
                channel = new FileOutputStream(file3).getChannel();
                channel2.transferTo(0, channel2.size(), channel);
                if (channel != null) {
                    channel.close();
                }
                channel2.close();
                return true;
            } catch (Throwable th2) {
                if (channel2 != null) {
                    channel2.close();
                }
                throw th2;
            }
        } catch (IOException unused) {
            return false;
        } catch (Throwable th3) {
            th2.addSuppressed(th3);
        }
        throw th;
    }

    public static boolean d(File file) {
        File[] listFiles;
        if (file != null) {
            try {
                if (file.exists()) {
                    if (!file.isFile() && (listFiles = file.listFiles()) != null) {
                        for (File d10 : listFiles) {
                            d(d10);
                        }
                    }
                    return file.delete();
                }
            } catch (SecurityException unused) {
            }
        }
        return false;
    }

    public static void e(File file, List<String> list) {
        File[] listFiles;
        if (file != null) {
            try {
                if (file.exists() && !file.isFile() && (listFiles = file.listFiles()) != null) {
                    for (File file2 : listFiles) {
                        if (list == null || list.size() <= 0 || !list.contains(file2.getName())) {
                            d(file2);
                        }
                    }
                }
            } catch (SecurityException unused) {
            }
        }
    }

    public static boolean f(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return file.mkdirs();
        }
        return false;
    }

    public static long g(File file) {
        long j10 = 0;
        if (file.exists()) {
            if (file.isFile()) {
                return file.length();
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File g10 : listFiles) {
                    j10 += g(g10);
                }
            }
        }
        return j10;
    }

    public static List<File> h(File[] fileArr) {
        ArrayList arrayList = new ArrayList();
        if (fileArr != null && fileArr.length > 0) {
            arrayList.addAll(Arrays.asList(fileArr));
        }
        Collections.sort(arrayList, new a());
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int i(File file, File file2) {
        if (file == null) {
            return -1;
        }
        if (file2 == null) {
            return 1;
        }
        return file.getName().compareTo(file2.getName());
    }

    public static boolean j(File file, File file2) {
        if (!file.exists()) {
            return false;
        }
        if (!file2.exists()) {
            file2.mkdirs();
        }
        if (file.isFile()) {
            l(file, file2);
        } else {
            String name = file.getName();
            File file3 = new File(file2, name);
            int i10 = 0;
            while (file3.exists()) {
                i10++;
                file3 = new File(file2, name + "-copy" + i10);
            }
            file3.mkdirs();
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File j10 : listFiles) {
                    j(j10, file3);
                }
            }
            file.delete();
        }
        return true;
    }

    public static void k(File file, File file2, List<String> list) {
        if (file != null && file2 != null) {
            try {
                if (file.exists() && !file.getAbsolutePath().equals(file2.getAbsolutePath())) {
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    File[] listFiles = file.listFiles();
                    if (listFiles != null) {
                        for (File file3 : listFiles) {
                            if (list == null || list.size() <= 0 || !list.contains(file3.getName())) {
                                j(file3, file2);
                            }
                        }
                    }
                }
            } catch (SecurityException unused) {
            }
        }
    }

    public static boolean l(File file, File file2) {
        if (!file.exists() || file.isDirectory()) {
            return false;
        }
        if (!file2.exists()) {
            file2.mkdirs();
        }
        if (file.renameTo(new File(file2, file.getName()))) {
            return true;
        }
        c(file, file2);
        file.delete();
        return true;
    }
}
