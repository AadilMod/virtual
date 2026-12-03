package p000;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class uv2 implements eo1 {

    /* JADX INFO: renamed from: b */
    public static final Set f13013b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a */
    public final eo1 f13014a;

    public uv2(eo1 eo1Var) {
        this.f13014a = eo1Var;
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: a */
    public final boolean mo2180a(Object obj) {
        return f13013b.contains(((Uri) obj).getScheme());
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: b */
    public final do1 mo2181b(Object obj, int i, int i2, xu1 xu1Var) {
        return this.f13014a.mo2181b(new ly0(((Uri) obj).toString(), r11.f11324a), i, i2, xu1Var);
    }
}
