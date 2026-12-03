package p000;

import android.widget.TextView;
import com.aadil.virtual.ui.activities.imageview.ImageViewActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class u31 extends zz2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ImageViewActivity f12629a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f12630b;

    public u31(ImageViewActivity imageViewActivity, ArrayList arrayList) {
        this.f12629a = imageViewActivity;
        this.f12630b = arrayList;
    }

    @Override // p000.zz2
    /* JADX INFO: renamed from: c */
    public final void mo7621c(int i) {
        if2 if2Var = this.f12629a.f1817G;
        if (if2Var == null) {
            mb1.m5284A("binding");
            throw null;
        }
        ((TextView) if2Var.f5508d).setText((i + 1) + " / " + this.f12630b.size());
    }
}
