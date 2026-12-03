package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public final class mb3 extends ec3 {

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f7709n;

    /* JADX INFO: renamed from: o */
    public final String f7710o;

    /* JADX INFO: renamed from: p */
    public final String f7711p;

    /* JADX INFO: renamed from: q */
    public final String f7712q;

    /* JADX INFO: renamed from: r */
    public final String f7713r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb3(int i, String str, String str2, String str3, String str4) {
        super(2);
        this.f7709n = i;
        switch (i) {
            case 1:
                super(2);
                do0.m2305h(str, "email cannot be null or empty");
                do0.m2305h(str2, "password cannot be null or empty");
                this.f7710o = str;
                this.f7711p = str2;
                this.f7712q = str3;
                this.f7713r = str4;
                break;
            default:
                do0.m2305h(str, "email cannot be null or empty");
                do0.m2305h(str2, "password cannot be null or empty");
                this.f7710o = str;
                this.f7711p = str2;
                this.f7712q = str3;
                this.f7713r = str4;
                break;
        }
    }

    @Override // p000.ec3
    /* JADX INFO: renamed from: a */
    public final String mo2644a() {
        switch (this.f7709n) {
            case 0:
                return "reauthenticateWithEmailPasswordWithData";
            default:
                return "signInWithEmailAndPassword";
        }
    }

    @Override // p000.ec3
    /* JADX INFO: renamed from: b */
    public final void mo2645b() {
        switch (this.f7709n) {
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
        switch (this.f7709n) {
            case 0:
                this.f3419g = new sy2(17, this, taskCompletionSource);
                vb3Var.m7972d(this.f7710o, this.f7711p, this.f7712q, this.f7713r, this.f3414b);
                break;
            default:
                this.f3419g = new sy2(17, this, taskCompletionSource);
                vb3Var.m7972d(this.f7710o, this.f7711p, this.f7712q, this.f7713r, this.f3414b);
                break;
        }
    }
}
