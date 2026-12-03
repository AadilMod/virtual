package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public final class kb3 extends ec3 {

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f6723n;

    /* JADX INFO: renamed from: o */
    public final vc3 f6724o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb3(AbstractC0527kc abstractC0527kc, String str, int i) {
        super(2);
        this.f6723n = i;
        switch (i) {
            case 2:
                super(2);
                do0.m2307j(abstractC0527kc, "credential cannot be null");
                this.f6724o = lt2.m5157O(abstractC0527kc, str);
                break;
            default:
                do0.m2307j(abstractC0527kc, "credential cannot be null");
                vc3 vc3VarM5157O = lt2.m5157O(abstractC0527kc, str);
                vc3VarM5157O.f13301p = false;
                this.f6724o = vc3VarM5157O;
                break;
        }
    }

    @Override // p000.ec3
    /* JADX INFO: renamed from: a */
    public final String mo2644a() {
        switch (this.f6723n) {
            case 0:
                return "linkFederatedCredential";
            case 1:
                return "reauthenticateWithCredentialWithData";
            default:
                return "signInWithCredential";
        }
    }

    @Override // p000.ec3
    /* JADX INFO: renamed from: b */
    public final void mo2645b() {
        switch (this.f6723n) {
            case 0:
                va3 va3VarM7375u = sy2.m7375u(this.f3415c, this.f3421i);
                this.f3417e.mo817b(this.f3420h, va3VarM7375u);
                m2649f(new gr3(va3VarM7375u));
                break;
            case 1:
                va3 va3VarM7375u2 = sy2.m7375u(this.f3415c, this.f3421i);
                if (!this.f3416d.f13240b.f4863a.equalsIgnoreCase(va3VarM7375u2.f13240b.f4863a)) {
                    m2648e(new Status(17024, null, null, null));
                } else {
                    this.f3417e.mo817b(this.f3420h, va3VarM7375u2);
                    m2649f(new gr3(va3VarM7375u2));
                }
                break;
            default:
                va3 va3VarM7375u3 = sy2.m7375u(this.f3415c, this.f3421i);
                this.f3417e.mo817b(this.f3420h, va3VarM7375u3);
                m2649f(new gr3(va3VarM7375u3));
                break;
        }
    }

    @Override // p000.ec3
    /* JADX INFO: renamed from: c */
    public final void mo2646c(TaskCompletionSource taskCompletionSource, vb3 vb3Var) {
        int i = this.f6723n;
        wz1 wz1Var = this.f3414b;
        vc3 vc3Var = this.f6724o;
        int i2 = 17;
        switch (i) {
            case 0:
                this.f3419g = new sy2(i2, this, taskCompletionSource);
                String strM6447d = this.f3416d.f13239a.m6447d();
                vb3Var.getClass();
                do0.m2304g(strM6447d);
                do0.m2306i(vc3Var);
                do0.m2306i(wz1Var);
                sy2 sy2Var = new sy2(wz1Var, vb3.f13272b);
                z42 z42Var = vb3Var.f13273a;
                z42Var.getClass();
                do0.m2304g(strM6447d);
                z42Var.m9065m(strM6447d, new za3(z42Var, vc3Var, sy2Var));
                break;
            case 1:
                this.f3419g = new sy2(i2, this, taskCompletionSource);
                vb3Var.m7971c(vc3Var, wz1Var);
                break;
            default:
                this.f3419g = new sy2(i2, this, taskCompletionSource);
                vb3Var.m7971c(vc3Var, wz1Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb3(AbstractC0527kc abstractC0527kc) {
        super(2);
        this.f6723n = 0;
        do0.m2307j(abstractC0527kc, "credential cannot be null");
        this.f6724o = lt2.m5157O(abstractC0527kc, null);
    }
}
