package jcifs.http;

import java.security.Principal;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;

class NtlmHttpServletRequest extends HttpServletRequestWrapper {

    /* renamed from: a  reason: collision with root package name */
    Principal f90979a;

    NtlmHttpServletRequest(HttpServletRequest httpServletRequest, Principal principal) {
        super(httpServletRequest);
        this.f90979a = principal;
    }

    public String a() {
        return "NTLM";
    }

    public String b() {
        return this.f90979a.getName();
    }

    public Principal c() {
        return this.f90979a;
    }
}
