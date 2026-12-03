package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class ey1 extends hy1 {

    /* JADX INFO: renamed from: e */
    public final Method f3714e;

    /* JADX INFO: renamed from: f */
    public final Method f3715f;

    public ey1(Provider provider, Method method, Method method2) {
        super(provider);
        this.f3714e = method;
        this.f3715f = method2;
    }

    @Override // p000.hy1
    /* JADX INFO: renamed from: c */
    public final void mo2476c(SSLSocket sSLSocket, String str, List list) {
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a12 a12Var = (a12) it.next();
            if (a12Var != a12.HTTP_1_0) {
                arrayList.add(a12Var.f14a);
            }
        }
        try {
            this.f3714e.invoke(sSLParameters, arrayList.toArray(new String[arrayList.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException e) {
            qm0.m6797h(e);
        } catch (InvocationTargetException e2) {
            qm0.m6797h(e2);
        }
    }

    @Override // p000.hy1
    /* JADX INFO: renamed from: d */
    public final String mo2477d(SSLSocket sSLSocket) {
        try {
            return (String) this.f3715f.invoke(sSLSocket, null);
        } catch (IllegalAccessException e) {
            qm0.m6797h(e);
            return null;
        } catch (InvocationTargetException e2) {
            qm0.m6797h(e2);
            return null;
        }
    }

    @Override // p000.hy1
    /* JADX INFO: renamed from: e */
    public final int mo2478e() {
        return 1;
    }
}
