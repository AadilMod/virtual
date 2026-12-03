package p000;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class r73 extends py0 {

    /* JADX INFO: renamed from: z */
    public final GoogleSignInOptions f11395z;

    public r73(Context context, Looper looper, C0359fr c0359fr, GoogleSignInOptions googleSignInOptions, yy0 yy0Var, zy0 zy0Var) {
        j01 j01Var;
        super(context, looper, 91, c0359fr, yy0Var, zy0Var, 0);
        Set<Scope> set = c0359fr.f4169b;
        if (googleSignInOptions != null) {
            j01Var = new j01();
            j01Var.f5915a = new HashSet();
            j01Var.f5922h = new HashMap();
            j01Var.f5915a = new HashSet(googleSignInOptions.f1862b);
            j01Var.f5916b = googleSignInOptions.f1865e;
            j01Var.f5917c = googleSignInOptions.f1866f;
            j01Var.f5918d = googleSignInOptions.f1864d;
            j01Var.f5919e = googleSignInOptions.f1867m;
            j01Var.f5920f = googleSignInOptions.f1863c;
            j01Var.f5921g = googleSignInOptions.f1868n;
            j01Var.f5922h = GoogleSignInOptions.m1498d(googleSignInOptions.f1869o);
            j01Var.f5923i = googleSignInOptions.f1870p;
        } else {
            j01Var = new j01();
            j01Var.f5915a = new HashSet();
            j01Var.f5922h = new HashMap();
        }
        j01Var.f5923i = k73.m4700a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = j01Var.f5915a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = j01Var.f5915a;
        if (hashSet2.contains(GoogleSignInOptions.f1859t)) {
            Scope scope2 = GoogleSignInOptions.f1858s;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (j01Var.f5918d && (j01Var.f5920f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.f1857r);
        }
        this.f11395z = new GoogleSignInOptions(3, new ArrayList(hashSet2), j01Var.f5920f, j01Var.f5918d, j01Var.f5916b, j01Var.f5917c, j01Var.f5919e, j01Var.f5921g, j01Var.f5922h, j01Var.f5923i);
    }

    @Override // p000.AbstractC0679og, p000.InterfaceC0558l6
    /* JADX INFO: renamed from: b */
    public final int mo1503b() {
        return 12451000;
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: d */
    public final IInterface mo1504d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof x73 ? (x73) iInterfaceQueryLocalInterface : new x73(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", 2);
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: j */
    public final String mo1506j() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // p000.AbstractC0679og
    /* JADX INFO: renamed from: k */
    public final String mo1507k() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
