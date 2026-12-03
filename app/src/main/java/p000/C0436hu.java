package p000;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: hu */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0436hu implements nu1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5225a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ks0 f5226b;

    public /* synthetic */ C0436hu(ks0 ks0Var, int i) {
        this.f5225a = i;
        this.f5226b = ks0Var;
    }

    @Override // p000.nu1
    /* JADX INFO: renamed from: a */
    public final void mo3882a(AbstractActivityC0619mu abstractActivityC0619mu) {
        int i = this.f5225a;
        ks0 ks0Var = this.f5226b;
        switch (i) {
            case 0:
                abstractActivityC0619mu.getClass();
                Bundle bundleM2839l = ((ev1) ks0Var.f8038d.f3683c).m2839l("android:support:activity-result");
                if (bundleM2839l != null) {
                    C0545ku c0545ku = ks0Var.f8043o;
                    LinkedHashMap linkedHashMap = c0545ku.f6948b;
                    LinkedHashMap linkedHashMap2 = c0545ku.f6947a;
                    Bundle bundle = c0545ku.f6953g;
                    ArrayList<Integer> integerArrayList = bundleM2839l.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleM2839l.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList == null || integerArrayList == null) {
                        return;
                    }
                    ArrayList<String> stringArrayList2 = bundleM2839l.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                    if (stringArrayList2 != null) {
                        c0545ku.f6950d.addAll(stringArrayList2);
                    }
                    Bundle bundle2 = bundleM2839l.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                    if (bundle2 != null) {
                        bundle.putAll(bundle2);
                    }
                    int size = stringArrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        String str = stringArrayList.get(i2);
                        if (linkedHashMap.containsKey(str)) {
                            Integer num = (Integer) linkedHashMap.remove(str);
                            if (bundle.containsKey(str)) {
                                continue;
                            } else {
                                if (linkedHashMap2 instanceof ga1) {
                                    lt2.m5155M(linkedHashMap2, "kotlin.collections.MutableMap");
                                    throw null;
                                }
                                linkedHashMap2.remove(num);
                            }
                        }
                        Integer num2 = integerArrayList.get(i2);
                        num2.getClass();
                        int iIntValue = num2.intValue();
                        String str2 = stringArrayList.get(i2);
                        str2.getClass();
                        String str3 = str2;
                        linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                        c0545ku.f6948b.put(str3, Integer.valueOf(iIntValue));
                    }
                    return;
                }
                return;
            default:
                js0 js0Var = (js0) ks0Var.f6915A.f8105b;
                js0Var.f6392p.m696b(js0Var, js0Var, null);
                return;
        }
    }
}
