package p000;

import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class jl0 extends ya1 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6249a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Serializable f6250b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jl0(int i, Serializable serializable) {
        super(0);
        this.f6249a = i;
        this.f6250b = serializable;
    }

    @Override // p000.tt0
    public final Object invoke() {
        switch (this.f6249a) {
            case 0:
                Object obj = kl0.f6835d;
                File file = (File) this.f6250b;
                synchronized (obj) {
                    kl0.f6834c.remove(file.getAbsolutePath());
                }
                return fu2.f4218a;
            default:
                File file2 = (File) ((yy1) this.f6250b).invoke();
                String name = file2.getName();
                name.getClass();
                int iM261P = al2.m261P(name, '.', 0, 6);
                if (!(iM261P != -1 ? name.substring(iM261P + 1, name.length()) : "").equals("preferences_pb")) {
                    pt1.m6573e(file2, " does not match required extension for Preferences file: preferences_pb", "File extension for file: ");
                    return null;
                }
                File absoluteFile = file2.getAbsoluteFile();
                absoluteFile.getClass();
                return absoluteFile;
        }
    }
}
