package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class tg2 extends py0 implements j63 {

    /* JADX INFO: renamed from: A */
    public final C0359fr f12375A;

    /* JADX INFO: renamed from: B */
    public final Bundle f12376B;

    /* JADX INFO: renamed from: C */
    public final Integer f12377C;

    /* JADX INFO: renamed from: z */
    public final boolean f12378z;

    public tg2(Context context, Looper looper, C0359fr c0359fr, Bundle bundle, yy0 yy0Var, zy0 zy0Var) {
        super(context, looper, 44, c0359fr, yy0Var, zy0Var, 0);
        this.f12378z = true;
        this.f12375A = c0359fr;
        this.f12376B = bundle;
        this.f12377C = c0359fr.f4173f;
    }

    @Override // p000.AbstractC0679og, p000.InterfaceC0558l6
    /* JADX INFO: renamed from: b */
    public final int mo1503b() {
        return 12451000;
    }

    @Override // p000.AbstractC0679og, p000.InterfaceC0558l6
    /* JADX INFO: renamed from: c */
    public final boolean mo4964c() {
        return this.f12378z;
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: d */
    public final IInterface mo1504d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof l63 ? (l63) iInterfaceQueryLocalInterface : new l63(iBinder, "com.google.android.gms.signin.internal.ISignInService", 1);
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: g */
    public final Bundle mo2194g() {
        C0359fr c0359fr = this.f12375A;
        boolean zEquals = this.f8994c.getPackageName().equals(c0359fr.f4170c);
        Bundle bundle = this.f12376B;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", c0359fr.f4170c);
        }
        return bundle;
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: j */
    public final String mo1506j() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: k */
    public final String mo1507k() {
        return "com.google.android.gms.signin.service.START";
    }
}
