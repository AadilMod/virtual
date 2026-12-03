package p000;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;

/* JADX INFO: loaded from: classes.dex */
public final class am1 implements zl1 {

    /* JADX INFO: renamed from: b */
    public static final gj0 f331b = new gj0(1);

    /* JADX INFO: renamed from: a */
    public StringBuilder f332a;

    static {
        new gj0(2);
    }

    @Override // p000.zl1
    /* JADX INFO: renamed from: a */
    public final boolean mo287a(byte[] bArr) {
        String string;
        try {
            string = ((CharsetDecoder) f331b.get()).decode(ByteBuffer.wrap(bArr)).toString();
        } catch (CharacterCodingException unused) {
            string = null;
        }
        if (string == null) {
            return false;
        }
        this.f332a.append(string);
        return true;
    }

    @Override // p000.zl1
    /* JADX INFO: renamed from: b */
    public final mg3 mo288b() {
        String string = this.f332a.toString();
        mg3 mg3Var = new mg3(9);
        mg3Var.f7790b = string;
        return mg3Var;
    }
}
