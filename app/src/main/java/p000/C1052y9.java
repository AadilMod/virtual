package p000;

import android.app.Application;
import com.bumptech.glide.ComponentCallbacks2C0115a;

/* JADX INFO: renamed from: y9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1052y9 implements c12 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14792a;

    /* JADX INFO: renamed from: b */
    public final Object f14793b;

    public C1052y9(ae0 ae0Var, v10 v10Var) {
        this.f14792a = 1;
        this.f14793b = v10Var;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f14792a;
        Object obj = this.f14793b;
        switch (i) {
            case 0:
                Application application = (Application) ((w73) obj).f13766a;
                ay0.m750c(application);
                return application;
            case 1:
                Application application2 = (Application) ((v10) obj).get();
                z72 z72VarM110e = ComponentCallbacks2C0115a.m1490b(application2).m110e(application2);
                ay0.m750c(z72VarM110e);
                return z72VarM110e;
            default:
                xm0 xm0Var = (xm0) ((C0777qv) obj).f11180b;
                ay0.m750c(xm0Var);
                return xm0Var;
        }
    }

    public /* synthetic */ C1052y9(Object obj, int i) {
        this.f14792a = i;
        this.f14793b = obj;
    }
}
