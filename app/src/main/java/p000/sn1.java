package p000;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface sn1 {
    /* JADX INFO: renamed from: d */
    default void mo6868d(dg1 dg1Var, List list, List list2) {
        boolean z = false;
        boolean z2 = list != null && list.size() == dg1Var.f2994b.size();
        y31 y31Var = dg1Var.f2994b;
        y31 y31Var2 = dg1Var.f2995c;
        wx0.m8381e(y31Var.size(), "Incorrect number of required labels provided. Expected: %s", z2);
        if (list2 != null && list2.size() == y31Var2.size()) {
            z = true;
        }
        wx0.m8381e(y31Var2.size(), "Incorrect number of optional labels provided. Expected: %s", z);
    }

    /* JADX INFO: renamed from: j */
    default void mo6869j(dg1 dg1Var, long j, List list, List list2) {
        boolean z = false;
        boolean z2 = list != null && list.size() == dg1Var.f2994b.size();
        y31 y31Var = dg1Var.f2994b;
        y31 y31Var2 = dg1Var.f2995c;
        wx0.m8381e(y31Var.size(), "Incorrect number of required labels provided. Expected: %s", z2);
        if (list2 != null && list2.size() == y31Var2.size()) {
            z = true;
        }
        wx0.m8381e(y31Var2.size(), "Incorrect number of optional labels provided. Expected: %s", z);
    }
}
