package p000;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ws2 {

    /* JADX INFO: renamed from: b */
    public final View f14035b;

    /* JADX INFO: renamed from: a */
    public final HashMap f14034a = new HashMap();

    /* JADX INFO: renamed from: c */
    public final ArrayList f14036c = new ArrayList();

    public ws2(View view) {
        this.f14035b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ws2)) {
            return false;
        }
        ws2 ws2Var = (ws2) obj;
        return this.f14035b == ws2Var.f14035b && this.f14034a.equals(ws2Var.f14034a);
    }

    public final int hashCode() {
        return this.f14034a.hashCode() + (this.f14035b.hashCode() * 31);
    }

    public final String toString() {
        String strConcat = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f14035b + "\n").concat("    values:");
        HashMap map = this.f14034a;
        for (String str : map.keySet()) {
            strConcat = strConcat + "    " + str + ": " + map.get(str) + "\n";
        }
        return strConcat;
    }
}
