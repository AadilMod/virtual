package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class qr2 extends cy0 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ int f11113A;

    /* JADX INFO: renamed from: B */
    public boolean f11114B;

    /* JADX INFO: renamed from: C */
    public int f11115C;

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ Object f11116D;

    public qr2(ba0 ba0Var) {
        this.f11113A = 1;
        this.f11116D = ba0Var;
        this.f11114B = false;
        this.f11115C = 0;
    }

    @Override // p000.f03
    /* JADX INFO: renamed from: a */
    public final void mo2874a() {
        int i = this.f11113A;
        Object obj = this.f11116D;
        switch (i) {
            case 0:
                if (!this.f11114B) {
                    ((rr2) obj).f11647a.setVisibility(this.f11115C);
                }
                break;
            default:
                int i2 = this.f11115C + 1;
                this.f11115C = i2;
                ba0 ba0Var = (ba0) obj;
                if (i2 == ((ArrayList) ba0Var.f1213c).size()) {
                    f03 f03Var = (f03) ba0Var.f1215e;
                    if (f03Var != null) {
                        f03Var.mo2874a();
                    }
                    this.f11115C = 0;
                    this.f11114B = false;
                    ba0Var.f1212b = false;
                }
                break;
        }
    }

    @Override // p000.cy0, p000.f03
    /* JADX INFO: renamed from: b */
    public void mo2096b() {
        switch (this.f11113A) {
            case 0:
                this.f11114B = true;
                break;
        }
    }

    @Override // p000.cy0, p000.f03
    /* JADX INFO: renamed from: c */
    public final void mo2097c() {
        int i = this.f11113A;
        Object obj = this.f11116D;
        switch (i) {
            case 0:
                ((rr2) obj).f11647a.setVisibility(0);
                break;
            default:
                if (!this.f11114B) {
                    this.f11114B = true;
                    f03 f03Var = (f03) ((ba0) obj).f1215e;
                    if (f03Var != null) {
                        f03Var.mo2097c();
                    }
                    break;
                }
                break;
        }
    }

    public qr2(rr2 rr2Var, int i) {
        this.f11113A = 0;
        this.f11116D = rr2Var;
        this.f11115C = i;
        this.f11114B = false;
    }
}
