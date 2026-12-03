package p000;

import android.app.Application;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: mr */
/* JADX INFO: loaded from: classes.dex */
public final class C0616mr {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7990a;

    /* JADX INFO: renamed from: b */
    public boolean f7991b;

    /* JADX INFO: renamed from: c */
    public boolean f7992c;

    /* JADX INFO: renamed from: d */
    public int f7993d;

    /* JADX INFO: renamed from: e */
    public final Object f7994e;

    public C0616mr(z42 z42Var) {
        boolean z = true;
        this.f7990a = 1;
        boolean z2 = false;
        this.f7993d = 0;
        this.f7994e = z42Var;
        hm0 hm0Var = (hm0) z42Var.f15249a;
        hm0Var.m3763b();
        SharedPreferences sharedPreferences = ((Application) hm0Var.f5066a).getSharedPreferences("com.google.firebase.inappmessaging", 0);
        if (sharedPreferences.contains("fresh_install")) {
            z = sharedPreferences.getBoolean("fresh_install", true);
        } else {
            z42Var.m9064l("fresh_install", true);
        }
        this.f7992c = z;
        hm0 hm0Var2 = (hm0) z42Var.f15249a;
        hm0Var2.m3763b();
        SharedPreferences sharedPreferences2 = ((Application) hm0Var2.f5066a).getSharedPreferences("com.google.firebase.inappmessaging", 0);
        if (sharedPreferences2.contains("test_device")) {
            z2 = sharedPreferences2.getBoolean("test_device", false);
        } else {
            z42Var.m9064l("test_device", false);
        }
        this.f7991b = z2;
    }

    public String toString() {
        switch (this.f7990a) {
            case 0:
                y90 y90VarM8980u = yx0.m8980u(this);
                y90VarM8980u.m8760d((C0499jl) this.f7994e, "callOptions");
                y90VarM8980u.m8763h("previousAttempts", String.valueOf(this.f7993d));
                y90VarM8980u.m8762g("isTransparentRetry", this.f7991b);
                y90VarM8980u.m8762g("isHedging", this.f7992c);
                return y90VarM8980u.toString();
            default:
                return super.toString();
        }
    }

    public C0616mr(C0499jl c0499jl, int i, boolean z, boolean z2) {
        this.f7990a = 0;
        wx0.m8388l(c0499jl, "callOptions");
        this.f7994e = c0499jl;
        this.f7993d = i;
        this.f7991b = z;
        this.f7992c = z2;
    }
}
