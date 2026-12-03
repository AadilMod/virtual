package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public final class lb3 extends ec3 {

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f7170n;

    /* JADX INFO: renamed from: o */
    public final kc3 f7171o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb3(de0 de0Var, String str, int i) {
        super(2);
        this.f7170n = i;
        switch (i) {
            case 1:
                super(2);
                this.f7171o = new kc3(de0Var, null, str);
                break;
            default:
                this.f7171o = new kc3(de0Var, null, str);
                break;
        }
    }

    @Override // p000.ec3
    /* JADX INFO: renamed from: a */
    public final String mo2644a() {
        switch (this.f7170n) {
            case 0:
                return "reauthenticateWithEmailLinkWithData";
            default:
                return "sendSignInLinkToEmail";
        }
    }

    @Override // p000.ec3
    /* JADX INFO: renamed from: b */
    public final void mo2645b() {
        switch (this.f7170n) {
            case 0:
                va3 va3VarM7375u = sy2.m7375u(this.f3415c, this.f3421i);
                if (!this.f3416d.f13240b.f4863a.equalsIgnoreCase(va3VarM7375u.f13240b.f4863a)) {
                    m2648e(new Status(17024, null, null, null));
                } else {
                    this.f3417e.mo817b(this.f3420h, va3VarM7375u);
                    m2649f(new gr3(va3VarM7375u));
                }
                break;
            default:
                va3 va3VarM7375u2 = sy2.m7375u(this.f3415c, this.f3421i);
                this.f3417e.mo817b(this.f3420h, va3VarM7375u2);
                m2649f(new gr3(va3VarM7375u2));
                break;
        }
    }

    @Override // p000.ec3
    /* JADX INFO: renamed from: c */
    public final void mo2646c(TaskCompletionSource taskCompletionSource, vb3 vb3Var) {
        int i = this.f7170n;
        wz1 wz1Var = this.f3414b;
        kc3 kc3Var = this.f7171o;
        switch (i) {
            case 0:
                this.f3419g = new sy2(17, this, taskCompletionSource);
                vb3Var.m7969a(kc3Var, wz1Var);
                break;
            default:
                this.f3419g = new sy2(17, this, taskCompletionSource);
                vb3Var.m7969a(kc3Var, wz1Var);
                break;
        }
    }
}
