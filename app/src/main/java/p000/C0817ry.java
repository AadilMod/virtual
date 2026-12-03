package p000;

import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

/* JADX INFO: renamed from: ry */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0817ry implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11738a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0257cz f11739b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ks0 f11740c;

    public /* synthetic */ C0817ry(C0257cz c0257cz, ks0 ks0Var) {
        this.f11739b = c0257cz;
        this.f11740c = ks0Var;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = this.f11738a;
        fu2 fu2Var = fu2.f4218a;
        ks0 ks0Var = this.f11740c;
        C0257cz c0257cz = this.f11739b;
        switch (i) {
            case 0:
                new Thread(new RunnableC0929uy(ks0Var.getApplicationContext(), c0257cz, 0)).start();
                break;
            default:
                try {
                    c0257cz.m3845V(new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode("*#*#112#*#*"))));
                } catch (Throwable unused) {
                    Toast.makeText(ks0Var, "Couldn't open the Phone app", 0).show();
                }
                break;
        }
        return fu2Var;
    }

    public /* synthetic */ C0817ry(ks0 ks0Var, C0257cz c0257cz) {
        this.f11740c = ks0Var;
        this.f11739b = c0257cz;
    }
}
