package p000;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ts0 implements pc2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12515a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f12516b;

    public /* synthetic */ ts0(Object obj, int i) {
        this.f12515a = i;
        this.f12516b = obj;
    }

    @Override // p000.pc2
    /* JADX INFO: renamed from: a */
    public final Bundle mo3519a() {
        wv1[] wv1VarArr;
        int i = this.f12515a;
        Object obj = this.f12516b;
        switch (i) {
            case 0:
                return ((at0) obj).m687T();
            default:
                ry0 ry0Var = (ry0) obj;
                for (Map.Entry entry : ui1.m7725V((LinkedHashMap) ry0Var.f11745e).entrySet()) {
                    ry0Var.m7148g(((rj2) entry.getValue()).m7037D(), (String) entry.getKey());
                }
                for (Map.Entry entry2 : ui1.m7725V((LinkedHashMap) ry0Var.f11743c).entrySet()) {
                    ry0Var.m7148g(((pc2) entry2.getValue()).mo3519a(), (String) entry2.getKey());
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) ry0Var.f11742b;
                if (linkedHashMap.isEmpty()) {
                    wv1VarArr = new wv1[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        arrayList.add(new wv1((String) entry3.getKey(), entry3.getValue()));
                    }
                    wv1VarArr = (wv1[]) arrayList.toArray(new wv1[0]);
                }
                return zx0.m9288a((wv1[]) Arrays.copyOf(wv1VarArr, wv1VarArr.length));
        }
    }
}
