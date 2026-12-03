package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;

/* JADX INFO: renamed from: du */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0288du implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3181a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ks0 f3182b;

    public /* synthetic */ C0288du(ks0 ks0Var, int i) {
        this.f3181a = i;
        this.f3182b = ks0Var;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = this.f3181a;
        int i2 = 0;
        fu2 fu2Var = fu2.f4218a;
        ks0 ks0Var = this.f3182b;
        switch (i) {
            case 0:
                ks0Var.reportFullyDrawn();
                return fu2Var;
            case 1:
                return new qt0(ks0Var.f8040f, new C0288du(ks0Var, i2));
            case 2:
                m90 m90Var = new m90();
                ks0Var.m5466l().m5468a().f6955c.m4061g(m90Var);
                return m90Var;
            case 3:
                return new sc2(ks0Var.getApplication(), ks0Var, ks0Var.getIntent() != null ? ks0Var.getIntent().getExtras() : null);
            case 4:
                mu1 mu1Var = new mu1(new RunnableC0252cu(ks0Var, i2));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (mb1.m5298b(Looper.myLooper(), Looper.getMainLooper())) {
                        ks0Var.f7459a.m4445a(new C0325eu(mu1Var, ks0Var));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new RunnableC0553l1(10, ks0Var, mu1Var));
                    }
                }
                return mu1Var;
            case 5:
                MainActivity mainActivity = ks0Var instanceof MainActivity ? (MainActivity) ks0Var : null;
                if (mainActivity != null) {
                    mainActivity.m1486s(new jv2(), "upgrade");
                }
                return fu2Var;
            default:
                ks0Var.finishAffinity();
                return fu2Var;
        }
    }
}
