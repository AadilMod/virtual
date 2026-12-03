package p000;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class hh0 implements yi0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4979a;

    /* JADX INFO: renamed from: b */
    public final f12 f4980b;

    public /* synthetic */ hh0(f12 f12Var, int i) {
        this.f4979a = i;
        this.f4980b = f12Var;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f4979a;
        f12 f12Var = this.f4980b;
        switch (i) {
            case 0:
                String packageName = ((Context) f12Var.get()).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                C0933v1.m7865l("Cannot return null from a non-@Nullable @Provides method");
                return null;
            default:
                return new qd2(Integer.valueOf(qd2.f10875d).intValue(), (Context) f12Var.get(), "com.google.android.datatransport.events");
        }
    }
}
