package jl;

import java.io.IOException;
import java.io.InputStream;
import java.net.SocketException;

public class c {
    public String a(InputStream inputStream) throws IOException {
        String str = "";
        int i10 = 0;
        if (inputStream != null) {
            int i11 = 0;
            while (i10 == 0) {
                try {
                    int read = inputStream.read();
                    if (read < 0) {
                        break;
                    }
                    i11++;
                    char c10 = (char) read;
                    if (10 == c10) {
                        i10 = 1;
                    } else if (13 != c10) {
                        str = str + c10;
                    }
                } catch (SocketException unused) {
                    return null;
                }
            }
            i10 = i11;
        }
        if (i10 == 0) {
            return null;
        }
        return str;
    }
}
