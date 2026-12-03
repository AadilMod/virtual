package p000;

import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x70 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14269a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ks0 f14270b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f14271c;

    public /* synthetic */ x70(ks0 ks0Var, String str, int i) {
        this.f14269a = i;
        this.f14270b = ks0Var;
        this.f14271c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f14269a;
        String str = this.f14271c;
        ks0 ks0Var = this.f14270b;
        switch (i) {
            case 0:
                Toast.makeText(ks0Var, str, 1).show();
                break;
            default:
                Toast.makeText(ks0Var, str, 1).show();
                break;
        }
    }
}
