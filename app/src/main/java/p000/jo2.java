package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class jo2 extends View {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewGroup f6292a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ lo2 f6293b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo2(lo2 lo2Var, Context context, ViewGroup viewGroup) {
        super(context);
        this.f6293b = lo2Var;
        this.f6292a = viewGroup;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        lo2 lo2Var = this.f6293b;
        ArrayList arrayList = lo2Var.f7375b;
        Drawable background = this.f6292a.getBackground();
        int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        if (lo2Var.f7378e != color) {
            lo2Var.f7378e = color;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((j02) arrayList.get(size)).m4328b(color);
            }
        }
    }
}
