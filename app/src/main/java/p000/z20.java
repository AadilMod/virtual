package p000;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class z20 extends ya1 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15217a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ s30 f15218b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z20(s30 s30Var, int i) {
        super(0);
        this.f15217a = i;
        this.f15218b = s30Var;
    }

    @Override // p000.tt0
    public final Object invoke() throws IOException {
        switch (this.f15217a) {
            case 0:
                return ((nl0) this.f15218b.f11796p.m4182a()).f8522b;
            default:
                kl0 kl0Var = this.f15218b.f11787a;
                File canonicalFile = ((File) kl0Var.f6837b.invoke()).getCanonicalFile();
                synchronized (kl0.f6835d) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = kl0.f6834c;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new nl0(canonicalFile, (kh2) kl0Var.f6836a.invoke(canonicalFile), new jl0(0, canonicalFile));
        }
    }
}
