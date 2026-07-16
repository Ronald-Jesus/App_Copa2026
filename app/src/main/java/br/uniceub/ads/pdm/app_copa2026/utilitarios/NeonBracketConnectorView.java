package br.uniceub.ads.pdm.app_copa2026.utilitarios;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.Nullable;

public class NeonBracketConnectorView extends View {

    private Paint paintCyan, paintGold;
    private final int colorCyan = Color.parseColor("#00FFFF");
    private final int colorGold = Color.parseColor("#FFD700"); // Dourado Neon
    
    private boolean isRightToLeft = false;
    private boolean topWinner = false;
    private boolean bottomWinner = false;
    
    private float topProgress = 0f;
    private float bottomProgress = 0f;

    public NeonBracketConnectorView(Context context) {
        super(context);
        init();
    }

    public NeonBracketConnectorView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        setLayerType(LAYER_TYPE_SOFTWARE, null);
        
        paintCyan = new Paint(Paint.ANTI_ALIAS_FLAG);
        paintCyan.setStyle(Paint.Style.STROKE);
        paintCyan.setStrokeWidth(dpToPx(3));
        paintCyan.setStrokeCap(Paint.Cap.ROUND);
        paintCyan.setStrokeJoin(Paint.Join.ROUND);
        paintCyan.setColor(colorCyan);
        paintCyan.setShadowLayer(dpToPx(6), 0, 0, colorCyan);

        paintGold = new Paint(Paint.ANTI_ALIAS_FLAG);
        paintGold.setStyle(Paint.Style.STROKE);
        paintGold.setStrokeWidth(dpToPx(4));
        paintGold.setStrokeCap(Paint.Cap.ROUND);
        paintGold.setStrokeJoin(Paint.Join.ROUND);
        paintGold.setColor(colorGold);
        paintGold.setShadowLayer(dpToPx(12), 0, 0, colorGold);
    }

    public void setRightToLeft(boolean rtl) {
        this.isRightToLeft = rtl;
        invalidate();
    }

    public void setWinner(boolean isTop, boolean hasWinner) {
        if (isTop) {
            if (hasWinner && !topWinner) animateWinner(true);
            this.topWinner = hasWinner;
        } else {
            if (hasWinner && !bottomWinner) animateWinner(false);
            this.bottomWinner = hasWinner;
        }
        if (!hasWinner) {
            if (isTop) topProgress = 0f; else bottomProgress = 0f;
        }
        invalidate();
    }

    private void animateWinner(boolean isTop) {
        ValueAnimator animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(1500);
        animator.setInterpolator(new AccelerateDecelerateInterpolator());
        animator.addUpdateListener(animation -> {
            if (isTop) topProgress = (float) animation.getAnimatedValue();
            else bottomProgress = (float) animation.getAnimatedValue();
            invalidate();
        });
        animator.start();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float w = getWidth();
        float h = getHeight();
        float midX = w / 2f;
        float midY = h / 2f;
        float radius = dpToPx(16);
        float offset = dpToPx(12);

        // Path base (Cyan)
        drawBracketPath(canvas, paintCyan, w, h, midX, midY, radius, offset, 1.0f, true, true);

        // Path Vencedor (Gold)
        if (topWinner) {
            drawBracketPath(canvas, paintGold, w, h, midX, midY, radius, offset, topProgress, true, false);
        }
        if (bottomWinner) {
            drawBracketPath(canvas, paintGold, w, h, midX, midY, radius, offset, bottomProgress, false, true);
        }
    }

    private void drawBracketPath(Canvas canvas, Paint paint, float w, float h, float midX, float midY, 
                                float radius, float offset, float progress, boolean drawTop, boolean drawBottom) {
        
        if (progress <= 0) return;

        Path path = new Path();
        if (!isRightToLeft) {
            float cornerX = midX - radius;
            if (drawTop) {
                path.moveTo(0, offset);
                path.lineTo(cornerX, offset);
                path.quadTo(midX, offset, midX, offset + radius);
                path.lineTo(midX, midY - radius);
                path.quadTo(midX, midY, midX + radius, midY);
                path.lineTo(w, midY);
            }
            if (drawBottom) {
                path.moveTo(0, h - offset);
                path.lineTo(cornerX, h - offset);
                path.quadTo(midX, h - offset, midX, h - offset - radius);
                path.lineTo(midX, midY + radius);
                path.quadTo(midX, midY, midX + radius, midY);
                path.lineTo(w, midY);
            }
        } else {
            float cornerX = midX + radius;
            if (drawTop) {
                path.moveTo(w, offset);
                path.lineTo(cornerX, offset);
                path.quadTo(midX, offset, midX, offset + radius);
                path.lineTo(midX, midY - radius);
                path.quadTo(midX, midY, midX - radius, midY);
                path.lineTo(0, midY);
            }
            if (drawBottom) {
                path.moveTo(w, h - offset);
                path.lineTo(cornerX, h - offset);
                path.quadTo(midX, h - offset, midX, h - offset - radius);
                path.lineTo(midX, midY + radius);
                path.quadTo(midX, midY, midX - radius, midY);
                path.lineTo(0, midY);
            }
        }

        if (progress < 1.0f) {
            PathMeasure pm = new PathMeasure(path, false);
            float length = pm.getLength();
            Path partialPath = new Path();
            pm.getSegment(0, length * progress, partialPath, true);
            canvas.drawPath(partialPath, paint);
        } else {
            canvas.drawPath(path, paint);
        }
    }

    private float dpToPx(int dp) {
        return dp * getResources().getDisplayMetrics().density;
    }
}
