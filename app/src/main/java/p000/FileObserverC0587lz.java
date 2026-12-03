package p000;

import android.content.Context;
import android.os.FileObserver;
import java.io.File;

/* JADX INFO: renamed from: lz */
/* JADX INFO: loaded from: classes.dex */
public final class FileObserverC0587lz extends FileObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f7561a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileObserverC0587lz(Context context, String str) {
        super(str, 136);
        this.f7561a = context;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        if (str == null || !il2.m4148B(str, ".json", false)) {
            return;
        }
        File file = C0661nz.f8742a;
        C0661nz.m5736m(this.f7561a);
    }
}
