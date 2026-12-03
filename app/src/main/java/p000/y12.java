package p000;

import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class y12 implements eo1 {

    /* JADX INFO: renamed from: a */
    public final Context f14678a;

    /* JADX INFO: renamed from: b */
    public final eo1 f14679b;

    /* JADX INFO: renamed from: c */
    public final eo1 f14680c;

    /* JADX INFO: renamed from: d */
    public final Class f14681d;

    public y12(Context context, eo1 eo1Var, eo1 eo1Var2, Class cls) {
        this.f14678a = context.getApplicationContext();
        this.f14679b = eo1Var;
        this.f14680c = eo1Var2;
        this.f14681d = cls;
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: a */
    public final boolean mo2180a(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && do0.m2316x((Uri) obj);
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: b */
    public final do1 mo2181b(Object obj, int i, int i2, xu1 xu1Var) {
        Uri uri = (Uri) obj;
        return new do1(new xs1(uri), new x12(this.f14678a, this.f14679b, this.f14680c, uri, i, i2, xu1Var, this.f14681d));
    }
}
