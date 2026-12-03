package p000;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: uk */
/* JADX INFO: loaded from: classes.dex */
public final class C0915uk extends AbstractC1063yk {

    /* JADX INFO: renamed from: d */
    public final byte[] f12846d;

    /* JADX INFO: renamed from: e */
    public final int f12847e;

    /* JADX INFO: renamed from: f */
    public final int f12848f;

    public C0915uk(byte[] bArr, int i, int i2) {
        AbstractC0074bl.m1077u(i, i + i2, bArr.length);
        this.f12846d = bArr;
        this.f12847e = i;
        this.f12848f = i2;
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: B */
    public final byte mo1081B(int i) {
        return this.f12846d[this.f12847e + i];
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: D */
    public final AbstractC0044as mo1083D() {
        return AbstractC0044as.m614l(this.f12846d, this.f12847e, this.f12848f, true);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: E */
    public final int mo1084E(int i, int i2, int i3) {
        return z61.m9078b(i, this.f12846d, this.f12847e + i2, i3);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: F */
    public final AbstractC0074bl mo1085F(int i, int i2) {
        int iM1077u = AbstractC0074bl.m1077u(i, i2, this.f12848f);
        if (iM1077u == 0) {
            return AbstractC0074bl.f1327b;
        }
        return new C0915uk(this.f12846d, this.f12847e + i, iM1077u);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: G */
    public final AbstractC0074bl mo1086G(int i, int i2) {
        int iM1077u = AbstractC0074bl.m1077u(i, i2, this.f12848f);
        if (iM1077u == 0) {
            return AbstractC0074bl.f1327b;
        }
        return new C0915uk(this.f12846d, this.f12847e + i, iM1077u);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: I */
    public final void mo1088I(oe3 oe3Var) {
        oe3Var.mo2367E(this.f12846d, this.f12847e, this.f12848f);
    }

    @Override // p000.AbstractC1063yk
    /* JADX INFO: renamed from: J */
    public final boolean mo7766J(AbstractC0074bl abstractC0074bl, int i, int i2) {
        if (i2 > abstractC0074bl.size()) {
            xv2.m8659b(i2, this.f12848f);
            return false;
        }
        int i3 = i + i2;
        if (i3 > abstractC0074bl.size()) {
            throw new IllegalArgumentException("Ran off end of other: " + i + ", " + i2 + ", " + abstractC0074bl.size());
        }
        boolean z = abstractC0074bl instanceof C1100zk;
        byte[] bArr = this.f12846d;
        int i4 = this.f12847e;
        if (z) {
            return AbstractC0074bl.m1074a(i4, i, i2, bArr, ((C1100zk) abstractC0074bl).f15589d);
        }
        if (!(abstractC0074bl instanceof C0915uk)) {
            return abstractC0074bl.mo1086G(i, i3).equals(mo1086G(i4, i2 + i4));
        }
        C0915uk c0915uk = (C0915uk) abstractC0074bl;
        return AbstractC0074bl.m1074a(i4, c0915uk.f12847e + i, i2, bArr, c0915uk.f12846d);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: d */
    public final ByteBuffer mo1089d() {
        return ByteBuffer.wrap(this.f12846d, this.f12847e, this.f12848f).asReadOnlyBuffer();
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: s */
    public final byte mo1090s(int i) {
        AbstractC0074bl.m1076t(i, this.f12848f);
        return this.f12846d[this.f12847e + i];
    }

    @Override // p000.AbstractC0074bl
    public final int size() {
        return this.f12848f;
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: y */
    public final void mo1092y(int i, byte[] bArr, int i2, int i3) {
        System.arraycopy(this.f12846d, this.f12847e + i, bArr, i2, i3);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: z */
    public final boolean mo1093z(AbstractC0074bl abstractC0074bl) {
        return ((abstractC0074bl instanceof C1100zk) || (abstractC0074bl instanceof C0915uk)) ? mo7766J(abstractC0074bl, 0, this.f12848f) : abstractC0074bl.mo1093z(this);
    }
}
