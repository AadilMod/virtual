package p000;

/* JADX INFO: loaded from: classes.dex */
public final class al3 extends AbstractC0081bs {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f329d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ al3(byte[] bArr, int i, int i2) {
        super(bArr, i);
        this.f329d = i2;
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: A */
    public final int[] mo277A(int[] iArr, int i) {
        switch (this.f329d) {
            case 0:
                int length = iArr.length;
                if (length != 3) {
                    p41.m6410j("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(length * 32)});
                    return null;
                }
                int[] iArr2 = new int[16];
                int[] iArr3 = (int[]) this.f1421c;
                int[] iArr4 = zk3.f15594a;
                int length2 = iArr4.length;
                System.arraycopy(iArr4, 0, iArr2, 0, length2);
                System.arraycopy(iArr3, 0, iArr2, length2, 8);
                iArr2[12] = i;
                System.arraycopy(iArr, 0, iArr2, 13, 3);
                return iArr2;
            default:
                int length3 = iArr.length;
                if (length3 != 6) {
                    p41.m6410j("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(length3 * 32)});
                    return null;
                }
                int[] iArr5 = new int[16];
                int[] iArrM9221d = zk3.m9221d((int[]) this.f1421c, iArr);
                int[] iArr6 = zk3.f15594a;
                int length4 = iArr6.length;
                System.arraycopy(iArr6, 0, iArr5, 0, length4);
                System.arraycopy(iArrM9221d, 0, iArr5, length4, 8);
                iArr5[12] = i;
                iArr5[13] = 0;
                iArr5[14] = iArr[4];
                iArr5[15] = iArr[5];
                return iArr5;
        }
    }

    @Override // p000.AbstractC0081bs
    /* JADX INFO: renamed from: z */
    public final int mo278z() {
        switch (this.f329d) {
            case 0:
                return 12;
            default:
                return 24;
        }
    }
}
