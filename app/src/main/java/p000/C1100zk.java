package p000;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: zk */
/* JADX INFO: loaded from: classes.dex */
public final class C1100zk extends AbstractC1063yk {

    /* JADX INFO: renamed from: d */
    public final byte[] f15589d;

    public C1100zk(byte[] bArr) {
        bArr.getClass();
        this.f15589d = bArr;
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: B */
    public final byte mo1081B(int i) {
        return this.f15589d[i];
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: D */
    public final AbstractC0044as mo1083D() {
        byte[] bArr = this.f15589d;
        return AbstractC0044as.m614l(bArr, 0, bArr.length, true);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: E */
    public final int mo1084E(int i, int i2, int i3) {
        return z61.m9078b(i, this.f15589d, i2, i3);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: F */
    public final AbstractC0074bl mo1085F(int i, int i2) {
        byte[] bArr = this.f15589d;
        int iM1077u = AbstractC0074bl.m1077u(i, i2, bArr.length);
        return iM1077u == 0 ? AbstractC0074bl.f1327b : new C0915uk(bArr, i, iM1077u);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: G */
    public final AbstractC0074bl mo1086G(int i, int i2) {
        byte[] bArr = this.f15589d;
        int iM1077u = AbstractC0074bl.m1077u(i, i2, bArr.length);
        return iM1077u == 0 ? AbstractC0074bl.f1327b : new C0915uk(bArr, i, iM1077u);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: I */
    public final void mo1088I(oe3 oe3Var) {
        byte[] bArr = this.f15589d;
        oe3Var.mo2367E(bArr, 0, bArr.length);
    }

    @Override // p000.AbstractC1063yk
    /* JADX INFO: renamed from: J */
    public final boolean mo7766J(AbstractC0074bl abstractC0074bl, int i, int i2) {
        int size = abstractC0074bl.size();
        byte[] bArr = this.f15589d;
        if (i2 > size) {
            xv2.m8659b(i2, bArr.length);
            return false;
        }
        int i3 = i + i2;
        if (i3 <= abstractC0074bl.size()) {
            if (abstractC0074bl instanceof C1100zk) {
                return AbstractC0074bl.m1074a(0, i, i2, bArr, ((C1100zk) abstractC0074bl).f15589d);
            }
            if (!(abstractC0074bl instanceof C0915uk)) {
                return abstractC0074bl.mo1086G(i, i3).equals(mo1086G(0, i2));
            }
            C0915uk c0915uk = (C0915uk) abstractC0074bl;
            return AbstractC0074bl.m1074a(0, c0915uk.f12847e + i, i2, bArr, c0915uk.f12846d);
        }
        throw new IllegalArgumentException("Ran off end of other: " + i + ", " + i2 + ", " + abstractC0074bl.size());
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: d */
    public final ByteBuffer mo1089d() {
        return ByteBuffer.wrap(this.f15589d).asReadOnlyBuffer();
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: s */
    public final byte mo1090s(int i) {
        return this.f15589d[i];
    }

    @Override // p000.AbstractC0074bl
    public final int size() {
        return this.f15589d.length;
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: y */
    public final void mo1092y(int i, byte[] bArr, int i2, int i3) {
        System.arraycopy(this.f15589d, i, bArr, i2, i3);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: z */
    public final boolean mo1093z(AbstractC0074bl abstractC0074bl) {
        boolean z = abstractC0074bl instanceof C1100zk;
        byte[] bArr = this.f15589d;
        if (z) {
            return Arrays.equals(bArr, ((C1100zk) abstractC0074bl).f15589d);
        }
        return abstractC0074bl instanceof C0915uk ? mo7766J(abstractC0074bl, 0, bArr.length) : abstractC0074bl.mo1093z(this);
    }
}
