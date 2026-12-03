package p000;

import java.nio.charset.Charset;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class l71 {

    /* JADX INFO: renamed from: a */
    public static final Charset f7095a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b */
    public static final C0531kg f7096b = fn1.f4070e;

    /* JADX INFO: renamed from: a */
    public static dn1 m4984a(String str, k71 k71Var) {
        boolean z = false;
        if (!str.isEmpty() && str.charAt(0) == ':') {
            z = true;
        }
        BitSet bitSet = cn1.f1766d;
        return new dn1(str, z, k71Var);
    }
}
