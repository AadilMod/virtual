package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class yt1 extends zt1 {

    /* JADX INFO: renamed from: d */
    public static final s31 f15113d;

    /* JADX INFO: renamed from: e */
    public static final s31 f15114e;

    /* JADX INFO: renamed from: f */
    public static final s31 f15115f;

    /* JADX INFO: renamed from: g */
    public static final s31 f15116g;

    /* JADX INFO: renamed from: h */
    public static final s31 f15117h;

    /* JADX INFO: renamed from: i */
    public static final s31 f15118i;

    /* JADX INFO: renamed from: j */
    public static final Method f15119j;

    /* JADX INFO: renamed from: k */
    public static final Method f15120k;

    /* JADX INFO: renamed from: l */
    public static final Method f15121l;

    /* JADX INFO: renamed from: m */
    public static final Method f15122m;

    /* JADX INFO: renamed from: n */
    public static final Method f15123n;

    /* JADX INFO: renamed from: o */
    public static final Method f15124o;

    /* JADX INFO: renamed from: p */
    public static final Constructor f15125p;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Logger logger = zt1.f15732b;
        Class cls = Boolean.TYPE;
        Constructor<?> constructor = null;
        f15113d = new s31(null, "setUseSessionTickets", new Class[]{cls}, 15);
        f15114e = new s31(null, "setHostname", new Class[]{String.class}, 15);
        f15115f = new s31(byte[].class, "getAlpnSelectedProtocol", new Class[0], 15);
        f15116g = new s31(null, "setAlpnProtocols", new Class[]{byte[].class}, 15);
        f15117h = new s31(byte[].class, "getNpnSelectedProtocol", new Class[0], 15);
        f15118i = new s31(null, "setNpnProtocols", new Class[]{byte[].class}, 15);
        try {
            method = SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
            try {
                method2 = SSLParameters.class.getMethod("getApplicationProtocols", null);
                try {
                    method3 = SSLSocket.class.getMethod("getApplicationProtocol", null);
                    try {
                        Class<?> cls2 = Class.forName("android.net.ssl.SSLSockets");
                        method4 = cls2.getMethod("isSupportedSocket", SSLSocket.class);
                        try {
                            method5 = cls2.getMethod("setUseSessionTickets", SSLSocket.class, cls);
                        } catch (ClassNotFoundException e) {
                            e = e;
                            logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                            method5 = null;
                        } catch (NoSuchMethodException e2) {
                            e = e2;
                            logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                            method5 = null;
                        }
                    } catch (ClassNotFoundException e3) {
                        e = e3;
                        method4 = null;
                    } catch (NoSuchMethodException e4) {
                        e = e4;
                        method4 = null;
                    }
                } catch (ClassNotFoundException e5) {
                    e = e5;
                    method3 = null;
                    method4 = method3;
                    logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    f15121l = method;
                    f15122m = method2;
                    f15123n = method3;
                    f15119j = method4;
                    f15120k = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    try {
                        constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    } catch (ClassNotFoundException e6) {
                        e = e6;
                        logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                    } catch (NoSuchMethodException e7) {
                        e = e7;
                        logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                    }
                    f15124o = method6;
                    f15125p = constructor;
                } catch (NoSuchMethodException e8) {
                    e = e8;
                    method3 = null;
                    method4 = method3;
                    logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    f15121l = method;
                    f15122m = method2;
                    f15123n = method3;
                    f15119j = method4;
                    f15120k = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    f15124o = method6;
                    f15125p = constructor;
                }
            } catch (ClassNotFoundException e9) {
                e = e9;
                method2 = null;
                method3 = method2;
                method4 = method3;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                f15121l = method;
                f15122m = method2;
                f15123n = method3;
                f15119j = method4;
                f15120k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f15124o = method6;
                f15125p = constructor;
            } catch (NoSuchMethodException e10) {
                e = e10;
                method2 = null;
                method3 = method2;
                method4 = method3;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                f15121l = method;
                f15122m = method2;
                f15123n = method3;
                f15119j = method4;
                f15120k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f15124o = method6;
                f15125p = constructor;
            }
        } catch (ClassNotFoundException e11) {
            e = e11;
            method = null;
            method2 = null;
        } catch (NoSuchMethodException e12) {
            e = e12;
            method = null;
            method2 = null;
        }
        f15121l = method;
        f15122m = method2;
        f15123n = method3;
        f15119j = method4;
        f15120k = method5;
        try {
            method6 = SSLParameters.class.getMethod("setServerNames", List.class);
            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
        } catch (ClassNotFoundException e13) {
            e = e13;
            method6 = null;
        } catch (NoSuchMethodException e14) {
            e = e14;
            method6 = null;
        }
        f15124o = method6;
        f15125p = constructor;
    }

    @Override // p000.zt1
    /* JADX INFO: renamed from: a */
    public final void mo8941a(SSLSocket sSLSocket, String str, List list) {
        Constructor constructor;
        Method method;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((a12) it.next()).f14a);
        }
        boolean z = false;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        if (str != null) {
            try {
                try {
                    if (zt1.m9259c(str)) {
                        Method method2 = f15119j;
                        if (method2 == null || !((Boolean) method2.invoke(null, sSLSocket)).booleanValue()) {
                            f15113d.m7182I(sSLSocket, Boolean.TRUE);
                        } else {
                            f15120k.invoke(null, sSLSocket, Boolean.TRUE);
                        }
                        Method method3 = f15124o;
                        if (method3 == null || (constructor = f15125p) == null || l51.m4960b(o21.m5757a(str).f8818a, null) != null) {
                            f15114e.m7182I(sSLSocket, str);
                        } else {
                            method3.invoke(sSLParameters, Collections.singletonList(constructor.newInstance(str)));
                        }
                    }
                } catch (InvocationTargetException e) {
                    qm0.m6797h(e);
                    return;
                }
            } catch (IllegalAccessException e2) {
                qm0.m6797h(e2);
                return;
            } catch (InstantiationException e3) {
                qm0.m6797h(e3);
                return;
            }
        }
        Method method4 = f15123n;
        if (method4 != null) {
            try {
                method4.invoke(sSLSocket, null);
                f15121l.invoke(sSLParameters, strArr);
                z = true;
            } catch (InvocationTargetException e4) {
                if (!(e4.getTargetException() instanceof UnsupportedOperationException)) {
                    throw e4;
                }
                zt1.f15732b.log(Level.FINER, "setApplicationProtocol unsupported, will try old methods");
            }
        }
        sSLSocket.setSSLParameters(sSLParameters);
        if (z && (method = f15122m) != null && Arrays.equals(strArr, (String[]) method.invoke(sSLSocket.getSSLParameters(), null))) {
            return;
        }
        Object[] objArr = {hy1.m3912b(list)};
        hy1 hy1Var = this.f15734a;
        if (hy1Var.mo2478e() == 1) {
            f15116g.m7183J(sSLSocket, objArr);
        }
        if (hy1Var.mo2478e() != 3) {
            f15118i.m7183J(sSLSocket, objArr);
        } else {
            pt1.m6575i("We can not do TLS handshake on this Android version, please install the Google Play Services Dynamic Security Provider to use TLS");
        }
    }

    @Override // p000.zt1
    /* JADX INFO: renamed from: b */
    public final String mo8942b(SSLSocket sSLSocket) {
        Logger logger = zt1.f15732b;
        Method method = f15123n;
        if (method != null) {
            try {
                return (String) method.invoke(sSLSocket, null);
            } catch (IllegalAccessException e) {
                qm0.m6797h(e);
                return null;
            } catch (InvocationTargetException e2) {
                if (!(e2.getTargetException() instanceof UnsupportedOperationException)) {
                    qm0.m6797h(e2);
                    return null;
                }
                logger.log(Level.FINER, "Socket unsupported for getApplicationProtocol, will try old methods");
            }
        }
        hy1 hy1Var = this.f15734a;
        if (hy1Var.mo2478e() == 1) {
            try {
                byte[] bArr = (byte[]) f15115f.m7183J(sSLSocket, new Object[0]);
                if (bArr != null) {
                    return new String(bArr, kw2.f6985b);
                }
            } catch (Exception e3) {
                logger.log(Level.FINE, "Failed calling getAlpnSelectedProtocol()", (Throwable) e3);
            }
        }
        if (hy1Var.mo2478e() != 3) {
            try {
                byte[] bArr2 = (byte[]) f15117h.m7183J(sSLSocket, new Object[0]);
                if (bArr2 != null) {
                    return new String(bArr2, kw2.f6985b);
                }
            } catch (Exception e4) {
                logger.log(Level.FINE, "Failed calling getNpnSelectedProtocol()", (Throwable) e4);
            }
        }
        return null;
    }

    @Override // p000.zt1
    /* JADX INFO: renamed from: d */
    public final String mo8943d(SSLSocket sSLSocket, String str, List list) {
        String strMo8942b = mo8942b(sSLSocket);
        return strMo8942b == null ? super.mo8943d(sSLSocket, str, list) : strMo8942b;
    }
}
