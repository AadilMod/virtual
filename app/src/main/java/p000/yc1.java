package p000;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class yc1 {

    /* JADX INFO: renamed from: a */
    public ge0 f14856a;

    /* JADX INFO: renamed from: b */
    public int f14857b;

    /* JADX INFO: renamed from: c */
    public int f14858c;

    /* JADX INFO: renamed from: d */
    public boolean f14859d;

    /* JADX INFO: renamed from: e */
    public boolean f14860e;

    public yc1() {
        m8806c();
    }

    /* JADX INFO: renamed from: a */
    public final void m8804a() {
        boolean z = this.f14859d;
        ge0 ge0Var = this.f14856a;
        this.f14858c = z ? ge0Var.mo1214g() : ge0Var.mo1218k();
    }

    /* JADX INFO: renamed from: b */
    public final void m8805b(View view, int i) {
        ge0 ge0Var = this.f14856a;
        int iMo1219l = Integer.MIN_VALUE == ge0Var.f4454a ? 0 : ge0Var.mo1219l() - ge0Var.f4454a;
        if (iMo1219l >= 0) {
            boolean z = this.f14859d;
            ge0 ge0Var2 = this.f14856a;
            if (z) {
                int iMo1209b = ge0Var2.mo1209b(view);
                ge0 ge0Var3 = this.f14856a;
                this.f14858c = (Integer.MIN_VALUE != ge0Var3.f4454a ? ge0Var3.mo1219l() - ge0Var3.f4454a : 0) + iMo1209b;
            } else {
                this.f14858c = ge0Var2.mo1212e(view);
            }
            this.f14857b = i;
            return;
        }
        this.f14857b = i;
        boolean z2 = this.f14859d;
        ge0 ge0Var4 = this.f14856a;
        if (!z2) {
            int iMo1212e = ge0Var4.mo1212e(view);
            int iMo1218k = iMo1212e - this.f14856a.mo1218k();
            this.f14858c = iMo1212e;
            if (iMo1218k > 0) {
                int iMo1214g = (this.f14856a.mo1214g() - Math.min(0, (this.f14856a.mo1214g() - iMo1219l) - this.f14856a.mo1209b(view))) - (this.f14856a.mo1210c(view) + iMo1212e);
                if (iMo1214g < 0) {
                    this.f14858c -= Math.min(iMo1218k, -iMo1214g);
                    return;
                }
                return;
            }
            return;
        }
        int iMo1214g2 = (ge0Var4.mo1214g() - iMo1219l) - this.f14856a.mo1209b(view);
        this.f14858c = this.f14856a.mo1214g() - iMo1214g2;
        if (iMo1214g2 > 0) {
            int iMo1210c = this.f14858c - this.f14856a.mo1210c(view);
            int iMo1218k2 = this.f14856a.mo1218k();
            int iMin = iMo1210c - (Math.min(this.f14856a.mo1212e(view) - iMo1218k2, 0) + iMo1218k2);
            if (iMin < 0) {
                this.f14858c = Math.min(iMo1214g2, -iMin) + this.f14858c;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m8806c() {
        this.f14857b = -1;
        this.f14858c = Integer.MIN_VALUE;
        this.f14859d = false;
        this.f14860e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.f14857b + ", mCoordinate=" + this.f14858c + ", mLayoutFromEnd=" + this.f14859d + ", mValid=" + this.f14860e + '}';
    }
}
