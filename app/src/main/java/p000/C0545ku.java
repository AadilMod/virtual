package p000;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: ku */
/* JADX INFO: loaded from: classes.dex */
public final class C0545ku {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f6947a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f6948b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f6949c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public final ArrayList f6950d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final transient LinkedHashMap f6951e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f6952f = new LinkedHashMap();

    /* JADX INFO: renamed from: g */
    public final Bundle f6953g = new Bundle();

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ ks0 f6954h;

    public C0545ku(ks0 ks0Var) {
        this.f6954h = ks0Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4866a(int i, int i2, Intent intent) {
        String str = (String) this.f6947a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        C0336f4 c0336f4 = (C0336f4) this.f6951e.get(str);
        if ((c0336f4 != null ? c0336f4.f3756a : null) != null) {
            ArrayList arrayList = this.f6950d;
            if (arrayList.contains(str)) {
                c0336f4.f3756a.mo892g(c0336f4.f3757b.mo1287D(intent, i2));
                arrayList.remove(str);
                return true;
            }
        }
        this.f6952f.remove(str);
        this.f6953g.putParcelable(str, new C0005a4(intent, i2));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m4867b(int i, cy0 cy0Var, Object obj) {
        Bundle bundleExtra;
        int i2;
        ks0 ks0Var = this.f6954h;
        ja2 ja2VarMo1289w = cy0Var.mo1289w(ks0Var, obj);
        if (ja2VarMo1289w != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0516k1(this, i, 1, ja2VarMo1289w));
            return;
        }
        Intent intentMo1288k = cy0Var.mo1288k(ks0Var, obj);
        if (intentMo1288k.getExtras() != null) {
            Bundle extras = intentMo1288k.getExtras();
            extras.getClass();
            if (extras.getClassLoader() == null) {
                intentMo1288k.setExtrasClassLoader(ks0Var.getClassLoader());
            }
        }
        if (intentMo1288k.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentMo1288k.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentMo1288k.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentMo1288k.getAction())) {
            String[] stringArrayExtra = intentMo1288k.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            HashSet hashSet = new HashSet();
            for (int i3 = 0; i3 < stringArrayExtra.length; i3++) {
                if (TextUtils.isEmpty(stringArrayExtra[i3])) {
                    pt1.m6581o(li2.m5071l(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
                    return;
                }
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i3], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i3));
                }
            }
            int size = hashSet.size();
            String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
            if (size > 0) {
                if (size == stringArrayExtra.length) {
                    return;
                }
                int i4 = 0;
                for (int i5 = 0; i5 < stringArrayExtra.length; i5++) {
                    if (!hashSet.contains(Integer.valueOf(i5))) {
                        strArr[i4] = stringArrayExtra[i5];
                        i4++;
                    }
                }
            }
            ks0Var.requestPermissions(stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentMo1288k.getAction())) {
            ks0Var.startActivityForResult(intentMo1288k, i, bundle);
            return;
        }
        u61 u61Var = (u61) intentMo1288k.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            u61Var.getClass();
            i2 = i;
            try {
                ks0Var.startIntentSenderForResult(u61Var.f12670a, i2, u61Var.f12671b, u61Var.f12672c, u61Var.f12673d, 0, bundle);
            } catch (IntentSender.SendIntentException e) {
                e = e;
                new Handler(Looper.getMainLooper()).post(new RunnableC0516k1(this, i2, 2, e));
            }
        } catch (IntentSender.SendIntentException e2) {
            e = e2;
            i2 = i;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C0410h4 m4868c(String str, cy0 cy0Var, InterfaceC0057b4 interfaceC0057b4) {
        m4870e(str);
        this.f6951e.put(str, new C0336f4(interfaceC0057b4, cy0Var));
        LinkedHashMap linkedHashMap = this.f6952f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            interfaceC0057b4.mo892g(obj);
        }
        Bundle bundle = this.f6953g;
        C0005a4 c0005a4 = (C0005a4) yx0.m8969j(bundle, str, C0005a4.class);
        if (c0005a4 != null) {
            bundle.remove(str);
            interfaceC0057b4.mo892g(cy0Var.mo1287D(c0005a4.f52b, c0005a4.f51a));
        }
        return new C0410h4(this, str, cy0Var, 1);
    }

    /* JADX INFO: renamed from: d */
    public final C0410h4 m4869d(final String str, hc1 hc1Var, final cy0 cy0Var, final InterfaceC0057b4 interfaceC0057b4) {
        jc1 jc1VarMo3682i = hc1Var.mo3682i();
        if (jc1VarMo3682i.f6123c.compareTo(wb1.f13811d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(hc1Var);
            wb1 wb1Var = jc1VarMo3682i.f6123c;
            sb.append(" is attempting to register while current state is ");
            sb.append(wb1Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        m4870e(str);
        LinkedHashMap linkedHashMap = this.f6949c;
        C0373g4 c0373g4 = (C0373g4) linkedHashMap.get(str);
        if (c0373g4 == null) {
            c0373g4 = new C0373g4(jc1VarMo3682i);
        }
        cc1 cc1Var = new cc1() { // from class: e4
            @Override // p000.cc1
            /* JADX INFO: renamed from: f */
            public final void mo1375f(hc1 hc1Var2, vb1 vb1Var) {
                C0545ku c0545ku = this.f3325a;
                LinkedHashMap linkedHashMap2 = c0545ku.f6951e;
                vb1 vb1Var2 = vb1.ON_START;
                String str2 = str;
                if (vb1Var2 != vb1Var) {
                    if (vb1.ON_STOP == vb1Var) {
                        linkedHashMap2.remove(str2);
                        return;
                    } else {
                        if (vb1.ON_DESTROY == vb1Var) {
                            c0545ku.m4871f(str2);
                            return;
                        }
                        return;
                    }
                }
                Bundle bundle = c0545ku.f6953g;
                LinkedHashMap linkedHashMap3 = c0545ku.f6952f;
                InterfaceC0057b4 interfaceC0057b5 = interfaceC0057b4;
                cy0 cy0Var2 = cy0Var;
                linkedHashMap2.put(str2, new C0336f4(interfaceC0057b5, cy0Var2));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    interfaceC0057b5.mo892g(obj);
                }
                C0005a4 c0005a4 = (C0005a4) yx0.m8969j(bundle, str2, C0005a4.class);
                if (c0005a4 != null) {
                    bundle.remove(str2);
                    interfaceC0057b5.mo892g(cy0Var2.mo1287D(c0005a4.f52b, c0005a4.f51a));
                }
            }
        };
        c0373g4.f4353a.m4445a(cc1Var);
        c0373g4.f4354b.add(cc1Var);
        linkedHashMap.put(str, c0373g4);
        return new C0410h4(this, str, cy0Var, 0);
    }

    /* JADX INFO: renamed from: e */
    public final void m4870e(String str) {
        LinkedHashMap linkedHashMap = this.f6948b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        C0294e c0294e = new C0294e(3);
        for (Number number : new C0401gw(new f70(c0294e, new C0782r(c0294e, 14), 2))) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.f6947a;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: f */
    public final void m4871f(String str) {
        Integer num;
        if (!this.f6950d.contains(str) && (num = (Integer) this.f6948b.remove(str)) != null) {
            this.f6947a.remove(num);
        }
        this.f6951e.remove(str);
        LinkedHashMap linkedHashMap = this.f6952f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder sbM5073n = li2.m5073n("Dropping pending result for request ", str, ": ");
            sbM5073n.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", sbM5073n.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f6953g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((C0005a4) yx0.m8969j(bundle, str, C0005a4.class)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f6949c;
        C0373g4 c0373g4 = (C0373g4) linkedHashMap2.get(str);
        if (c0373g4 != null) {
            ArrayList arrayList = c0373g4.f4354b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                c0373g4.f4353a.m4450f((cc1) obj);
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
