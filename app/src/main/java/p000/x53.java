package p000;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class x53 {

    /* JADX INFO: renamed from: b */
    public static final Set f14255b = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: a */
    public final uy0 f14256a;

    public x53(uy0 uy0Var) {
        this.f14256a = uy0Var;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC0724pg m8476a(u73 u73Var) {
        boolean z = true;
        if (!u73Var.f1907i && !((Boolean) BasePendingResult.f1898j.get()).booleanValue()) {
            z = false;
        }
        u73Var.f1907i = z;
        uy0 uy0Var = this.f14256a;
        az0 az0Var = uy0Var.f13054k;
        az0Var.getClass();
        d63 d63Var = new d63(new k63(u73Var), az0Var.f1059i.get(), uy0Var);
        a73 a73Var = az0Var.f1063m;
        a73Var.sendMessage(a73Var.obtainMessage(4, d63Var));
        return u73Var;
    }
}
