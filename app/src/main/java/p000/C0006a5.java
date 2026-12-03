package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: a5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0006a5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f56a;

    /* JADX INFO: renamed from: b */
    public final vu1 f57b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference f58c;

    public C0006a5(vu1 vu1Var, int i) {
        this.f56a = i;
        switch (i) {
            case 1:
                this.f57b = vu1Var;
                this.f58c = new AtomicReference();
                vu1Var.m8043a(new C1084z4(this, 2));
                break;
            default:
                this.f57b = vu1Var;
                this.f58c = new AtomicReference();
                vu1Var.m8043a(new C1084z4(this, 0));
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m86a(C0831sb c0831sb, kr2 kr2Var) {
        int i = this.f56a;
        vu1 vu1Var = this.f57b;
        switch (i) {
            case 0:
                vu1Var.m8043a(new C1084z4(c0831sb, kr2Var));
                break;
            default:
                vu1Var.m8043a(new C0058b5(0, c0831sb, kr2Var));
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m87b(boolean z, C0097c8 c0097c8) {
        int i = this.f56a;
        AtomicReference atomicReference = this.f58c;
        switch (i) {
            case 0:
                if (atomicReference.get() != null) {
                    qm0.m6792b();
                } else {
                    c0097c8.m1341r(null);
                }
                break;
            default:
                b71 b71Var = (b71) atomicReference.get();
                if (b71Var == null) {
                    c0097c8.m1341r(null);
                } else {
                    b71Var.mo981c(z).addOnSuccessListener(new C0264d5(c0097c8)).addOnFailureListener(new C0264d5(c0097c8));
                }
                break;
        }
    }
}
