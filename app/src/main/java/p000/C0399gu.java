package p000;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: gu */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0399gu implements pc2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4692a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ks0 f4693b;

    public /* synthetic */ C0399gu(ks0 ks0Var, int i) {
        this.f4692a = i;
        this.f4693b = ks0Var;
    }

    @Override // p000.pc2
    /* JADX INFO: renamed from: a */
    public final Bundle mo3519a() {
        int i = this.f4692a;
        ks0 ks0Var = this.f4693b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                C0545ku c0545ku = ks0Var.f8043o;
                c0545ku.getClass();
                LinkedHashMap linkedHashMap = c0545ku.f6948b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(c0545ku.f6950d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(c0545ku.f6953g));
                return bundle;
        }
        while (ks0.m4863o(ks0Var.m4864n())) {
        }
        ks0Var.f6916B.m4448d(vb1.ON_STOP);
        return new Bundle();
    }
}
