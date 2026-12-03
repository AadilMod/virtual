package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.Provider;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class fy1 extends hy1 {

    /* JADX INFO: renamed from: e */
    public final Method f4292e;

    /* JADX INFO: renamed from: f */
    public final Method f4293f;

    /* JADX INFO: renamed from: g */
    public final Method f4294g;

    /* JADX INFO: renamed from: h */
    public final Class f4295h;

    /* JADX INFO: renamed from: i */
    public final Class f4296i;

    public fy1(Method method, Method method2, Method method3, Class cls, Class cls2, Provider provider) {
        super(provider);
        this.f4292e = method;
        this.f4293f = method2;
        this.f4294g = method3;
        this.f4295h = cls;
        this.f4296i = cls2;
    }

    @Override // p000.hy1
    /* JADX INFO: renamed from: a */
    public final void mo3200a(SSLSocket sSLSocket) {
        try {
            this.f4294g.invoke(null, sSLSocket);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (InvocationTargetException e) {
            hy1.f5278b.log(Level.FINE, "Failed to remove SSLSocket from Jetty ALPN", (Throwable) e);
        }
    }

    @Override // p000.hy1
    /* JADX INFO: renamed from: c */
    public final void mo2476c(SSLSocket sSLSocket, String str, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            a12 a12Var = (a12) list.get(i);
            if (a12Var != a12.HTTP_1_0) {
                arrayList.add(a12Var.f14a);
            }
        }
        try {
            this.f4292e.invoke(null, sSLSocket, Proxy.newProxyInstance(hy1.class.getClassLoader(), new Class[]{this.f4295h, this.f4296i}, new gy1(arrayList)));
        } catch (IllegalAccessException e) {
            C0933v1.m7857d(e);
        } catch (InvocationTargetException e2) {
            C0933v1.m7857d(e2);
        }
    }

    @Override // p000.hy1
    /* JADX INFO: renamed from: d */
    public final String mo2477d(SSLSocket sSLSocket) {
        try {
            gy1 gy1Var = (gy1) Proxy.getInvocationHandler(this.f4293f.invoke(null, sSLSocket));
            boolean z = gy1Var.f4740b;
            if (!z && gy1Var.f4741c == null) {
                hy1.f5278b.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                return null;
            }
            if (z) {
                return null;
            }
            return gy1Var.f4741c;
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (InvocationTargetException unused2) {
            throw new AssertionError();
        }
    }

    @Override // p000.hy1
    /* JADX INFO: renamed from: e */
    public final int mo2478e() {
        return 1;
    }
}
