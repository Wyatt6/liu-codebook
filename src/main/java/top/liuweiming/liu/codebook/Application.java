package top.liuweiming.liu.codebook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.concurrent.TimeUnit;

/**
 * @author WyattLau
 */
@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);

        new Thread(() -> {
            try {
                System.out.println("程序将在10分钟后自动关闭");
                TimeUnit.MINUTES.sleep(10);
                System.out.println("到达自动关闭时间，正在停止服务");
                context.close();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }
}
