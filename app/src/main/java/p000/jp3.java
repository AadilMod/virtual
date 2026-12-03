package p000;

import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class jp3 {

    /* JADX INFO: renamed from: a */
    public static final Charset f6313a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static boolean m4562a(sy2 sy2Var) {
        for (int i = 0; i < ((List) sy2Var.f12165c).size(); i++) {
            mf3 mf3VarM7376B = sy2Var.m7376B(i);
            if (mf3VarM7376B.f7760d && mf3VarM7376B.f7758b == gf3.f4473c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4563b(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr2[i] != bArr[i]) {
                return false;
            }
        }
        return true;
    }
}
