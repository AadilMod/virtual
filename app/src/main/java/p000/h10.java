package p000;

import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
public final class h10 extends ag0 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f4775e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h10(zf0 zf0Var, int i) {
        super(zf0Var);
        this.f4775e = i;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: q */
    public void mo199q() {
        switch (this.f4775e) {
            case 0:
                zf0 zf0Var = this.f265b;
                zf0Var.f15456u = null;
                CheckableImageButton checkableImageButton = zf0Var.f15448m;
                checkableImageButton.setOnLongClickListener(null);
                iw2.m4234F(checkableImageButton, null);
                break;
        }
    }
}
