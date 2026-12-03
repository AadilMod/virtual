package p000;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class pc1 extends yr0 {

    /* JADX INFO: renamed from: b */
    public final long f10270b;

    /* JADX INFO: renamed from: c */
    public final boolean f10271c;

    /* JADX INFO: renamed from: d */
    public long f10272d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc1(oi2 oi2Var, long j, boolean z) {
        super(oi2Var);
        oi2Var.getClass();
        this.f10270b = j;
        this.f10271c = z;
        if (j >= 0) {
            return;
        }
        C0933v1.m7864k(ky2.m4902c("byteCount < 0: ", j));
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x003d, please report this as an issue */
    @Override // p000.yr0, p000.oi2
    /* JADX INFO: renamed from: b */
    public final long mo1095b(long j, C0802rj c0802rj) throws IOException {
        long jMo1095b;
        long j2;
        c0802rj.getClass();
        long j3 = this.f10272d;
        long j4 = this.f10270b;
        long j5 = j4 - j3;
        if (j5 < 0) {
            p41.m6408h("expected ", j4, " bytes but got ", this.f10272d);
            return 0L;
        }
        if (this.f10271c) {
            j5++;
            if (j <= j5) {
                j5 = j;
            }
            jMo1095b = this.f15099a.mo1095b(j5, c0802rj);
            if (jMo1095b == -1) {
                long j6 = this.f10272d + jMo1095b;
                this.f10272d = j6;
                j2 = j6 - j4;
                if (j2 <= 0) {
                    return jMo1095b;
                }
                long j7 = c0802rj.f11564b - j2;
                C0802rj c0802rj2 = new C0802rj();
                c0802rj2.m7020I(c0802rj);
                c0802rj.mo142m(j7, c0802rj2);
                c0802rj2.m7030f();
                p41.m6408h("expected ", j4, " bytes but got ", this.f10272d);
                return 0L;
            }
            if (j5 != 0) {
                throw new EOFException("expected " + j4 + " bytes but got " + this.f10272d);
            }
        } else if (j5 != 0) {
            if (j <= j5) {
                j5 = j;
            }
            jMo1095b = this.f15099a.mo1095b(j5, c0802rj);
            if (jMo1095b == -1) {
                long j8 = this.f10272d + jMo1095b;
                this.f10272d = j8;
                j2 = j8 - j4;
                if (j2 <= 0) {
                    return jMo1095b;
                }
                long j9 = c0802rj.f11564b - j2;
                C0802rj c0802rj3 = new C0802rj();
                c0802rj3.m7020I(c0802rj);
                c0802rj.mo142m(j9, c0802rj3);
                c0802rj3.m7030f();
                p41.m6408h("expected ", j4, " bytes but got ", this.f10272d);
                return 0L;
            }
            if (j5 != 0) {
                throw new EOFException("expected " + j4 + " bytes but got " + this.f10272d);
            }
        }
        return -1L;
    }
}
