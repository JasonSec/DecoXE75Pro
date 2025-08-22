package io.netty.handler.codec;

public class UnsupportedMessageTypeException extends CodecException {
    private static final long serialVersionUID = 2799598826487038726L;

    public UnsupportedMessageTypeException() {
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UnsupportedMessageTypeException(Object obj, Class<?>... clsArr) {
        super(message(obj == null ? "null" : obj.getClass().getName(), clsArr));
    }

    public UnsupportedMessageTypeException(String str) {
        super(str);
    }

    public UnsupportedMessageTypeException(String str, Throwable th2) {
        super(str, th2);
    }

    public UnsupportedMessageTypeException(Throwable th2) {
        super(th2);
    }

    private static String message(String str, Class<?>... clsArr) {
        Class<?> cls;
        StringBuilder sb2 = new StringBuilder(str);
        if (clsArr != null && clsArr.length > 0) {
            sb2.append(" (expected: ");
            sb2.append(clsArr[0].getName());
            int i10 = 1;
            while (i10 < clsArr.length && (cls = clsArr[i10]) != null) {
                sb2.append(", ");
                sb2.append(cls.getName());
                i10++;
            }
            sb2.append(')');
        }
        return sb2.toString();
    }
}
