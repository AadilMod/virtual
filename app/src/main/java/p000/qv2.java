package p000;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class qv2 implements eo1 {

    /* JADX INFO: renamed from: b */
    public static final Set f11184b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* JADX INFO: renamed from: a */
    public final pv2 f11185a;

    public qv2(pv2 pv2Var) {
        this.f11185a = pv2Var;
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: a */
    public final boolean mo2180a(Object obj) {
        return f11184b.contains(((Uri) obj).getScheme());
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: b */
    public final do1 mo2181b(Object obj, int i, int i2, xu1 xu1Var) {
        h20 c0454ib;
        Uri uri = (Uri) obj;
        xs1 xs1Var = new xs1(uri);
        pv2 pv2Var = this.f11185a;
        switch (pv2Var.f10528a) {
            case 0:
                c0454ib = new C0454ib(pv2Var.f10529b, uri, pv2Var.f10530c, 0);
                break;
            case 1:
                c0454ib = new C0454ib(pv2Var.f10529b, uri, pv2Var.f10530c, 1);
                break;
            default:
                c0454ib = new pk2(pv2Var.f10529b, uri, pv2Var.f10530c);
                break;
        }
        return new do1(xs1Var, c0454ib);
    }
}
