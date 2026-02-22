package a_java_theory.d_multithreading.f_Async;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AsyncAnnotation {

    public static void main(String[] args) {

    }

    @Async
    public void sendEmail(String to, String subject, String body) {
        // Эмуляция задержки
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Письмо отправлено на " + to);
    }
}
