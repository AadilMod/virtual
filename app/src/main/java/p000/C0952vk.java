package p000;

/* JADX INFO: renamed from: vk */
/* JADX INFO: loaded from: classes.dex */
public final class C0952vk extends C0022al {

    /* JADX INFO: renamed from: e */
    public final int f13402e;

    /* JADX INFO: renamed from: f */
    public final int f13403f;

    public C0952vk(byte[] bArr, int i, int i2) {
        super(bArr);
        C0022al.m243d(i, i + i2, bArr.length);
        this.f13402e = i;
        this.f13403f = i2;
    }

    @Override // p000.C0022al
    /* JADX INFO: renamed from: a */
    public final byte mo245a(int i) {
        int i2 = this.f13403f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.f319b[this.f13402e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(hl0.m3740e(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(li2.m5065f("Index > length: ", i, i2, ", "));
    }

    @Override // p000.C0022al
    /* JADX INFO: renamed from: s */
    public final void mo246s(byte[] bArr, int i) {
        System.arraycopy(this.f319b, this.f13402e, bArr, 0, i);
    }

    @Override // p000.C0022al
    public final int size() {
        return this.f13403f;
    }

    @Override // p000.C0022al
    /* JADX INFO: renamed from: t */
    public final int mo247t() {
        return this.f13402e;
    }

    @Override // p000.C0022al
    /* JADX INFO: renamed from: u */
    public final byte mo248u(int i) {
        return this.f319b[this.f13402e + i];
    }
}
