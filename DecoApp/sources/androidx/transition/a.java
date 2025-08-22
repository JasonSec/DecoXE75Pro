package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.annotation.NonNull;

class a {

    /* renamed from: androidx.transition.a$a  reason: collision with other inner class name */
    interface C0140a {
        void onAnimationPause(Animator animator);

        void onAnimationResume(Animator animator);
    }

    private a() {
    }

    static void a(@NonNull Animator animator, @NonNull AnimatorListenerAdapter animatorListenerAdapter) {
        animator.addPauseListener(animatorListenerAdapter);
    }

    static void b(@NonNull Animator animator) {
        animator.pause();
    }

    static void c(@NonNull Animator animator) {
        animator.resume();
    }
}
