package retrofit2;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import javax.annotation.Nullable;

public class HttpException extends RuntimeException {
    private final int code;
    private final String message;
    private final transient s<?> response;

    public HttpException(s<?> sVar) {
        super(getMessage(sVar));
        this.code = sVar.b();
        this.message = sVar.h();
        this.response = sVar;
    }

    private static String getMessage(s<?> sVar) {
        v.b(sVar, "response == null");
        return "HTTP " + sVar.b() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + sVar.h();
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    @Nullable
    public s<?> response() {
        return this.response;
    }
}
