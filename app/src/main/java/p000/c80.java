package p000;

import android.content.Context;
import android.os.Handler;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c80 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1601a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f1602b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1603c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1604d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Serializable f1605e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f1606f;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f1607m;

    public /* synthetic */ c80(Context context, Object obj, Object obj2, Serializable serializable, Object obj3, Object obj4, int i) {
        this.f1601a = i;
        this.f1602b = context;
        this.f1603c = obj;
        this.f1604d = obj2;
        this.f1605e = serializable;
        this.f1606f = obj3;
        this.f1607m = obj4;
    }

    @Override // p000.tt0
    public final Object invoke() {
        Object objM8147b;
        switch (this.f1601a) {
            case 0:
                ks0 ks0Var = (ks0) this.f1602b;
                d80 d80Var = (d80) this.f1603c;
                r70 r70Var = (r70) this.f1604d;
                String str = (String) this.f1605e;
                String str2 = (String) this.f1606f;
                s31 s31Var = (s31) this.f1607m;
                Context applicationContext = ks0Var.getApplicationContext();
                s31Var.m7193U("Launching", "Starting the app in the virtual space", "play_arrow");
                by0.m1226A("dev-launch", new y70(applicationContext, r70Var, str2, s31Var, ks0Var, d80Var, str), 23);
                break;
            default:
                Context context = this.f1602b;
                s80 s80Var = (s80) this.f1603c;
                DialogInterfaceC0787r4 dialogInterfaceC0787r4 = (DialogInterfaceC0787r4) this.f1604d;
                w52 w52Var = (w52) this.f1605e;
                o51 o51Var = (o51) this.f1606f;
                o80 o80Var = (o80) this.f1607m;
                try {
                    Handler handler = w70.f13731a;
                    context.getClass();
                    objM8147b = w70.m8147b(context);
                } catch (Throwable th) {
                    File file = C0661nz.f8742a;
                    context.getClass();
                    C0661nz.m5742s(context, "LAUNCH", "Could not list the phone's apps", th);
                    objM8147b = hf0.f4949a;
                }
                Object obj = objM8147b;
                ks0 ks0VarM3852m = s80Var.m3852m();
                if (ks0VarM3852m != null) {
                    ks0VarM3852m.runOnUiThread(new RunnableC0073bk(dialogInterfaceC0787r4, w52Var, obj, o51Var, o80Var, 1));
                }
                break;
        }
        return fu2.f4218a;
    }
}
