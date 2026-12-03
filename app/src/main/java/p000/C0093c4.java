package p000;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: c4 */
/* JADX INFO: loaded from: classes.dex */
public final class C0093c4 extends cy0 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ int f1563A;

    public /* synthetic */ C0093c4(int i) {
        this.f1563A = i;
    }

    @Override // p000.cy0
    /* JADX INFO: renamed from: D */
    public final Object mo1287D(Intent intent, int i) {
        boolean z = false;
        switch (this.f1563A) {
            case 0:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 1:
                if (i == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i2 : intArrayExtra) {
                            arrayList.add(Boolean.valueOf(i2 == 0));
                        }
                        ArrayList arrayListM3315Y = AbstractC0380gb.m3315Y(stringArrayExtra);
                        Iterator it = arrayListM3315Y.iterator();
                        Iterator it2 = arrayList.iterator();
                        ArrayList arrayList2 = new ArrayList(Math.min(AbstractC0699os.m6302H(arrayListM3315Y, 10), AbstractC0699os.m6302H(arrayList, 10)));
                        while (it.hasNext() && it2.hasNext()) {
                            arrayList2.add(new wv1(it.next(), it2.next()));
                        }
                        return ui1.m7724U(arrayList2);
                    }
                }
                return if0.f5496a;
            case 2:
                if (intent == null || i != -1) {
                    return Boolean.FALSE;
                }
                int[] intArrayExtra2 = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra2 != null) {
                    for (int i3 : intArrayExtra2) {
                        if (i3 == 0) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 3:
                return new C0005a4(intent, i);
            default:
                return new C0005a4(intent, i);
        }
    }

    @Override // p000.cy0
    /* JADX INFO: renamed from: k */
    public final Intent mo1288k(ks0 ks0Var, Object obj) {
        Bundle bundleExtra;
        switch (this.f1563A) {
            case 0:
                Uri uri = (Uri) obj;
                Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                if (Build.VERSION.SDK_INT >= 26 && uri != null) {
                    intent.putExtra("android.provider.extra.INITIAL_URI", uri);
                }
                return intent;
            case 1:
                String[] strArr = (String[]) obj;
                strArr.getClass();
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
                intentPutExtra.getClass();
                return intentPutExtra;
            case 2:
                String str = (String) obj;
                str.getClass();
                Intent intentPutExtra2 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{str});
                intentPutExtra2.getClass();
                return intentPutExtra2;
            case 3:
                Intent intent2 = (Intent) obj;
                intent2.getClass();
                return intent2;
            default:
                u61 u61Var = (u61) obj;
                Intent intent3 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent4 = u61Var.f12671b;
                if (intent4 != null && (bundleExtra = intent4.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent3.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent4.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent4.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        u61Var = new u61(u61Var.f12670a, null, u61Var.f12672c, u61Var.f12673d);
                    }
                }
                intent3.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", u61Var);
                if (at0.m668F(2)) {
                    intent3.toString();
                }
                return intent3;
        }
    }

    @Override // p000.cy0
    /* JADX INFO: renamed from: w */
    public ja2 mo1289w(ks0 ks0Var, Object obj) {
        int i = 4;
        switch (this.f1563A) {
            case 0:
                return null;
            case 1:
                String[] strArr = (String[]) obj;
                strArr.getClass();
                if (strArr.length == 0) {
                    return new ja2(if0.f5496a, i);
                }
                for (String str : strArr) {
                    if (by0.m1242g(ks0Var, str) != 0) {
                        return null;
                    }
                }
                int iM7721R = ui1.m7721R(strArr.length);
                if (iM7721R < 16) {
                    iM7721R = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM7721R);
                for (String str2 : strArr) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new ja2(linkedHashMap, i);
            case 2:
                String str3 = (String) obj;
                str3.getClass();
                if (by0.m1242g(ks0Var, str3) == 0) {
                    return new ja2(Boolean.TRUE, i);
                }
                return null;
            default:
                return super.mo1289w(ks0Var, obj);
        }
    }
}
