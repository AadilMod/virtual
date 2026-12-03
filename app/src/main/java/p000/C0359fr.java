package p000;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: fr */
/* JADX INFO: loaded from: classes.dex */
public final class C0359fr {

    /* JADX INFO: renamed from: a */
    public final Set f4168a;

    /* JADX INFO: renamed from: b */
    public final Set f4169b;

    /* JADX INFO: renamed from: c */
    public final String f4170c;

    /* JADX INFO: renamed from: d */
    public final String f4171d;

    /* JADX INFO: renamed from: e */
    public final vg2 f4172e;

    /* JADX INFO: renamed from: f */
    public Integer f4173f;

    public C0359fr(Set set, String str, String str2) {
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f4168a = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f4170c = str;
        this.f4171d = str2;
        this.f4172e = vg2.f13362a;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            throw hl0.m3739d(it);
        }
        this.f4169b = Collections.unmodifiableSet(hashSet);
    }
}
