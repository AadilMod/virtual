package p000;

import android.app.Application;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* JADX INFO: renamed from: di */
/* JADX INFO: loaded from: classes.dex */
public final class C0277di implements c12 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3003a;

    /* JADX INFO: renamed from: b */
    public final c12 f3004b;

    public C0277di(po2 po2Var, c12 c12Var) {
        this.f3003a = 2;
        this.f3004b = c12Var;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f3003a;
        c12 c12Var = this.f3004b;
        switch (i) {
            case 0:
                return new C0107ci((Application) c12Var.get());
            case 1:
                return new dk0((z72) c12Var.get());
            default:
                Application application = (Application) c12Var.get();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) application.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                return displayMetrics;
        }
    }

    public /* synthetic */ C0277di(c12 c12Var, int i) {
        this.f3003a = i;
        this.f3004b = c12Var;
    }
}
