package p000;

import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: loaded from: classes.dex */
public final class c93 extends f40 {

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f1619s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ va3 f1620t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ de0 f1621u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ FirebaseAuth f1622v;

    public c93(FirebaseAuth firebaseAuth, boolean z, va3 va3Var, de0 de0Var) {
        this.f1619s = z;
        this.f1620t = va3Var;
        this.f1621u = de0Var;
        this.f1622v = firebaseAuth;
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: S */
    public final Task mo1355S(String str) {
        TextUtils.isEmpty(str);
        de0 de0Var = this.f1621u;
        boolean z = this.f1619s;
        FirebaseAuth firebaseAuth = this.f1622v;
        if (!z) {
            hm0 hm0Var = firebaseAuth.f2392a;
            z42 z42Var = new z42(firebaseAuth);
            sy2 sy2Var = firebaseAuth.f2396e;
            sy2Var.getClass();
            lb3 lb3Var = new lb3(de0Var, str, 1);
            lb3Var.m2647d(hm0Var);
            lb3Var.f3417e = z42Var;
            return sy2Var.m7394v(lb3Var);
        }
        hm0 hm0Var2 = firebaseAuth.f2392a;
        va3 va3Var = this.f1620t;
        do0.m2306i(va3Var);
        b02 b02Var = new b02(firebaseAuth);
        sy2 sy2Var2 = firebaseAuth.f2396e;
        sy2Var2.getClass();
        lb3 lb3Var2 = new lb3(de0Var, str, 0);
        lb3Var2.m2647d(hm0Var2);
        lb3Var2.f3416d = va3Var;
        lb3Var2.f3417e = b02Var;
        lb3Var2.f3418f = b02Var;
        return sy2Var2.m7394v(lb3Var2);
    }
}
