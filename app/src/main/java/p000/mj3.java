package p000;

/* JADX INFO: loaded from: classes.dex */
public final class mj3 extends pj3 {

    /* JADX INFO: renamed from: d */
    public final int f7883d;

    /* JADX INFO: renamed from: e */
    public final int f7884e;

    public mj3(byte[] bArr, int i, int i2) {
        super(bArr);
        pj3.m6497v(i, i + i2, bArr.length);
        this.f7883d = i;
        this.f7884e = i2;
    }

    @Override // p000.pj3
    /* JADX INFO: renamed from: a */
    public final byte mo5371a(int i) {
        int i2 = this.f7884e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.f10362b[this.f7883d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(hl0.m3740e(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(li2.m5065f("Index > length: ", i, i2, ", "));
    }

    @Override // p000.pj3
    /* JADX INFO: renamed from: d */
    public final byte mo5372d(int i) {
        return this.f10362b[this.f7883d + i];
    }

    @Override // p000.pj3
    /* JADX INFO: renamed from: q */
    public final int mo5373q() {
        return this.f7883d;
    }

    @Override // p000.pj3
    /* JADX INFO: renamed from: s */
    public final int mo5374s() {
        return this.f7884e;
    }

    @Override // p000.pj3
    /* JADX INFO: renamed from: t */
    public final void mo5375t(byte[] bArr, int i) {
        System.arraycopy(this.f10362b, this.f7883d, bArr, 0, i);
    }
}
