package p000;

import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: loaded from: classes.dex */
public final class g83 extends f40 {

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f4394s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ boolean f4395t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ va3 f4396u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ String f4397v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ String f4398w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ FirebaseAuth f4399x;

    public g83(FirebaseAuth firebaseAuth, String str, boolean z, va3 va3Var, String str2, String str3) {
        this.f4394s = str;
        this.f4395t = z;
        this.f4396u = va3Var;
        this.f4397v = str2;
        this.f4398w = str3;
        this.f4399x = firebaseAuth;
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: S */
    public final Task mo1355S(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String str2 = this.f4394s;
        if (!zIsEmpty) {
            "Got reCAPTCHA token for login with email ".concat(String.valueOf(str2));
        }
        String str3 = this.f4398w;
        String str4 = this.f4397v;
        boolean z = this.f4395t;
        FirebaseAuth firebaseAuth = this.f4399x;
        if (!z) {
            hm0 hm0Var = firebaseAuth.f2392a;
            z42 z42Var = new z42(firebaseAuth);
            sy2 sy2Var = firebaseAuth.f2396e;
            sy2Var.getClass();
            mb3 mb3Var = new mb3(1, str2, str4, str3, str);
            mb3Var.m2647d(hm0Var);
            mb3Var.f3417e = z42Var;
            return sy2Var.m7394v(mb3Var);
        }
        hm0 hm0Var2 = firebaseAuth.f2392a;
        va3 va3Var = this.f4396u;
        do0.m2306i(va3Var);
        b02 b02Var = new b02(firebaseAuth);
        sy2 sy2Var2 = firebaseAuth.f2396e;
        sy2Var2.getClass();
        mb3 mb3Var2 = new mb3(0, str2, str4, str3, str);
        mb3Var2.m2647d(hm0Var2);
        mb3Var2.f3416d = va3Var;
        mb3Var2.f3417e = b02Var;
        mb3Var2.f3418f = b02Var;
        return sy2Var2.m7394v(mb3Var2);
    }
}
