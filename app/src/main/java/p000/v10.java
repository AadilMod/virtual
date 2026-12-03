package p000;

import android.app.Application;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v10 implements c12 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13080a;

    /* JADX INFO: renamed from: b */
    public final z10 f13081b;

    public /* synthetic */ v10(z10 z10Var, int i) {
        this.f13080a = i;
        this.f13081b = z10Var;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f13080a;
        z10 z10Var = this.f13081b;
        switch (i) {
            case 0:
                fk0 fk0Var = (fk0) ((c12) z10Var.f15203b).get();
                if (fk0Var != null) {
                    return fk0Var;
                }
                C0933v1.m7865l("Cannot return null from a non-@Nullable component method");
                return null;
            case 1:
                C0107ci c0107ci = (C0107ci) ((c12) z10Var.f15204c).get();
                if (c0107ci != null) {
                    return c0107ci;
                }
                C0933v1.m7865l("Cannot return null from a non-@Nullable component method");
                return null;
            case 2:
                LinkedHashMap linkedHashMap = new LinkedHashMap(11);
                linkedHashMap.put("IMAGE_ONLY_PORTRAIT", (n51) z10Var.f15205d);
                linkedHashMap.put("IMAGE_ONLY_LANDSCAPE", (n51) z10Var.f15206e);
                linkedHashMap.put("MODAL_LANDSCAPE", (n51) z10Var.f15207f);
                linkedHashMap.put("MODAL_PORTRAIT", (n51) z10Var.f15208g);
                linkedHashMap.put("CARD_LANDSCAPE", (n51) z10Var.f15209h);
                linkedHashMap.put("CARD_PORTRAIT", (n51) z10Var.f15210i);
                linkedHashMap.put("BANNER_PORTRAIT", (n51) z10Var.f15211j);
                linkedHashMap.put("BANNER_LANDSCAPE", (n51) z10Var.f15212k);
                Map mapUnmodifiableMap = linkedHashMap.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(linkedHashMap);
                if (mapUnmodifiableMap != null) {
                    return mapUnmodifiableMap;
                }
                C0933v1.m7865l("Cannot return null from a non-@Nullable component method");
                return null;
            default:
                Application application = (Application) ((c12) z10Var.f15202a).get();
                if (application != null) {
                    return application;
                }
                C0933v1.m7865l("Cannot return null from a non-@Nullable component method");
                return null;
        }
    }
}
