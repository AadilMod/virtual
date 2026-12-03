package p000;

import java.io.OutputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class dm1 extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final ArrayList f3042a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public du1 f3043b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ fm1 f3044c;

    public dm1(fm1 fm1Var) {
        this.f3044c = fm1Var;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        eh1 eh1Var = this.f3044c.f4043h;
        du1 du1Var = this.f3043b;
        ArrayList arrayList = this.f3042a;
        if (du1Var == null) {
            int iMax = Math.max(4096, i2);
            eh1Var.getClass();
            du1 du1VarM2720a = eh1.m2720a(iMax);
            this.f3043b = du1VarM2720a;
            arrayList.add(du1VarM2720a);
        }
        while (i2 > 0) {
            int iMin = Math.min(i2, this.f3043b.f3184b);
            du1 du1Var2 = this.f3043b;
            if (iMin == 0) {
                int iMax2 = Math.max(i2, du1Var2.f3185c * 2);
                eh1Var.getClass();
                du1 du1VarM2720a2 = eh1.m2720a(iMax2);
                this.f3043b = du1VarM2720a2;
                arrayList.add(du1VarM2720a2);
            } else {
                du1Var2.m2395a(bArr, i, iMin);
                i += iMin;
                i2 -= iMin;
            }
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        du1 du1Var = this.f3043b;
        if (du1Var != null && du1Var.f3184b > 0) {
            du1Var.f3183a.m7021J((byte) i);
            du1Var.f3184b--;
            du1Var.f3185c++;
            return;
        }
        write(new byte[]{(byte) i}, 0, 1);
    }
}
