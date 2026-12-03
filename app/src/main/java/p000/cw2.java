package p000;

import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public final class cw2 extends aw2 {

    /* JADX INFO: renamed from: k */
    public static final Method f2743k;

    static {
        Method method;
        try {
            method = String.class.getMethod("encodedLength", Charset.class);
        } catch (ReflectiveOperationException unused) {
            method = null;
        }
        f2743k = method;
    }

    @Override // p000.e20
    /* JADX INFO: renamed from: r */
    public final int mo2055r(String str) {
        try {
            return ((Integer) f2743k.invoke(str, StandardCharsets.UTF_8)).intValue();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }
}
