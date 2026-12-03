package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class nb3 extends ec3 {

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f8354n;

    /* JADX INFO: renamed from: o */
    public final AbstractC0527kc f8355o;

    /* JADX INFO: renamed from: p */
    public final String f8356p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb3(gx1 gx1Var, String str, int i) {
        super(2);
        this.f8354n = i;
        switch (i) {
            case 1:
                super(2);
                this.f8355o = gx1Var;
                this.f8356p = str;
                break;
            default:
                gx1Var.f4724d = false;
                this.f8355o = gx1Var;
                this.f8356p = str;
                break;
        }
    }

    @Override // p000.ec3
    /* JADX INFO: renamed from: a */
    public final String mo2644a() {
        switch (this.f8354n) {
            case 0:
                return "reauthenticateWithPhoneCredentialWithData";
            case 1:
                return "signInWithPhoneNumber";
            default:
                return "linkEmailAuthCredential";
        }
    }

    @Override // p000.ec3
    /* JADX INFO: renamed from: b */
    public final void mo2645b() {
        switch (this.f8354n) {
            case 0:
                va3 va3VarM7375u = sy2.m7375u(this.f3415c, this.f3421i);
                if (!this.f3416d.f13240b.f4863a.equalsIgnoreCase(va3VarM7375u.f13240b.f4863a)) {
                    m2648e(new Status(17024, null, null, null));
                } else {
                    this.f3417e.mo817b(this.f3420h, va3VarM7375u);
                    m2649f(new gr3(va3VarM7375u));
                }
                break;
            case 1:
                va3 va3VarM7375u2 = sy2.m7375u(this.f3415c, this.f3421i);
                this.f3417e.mo817b(this.f3420h, va3VarM7375u2);
                m2649f(new gr3(va3VarM7375u2));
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
        int i = this.f8354n;
        wz1 wz1Var = this.f3414b;
        String str = this.f8356p;
        AbstractC0527kc abstractC0527kc = this.f8355o;
        int i2 = 17;
        switch (i) {
            case 0:
                this.f3419g = new sy2(i2, this, taskCompletionSource);
                vb3Var.m7970b((gx1) abstractC0527kc, str, wz1Var);
                break;
            case 1:
                this.f3419g = new sy2(i2, this, taskCompletionSource);
                vb3Var.m7970b((gx1) abstractC0527kc, str, wz1Var);
                break;
            default:
                this.f3419g = new sy2(i2, this, taskCompletionSource);
                de0 de0Var = (de0) abstractC0527kc;
                String str2 = de0Var.f2958a;
                String str3 = de0Var.f2959b;
                do0.m2304g(str3);
                String strM6447d = this.f3416d.f13239a.m6447d();
                String strM7963d = this.f3416d.m7963d();
                vb3Var.getClass();
                do0.m2304g(str2);
                do0.m2304g(str3);
                do0.m2304g(strM6447d);
                do0.m2306i(wz1Var);
                sy2 sy2Var = new sy2(wz1Var, vb3.f13272b);
                z42 z42Var = vb3Var.f13273a;
                z42Var.getClass();
                do0.m2304g(str2);
                do0.m2304g(str3);
                do0.m2304g(strM6447d);
                C0865t7 c0865t7 = new C0865t7();
                c0865t7.f12272a = str2;
                c0865t7.f12273b = str3;
                c0865t7.f12274c = strM7963d;
                c0865t7.f12275d = str;
                c0865t7.f12276e = sy2Var;
                Objects.requireNonNull(z42Var);
                c0865t7.f12277f = z42Var;
                z42Var.m9065m(strM6447d, c0865t7);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb3(de0 de0Var, String str) {
        super(2);
        this.f8354n = 2;
        do0.m2307j(de0Var, "credential cannot be null");
        this.f8355o = de0Var;
        do0.m2305h(de0Var.f2958a, "email cannot be null");
        do0.m2305h(de0Var.f2959b, "password cannot be null");
        this.f8356p = str;
    }
}
