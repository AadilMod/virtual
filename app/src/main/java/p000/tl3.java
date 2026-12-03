package p000;

import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: loaded from: classes.dex */
public final class tl3 extends f40 {

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ va3 f12441s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ de0 f12442t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ FirebaseAuth f12443u;

    public tl3(FirebaseAuth firebaseAuth, va3 va3Var, de0 de0Var) {
        this.f12441s = va3Var;
        this.f12442t = de0Var;
        this.f12443u = firebaseAuth;
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: S */
    public final Task mo1355S(String str) {
        TextUtils.isEmpty(str);
        FirebaseAuth firebaseAuth = this.f12443u;
        return firebaseAuth.f2396e.m7382J(firebaseAuth.f2392a, this.f12441s, this.f12442t, str, new b02(firebaseAuth));
    }
}
