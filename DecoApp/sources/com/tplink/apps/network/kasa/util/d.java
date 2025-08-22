package com.tplink.apps.network.kasa.util;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.network.kasa.base.common.DeviceCategory;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.exceptions.AssertionException;
import com.tplink.apps.network.kasa.base.exceptions.GeneralException;
import com.tplink.apps.network.kasa.base.exceptions.IOTException;
import com.tplink.apps.network.kasa.base.exceptions.IOTRuntimeException;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.protocol.Request;
import com.tplink.apps.network.kasa.base.protocol.Response;
import com.tplink.apps.network.kasa.base.protocol.TestContext;
import com.tplink.apps.network.kasa.base.response.IOTResponseStatus;
import com.tplink.apps.network.kasa.base.security.a;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import com.tplink.apps.network.kasa.bean.ExternalNetwork;
import com.tplink.apps.network.kasa.bean.IOTContext;
import com.tplink.apps.network.kasa.bean.IOTContextImpl;
import com.tplink.apps.network.kasa.bean.UserContext;
import com.tplink.apps.network.kasa.bean.UserContextImpl;
import java.util.TimeZone;
import na.c;

public class d {
    private d() {
    }

    public static DeviceCategory A(IOTRequest iOTRequest) {
        DeviceContext B = B(iOTRequest);
        if (B == null) {
            return null;
        }
        return B.getDeviceCategory();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0004, code lost:
        r2 = o0(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean A0(com.tplink.apps.network.kasa.base.protocol.IOTRequest r2) {
        /*
            r0 = 0
            if (r2 != 0) goto L_0x0004
            return r0
        L_0x0004:
            com.tplink.apps.network.kasa.bean.UserContext r2 = o0(r2)
            if (r2 != 0) goto L_0x000b
            return r0
        L_0x000b:
            java.lang.Integer r1 = r2.getWhitelistStatus()
            if (r1 != 0) goto L_0x0012
            return r0
        L_0x0012:
            java.lang.Integer r2 = r2.getWhitelistStatus()
            int r2 = r2.intValue()
            r1 = 1
            if (r2 != r1) goto L_0x001e
            r0 = r1
        L_0x001e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.util.d.A0(com.tplink.apps.network.kasa.base.protocol.IOTRequest):boolean");
    }

    public static DeviceContext B(IOTRequest iOTRequest) {
        IOTContextImpl iotContext;
        if (iOTRequest == null || (iotContext = iOTRequest.getIotContext()) == null) {
            return null;
        }
        return iotContext.getDeviceContext();
    }

    public static boolean B0(IOTRequest iOTRequest, String str) {
        UserContext o02;
        e(str, "role");
        if (iOTRequest == null || (o02 = o0(iOTRequest)) == null || o02.getWhitelistStatus() == null || o02.getWhitelistStatus().intValue() != 1 || o02.getWhitelistRoles() == null) {
            return false;
        }
        return o02.getWhitelistRoles().contains(str.toLowerCase());
    }

    public static DeviceContext C(IOTContext iOTContext) {
        if (iOTContext == null) {
            return null;
        }
        return iOTContext.getDeviceContext();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0004, code lost:
        r2 = r2.getIotContext();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean C0(com.tplink.apps.network.kasa.base.protocol.IOTRequest r2) {
        /*
            r0 = 0
            if (r2 != 0) goto L_0x0004
            return r0
        L_0x0004:
            com.tplink.apps.network.kasa.bean.IOTContextImpl r2 = r2.getIotContext()
            if (r2 != 0) goto L_0x000b
            return r0
        L_0x000b:
            com.tplink.apps.network.kasa.base.common.DeviceContext r1 = r2.getDeviceContext()
            if (r1 != 0) goto L_0x0012
            return r0
        L_0x0012:
            com.tplink.apps.network.kasa.base.common.DeviceContext r2 = r2.getDeviceContext()
            com.tplink.apps.network.kasa.base.common.DeviceContext r2 = r2.getParentDeviceContext()
            if (r2 == 0) goto L_0x001d
            r0 = 1
        L_0x001d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.util.d.C0(com.tplink.apps.network.kasa.base.protocol.IOTRequest):boolean");
    }

    public static String D(DeviceContext deviceContext) {
        StringBuilder sb2 = new StringBuilder();
        DeviceContext parentDeviceContext = deviceContext.getParentDeviceContext();
        if (parentDeviceContext != null) {
            sb2.append(parentDeviceContext.getDeviceId());
            sb2.append("_");
            if (deviceContext.getNetworkType() != null) {
                sb2.append(deviceContext.getNetworkType().value());
                sb2.append("_");
                if (deviceContext.getAddressLength() != null) {
                    sb2.append(deviceContext.getAddressLength());
                    sb2.append("_");
                    if (deviceContext.getDeviceAddress() != null) {
                        sb2.append(deviceContext.getDeviceAddress());
                        sb2.append("_");
                        if (deviceContext.getEndPoint() != null) {
                            sb2.append(deviceContext.getEndPoint());
                            return sb2.toString().toUpperCase();
                        }
                        throw new GeneralException("Endpoint is required");
                    }
                    throw new GeneralException("Device Address is required");
                }
                throw new GeneralException("Address length is required");
            }
            throw new GeneralException("Network Type is required");
        }
        sb2.append(deviceContext.getDeviceId());
        return sb2.toString();
    }

    public static boolean D0(IOTRequest iOTRequest) {
        IOTContextImpl iotContext;
        if (iOTRequest == null || (iotContext = iOTRequest.getIotContext()) == null || iotContext.getDeviceContext() == null) {
            return false;
        }
        return g.J(iotContext.getDeviceContext().isParent(), false);
    }

    public static String E(IOTRequest iOTRequest) {
        DeviceContext B = B(iOTRequest);
        if (B == null) {
            return null;
        }
        return B.getDeviceId();
    }

    public static DeviceContext E0(DeviceContext deviceContext) {
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        deviceContextImpl.setDeviceId(deviceContext.getDeviceId());
        deviceContextImpl.setDeviceType(deviceContext.getDeviceType());
        String model = deviceContext.getModel();
        if (g.Z(model)) {
            model = deviceContext.getDeviceModel();
        }
        deviceContextImpl.setModel(model);
        deviceContextImpl.setHardwareVersion(deviceContext.getHardwareVersion());
        deviceContextImpl.setDeviceAlias(deviceContext.getDeviceAlias());
        deviceContextImpl.setDeviceCategory(deviceContext.getDeviceCategory());
        deviceContextImpl.setIsParent(deviceContext.isParent());
        if (deviceContext.getParentDeviceContext() != null) {
            deviceContextImpl.setParentDeviceContext(E0(deviceContext.getParentDeviceContext()));
        }
        return deviceContextImpl;
    }

    public static String F(IOTContext iOTContext) {
        DeviceContext C = C(iOTContext);
        if (C == null) {
            return null;
        }
        return C.getDeviceId();
    }

    public static IOTContextImpl F0(Long l10) {
        UserContextImpl userContextImpl = new UserContextImpl();
        userContextImpl.setAccountId(l10);
        return new IOTContextImpl((UserContext) userContextImpl);
    }

    public static String G(IOTRequest iOTRequest) {
        DeviceContext B = B(iOTRequest);
        if (B == null) {
            return null;
        }
        return B.getDeviceToken();
    }

    private static String G0(String str) {
        return g.P(str);
    }

    public static String H(IOTRequest iOTRequest) {
        DeviceContext B = B(iOTRequest);
        if (B == null) {
            return null;
        }
        return B.getDeviceType();
    }

    public static IOTRuntimeException H0(Exception exc) {
        if (exc instanceof IOTException) {
            IOTException iOTException = (IOTException) exc;
            return new IOTRuntimeException(iOTException.getErrorCode(), iOTException.getMessage());
        } else if (exc instanceof IOTRuntimeException) {
            return (IOTRuntimeException) exc;
        } else {
            if (!(exc instanceof AssertionException)) {
                return new GeneralException((Throwable) exc);
            }
            AssertionException assertionException = (AssertionException) exc;
            return new IOTRuntimeException(assertionException.getErrorCode(), assertionException.getMessage());
        }
    }

    public static String I(IOTRequest iOTRequest) {
        UserContext o02 = o0(iOTRequest);
        if (o02 == null) {
            return null;
        }
        String email = o02.getEmail();
        if (g.Z(email)) {
            return null;
        }
        return g.n0(email);
    }

    public static IOTRuntimeException I0(Exception exc, int i10) {
        if (exc instanceof IOTException) {
            IOTException iOTException = (IOTException) exc;
            return new IOTRuntimeException(iOTException.getErrorCode(), iOTException.getMessage());
        } else if (exc instanceof IOTRuntimeException) {
            return (IOTRuntimeException) exc;
        } else {
            if (!(exc instanceof AssertionException)) {
                return new IOTRuntimeException(Integer.valueOf(i10), exc.getMessage());
            }
            AssertionException assertionException = (AssertionException) exc;
            return new IOTRuntimeException(assertionException.getErrorCode(), assertionException.getMessage());
        }
    }

    public static String J(IOTRequest iOTRequest) {
        String I = I(iOTRequest);
        return !g.Z(I) ? I : n0(iOTRequest);
    }

    public static Integer K(Exception exc) {
        if (exc == null) {
            return null;
        }
        if (exc instanceof IOTRuntimeException) {
            return ((IOTRuntimeException) exc).getErrorCode();
        }
        if (exc instanceof IOTException) {
            return ((IOTException) exc).getErrorCode();
        }
        return null;
    }

    public static String L(IOTResponse iOTResponse) {
        if (iOTResponse.getStatus() == IOTResponseStatus.SUCCESS) {
            return null;
        }
        return iOTResponse.getErrorCode() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + iOTResponse.getMsg();
    }

    public static String M(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        String softwareVersion = deviceContext.getSoftwareVersion();
        if (!g.Z(softwareVersion) && !g.Z(deviceContext.getDeviceType())) {
            return G0(softwareVersion);
        }
        return null;
    }

    public static String N(IOTRequest iOTRequest) {
        DeviceContext B = B(iOTRequest);
        if (B == null) {
            return null;
        }
        return B.getHardwareId();
    }

    public static Object O(String str) {
        try {
            return Class.forName(str).newInstance();
        } catch (ClassNotFoundException e10) {
            throw new IOTRuntimeException((Integer) -99000, (Throwable) e10);
        } catch (IllegalAccessException e11) {
            throw new IOTRuntimeException((Integer) -99000, (Throwable) e11);
        } catch (InstantiationException e12) {
            throw new IOTRuntimeException((Integer) -99000, (Throwable) e12);
        }
    }

    public static Object P(String str, Class[] clsArr, Object[] objArr) {
        try {
            return Class.forName(str).getConstructor(clsArr).newInstance(objArr);
        } catch (Exception e10) {
            throw new IOTRuntimeException((Integer) -99000, (Throwable) e10);
        }
    }

    public static String Q(String str) {
        return (!g.Z(str) && str.contains("n-")) ? str.replace("n-", "") : str;
    }

    public static String R(IOTException iOTException) {
        return iOTException.getMessage();
    }

    public static String S(IOTRuntimeException iOTRuntimeException) {
        return iOTRuntimeException.getMessage();
    }

    public static String T(Throwable th2) {
        return th2 instanceof IOTRuntimeException ? S((IOTRuntimeException) th2) : th2 instanceof IOTException ? R((IOTException) th2) : g.v(th2);
    }

    public static ExternalNetwork U(IOTRequest iOTRequest) {
        UserContext o02 = o0(iOTRequest);
        if (o02 == null) {
            return null;
        }
        return o02.getNetwork();
    }

    public static UserContextImpl V(IOTRequest iOTRequest) {
        IOTContextImpl X = X(iOTRequest);
        UserContextImpl adminContext = X.getAdminContext();
        if (adminContext != null) {
            return adminContext;
        }
        UserContextImpl userContextImpl = new UserContextImpl();
        X.setAdminContext(userContextImpl);
        return userContextImpl;
    }

    public static DeviceContextImpl W(IOTRequest iOTRequest) {
        IOTContextImpl X = X(iOTRequest);
        DeviceContextImpl deviceContext = X.getDeviceContext();
        if (deviceContext != null) {
            return deviceContext;
        }
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        X.setDeviceContext(deviceContextImpl);
        return deviceContextImpl;
    }

    public static IOTContextImpl X(IOTRequest iOTRequest) {
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        if (iotContext != null) {
            return iotContext;
        }
        IOTContextImpl iOTContextImpl = new IOTContextImpl();
        iOTRequest.setIotContext(iOTContextImpl);
        return iOTContextImpl;
    }

    public static UserContextImpl Y(IOTRequest iOTRequest) {
        IOTContextImpl X = X(iOTRequest);
        UserContextImpl userContext = X.getUserContext();
        if (userContext != null) {
            return userContext;
        }
        UserContextImpl userContextImpl = new UserContextImpl();
        X.setUserContext(userContextImpl);
        return userContextImpl;
    }

    public static DeviceContext Z(IOTRequest iOTRequest) {
        IOTContextImpl iotContext;
        if (iOTRequest == null || (iotContext = iOTRequest.getIotContext()) == null || iotContext.getDeviceContext() == null || iotContext.getDeviceContext().getParentDeviceContext() == null) {
            return null;
        }
        return iotContext.getDeviceContext().getParentDeviceContext();
    }

    public static IOTRequest a() {
        return IOTRequest.builder().build();
    }

    public static String a0(IOTRequest iOTRequest) {
        DeviceContext Z = Z(iOTRequest);
        if (Z == null) {
            return null;
        }
        return Z.getDeviceAddress();
    }

    public static IOTRequest b(String str) {
        return IOTRequest.builder().requestId(str).build();
    }

    public static DeviceContext b0(IOTRequest iOTRequest) {
        DeviceContext B = B(iOTRequest);
        if (B == null) {
            return null;
        }
        return B.getParentDeviceContext();
    }

    public static IOTRuntimeException c(int i10, String str) {
        return new IOTRuntimeException(Integer.valueOf(i10), str);
    }

    public static String c0(IOTRequest iOTRequest) {
        DeviceContext Z = Z(iOTRequest);
        if (Z == null) {
            return null;
        }
        return Z.getDeviceId();
    }

    public static void d(IOTResponse iOTResponse) {
        if (iOTResponse == null) {
            throw new GeneralException("Iot response is null");
        } else if (iOTResponse.getStatus() == IOTResponseStatus.SUCCESS) {
        } else {
            if (iOTResponse.getErrorCode() != null) {
                throw new IOTRuntimeException(iOTResponse.getErrorCode(), iOTResponse.getMsg());
            } else if (iOTResponse.getException() != null) {
                throw new GeneralException((Throwable) iOTResponse.getException());
            } else {
                throw new GeneralException("Internal Server Error");
            }
        }
    }

    public static String d0(IOTRequest iOTRequest) {
        DeviceContext b02 = b0(iOTRequest);
        if (b02 == null) {
            return null;
        }
        return b02.getDeviceToken();
    }

    public static <T> void e(T t10, String str) {
        c.a(t10, str);
    }

    public static String e0(IOTRequest iOTRequest) {
        DeviceContext Z = Z(iOTRequest);
        if (Z == null) {
            return null;
        }
        return Z.getHardwareId();
    }

    public static void f(int i10, String str) {
        throw new IOTRuntimeException(Integer.valueOf(i10), str);
    }

    public static String f0(IOTRequest iOTRequest) {
        UserContext o02 = o0(iOTRequest);
        if (o02 == null) {
            return null;
        }
        String password = o02.getPassword();
        if (g.Z(password)) {
            return null;
        }
        return password;
    }

    public static void g(IOTResponse iOTResponse) {
        if (iOTResponse.getErrorCode() != null) {
            throw new IOTRuntimeException(iOTResponse.getErrorCode(), iOTResponse.getMsg());
        } else if (iOTResponse.getException() != null) {
            throw new GeneralException((Throwable) iOTResponse.getException());
        }
    }

    public static Integer g0(IOTRequest iOTRequest) {
        return Integer.valueOf(g.D(iOTRequest.getVersion(), 1));
    }

    public static Long h(IOTRequest iOTRequest) {
        UserContext o02 = o0(iOTRequest);
        if (o02 == null) {
            return null;
        }
        return o02.getAccountId();
    }

    public static String h0(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        String sourceRegion = iOTRequest.getSourceRegion();
        if (g.Z(sourceRegion)) {
            return null;
        }
        return sourceRegion;
    }

    public static Long i(IOTContext iOTContext) {
        UserContext p02 = p0(iOTContext);
        if (p02 == null) {
            return null;
        }
        return p02.getAccountId();
    }

    public static String i0(IOTRequest iOTRequest) {
        UserContext o02 = o0(iOTRequest);
        if (o02 == null) {
            return null;
        }
        return o02.getTerminalId();
    }

    public static String j(IOTRequest iOTRequest) {
        UserContext o02 = o0(iOTRequest);
        if (o02 == null) {
            return null;
        }
        return o02.getRegion();
    }

    public static TestContext j0(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        return iOTRequest.getTestContext();
    }

    public static String k(IOTRequest iOTRequest) {
        DeviceContext B = B(iOTRequest);
        if (B == null) {
            return null;
        }
        return B.getAccountRegion();
    }

    public static String k0(IOTRequest iOTRequest) {
        TestContext testContext = iOTRequest.getTestContext();
        if (testContext == null) {
            return null;
        }
        return testContext.getTestId();
    }

    public static String l(IOTRequest iOTRequest) {
        UserContext o02 = o0(iOTRequest);
        if (o02 == null) {
            return null;
        }
        return o02.getAccountToken();
    }

    public static Integer l0(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        return iOTRequest.getTimeout();
    }

    public static String m(IOTRequest iOTRequest) {
        UserContext p10 = p(iOTRequest);
        if (p10 == null) {
            return null;
        }
        return p10.getClientId();
    }

    public static String m0(IOTRequest iOTRequest) {
        UserContext o02 = o0(iOTRequest);
        if (o02 == null) {
            return null;
        }
        String timezoneId = o02.getTimezoneId();
        return g.Z(timezoneId) ? TimeZone.getDefault().getID() : timezoneId;
    }

    public static a n(IOTRequest iOTRequest) {
        String m10 = m(iOTRequest);
        String o10 = o(iOTRequest);
        if (g.X(m10, o10)) {
            return null;
        }
        return a.a().c(m10).d(o10).b();
    }

    public static String n0(IOTRequest iOTRequest) {
        UserContext o02 = o0(iOTRequest);
        if (o02 == null) {
            return null;
        }
        String title = o02.getTitle();
        if (g.Z(title)) {
            return null;
        }
        return title;
    }

    public static String o(IOTRequest iOTRequest) {
        UserContext p10 = p(iOTRequest);
        if (p10 == null) {
            return null;
        }
        return p10.getClientSecret();
    }

    public static UserContext o0(IOTRequest iOTRequest) {
        if (iOTRequest == null || iOTRequest.getIotContext() == null) {
            return null;
        }
        return iOTRequest.getIotContext().getUserContext();
    }

    public static UserContext p(IOTRequest iOTRequest) {
        if (iOTRequest == null || iOTRequest.getIotContext() == null) {
            return null;
        }
        return iOTRequest.getIotContext().getAdminContext();
    }

    public static UserContext p0(IOTContext iOTContext) {
        if (iOTContext == null) {
            return null;
        }
        return iOTContext.getUserContext();
    }

    public static String q(IOTRequest iOTRequest) {
        UserContext p10 = p(iOTRequest);
        if (p10 == null) {
            return null;
        }
        return p10.getAccountToken();
    }

    public static Integer q0(IOTRequest iOTRequest) {
        UserContext o02;
        if (iOTRequest == null || (o02 = o0(iOTRequest)) == null) {
            return null;
        }
        return o02.getWhitelistStatus();
    }

    public static a r(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        a v10 = v(iOTRequest);
        if (v10 != null) {
            return v10;
        }
        a n10 = n(iOTRequest);
        if (n10 != null) {
            return n10;
        }
        return null;
    }

    public static <REQ extends Request, RES extends Response> IOTResponse<RES> r0(IOTRequest<REQ> iOTRequest, Exception exc) {
        return t0(iOTRequest, exc, false, new int[0]);
    }

    public static String s(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        String deviceModel = !g.Z(deviceContext.getDeviceModel()) ? deviceContext.getDeviceModel() : deviceContext.getModel();
        if (!g.Z(deviceModel)) {
            return deviceModel;
        }
        DeviceContext parentDeviceContext = deviceContext.getParentDeviceContext();
        if (parentDeviceContext == null) {
            return null;
        }
        return s(parentDeviceContext);
    }

    public static <REQ extends Request, RES extends Response> IOTResponse<RES> s0(IOTRequest<REQ> iOTRequest, Exception exc, boolean z10) {
        return t0(iOTRequest, exc, z10, new int[0]);
    }

    public static String t(IOTRequest iOTRequest) {
        return s(B(iOTRequest));
    }

    public static <REQ extends Request, RES extends Response> IOTResponse<RES> t0(IOTRequest<REQ> iOTRequest, Exception exc, boolean z10, int... iArr) {
        if (exc != null) {
            w0(exc, iArr);
        }
        return iOTRequest.clone(exc);
    }

    public static String u(IOTRequest iOTRequest) {
        UserContext o02 = o0(iOTRequest);
        if (o02 == null) {
            return null;
        }
        return o02.getClientId();
    }

    public static <REQ extends Request, RES extends Response> IOTResponse<RES> u0(IOTRequest<REQ> iOTRequest, Exception exc, int... iArr) {
        return t0(iOTRequest, exc, false, iArr);
    }

    public static a v(IOTRequest iOTRequest) {
        String u10 = u(iOTRequest);
        String w10 = w(iOTRequest);
        if (g.X(u10, w10)) {
            return null;
        }
        return a.a().c(u10).d(w10).b();
    }

    public static boolean v0(IOTResponse iOTResponse, int... iArr) {
        if (iArr == null) {
            return false;
        }
        for (int x02 : iArr) {
            if (x0(iOTResponse, x02)) {
                return true;
            }
        }
        return false;
    }

    public static String w(IOTRequest iOTRequest) {
        UserContext o02 = o0(iOTRequest);
        if (o02 == null) {
            return null;
        }
        return o02.getClientSecret();
    }

    public static boolean w0(Exception exc, int... iArr) {
        if (iArr == null) {
            return false;
        }
        for (int y02 : iArr) {
            if (y0(exc, y02)) {
                return true;
            }
        }
        return false;
    }

    public static String x(IOTRequest iOTRequest) {
        UserContext o02 = o0(iOTRequest);
        if (o02 == null) {
            return null;
        }
        return o02.getCountryCode();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000b, code lost:
        r2 = r2.getErrorCode();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean x0(com.tplink.apps.network.kasa.base.protocol.IOTResponse r2, int r3) {
        /*
            r0 = 0
            if (r2 != 0) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = z0(r2)
            if (r1 == 0) goto L_0x000b
            return r0
        L_0x000b:
            java.lang.Integer r2 = r2.getErrorCode()
            if (r2 != 0) goto L_0x0012
            return r0
        L_0x0012:
            int r2 = r2.intValue()
            if (r2 != r3) goto L_0x0019
            r0 = 1
        L_0x0019:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.util.d.x0(com.tplink.apps.network.kasa.base.protocol.IOTResponse, int):boolean");
    }

    public static String y(IOTRequest iOTRequest) {
        UserContext o02 = o0(iOTRequest);
        if (o02 == null) {
            return null;
        }
        return o02.getDcid();
    }

    public static boolean y0(Exception exc, int i10) {
        if (exc == null) {
            return false;
        }
        Integer errorCode = exc instanceof IOTRuntimeException ? ((IOTRuntimeException) exc).getErrorCode() : exc instanceof IOTException ? ((IOTException) exc).getErrorCode() : null;
        return errorCode != null && errorCode.intValue() == i10;
    }

    public static String z(IOTRequest iOTRequest) {
        DeviceContext B = B(iOTRequest);
        if (B == null) {
            return null;
        }
        return B.getDeviceAddress();
    }

    public static boolean z0(IOTResponse iOTResponse) {
        return (iOTResponse == null || iOTResponse.getStatus() == null || iOTResponse.getStatus() != IOTResponseStatus.SUCCESS) ? false : true;
    }
}
