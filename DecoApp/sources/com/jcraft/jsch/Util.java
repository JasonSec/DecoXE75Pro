package com.jcraft.jsch;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.Socket;
import java.util.Vector;
import zl.c;

class Util {
    private static final byte[] b64 = str2byte("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=");
    private static String[] chars = {"0", TerminalMeta.ANDROID, "2", "3", TerminalMeta.IPAD, c.f98594b, "6", "7", "8", "9", "a", "b", "c", "d", "e", "f"};
    static final byte[] empty = str2byte("");

    Util() {
    }

    static boolean array_equals(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length != bArr2.length) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    static String byte2str(byte[] bArr) {
        return byte2str(bArr, 0, bArr.length, "UTF-8");
    }

    static String byte2str(byte[] bArr, int i10, int i11) {
        return byte2str(bArr, i10, i11, "UTF-8");
    }

    static String byte2str(byte[] bArr, int i10, int i11, String str) {
        try {
            return new String(bArr, i10, i11, str);
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr, i10, i11);
        }
    }

    static String byte2str(byte[] bArr, String str) {
        return byte2str(bArr, 0, bArr.length, str);
    }

    static void bzero(byte[] bArr) {
        if (bArr != null) {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                bArr[i10] = 0;
            }
        }
    }

    static String checkTilde(String str) {
        try {
            return str.startsWith("~") ? str.replace("~", System.getProperty("user.home")) : str;
        } catch (SecurityException unused) {
            return str;
        }
    }

    static Socket createSocket(final String str, final int i10, int i11) throws JSchException {
        String str2;
        if (i11 == 0) {
            try {
                return new Socket(str, i10);
            } catch (Exception e10) {
                throw new JSchException(e10.toString(), e10);
            }
        } else {
            final Socket[] socketArr = new Socket[1];
            final Exception[] excArr = new Exception[1];
            Thread thread = new Thread(new Runnable() {
                public void run() {
                    Socket[] socketArr = socketArr;
                    socketArr[0] = null;
                    try {
                        socketArr[0] = new Socket(str, i10);
                    } catch (Exception e10) {
                        excArr[0] = e10;
                        Socket socket = socketArr[0];
                        if (socket != null && socket.isConnected()) {
                            try {
                                socketArr[0].close();
                            } catch (Exception unused) {
                            }
                        }
                        socketArr[0] = null;
                    }
                }
            });
            thread.setName("Opening Socket " + str);
            thread.start();
            try {
                thread.join((long) i11);
                str2 = "timeout: ";
            } catch (InterruptedException unused) {
                str2 = "";
            }
            Socket socket = socketArr[0];
            if (socket != null && socket.isConnected()) {
                return socketArr[0];
            }
            String str3 = str2 + "socket is not established";
            Exception exc = excArr[0];
            if (exc != null) {
                str3 = exc.toString();
            }
            thread.interrupt();
            throw new JSchException(str3, excArr[0]);
        }
    }

    static String diffString(String str, String[] strArr) {
        String[] split = split(str, AppInfo.f17638o);
        String str2 = null;
        for (int i10 = 0; i10 < split.length; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 < strArr.length) {
                    if (split[i10].equals(strArr[i11])) {
                        break;
                    }
                    i11++;
                } else if (str2 == null) {
                    str2 = split[i10];
                } else {
                    str2 = str2 + AppInfo.f17638o + split[i10];
                }
            }
        }
        return str2;
    }

    static byte[] fromBase64(byte[] bArr, int i10, int i11) throws JSchException {
        try {
            byte[] bArr2 = new byte[i11];
            int i12 = i10;
            int i13 = 0;
            while (true) {
                if (i12 >= i10 + i11) {
                    break;
                }
                int i14 = i12 + 1;
                bArr2[i13] = (byte) ((val(bArr[i12]) << 2) | ((val(bArr[i14]) & 48) >>> 4));
                int i15 = i12 + 2;
                if (bArr[i15] == 61) {
                    i13++;
                    break;
                }
                bArr2[i13 + 1] = (byte) (((val(bArr[i14]) & BinaryMemcacheOpcodes.PREPEND) << 4) | ((val(bArr[i15]) & 60) >>> 2));
                int i16 = i12 + 3;
                if (bArr[i16] == 61) {
                    i13 += 2;
                    break;
                }
                bArr2[i13 + 2] = (byte) (((val(bArr[i15]) & 3) << 6) | (val(bArr[i16]) & 63));
                i13 += 3;
                i12 += 4;
            }
            byte[] bArr3 = new byte[i13];
            System.arraycopy(bArr2, 0, bArr3, 0, i13);
            return bArr3;
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw new JSchException("fromBase64: invalid base64 data", e10);
        }
    }

    static byte[] fromFile(String str) throws IOException {
        String checkTilde = checkTilde(str);
        File file = new File(checkTilde);
        FileInputStream fileInputStream = new FileInputStream(checkTilde);
        try {
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            int i10 = 0;
            while (true) {
                int read = fileInputStream.read(bArr, i10, length - i10);
                if (read <= 0) {
                    fileInputStream.close();
                    return bArr;
                }
                i10 += read;
            }
        } finally {
            fileInputStream.close();
        }
    }

    static String getFingerPrint(HASH hash, byte[] bArr) {
        try {
            hash.init();
            int i10 = 0;
            hash.update(bArr, 0, bArr.length);
            byte[] digest = hash.digest();
            StringBuffer stringBuffer = new StringBuffer();
            while (i10 < digest.length) {
                byte b10 = digest[i10] & 255;
                stringBuffer.append(chars[(b10 >>> 4) & 15]);
                stringBuffer.append(chars[b10 & BinaryMemcacheOpcodes.PREPEND]);
                i10++;
                if (i10 < digest.length) {
                    stringBuffer.append(":");
                }
            }
            return stringBuffer.toString();
        } catch (Exception unused) {
            return "???";
        }
    }

    private static boolean glob(byte[] bArr, int i10, byte[] bArr2, int i11) {
        byte b10;
        byte b11;
        int length = bArr.length;
        if (length == 0) {
            return false;
        }
        int length2 = bArr2.length;
        while (i10 < length && i11 < length2) {
            byte b12 = bArr[i10];
            if (b12 == 92) {
                int i12 = i10 + 1;
                if (i12 == length || (b11 = bArr[i12]) != bArr2[i11]) {
                    return false;
                }
                i10 = i12 + skipUTF8Char(b11);
                b10 = bArr2[i11];
            } else if (b12 == 42) {
                while (i10 < length && bArr[i10] == 42) {
                    i10++;
                }
                if (length == i10) {
                    return true;
                }
                byte b13 = bArr[i10];
                if (b13 == 63) {
                    while (i11 < length2) {
                        if (glob(bArr, i10, bArr2, i11)) {
                            return true;
                        }
                        i11 += skipUTF8Char(bArr2[i11]);
                    }
                    return false;
                } else if (b13 == 92) {
                    int i13 = i10 + 1;
                    if (i13 == length) {
                        return false;
                    }
                    byte b14 = bArr[i13];
                    while (i11 < length2) {
                        if (b14 == bArr2[i11] && glob(bArr, skipUTF8Char(b14) + i13, bArr2, skipUTF8Char(bArr2[i11]) + i11)) {
                            return true;
                        }
                        i11 += skipUTF8Char(bArr2[i11]);
                    }
                    return false;
                } else {
                    while (i11 < length2) {
                        if (b13 == bArr2[i11] && glob(bArr, i10, bArr2, i11)) {
                            return true;
                        }
                        i11 += skipUTF8Char(bArr2[i11]);
                    }
                    return false;
                }
            } else if (b12 == 63) {
                i10++;
                b10 = bArr2[i11];
            } else if (b12 != bArr2[i11]) {
                return false;
            } else {
                i10 += skipUTF8Char(b12);
                i11 += skipUTF8Char(bArr2[i11]);
                if (i11 < length2) {
                    continue;
                } else if (i10 >= length) {
                    return true;
                } else {
                    if (bArr[i10] == 42) {
                        break;
                    }
                }
            }
            i11 += skipUTF8Char(b10);
        }
        if (i10 == length && i11 == length2) {
            return true;
        }
        if (i11 < length2 || bArr[i10] != 42) {
            return false;
        }
        while (i10 < length) {
            int i14 = i10 + 1;
            if (bArr[i10] != 42) {
                return false;
            }
            i10 = i14;
        }
        return true;
    }

    static boolean glob(byte[] bArr, byte[] bArr2) {
        return glob0(bArr, 0, bArr2, 0);
    }

    private static boolean glob0(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (bArr2.length <= 0 || bArr2[0] != 46) {
            return glob(bArr, i10, bArr2, i11);
        }
        if (bArr.length <= 0 || bArr[0] != 46) {
            return false;
        }
        if (bArr.length == 2 && bArr[1] == 42) {
            return true;
        }
        return glob(bArr, i10 + 1, bArr2, i11 + 1);
    }

    static String quote(String str) {
        byte[] str2byte = str2byte(str);
        int i10 = 0;
        int i11 = 0;
        for (byte b10 : str2byte) {
            if (b10 == 92 || b10 == 63 || b10 == 42) {
                i11++;
            }
        }
        if (i11 == 0) {
            return str;
        }
        byte[] bArr = new byte[(str2byte.length + i11)];
        int i12 = 0;
        while (i10 < str2byte.length) {
            byte b11 = str2byte[i10];
            if (b11 == 92 || b11 == 63 || b11 == 42) {
                bArr[i12] = 92;
                i12++;
            }
            bArr[i12] = b11;
            i10++;
            i12++;
        }
        return byte2str(bArr);
    }

    private static int skipUTF8Char(byte b10) {
        if (((byte) (b10 & 128)) == 0) {
            return 1;
        }
        if (((byte) (b10 & 224)) == -64) {
            return 2;
        }
        return ((byte) (b10 & 240)) == -32 ? 3 : 1;
    }

    static String[] split(String str, String str2) {
        if (str == null) {
            return null;
        }
        byte[] str2byte = str2byte(str);
        Vector vector = new Vector();
        int i10 = 0;
        while (true) {
            int indexOf = str.indexOf(str2, i10);
            if (indexOf < 0) {
                break;
            }
            vector.addElement(byte2str(str2byte, i10, indexOf - i10));
            i10 = indexOf + 1;
        }
        vector.addElement(byte2str(str2byte, i10, str2byte.length - i10));
        int size = vector.size();
        String[] strArr = new String[size];
        for (int i11 = 0; i11 < size; i11++) {
            strArr[i11] = (String) vector.elementAt(i11);
        }
        return strArr;
    }

    static byte[] str2byte(String str) {
        return str2byte(str, "UTF-8");
    }

    static byte[] str2byte(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }

    static byte[] toBase64(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[(i11 * 2)];
        int i12 = ((i11 / 3) * 3) + i10;
        int i13 = i10;
        int i14 = 0;
        while (i13 < i12) {
            int i15 = i14 + 1;
            byte[] bArr3 = b64;
            bArr2[i14] = bArr3[(bArr[i13] >>> 2) & 63];
            int i16 = i13 + 1;
            int i17 = i15 + 1;
            bArr2[i15] = bArr3[((bArr[i13] & 3) << 4) | ((bArr[i16] >>> 4) & 15)];
            int i18 = i13 + 2;
            int i19 = ((bArr[i16] & BinaryMemcacheOpcodes.PREPEND) << 2) | ((bArr[i18] >>> 6) & 3);
            int i20 = i17 + 1;
            bArr2[i17] = bArr3[i19];
            bArr2[i20] = bArr3[bArr[i18] & 63];
            i13 += 3;
            i14 = i20 + 1;
        }
        int i21 = (i10 + i11) - i12;
        if (i21 == 1) {
            int i22 = i14 + 1;
            byte[] bArr4 = b64;
            bArr2[i14] = bArr4[(bArr[i13] >>> 2) & 63];
            int i23 = i22 + 1;
            bArr2[i22] = bArr4[((bArr[i13] & 3) << 4) & 63];
            int i24 = i23 + 1;
            bArr2[i23] = HttpConstants.EQUALS;
            i14 = i24 + 1;
            bArr2[i24] = HttpConstants.EQUALS;
        } else if (i21 == 2) {
            int i25 = i14 + 1;
            byte[] bArr5 = b64;
            bArr2[i14] = bArr5[(bArr[i13] >>> 2) & 63];
            int i26 = i13 + 1;
            int i27 = i25 + 1;
            bArr2[i25] = bArr5[((bArr[i13] & 3) << 4) | ((bArr[i26] >>> 4) & 15)];
            int i28 = i27 + 1;
            bArr2[i27] = bArr5[((bArr[i26] & BinaryMemcacheOpcodes.PREPEND) << 2) & 63];
            i14 = i28 + 1;
            bArr2[i28] = HttpConstants.EQUALS;
        }
        byte[] bArr6 = new byte[i14];
        System.arraycopy(bArr2, 0, bArr6, 0, i14);
        return bArr6;
    }

    static String toHex(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = 0;
        while (i10 < bArr.length) {
            String hexString = Integer.toHexString(bArr[i10] & 255);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("0x");
            sb2.append(hexString.length() == 1 ? "0" : "");
            sb2.append(hexString);
            stringBuffer.append(sb2.toString());
            i10++;
            if (i10 < bArr.length) {
                stringBuffer.append(":");
            }
        }
        return stringBuffer.toString();
    }

    static String unquote(String str) {
        byte[] str2byte = str2byte(str);
        byte[] unquote = unquote(str2byte);
        return str2byte.length == unquote.length ? str : byte2str(unquote);
    }

    static byte[] unquote(byte[] bArr) {
        int length = bArr.length;
        int i10 = 0;
        while (i10 < length) {
            if (bArr[i10] == 92) {
                int i11 = i10 + 1;
                if (i11 == length) {
                    break;
                }
                System.arraycopy(bArr, i11, bArr, i10, bArr.length - i11);
                length--;
                i10 = i11;
            } else {
                i10++;
            }
        }
        if (length == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private static byte val(byte b10) {
        if (b10 == 61) {
            return 0;
        }
        int i10 = 0;
        while (true) {
            byte[] bArr = b64;
            if (i10 >= bArr.length) {
                return 0;
            }
            if (b10 == bArr[i10]) {
                return (byte) i10;
            }
            i10++;
        }
    }
}
