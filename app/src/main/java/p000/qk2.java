package p000;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public final class qk2 extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ rk2 f11034a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk2(rk2 rk2Var, int i) {
        super(i);
        this.f11034a = rk2Var;
    }

    @Override // java.io.ByteArrayOutputStream
    public final String toString() {
        int i = ((ByteArrayOutputStream) this).count;
        if (i > 0) {
            int i2 = i - 1;
            if (((ByteArrayOutputStream) this).buf[i2] == 13) {
                i = i2;
            }
        }
        try {
            return new String(((ByteArrayOutputStream) this).buf, 0, i, this.f11034a.f11582b.name());
        } catch (UnsupportedEncodingException e) {
            C0933v1.m7857d(e);
            return null;
        }
    }
}
