package p000;

import android.content.SharedPreferences;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.File;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: mo */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0613mo implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7941a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7942b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7943c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f7944d;

    public /* synthetic */ C0613mo(a21 a21Var, String str, String str2, zy1 zy1Var) {
        this.f7941a = 2;
        this.f7943c = str;
        this.f7942b = str2;
        this.f7944d = zy1Var;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        String message;
        Object obj2;
        FirebaseMessaging firebaseMessaging;
        int i = 1;
        switch (this.f7941a) {
            case 0:
                C0650no c0650no = (C0650no) this.f7942b;
                String str = (String) this.f7943c;
                C0695oo c0695oo = (C0695oo) this.f7944d;
                f92 f92Var = (f92) obj;
                int i2 = c0650no.f8601g0 - 1;
                if (i2 < 0) {
                    i2 = 0;
                }
                c0650no.f8601g0 = i2;
                C0732po.INSTANCE.getClass();
                if (mb1.m5298b(str, C0732po.m6528b())) {
                    Iterator it = C0732po.m6527a().iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                        } else if (((C0695oo) it.next()) != c0695oo) {
                            i3++;
                        }
                    }
                    if (i3 >= 0) {
                        C0732po.INSTANCE.getClass();
                        C0732po.m6527a().remove(i3);
                        if (c0650no.f8599e0 != null) {
                            c0650no.f8600f0.f11826a.m7421e(i3, 1);
                        }
                    }
                    Object obj3 = f92Var.f3848a;
                    Throwable thM3010a = f92.m3010a(obj3);
                    if (thM3010a == null) {
                        List list = (List) obj3;
                        if (list.isEmpty()) {
                            c0650no.m5657W(new C0695oo(12, "Sorry, I didn't get that. Could you say it another way?", false));
                        } else {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                c0650no.m5657W(new C0695oo(12, (String) it2.next(), false));
                            }
                        }
                    } else {
                        File file = C0661nz.f8742a;
                        String strConcat = "Assistant request failed: ".concat(thM3010a.getClass().getSimpleName());
                        File file2 = C0661nz.f8742a;
                        if (file2 != null) {
                            C0661nz.m5721S(file2, "CHAT", strConcat, thM3010a);
                        }
                        C0466io c0466io = thM3010a instanceof C0466io ? (C0466io) thM3010a : null;
                        if (c0466io == null || (message = c0466io.getMessage()) == null) {
                            message = "Sorry, I couldn't reach the assistant. Please check your connection and try again.";
                        }
                        c0650no.m5657W(new C0695oo(12, message, false));
                    }
                    c0650no.m5661a0();
                }
                return fu2.f4218a;
            case 1:
                o51 o51Var = (o51) this.f7942b;
                s80 s80Var = (s80) this.f7943c;
                d80 d80Var = (d80) this.f7944d;
                o51Var.m5800w();
                String strM7226Z = s80Var.m7226Z("update", d80Var.m2196b(), (String) obj);
                if (strM7226Z == null) {
                    strM7226Z = d80Var.m2195a() + " updated";
                }
                s80Var.m7228d0(strM7226Z);
                s80Var.m7225Y();
                return fu2.f4218a;
            case 2:
                String str2 = (String) this.f7943c;
                String str3 = (String) this.f7942b;
                zy1 zy1Var = (zy1) this.f7944d;
                mp1 mp1Var = (mp1) obj;
                zy1 zy1Var2 = a21.f24c;
                zy1 zy1Var3 = a21.f25d;
                String str4 = "";
                if (((String) zx0.m9294k(mp1Var, zy1Var3, "")).equals(str2)) {
                    zy1 zy1VarM44c = a21.m44c(mp1Var, str2);
                    if (zy1VarM44c != null && !zy1VarM44c.f15782a.equals(str3)) {
                        a21.m45d(mp1Var, str2);
                        HashSet hashSet = new HashSet((Collection) zx0.m9294k(mp1Var, zy1Var, new HashSet()));
                        hashSet.add(str2);
                        mp1Var.m5408d(zy1Var, hashSet);
                    }
                    return null;
                }
                long jLongValue = ((Long) zx0.m9294k(mp1Var, zy1Var2, 0L)).longValue();
                if (jLongValue + 1 == 30) {
                    long jLongValue2 = ((Long) zx0.m9294k(mp1Var, zy1Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str5 = null;
                    for (Map.Entry entry : mp1Var.m5405a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str6 : set) {
                                if (str5 == null || str5.compareTo(str6) > 0) {
                                    str5 = str6;
                                    str4 = ((zy1) entry.getKey()).f15782a;
                                    hashSet2 = set;
                                }
                            }
                        }
                    }
                    obj2 = null;
                    HashSet hashSet3 = new HashSet(hashSet2);
                    hashSet3.remove(str5);
                    str4.getClass();
                    mp1Var.m5408d(new zy1(str4), hashSet3);
                    jLongValue = jLongValue2 - 1;
                    mp1Var.m5408d(zy1Var2, Long.valueOf(jLongValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) zx0.m9294k(mp1Var, zy1Var, new HashSet()));
                hashSet4.add(str2);
                mp1Var.m5408d(zy1Var, hashSet4);
                mp1Var.m5408d(zy1Var2, Long.valueOf(jLongValue + 1));
                mp1Var.m5408d(zy1Var3, str2);
                return obj2;
            case 3:
                SharedPreferences sharedPreferences = (SharedPreferences) this.f7942b;
                String str7 = (String) this.f7943c;
                String str8 = (String) this.f7944d;
                sharedPreferences.edit().putString("tier", str7).apply();
                synchronized (FirebaseMessaging.class) {
                    firebaseMessaging = FirebaseMessaging.getInstance(hm0.m3758e());
                }
                firebaseMessaging.getClass();
                firebaseMessaging.f2467i.onSuccessTask(new sn0(str8, i)).addOnFailureListener(new sn0(str8, 8));
                return fu2.f4218a;
            default:
                o51 o51Var2 = (o51) this.f7942b;
                qm2 qm2Var = (qm2) this.f7943c;
                ks0 ks0Var = (ks0) this.f7944d;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                fu2 fu2Var = fu2.f4218a;
                o51Var2.m5800w();
                if (qm2Var.f11049e0 != null) {
                    ae0.m158j(ks0Var, zBooleanValue ? "check_circle" : "error_outline", zBooleanValue ? "Request sent" : "Couldn't send the request", zBooleanValue ? "Your reset request is waiting for approval. VIP moves to this device once it is approved." : "Check your internet connection and try again.", null, null, null, "Close", null, null, null, 16240);
                }
                return fu2Var;
        }
    }

    public /* synthetic */ C0613mo(Object obj, Object obj2, Object obj3, int i) {
        this.f7941a = i;
        this.f7942b = obj;
        this.f7943c = obj2;
        this.f7944d = obj3;
    }
}
