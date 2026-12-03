package p000;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: renamed from: p5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0713p5 implements na1 {

    /* JADX INFO: renamed from: b */
    public final int f10149b;

    /* JADX INFO: renamed from: c */
    public final na1 f10150c;

    public C0713p5(int i, na1 na1Var) {
        this.f10149b = i;
        this.f10150c = na1Var;
    }

    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        this.f10150c.mo1286b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f10149b).array());
    }

    @Override // p000.na1
    public final boolean equals(Object obj) {
        if (!(obj instanceof C0713p5)) {
            return false;
        }
        C0713p5 c0713p5 = (C0713p5) obj;
        return this.f10149b == c0713p5.f10149b && this.f10150c.equals(c0713p5.f10150c);
    }

    @Override // p000.na1
    public final int hashCode() {
        return iw2.m4274y(this.f10149b, this.f10150c);
    }
}
