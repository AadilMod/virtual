package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.aadil.virtual.R;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import com.jsibbold.zoomage.ZoomageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class vv0 extends s42 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f13557c = 1;

    /* JADX INFO: renamed from: d */
    public final List f13558d;

    public vv0(List list) {
        list.getClass();
        this.f13558d = list;
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: a */
    public final int mo3434a() {
        switch (this.f13557c) {
            case 0:
                return this.f13558d.size();
            default:
                return ((ArrayList) this.f13558d).size();
        }
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: c */
    public final void mo3436c(q52 q52Var, int i) {
        int i2 = this.f13557c;
        List list = this.f13558d;
        switch (i2) {
            case 0:
                tv0 tv0Var = (tv0) q52Var;
                tv0Var.f12536t.setOnClickListener(new ViewOnClickListenerC0576lo(5, this, tv0Var));
                tv0Var.f12538v.setVisibility(0);
                ImageView imageView = tv0Var.f12537u;
                t72 t72VarM7448E = ComponentCallbacks2C0115a.m1492d(imageView).m9080l(Drawable.class).m7448E((String) list.get(i));
                ho0 ho0Var = new ho0();
                Context context = imageView.getContext();
                context.getClass();
                ((t72) ((t72) t72VarM7448E.m9183u(ho0Var, new ua2(do0.m2312o(context, 14)))).m7447D(new uv0(tv0Var)).m9168e(R.color.card_color2)).m7446C(imageView);
                break;
            default:
                ZoomageView zoomageView = ((v31) q52Var).f13127t;
                ((t72) ((t72) ComponentCallbacks2C0115a.m1492d(zoomageView).m9080l(Drawable.class).m7448E((String) ((ArrayList) list).get(i)).m9172j(R.color.card_color)).m9168e(R.color.card_color2)).m7446C(zoomageView);
                break;
        }
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: e */
    public final q52 mo3437e(ViewGroup viewGroup, int i) {
        switch (this.f13557c) {
            case 0:
                Context context = viewGroup.getContext();
                context.getClass();
                int iM2312o = do0.m2312o(context, 200);
                FrameLayout frameLayout = new FrameLayout(context);
                c52 c52Var = new c52((iM2312o * 16) / 9, -1);
                c52Var.setMarginEnd(do0.m2312o(context, 8));
                frameLayout.setLayoutParams(c52Var);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(do0.m2312o(context, 14));
                gradientDrawable.setColor(context.getColor(R.color.card_color));
                frameLayout.setBackground(gradientDrawable);
                frameLayout.setClipToOutline(true);
                ImageView imageView = new ImageView(context);
                imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setContentDescription("Screenshot");
                ProgressBar progressBar = new ProgressBar(context);
                progressBar.setLayoutParams(new FrameLayout.LayoutParams(do0.m2312o(context, 32), do0.m2312o(context, 32), 17));
                progressBar.setIndeterminate(true);
                frameLayout.addView(imageView);
                frameLayout.addView(progressBar);
                return new tv0(frameLayout, imageView, progressBar);
            default:
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.recycler_imageview, viewGroup, false);
                viewInflate.getClass();
                return new v31(viewInflate);
        }
    }

    public vv0(ArrayList arrayList) {
        this.f13558d = arrayList;
    }
}
