package p000;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class q21 {

    /* JADX INFO: renamed from: a */
    public final C0802rj f10634a;

    /* JADX INFO: renamed from: c */
    public int f10636c;

    /* JADX INFO: renamed from: e */
    public int f10638e;

    /* JADX INFO: renamed from: b */
    public o11[] f10635b = new o11[8];

    /* JADX INFO: renamed from: d */
    public int f10637d = 7;

    public q21(C0802rj c0802rj) {
        this.f10634a = c0802rj;
    }

    /* JADX INFO: renamed from: a */
    public final void m6630a(o11 o11Var) {
        int i;
        int i2 = o11Var.f8815c;
        if (i2 > 4096) {
            Arrays.fill(this.f10635b, (Object) null);
            this.f10637d = this.f10635b.length - 1;
            this.f10636c = 0;
            this.f10638e = 0;
            return;
        }
        int i3 = (this.f10638e + i2) - 4096;
        if (i3 > 0) {
            int length = this.f10635b.length - 1;
            int i4 = 0;
            while (true) {
                i = this.f10637d;
                if (length < i || i3 <= 0) {
                    break;
                }
                int i5 = this.f10635b[length].f8815c;
                i3 -= i5;
                this.f10638e -= i5;
                this.f10636c--;
                i4++;
                length--;
            }
            o11[] o11VarArr = this.f10635b;
            int i6 = i + 1;
            System.arraycopy(o11VarArr, i6, o11VarArr, i6 + i4, this.f10636c);
            this.f10637d += i4;
        }
        int i7 = this.f10636c + 1;
        o11[] o11VarArr2 = this.f10635b;
        if (i7 > o11VarArr2.length) {
            o11[] o11VarArr3 = new o11[o11VarArr2.length * 2];
            System.arraycopy(o11VarArr2, 0, o11VarArr3, o11VarArr2.length, o11VarArr2.length);
            this.f10637d = this.f10635b.length - 1;
            this.f10635b = o11VarArr3;
        }
        int i8 = this.f10637d;
        this.f10637d = i8 - 1;
        this.f10635b[i8] = o11Var;
        this.f10636c++;
        this.f10638e += i2;
    }

    /* JADX INFO: renamed from: b */
    public final void m6631b(C0110cl c0110cl) throws IOException {
        m6632c(c0110cl.mo1437q(), 127, 0);
        this.f10634a.m7019H(c0110cl);
    }

    /* JADX INFO: renamed from: c */
    public final void m6632c(int i, int i2, int i3) throws IOException {
        C0802rj c0802rj = this.f10634a;
        if (i < i2) {
            c0802rj.m7021J(i | i3);
            return;
        }
        c0802rj.m7021J(i3 | i2);
        int i4 = i - i2;
        if (i4 > 268435455) {
            qm0.m6795e("Varint would overflow reader");
            return;
        }
        while (i4 >= 128) {
            c0802rj.m7021J(128 | (i4 & 127));
            i4 >>>= 7;
        }
        c0802rj.m7021J(i4);
    }
}
