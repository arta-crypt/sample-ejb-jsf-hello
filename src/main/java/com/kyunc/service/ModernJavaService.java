package com.kyunc.service;

import jakarta.ejb.Stateless;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.random.RandomGenerator;

@Stateless
public class ModernJavaService {

    private final RandomGenerator random = RandomGenerator.getDefault();

    public String processerUserInfo(Object userInfo) {
        return switch (userInfo) {
            case String name when name.length() > 10 -> "長い名前: %s".formatted(name);
            case String name -> "名前: %s".formatted(name);
            case Integer age when age >= 18 -> "大人: %d歳".formatted(age);
            case Integer age -> "未成年: %d歳".formatted(age);
            case null -> "情報なし";
            default -> "不明な形式: %s".formatted(userInfo.getClass().getSimpleName());
        };
    }

    public List<String> generateMessages(int count) {
        ArrayList<String> messages = new ArrayList<>();
        List<String> greetings = List.of("こんにちは", "Hello", "Bonjour", "Hola", "Guten Tag");

        for (int i = 0; i < count; i++) {
            String greeting = greetings.get(random.nextInt(greetings.size()));
            LocalDateTime timestamp = LocalDateTime.now().plusMinutes(i);

            String message = """
                    %s!
                    メッセージ番号: %d
                    生成時刻: %s
                    """.formatted(greeting, i + 1, timestamp);

            messages.addFirst(message);
        }
        return messages;
    }

    public String performAsyncOperation() {
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<String> future = executor.submit(() -> {
                try {
                    Thread.sleep(1000); // 1秒の重い処理をシミュレート
                    return "Virtual Threadで実行完了: %s".formatted(Thread.currentThread());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return "処理が中断されました";
                }
            });
            return future.get();
        } catch (Exception e) {
            return "エラーが発生しました: %s".formatted(e.getMessage());
        }
    }

    public String generateReport(String userName, int taskCount, double completion) {
        return """
                ===== ユーザーレポート =====
                ユーザー名: %s
                タスク数: %d
                完了率: %.1f%%
                
                ステータス: %s
                生成日時: %s
                =========================
                """.formatted(
                userName,
                taskCount,
                completion * 100,
                completion >= 0.8 ? "優秀" : completion >= 0.5 ? "普通" : "要改善",
                LocalDateTime.now()
        );
    }
}
