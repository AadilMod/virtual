package p000;

import com.aadil.virtual.ui.activities.mainactivity.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hz0 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5294a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ tt0 f5295b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0777qv f5296c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ks0 f5297d;

    public /* synthetic */ hz0(tt0 tt0Var, C0777qv c0777qv, ks0 ks0Var) {
        this.f5295b = tt0Var;
        this.f5296c = c0777qv;
        this.f5297d = ks0Var;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = this.f5294a;
        fu2 fu2Var = fu2.f4218a;
        ks0 ks0Var = this.f5297d;
        C0777qv c0777qv = this.f5296c;
        tt0 tt0Var = this.f5295b;
        switch (i) {
            case 0:
                kz0.m4905b(c0777qv, ks0Var);
                tt0Var.invoke();
                MainActivity mainActivity = ks0Var instanceof MainActivity ? (MainActivity) ks0Var : null;
                if (mainActivity != null) {
                    mainActivity.m1486s(new i01(), "gms");
                }
                break;
            default:
                kz0.m4905b(c0777qv, ks0Var);
                tt0Var.invoke();
                break;
        }
        return fu2Var;
    }

    public /* synthetic */ hz0(tt0 tt0Var, ks0 ks0Var, C0777qv c0777qv) {
        this.f5295b = tt0Var;
        this.f5297d = ks0Var;
        this.f5296c = c0777qv;
    }
}
